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
 * @description: 服务消费者者专用
 * @author: YuKai Fan
 * @create: 2024/12/10 10:25
 **/
@Activate(group = {CommonConstants.CONSUMER}, order = Integer.MIN_VALUE)
public class DubboConsumerContextFilter implements Filter {

    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        RpcContextAttachment attachment = RpcContext.getClientAttachment();
        Map<String, Object> attachments = attachment.getObjectAttachments();
        KernelContext kernelContext = KernelContext.current();
        Map<ConstantKey, Object> localAttachments = kernelContext.getObjectAttachments();
        if (!CollectionUtils.isEmpty(localAttachments)) {
            for (Map.Entry<ConstantKey, Object> entry : localAttachments.entrySet()) {
                attachments.put(entry.getKey().getKey(), entry.getValue());
            }
        }
        return invoker.invoke(invocation);
    }
}
