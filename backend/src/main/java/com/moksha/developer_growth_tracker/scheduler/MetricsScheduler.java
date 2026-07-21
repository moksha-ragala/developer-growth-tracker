package com.moksha.developer_growth_tracker.scheduler;

import com.moksha.developer_growth_tracker.repository.UserRepository;
import com.moksha.developer_growth_tracker.service.DeveloperMetricsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MetricsScheduler {

    private static final Logger log =
            LoggerFactory.getLogger(MetricsScheduler.class);

    private final UserRepository userRepository;

    private final DeveloperMetricsService developerMetricsService;

    public MetricsScheduler(
            UserRepository userRepository,
            DeveloperMetricsService developerMetricsService) {

        this.userRepository = userRepository;
        this.developerMetricsService = developerMetricsService;
    }

    @Scheduled(cron = "${scheduler.metrics.cron:0 0 */6 * * *}")
    public void refreshUsers() {

        log.info("========== Developer Metrics Scheduler Started ==========");

        var users = userRepository.findAll();

        int refreshed = 0;
        int skipped = 0;

        for (var user : users) {

            try {

                if (developerMetricsService.needsRefresh(
                        user.getEmail())) {

                    log.info(
                            "Refreshing metrics for {}",
                            user.getEmail()
                    );

                    developerMetricsService.refreshUserMetrics(
                            user.getEmail()
                    );

                    refreshed++;

                } else {

                    skipped++;

                }

            } catch (Exception e) {

                log.error(
                        "Failed to refresh metrics for {}",
                        user.getEmail(),
                        e
                );

            }

        }

        log.info("========== Scheduler Finished ==========");
        log.info("Users Refreshed : {}", refreshed);
        log.info("Users Skipped   : {}", skipped);
        log.info("========================================");
    }

}