package com.synth.ordertracking.config;

import com.synth.ordertracking.service.NotificationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationServiceConfig {

    @Bean
    public NotificationService notificationService() {
        // Placeholder in lieu of real external SMS/push provider integration.
        return new NotificationService.InMemoryNotificationService();
    }
}
