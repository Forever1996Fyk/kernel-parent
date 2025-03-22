//package com.kernel.springboot.starter.dubbo.configuration;
//
//import io.micrometer.core.instrument.observation.MeterObservationHandler;
//import io.micrometer.observation.ObservationHandler;
//import io.micrometer.observation.ObservationRegistry;
//import org.apache.dubbo.rpc.model.ApplicationModel;
//import org.apache.skywalking.apm.meter.micrometer.SkywalkingMeterRegistry;
//import org.apache.skywalking.apm.toolkit.micrometer.observation.SkywalkingDefaultTracingHandler;
//import org.apache.skywalking.apm.toolkit.micrometer.observation.SkywalkingMeterHandler;
//import org.apache.skywalking.apm.toolkit.micrometer.observation.SkywalkingReceiverTracingHandler;
//import org.apache.skywalking.apm.toolkit.micrometer.observation.SkywalkingSenderTracingHandler;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.List;
//
///**
// * @program: kernel-parent
// * @description:
// * @author: YuKai Fan
// * @create: 2025/3/22 22:49
// **/
//@Configuration
//public class ObservationConfiguration {
//
//    ObservationRegistry observationRegistry(List<MeterObservationHandler<?>> handlers) {
//        ObservationRegistry registry = ObservationRegistry.create();
//
//        registry.observationConfig()
//                .observationHandler(
//                        new ObservationHandler.FirstMatchingCompositeObservationHandler(
//                                new SkywalkingMeterHandler(new SkywalkingMeterRegistry())
//                        )
//                );
//    }
//
//    @Bean
//    ApplicationModel applicationModel(ObservationRegistry observationRegistry) {
//        ApplicationModel applicationModel = ApplicationModel.defaultModel();
//        observationRegistry.observationConfig()
//                .observationHandler(new ObservationHandler.FirstMatchingCompositeObservationHandler(
//                        new SkywalkingSenderTracingHandler(), new SkywalkingReceiverTracingHandler(),
//                        new SkywalkingDefaultTracingHandler()
//                ));
//        applicationModel.getBeanFactory().registerBean(observationRegistry);
//        return applicationModel;
//    }
//}
