package com.gongkuancheng.personalblog.demos.web.common.security;

import com.gongkuancheng.personalblog.demos.web.common.util.JwtTokenUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.io.IOException;


/**
 * 简单过滤器配置类
 * 拦截指定路径的请求
 */
@WebFilter(
        filterName = "simpleFilter",           // 过滤器名称
        urlPatterns = "/*",                   // 拦截所有路径，可修改为具体路径如 "/api/*"
        description = "简单的请求过滤器"        // 描述信息
)
@Slf4j
public class SimpleFilter implements Filter {


    // 白名单路径（不需要 Token 校验）
    private static final String[] WHITE_LIST = {
            "/user/login",
            "/user/register",
    };

    // Token 请求头名称
    private static final String TOKEN_HEADER = "Authorization";
    private static final String ALT_TOKEN_HEADER = "token";
    private static final String TOKEN_PREFIX = "Bearer ";
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
        log.info("初始化过滤器：{}", filterConfig.getFilterName());
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        // 转换为 HTTP 请求/响应
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse = (HttpServletResponse) servletResponse;

        // 获取请求信息
        String uri = httpRequest.getRequestURI();
        String method = httpRequest.getMethod();

        log.info("过滤器拦截"+ method + "请求：" + uri);

        // 1. 放行跨域预检请求
        if ("OPTIONS".equalsIgnoreCase(method)) {
            log.info("【TokenFilter】OPTIONS 预检请求，直接放行: {}", uri);
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        // 2. 放行白名单路径
        if (isWhiteList(uri)) {
            log.info("【TokenFilter】白名单路径，直接放行: " + uri);
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        // 3. 获取 Token
        String token = extractToken(httpRequest);

        // 4. 验证 Token
        if (token == null) {
            log.info("【TokenFilter】❌ Token 不存在");
            writeErrorResponse(httpResponse, 401, "认证令牌不存在");
            return;
        }

        if (!validateToken(token)) {
            log.info("【TokenFilter】❌ Token 无效或已过期");
            writeErrorResponse(httpResponse, 401, "认证令牌无效或已过期");
            return;
        }

        // 5. Token 验证通过，继续执行过滤器链
        log.info("【TokenFilter】✅ Token 验证通过，继续执行");
        filterChain.doFilter(servletRequest, servletResponse);
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }

    /**
     * 判断是否为白名单路径
     */
    private boolean isWhiteList(String uri) {
        for (String whitePath : WHITE_LIST) {
            if (uri.startsWith(whitePath) || uri.equals(whitePath)) {
                return true;
            }
        }
        return false;
    }


    /**
     * 从请求头中提取 Token
     */
    private String extractToken(HttpServletRequest request) {
        String bearerToken = request.getHeader(TOKEN_HEADER);

        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith(TOKEN_PREFIX)) {
            return bearerToken.substring(TOKEN_PREFIX.length());
        }

        // 兼容直接传原始 token（无 Bearer 前缀）
        if (StringUtils.hasText(bearerToken)) {
            return bearerToken;
        }

        // 兼容前端/工具使用 token 头
        String plainTokenHeader = request.getHeader(ALT_TOKEN_HEADER);
        if (StringUtils.hasText(plainTokenHeader)) {
            return plainTokenHeader;
        }

        // 尝试从参数获取（备用方案）
        String paramToken = request.getParameter("token");
        if (StringUtils.hasText(paramToken)) {
            return paramToken;
        }

        return null;
    }

    /**
     * 写入错误响应
     */
    private void writeErrorResponse(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json; charset=utf-8");
        response.getWriter().write("{\"code\": \"" + status + "\", \"message\": \"" + message + "\"}");
        response.getWriter().flush();
    }

    /**
     * 验证 Token 是否存在且有效
     */
    private boolean validateToken(String token) {
        return StringUtils.hasText(token) && JwtTokenUtil.validateToken(token);
    }

}
