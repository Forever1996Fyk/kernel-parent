package com.kernel.springboot.starter.common.interceptor;

import com.kernel.core.common.ConstantKey;
import com.kernel.core.common.KernelContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.Nullable;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/**
 * @program: kernel-parent
 * @description: 请求拦截器
 * @author: YuKai Fan
 * @create: 2022/12/5 11:15
 **/
public class ContextServerInterceptor implements HandlerInterceptor {
    /**
     * 拦截器前置处理
     * <p>
     * 在请求到达每个微服务前，获取请求头信息, 并将信息存入当前dubbo中, 作为上下文传递
     * <p>
     * 由于RpcContext是利用ThreadLocal实现，所以当前线程可以获取所有数据
     *
     * @param request
     * @param response
     * @param handler
     * @return
     * @throws Exception
     */
    @Override
    public boolean preHandle(@Nullable HttpServletRequest request, @Nullable HttpServletResponse response, @Nullable Object handler) throws Exception {
        KernelContext kernelContext = KernelContext.current();
        ConstantKey[] constantKeys = ConstantKey.values();
        for (ConstantKey constantKey : constantKeys) {
            String headerValue = request.getHeader(constantKey.getKey());
            if (StringUtils.isNotBlank(headerValue)) {
                if (constantKey.isDecode()) {
                    headerValue = URLDecoder.decode(headerValue, StandardCharsets.UTF_8);
                }
                kernelContext.setAttachment(constantKey, headerValue);
            }
        }
        return true;
    }

    @Override
    public void afterCompletion(@Nullable HttpServletRequest request, @Nullable HttpServletResponse response, @Nullable Object handler, Exception ex) throws Exception {
        // 方法调用完成后，需要移出本地上下文信息，即ThreadLocal，防止内存泄露
        KernelContext.remove();
    }
}
