package com.gongkuancheng.personalblog.demos.web.common.rest;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

@Data
@Schema(description = "API接口响应通用结构")
public class RestResult<T> implements Serializable {

    @Schema(example = "true", title = "是否成功", description = "成功返回true，否则返回false")
    private Boolean success;

    @Schema(example = "0", title = "结果Code",
            description = "可以根据接口约定赋值，默认为成功为0，失败为-1，警告为-2")
    private String code = "0";

    @Schema(example = "XXXX", title = "请求ID",
            description = "请求的唯一表示")
    private String requestId = "";

    @Schema(example = "['提示消息']", title = "提示消息列表",
            description = "需要传递给页面的提示消息列表")
    private List<String> infoMsgs = new LinkedList<>();

    @Schema(example = "['警告消息']", title = "警告消息列表",
            description = "需要传递给页面的警告消息列表")
    private List<String> warningMsgs = new LinkedList<>();

    @Schema(example = "错误消息", title = "错误消息", description = "错误消息")
    private String errorMsg;

    @Schema(example = "", title = "业务数据", description = "业务数据，不同接口格式不一样")
    private T data;

    public RestResult() {
        super();
    }

    public RestResult(T t) {
        super();
        this.data = t;
    }

    /**
     * 创建成功的RestResult对象.
     *
     * @param data 返回的数据
     * @return 包含成功标识的RestResult对象
     */
    public static <T> RestResult<T> success(T data) {
        RestResult<T> result = new RestResult<>(data);
        result.setCode("0");
        result.setSuccess(true);
//        result.setRequestId(LogUtil.getCurrentRequestId());
        return result;
    }

    public static <T> RestResult<T> success() {
        RestResult<T> result = new RestResult<>();
        result.setCode("0");
        result.setSuccess(true);
//        result.setRequestId(LogUtil.getCurrentRequestId());
        return result;
    }

    public static <T> RestResult<T> success(T data, String infoMsg) {
        RestResult<T> result = new RestResult<>(data);
        result.setCode("0");
        result.setSuccess(true);
//        result.setRequestId(LogUtil.getCurrentRequestId());
        List<String> infoMsgs = new LinkedList<>();
        infoMsgs.add(infoMsg);
        result.setInfoMsgs(infoMsgs);
        return result;
    }

    public static <T> RestResult<T> success(String infoMsg) {
        RestResult<T> result = new RestResult<>();
        result.setCode("0");
        result.setSuccess(true);
//        result.setRequestId(LogUtil.getCurrentRequestId());
        List<String> infoMsgs = new LinkedList<>();
        infoMsgs.add(infoMsg);
        result.setInfoMsgs(infoMsgs);
        return result;
    }

    public static <T> RestResult<T> success(T data, List<String> infoMsgs) {
        RestResult<T> result = new RestResult<>(data);
        result.setCode("0");
        result.setSuccess(true);
        result.setInfoMsgs(infoMsgs);
        return result;
    }

    public static <T> RestResult<T> warning(T data, String warningMsg) {
        RestResult<T> result = new RestResult<>(data);
        result.setCode("-2");
//        result.setRequestId(LogUtil.getCurrentRequestId());
        List<String> warningMsgs = new LinkedList<>();
        warningMsgs.add(warningMsg);
        result.setWarningMsgs(warningMsgs);
        return result;
    }

    public static <T> RestResult<T> warning(String warningMsg) {
        RestResult<T> result = new RestResult<>();
        result.setCode("-2");
//        result.setRequestId(LogUtil.getCurrentRequestId());
        List<String> warningMsgs = new LinkedList<>();
        warningMsgs.add(warningMsg);
        result.setWarningMsgs(warningMsgs);
        return result;
    }

    public static <T> RestResult<T> warning(T data, List<String> warningMsgs) {
        RestResult<T> result = new RestResult<>(data);
//        result.setRequestId(LogUtil.getCurrentRequestId());
        result.setCode("-2");
        result.setWarningMsgs(warningMsgs);
        return result;
    }

    /**
     * 创建失败的RestResult对象.
     *
     * @param errorCode 错误码
     * @param errorMsg  错误提示信息
     * @return 包含失败标识的RestResult对象
     */
    public static <T> RestResult<T> fail(String errorCode, String errorMsg) {
        RestResult<T> result = new RestResult<>();
        result.setSuccess(false);
        result.setCode(errorCode);
        result.setErrorMsg(errorMsg);
//        result.setRequestId(LogUtil.getCurrentRequestId());
        return result;
    }

    public static <T> RestResult<T> fail(String errorMsg, T data) {
        RestResult<T> result = new RestResult<>(data);
        result.setSuccess(false);
        result.setCode("-1");
        result.setErrorMsg(errorMsg);
//        result.setRequestId(LogUtil.getCurrentRequestId());
        return result;
    }

    public static <T> RestResult<T> fail(String errorMsg) {
        RestResult<T> result = new RestResult<>();
        result.setSuccess(false);
        result.setCode("-1");
        result.setErrorMsg(errorMsg);
//        result.setRequestId(LogUtil.getCurrentRequestId());
        return result;
    }
}
