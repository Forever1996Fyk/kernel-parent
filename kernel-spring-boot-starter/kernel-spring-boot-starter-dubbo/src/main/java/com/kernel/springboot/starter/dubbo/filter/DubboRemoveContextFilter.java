package com.kernel.springboot.starter.dubbo.filter;

import com.ahcloud.kernel.core.utls.RpcContextUtils;
import com.kernel.core.common.KernelContext;
import org.apache.dubbo.common.constants.CommonConstants;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.BaseFilter;
import org.apache.dubbo.rpc.Filter;
import org.apache.dubbo.rpc.Invocation;
import org.apache.dubbo.rpc.Invoker;
import org.apache.dubbo.rpc.Result;
import org.apache.dubbo.rpc.RpcException;

/**
 * @program: kernel-parent
 * @description: 服务提供者专用, 服务提供者调用结束后，需要清除上下文信息
 * @author: YuKai Fan
 * @create: 2024/12/10 10:25
 **/
@Activate(group = {CommonConstants.PROVIDER}, order = Integer.MIN_VALUE)
public class DubboRemoveContextFilter implements Filter, BaseFilter.Listener {

    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        try {
            return invoker.invoke(invocation);
        } finally {
            KernelContext.remove();
        }
    }


    @Override
    public void onResponse(Result appResponse, Invoker<?> invoker, Invocation invocation) {
        KernelContext.remove();
    }

    @Override
    public void onError(Throwable t, Invoker<?> invoker, Invocation invocation) {
        KernelContext.remove();
    }
}
