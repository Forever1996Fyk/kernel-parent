package com.kernel.springboot.starter.dubbo.filter;

import com.kernel.core.common.ConstantKey;
import com.kernel.core.common.KernelContext;
import org.apache.dubbo.common.constants.CommonConstants;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.Filter;
import org.apache.dubbo.rpc.Invocation;
import org.apache.dubbo.rpc.Invoker;
import org.apache.dubbo.rpc.Result;
import org.apache.dubbo.rpc.RpcContext;
import org.apache.dubbo.rpc.RpcContextAttachment;
import org.apache.dubbo.rpc.RpcException;
import org.springframework.util.CollectionUtils;

import java.util.Map;
import java.util.Objects;

/**
 * @program: kernel-parent
 * @description: 服务提供者专用
 * @author: YuKai Fan
 * @create: 2024/12/10 10:25
 **/
@Activate(group = {CommonConstants.PROVIDER}, order = Integer.MIN_VALUE)
public class DubboProviderContextFilter implements Filter {

    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        RpcContextAttachment attachment = RpcContext.getServerAttachment();
        Map<String, Object> attachments = attachment.getObjectAttachments();
        if (CollectionUtils.isEmpty(attachments)) {
            return invoker.invoke(invocation);
        }
        KernelContext kernelContext = KernelContext.current();
        ConstantKey[] constantKeys = ConstantKey.values();
        for (ConstantKey constantKey : constantKeys) {
            Object value = attachments.get(constantKey.getKey());
            if (Objects.isNull(value)) {
                continue;
            }
            kernelContext.setAttachment(constantKey, value);
        }
        /*
        这里不需要手动清除RpcContext, Dubbo3提供了内置的过滤器清除RpcContext,参考
        org.apache.dubbo.rpc.filter.ContextFilter
         */
        // RpcContext.removeServerAttachment();
        return invoker.invoke(invocation);
    }
}
