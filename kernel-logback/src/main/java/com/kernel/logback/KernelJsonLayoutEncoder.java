package com.kernel.logback;


import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.contrib.jackson.JacksonJsonFormatter;
import ch.qos.logback.core.encoder.LayoutWrappingEncoder;

import java.nio.charset.StandardCharsets;

/**
 * @program: kernel-parent
 * @description:
 * @author: YuKai Fan
 * @create: 2022/12/5 10:26
 **/
public class KernelJsonLayoutEncoder extends LayoutWrappingEncoder<ILoggingEvent> {

    @Override
    public void start() {
        KernelJsonLayout jsonLayout = new KernelJsonLayout();
        jsonLayout.setContext(this.context);
        jsonLayout.setIncludeContextName(false);
        jsonLayout.setAppendLineSeparator(true);
        jsonLayout.setJsonFormatter(new JacksonJsonFormatter());
        jsonLayout.start();
        super.setCharset(StandardCharsets.UTF_8);
        super.setLayout(jsonLayout);
        super.start();
    }
}
