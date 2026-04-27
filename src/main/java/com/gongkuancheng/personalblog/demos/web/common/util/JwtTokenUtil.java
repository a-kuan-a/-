package com.gongkuancheng.personalblog.demos.web.common.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JWT令牌工具类
 * 用于生成和验证JWT令牌
 */
@Component
public class JwtTokenUtil {

    // 默认密钥（生产环境应从配置文件或环境变量读取）
    private static final String DEFAULT_SECRET = "gongkuancheng-09250650-mysecretjwtkey";

    // 默认过期时间（毫秒）：7天
    private static final long DEFAULT_EXPIRATION = 7 * 24 * 60 * 60 * 1000;

    // 默认签发者
    private static final String DEFAULT_ISSUER = "jwt-auth-server";

    // 密钥对象（使用HS256算法）
    private static final SecretKey secretKey = Keys.hmacShaKeyFor(DEFAULT_SECRET.getBytes(StandardCharsets.UTF_8));

    // 过期时间（毫秒）
    private static final long expiration = DEFAULT_EXPIRATION;

    // 签发者
    private static final String issuer = DEFAULT_ISSUER;

    /**
     * 私有构造函数
     */
    private JwtTokenUtil() {
    }

    /**
     * 生成JWT令牌
     * @param subject 主题（通常是用户ID或用户名）
     * @return JWT令牌字符串
     */
    public static String generateToken(String subject) {
        return generateToken(subject, new HashMap<>());
    }

    /**
     * 生成JWT令牌（带自定义声明）
     * @param subject 主题（通常是用户ID或用户名）
     * @param claims 自定义声明
     * @return JWT令牌字符串
     */
    public static String generateToken(String subject, Map<String, Object> claims) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);

        return Jwts.builder()
                .claims(claims)
                .subject(subject)
                .issuer(issuer)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * 从令牌中获取主题
     * @param token JWT令牌
     * @return 主题
     */
    public static String getSubjectFromToken(String token) {
        Claims claims = parseToken(token);
        return claims.getSubject();
    }

    /**
     * 从令牌中获取自定义声明
     * @param token JWT令牌
     * @param claimName 声明名称
     * @return 声明值
     */
    public static Object getClaimFromToken(String token, String claimName) {
        Claims claims = parseToken(token);
        return claims.get(claimName);
    }

    /**
     * 从令牌中获取所有声明
     * @param token JWT令牌
     * @return 所有声明
     */
    public static Claims getAllClaimsFromToken(String token) {
        return parseToken(token);
    }

    /**
     * 验证令牌是否有效
     * @param token JWT令牌
     * @param expectedSubject 预期的主题（用于比对）
     * @return 是否有效
     */
    public static boolean validateToken(String token, String expectedSubject) {
        try {
            Claims claims = parseToken(token);
            String subject = claims.getSubject();
            return subject != null && subject.equals(expectedSubject) && !isTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 仅验证令牌格式和签名是否有效（不验证主题）
     * @param token JWT令牌
     * @return 是否有效
     */
    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 判断令牌是否过期
     * @param token JWT令牌
     * @return 是否过期
     */
    public static boolean isTokenExpired(String token) {
        Date expiration = getExpirationDateFromToken(token);
        return expiration.before(new Date());
    }

    /**
     * 获取令牌过期时间
     * @param token JWT令牌
     * @return 过期时间
     */
    public static Date getExpirationDateFromToken(String token) {
        Claims claims = parseToken(token);
        return claims.getExpiration();
    }

    /**
     * 获取令牌签发时间
     * @param token JWT令牌
     * @return 签发时间
     */
    public static Date getIssuedAtDateFromToken(String token) {
        Claims claims = parseToken(token);
        return claims.getIssuedAt();
    }

    /**
     * 解析令牌（核心方法）
     * @param token JWT令牌
     * @return 声明集合
     * @throws RuntimeException 解析失败时抛出
     */
    private static Claims parseToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception e) {
            throw new RuntimeException("JWT令牌解析失败: " + e.getMessage(), e);
        }
    }

    /**
     * 刷新令牌（生成新令牌）
     * @param token 旧令牌
     * @return 新令牌
     */
    public static String refreshToken(String token) {
        Claims claims = parseToken(token);
        return generateToken(claims.getSubject(), new HashMap<>(claims));
    }

    /**
     * 获取令牌剩余有效时间（毫秒）
     * @param token JWT令牌
     * @return 剩余有效时间，如果已过期返回0
     */
    public static long getRemainingTime(String token) {
        try {
            Date expiration = getExpirationDateFromToken(token);
            long remaining = expiration.getTime() - System.currentTimeMillis();
            return Math.max(remaining, 0);
        } catch (Exception e) {
            return 0;
        }
    }

    // ==================== 使用示例 ====================

//    public static void main(String[] args) {
//        // 创建工具实例
//        JwtTokenUtil jwtUtil = new JwtTokenUtil();
//
//        // 或者自定义配置
//        // JwtTokenUtil jwtUtil = new JwtTokenUtil(
//        //     "my-super-secret-key-for-jwt-signing-must-be-32-chars",
//        //     86400000,  // 1天
//        //     "my-app"
//        // );
//
//        // 1. 生成令牌
//        Map<String, Object> claims = new HashMap<>();
//        claims.put("role", "ADMIN");
//        claims.put("userId", "10001");
//        claims.put("email", "user@example.com");
//
//        String token = jwtUtil.generateToken("zhangsan", claims);
//        System.out.println("生成的令牌: " + token);
//        System.out.println();
//
//        // 2. 验证令牌
//        boolean isValid = jwtUtil.validateToken(token);
//        System.out.println("令牌是否有效: " + isValid);
//
//        // 3. 提取信息
//        System.out.println("主题: " + jwtUtil.getSubjectFromToken(token));
//        System.out.println("角色: " + jwtUtil.getClaimFromToken(token, "role"));
//        System.out.println("用户ID: " + jwtUtil.getClaimFromToken(token, "userId"));
//        System.out.println("过期时间: " + jwtUtil.getExpirationDateFromToken(token));
//        System.out.println("剩余时间(秒): " + jwtUtil.getRemainingTime(token) / 1000);
//        System.out.println();
//
//        // 4. 验证主题匹配
//        boolean isValidForUser = jwtUtil.validateToken(token, "zhangsan");
//        System.out.println("令牌是否匹配用户'zhangsan': " + isValidForUser);
//
//        boolean isValidForWrongUser = jwtUtil.validateToken(token, "lisi");
//        System.out.println("令牌是否匹配用户'lisi': " + isValidForWrongUser);
//        System.out.println();
//
//        // 5. 刷新令牌
//        String newToken = jwtUtil.refreshToken(token);
//        System.out.println("刷新后的新令牌: " + newToken);
//    }
}
