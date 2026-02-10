package it.example.demo.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

// Forse in futuro lo potrei usare per il sistema di autenticazione
@Component
public class ScheduledTasks {

    @Scheduled(fixedRate = 3000)
    public void scheduledTaschedWithFixedRate() {
        throw new IllegalArgumentException("Scheduling non ancora implementato");
    }

    @Scheduled(fixedDelay = 3000)
    public void scheduledTaschedWithFixedDelay() {
        throw new IllegalArgumentException("Scheduling non ancora implementato");
    }

    @Scheduled(fixedRate = 3000, initialDelay = 6000)
    public void scheduledTaschedWithInitialDelay() {
        throw new IllegalArgumentException("Scheduling non ancora implementato");
    }

    @Scheduled(cron = "0 * * * * ?")
    public void scheduledTaschedWithCron() {
        throw new IllegalArgumentException("Scheduling non ancora implementato");
    }

}
