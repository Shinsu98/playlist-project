package com.codeit.playlist.domain.content.batch;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Profile("loadtest")
@RequiredArgsConstructor
public class ContentJobOnStartup implements ApplicationRunner {

    private final JobLauncher jobLauncher;
    private final Job contentJob;

    @Override
    public void run(ApplicationArguments args) {
        // 앱 시작을 막지 않도록 별도 스레드에서 실행
        new Thread(() -> {
            try {
                log.info("[부하테스트] 콘텐츠 배치 1회 실행 시작");
                jobLauncher.run(contentJob, new JobParametersBuilder()
                        .addLong("startupTime", System.currentTimeMillis())
                        .toJobParameters());
                log.info("[부하테스트] 콘텐츠 배치 1회 실행 완료");
            } catch (Exception e) {
                log.error("[부하테스트] 콘텐츠 배치 실행 실패", e);
            }
        }).start();
    }
}
