package com.mertcanspring.services.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mertcanspring.dto.DtoMukellef;
import com.mertcanspring.dto.DtoMukellefIU;
import com.mertcanspring.entities.WS_Mukellef_S;
import com.mertcanspring.publisher.RabbitMQProducer;
import com.mertcanspring.repository.MukellefRepository;
import com.mertcanspring.services.IMukellefService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MukellefServiceImpl implements IMukellefService {

    @Autowired
    private MukellefRepository mukellefRepository;

    @Autowired
    private RabbitMQProducer rabbitMQProducer;

    @Override
    public DtoMukellef saveMukellef(DtoMukellefIU dtoMukellefIU) {

        DtoMukellef response = new DtoMukellef();
        WS_Mukellef_S mukellef = new WS_Mukellef_S();

        BeanUtils.copyProperties(dtoMukellefIU, mukellef);

        if(mukellef.getId() == 0){
            int newId = mukellefRepository.findMaxId() + 1;
            mukellef.setId(newId);
        }

        WS_Mukellef_S dbMukellef = mukellefRepository.save(mukellef);

        BeanUtils.copyProperties(dbMukellef, response);

        //RabbitMQ Mesaj göndermeyi ekle

        String message = String.format("Yeni mükellef kaydedildi. ID: %d, TCKN: %s", dbMukellef.getId(), dbMukellef.getTckn());
        rabbitMQProducer.sendMassage(message);


        return response;
    }


    // veritabanı düzenleyene kadar metot iptal
    @Override
    public List<DtoMukellef> saveAllMukellef(List<DtoMukellefIU> dtoMukellefIU) {
        // Geri dönecek DTO listesi
        List<DtoMukellef> responseDtoList = new ArrayList<>();
        // Veritabanına kaydedilecek Entitiy listesi
        List<WS_Mukellef_S> dbMukellef = new ArrayList<>();

        // Her bir DTO'yu Entity'e dönüştürüp ID ata--
        for(DtoMukellefIU dtoMukellefIU1 : dtoMukellefIU){
            WS_Mukellef_S mukellef = new WS_Mukellef_S();
            BeanUtils.copyProperties(dtoMukellefIU1, mukellef);

//            if(mukellef.getId() == 0){
//                int newId = mukellefRepository.findMaxId() + 1;
//                mukellef.setId(newId);
//            }
            // HEPSİNİ AYNI ID'YE ATADIĞI İÇİN SADECE SON EKLENEN YENİ İD İLE SAVE EDİLİYOR. VERİTABANI ERİŞİMİ GELENE KADAR METOD İPTAL.

            dbMukellef.add(mukellef);
        }
        // Toplu olarak tüm Entity'leri kaydet
        List<WS_Mukellef_S> savedMukellefEntities = mukellefRepository.saveAll(dbMukellef);

        for(WS_Mukellef_S savedEntity : savedMukellefEntities){
            DtoMukellef dtoMukellef = new DtoMukellef();
            BeanUtils.copyProperties(savedEntity, dtoMukellef);
            responseDtoList.add(dtoMukellef);
        }
        return responseDtoList;
    }

    @Override
    public List<DtoMukellef> getAllMukellef() {
        List<DtoMukellef> dtoList = new ArrayList<>();

        List<WS_Mukellef_S> mukellefList = mukellefRepository.findAll();
        for(WS_Mukellef_S mukellef : mukellefList){
            DtoMukellef dtoMukellef = new DtoMukellef();
            BeanUtils.copyProperties(mukellef, dtoMukellef);
            dtoList.add(dtoMukellef);
        }
        return dtoList;
    }

    @Override
    public DtoMukellef getMukellefById(int id) {
        DtoMukellef dto = new DtoMukellef();
        Optional <WS_Mukellef_S> byId = mukellefRepository.findById(id);
        if(byId.isPresent()){ //isPresent fonksiyonu var ise demek (isEmpty tersi)
            BeanUtils.copyProperties(byId.get(), dto);
        }
        return dto;
    }

    @Override
    public void deleteMukellefById(int id) {

        if(mukellefRepository.existsById(id)){
            mukellefRepository.deleteById(id);
        }
    }

    @Override
    public DtoMukellef updateMukellefById(int id, DtoMukellefIU dtoMukellefIU) {

        DtoMukellef dto = new DtoMukellef();

        Optional<WS_Mukellef_S> optional = mukellefRepository.findById(id);
        if(optional.isPresent()){
            WS_Mukellef_S dbMukellef = optional.get();

            dbMukellef.setTckn(dbMukellef.getTckn());
            dbMukellef.setFirstName(dtoMukellefIU.getFirstName());
            dbMukellef.setLastName(dtoMukellefIU.getLastName());
            dbMukellef.setDateOfBirth(dtoMukellefIU.getDateOfBirth());
            dbMukellef.setPlaceOfBirth(dtoMukellefIU.getPlaceOfBirth());
            dbMukellef.setGender(dtoMukellefIU.getGender());
            dbMukellef.setStatus(dtoMukellefIU.getStatus());

            WS_Mukellef_S updatedMukellef = mukellefRepository.save(dbMukellef);

            BeanUtils.copyProperties(updatedMukellef, dto);
            return dto;
        }
        return null;
    }
}
