package com.mertcanspring.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.mertcanspring.entities.WS_Mukellef_S;
import com.mertcanspring.repository.MukellefRepository;
import java.util.Random;

import java.util.List;


@Component
public class ZamanlayiciServis {

    @Autowired
    private MukellefRepository mukellefRepository;
    private Random random = new Random();

    @Scheduled(initialDelay = 5000, fixedRate = 300_000) // 300 saniye, *****cron açıklamasını araştırarak girebilirsin.*****
    public void randomStatusUpdater(){

        List<WS_Mukellef_S> all = mukellefRepository.findAll();
        for(WS_Mukellef_S mukellef : all){
            String newStatus = random.nextBoolean() ? "Aktif": "Pasif";

            mukellef.setStatus(newStatus);
            mukellefRepository.save(mukellef);
        }
        System.out.println("Statüler güncellendi.");
    }
}
