package com.kernel.logback;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.contrib.json.classic.JsonLayout;
import com.kernel.core.common.ConstantKey;
import com.kernel.core.common.KernelContext;
import org.apache.skywalking.apm.toolkit.trace.TraceContext;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Objects;

/**
 * @program: kernel-parent
 * @description:
 * @author: YuKai Fan
 * @create: 2022/12/5 10:24
 **/
public class KernelJsonLayout extends JsonLayout {

    @Override
    protected void addCustomDataToJsonMap(Map<String, Object> map, ILoggingEvent event) {
        KernelContext kernelContext = KernelContext.current();
        map.put("timestamp", Instant.ofEpochMilli(event.getTimeStamp()).atZone(ZoneId.of("Asia/Shanghai")).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        map.put("app_name", this.context.getProperty("appName"));
        map.put("user_id", Objects.toString(kernelContext.getAttachment(ConstantKey.CTX_KEY_USER_ID), ""));
        map.put("tenant_id", Objects.toString(kernelContext.getAttachment(ConstantKey.CTX_KEY_TENANT_ID), ""));
        map.put("client_id", Objects.toString(kernelContext.getAttachment(ConstantKey.CTX_KEY_CLIENT_ID), ""));
        map.put("client_ip", Objects.toString(kernelContext.getAttachment(ConstantKey.CTX_KEY_CLIENT_IP), ""));
        map.put("app_id", Objects.toString(kernelContext.getAttachment(ConstantKey.CTX_KEY_APP_ID), ""));
        map.put("trace_id", TraceContext.traceId());
    }
}
