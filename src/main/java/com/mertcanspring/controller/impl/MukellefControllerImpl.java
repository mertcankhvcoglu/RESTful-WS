package com.mertcanspring.controller.impl;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.mertcanspring.controller.IMukellefController;
import com.mertcanspring.dto.DtoMukellef;
import com.mertcanspring.dto.DtoMukellefIU;
import com.mertcanspring.services.IMukellefService;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("restapi/staj/WS_Mukellef_S")
@Tag(name = "Mükellef Kontrol")
public class MukellefControllerImpl implements IMukellefController {

    @Autowired
    private IMukellefService mukellefService;

    @Operation(
            description = "Bir put endpoint'i. Doğru formatta bir JSON inputu gerektirir.",
            summary = "Veritabanına mükellef ekler."
    )
    @PostMapping(path = "/save")
    @Override
    public DtoMukellef saveMukellef(@RequestBody @Valid DtoMukellefIU dtoMukellefIU) {
        return mukellefService.saveMukellef(dtoMukellefIU);
    }

    @Operation(
            description = "Bir POST endpoint'i. Doğru formatta JSON array inputu gerektirir. Birden fazla mükellefi aynı anda veritabanına ekler.",
            summary = "Veritabanına toplu mükellef ekler. (Düzgün çalışmıyor-WiP)",
            responses = {
                    @ApiResponse(
                            description = "Başarılı",
                            responseCode = "201" //Created
                    ),
                    @ApiResponse(
                            description = "Geçersiz İstek (Boş liste gibi)",
                            responseCode = "400"
                    )

            }
    )
    @PostMapping (path = "/save-all")
    @Override
    public ResponseEntity<List<DtoMukellef>> saveAllMukellef(@RequestBody List<DtoMukellefIU> dtoMukellefIU) {
        if(dtoMukellefIU.isEmpty() || dtoMukellefIU == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        List<DtoMukellef> savedMukellefler = mukellefService.saveAllMukellef(dtoMukellefIU);
        return  new ResponseEntity<>(savedMukellefler, HttpStatus.CREATED); //201 Created döndürür.
    }

    @Operation(
            description = "Bir get endpoint'i",
            summary = "Mevcut tüm mükellefleri listeler.",
            responses = {
                    @ApiResponse(
                            description = "Başarılı",
                            responseCode = "200"
                    ),
            }
    )
    @GetMapping(path = "/list")
    @Override
    public List<DtoMukellef> getAllMukellef() {
        return mukellefService.getAllMukellef();
    }

    @Operation(
            description = "Bir get endpoint'i. Verilen id ile eşleşen bir kullanıcı varsa gösterir.",
            summary = "ID ile mükellef listeler."
    )
    @GetMapping(path = "/list/{id}")
    @Override
    public DtoMukellef getMukellefById(@PathVariable(name ="id") int id) {
        return mukellefService.getMukellefById(id);
    }

    @Operation(
            description = "Bir delete endpoint'i. Verilen id ile eşleşen kullanıcıyı veritabanından siler.",
            summary = "ID ile mükellef siler."
    )
    @DeleteMapping(path = "/delete/{id}")
    @Override
    public void deleteMukellef(@PathVariable(name = "id") int id) {
        mukellefService.deleteMukellefById(id);
    }

    @Operation(
            description = "Bir put endpoint'i. Verilen mevcut id ile doğru formatta bir JSON inputu gerektirir. Verilen JSON inputunu id'nin üzerine günceller.",
            summary = "Veritabanında bulunan bir mükellefin bilgilerini günceller."
    )
    @PutMapping(path = "/update/{id}")
    @Override
    //@Hidden anotasyonu endpoint'i swagger'da göstermez, gizler.
    public DtoMukellef updateMukellef(@PathVariable(name = "id") int id, @RequestBody DtoMukellefIU dtoMukellefIU) {
        return mukellefService.updateMukellefById(id, dtoMukellefIU);
    }
}
