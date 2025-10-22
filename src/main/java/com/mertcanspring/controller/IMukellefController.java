package com.mertcanspring.controller;

import org.springframework.http.ResponseEntity;
import com.mertcanspring.dto.DtoMukellef;
import com.mertcanspring.dto.DtoMukellefIU;

import java.util.List;

public interface IMukellefController {

    public DtoMukellef saveMukellef(DtoMukellefIU dtoMukellefIU);

    ResponseEntity<List<DtoMukellef>> saveAllMukellef(List<DtoMukellefIU> dtoMukellefIU);

    public List<DtoMukellef> getAllMukellef();

    public DtoMukellef getMukellefById(int id);

    public void deleteMukellef(int id);

    public DtoMukellef updateMukellef(int id, DtoMukellefIU dtoMukellefIU);
}
