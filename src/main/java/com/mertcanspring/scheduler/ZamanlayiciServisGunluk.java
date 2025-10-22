package com.mertcanspring.scheduler;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.mertcanspring.publisher.RabbitMQProducer;
import com.mertcanspring.repository.MukellefRepository;

import java.util.List;

@Component
public class ZamanlayiciServisGunluk {

    private static final Logger LOGGER = LoggerFactory.getLogger(ZamanlayiciServisGunluk.class);

    @Autowired
    private MukellefRepository mukellefRepository;
    @Autowired
    private RabbitMQProducer rabbitMQProducer;

    @Scheduled(cron = "0 17 14 * * *")
    public void raporOlusturma(){

        LOGGER.info("Rapor oluşturma başlatıldı.");

        List<Integer> mukkelllefIds = mukellefRepository.findAllIds();

        if(mukkelllefIds.isEmpty()){
            LOGGER.warn("Rapor oluşturulacak mükellef bulunamadı, liste boş.");
        }

        for(Integer id : mukkelllefIds){
            //her bir ID için kuyruğa yollanan bir mesaj
            rabbitMQProducer.sendRaporMessage(String.valueOf(id));
        }

        LOGGER.info("Tüm mükellefler için rapor oluşturma mesajları kuyruğa gönderildi.");
    }

}
