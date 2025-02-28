package com.kernel.core.common;

import com.kernel.core.threadlocal.InternalThreadLocal;

import java.util.HashMap;
import java.util.Map;

/**
 * @program: kernel-parent
 * @description:
 * @author: YuKai Fan
 * @create: 2025/2/28 16:37
 **/
public class KernelContext {
    private static final InternalThreadLocal<KernelContext> CONTEXT_HOLDER = new InternalThreadLocal<>() {
        @Override
        protected KernelContext initialValue() {
            return new KernelContext();
        }
    };

    protected volatile Map<ConstantKey, Object> attachments = new HashMap<>();

    protected KernelContext() {

    }

    public static KernelContext current() {
        return CONTEXT_HOLDER.get();
    }

    public static void remove() {
        CONTEXT_HOLDER.remove();
    }

    public String getAttachment(ConstantKey key) {
        Object value = attachments.get(key);
        if (value instanceof String) {
            return (String) value;
        }
        return null;
    }

    public Object getObjectAttachment(ConstantKey key) {
        return attachments.get(key);
    }

    public KernelContext setObjectAttachment(ConstantKey key, Object value) {
        if (value == null) {
            attachments.remove(key);
        } else {
            attachments.put(key, value);
        }
        return this;
    }

    public KernelContext setAttachment(ConstantKey key, String value) {
        return setObjectAttachment(key, value);
    }

    public KernelContext setAttachment(ConstantKey key, Object value) {
        return setObjectAttachment(key, value);
    }

    public KernelContext removeAttachment(ConstantKey key) {
        attachments.remove(key);
        return this;
    }

    public KernelContext setAttachments(Map<ConstantKey, String> attachment) {
        this.attachments.clear();
        if (attachment != null && !attachment.isEmpty()) {
            this.attachments.putAll(attachment);
        }
        return this;
    }

    public KernelContext setObjectAttachments(Map<ConstantKey, Object> attachment) {
        this.attachments.clear();
        if (attachment == null || attachment.isEmpty()) {
            this.attachments = attachment;
        }
        return this;
    }

    public void clearAttachments() {
        this.attachments.clear();
    }

    public Map<ConstantKey, Object> getObjectAttachments() {
        return attachments;
    }
}
