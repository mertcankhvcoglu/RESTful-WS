package com.mertcanspring.services;

import com.mertcanspring.dto.DtoMukellef;
import com.mertcanspring.dto.DtoMukellefIU;

import java.util.List;

public interface IMukellefService {

    public DtoMukellef saveMukellef(DtoMukellefIU dtoMukellefIU);

    // Birden fazla mükellefi liste olarak ekleme metodu
    public List<DtoMukellef> saveAllMukellef(List<DtoMukellefIU> dtoMukellefIU);

    public List<DtoMukellef> getAllMukellef();

    public DtoMukellef getMukellefById(int id);

    public void deleteMukellefById(int id);

    public DtoMukellef updateMukellefById(int id, DtoMukellefIU dtoMukellefIU);
}
