package com.kernel.core.common;

/**
 * @program: kernel-parent
 * @description:
 * @author: YuKai Fan
 * @create: 2025/2/28 16:37
 **/
public enum ConstantKey {

    CTX_KEY_USER_ID("userId", false),
    CTX_KEY_TOKEN("token", false),
    CTX_KEY_TRACE_ID("traceId", false),
    CTX_KEY_CLIENT_ID("clientId", false),
    CTX_KEY_CLIENT_NAME("clientName", true),
    CTX_KEY_GW_APP_ID("gwAppId", false),
    CTX_KEY_GW_APP_PLATFORM("gwAppPlatform", false),
    CTX_KEY_GW_APP_VERSION("gwAppVersion", false),
    CTX_KEY_GW_APP_DEVICE_ID("gwAppDeviceId", false),
    CTX_KEY_GW_X_AUTH_TOKEN("gwXAuthToken", false),
    CTX_KEY_USER_AGENT("userAgent", false),
    CTX_KEY_REFERER("referer", false),
    CTX_KEY_ORIGIN("origin", false),
    CTX_KEY_UPSTREAM_IP("upstreamIp", false),
    CTX_KEY_USER_WX_OPEN_ID("wxOpenId", false),
    CTX_KEY_USER_WX_SESSION_KEY("wxSessionKey", false),
    CTX_KEY_CLIENT_IP("clientIp", false),
    CTX_KEY_TENANT_ID("tenantId", false),
    CTX_KEY_TENANT_NAME("tenantName", true),
    CTX_KEY_APP_ID("appId", false),
    CTX_KEY_APP_NAME("appName", true),
    CTX_KEY_USER_NAME("userName", true),

    ;

    private final String key;

    private final boolean decode;

    ConstantKey(String key, boolean decode) {
        this.key = key;
        this.decode = decode;
    }

    public String getKey() {
        return key;
    }

    public boolean isDecode() {
        return decode;
    }
}
