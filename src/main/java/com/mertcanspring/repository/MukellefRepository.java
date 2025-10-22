package com.mertcanspring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.mertcanspring.entities.WS_Mukellef_S;

import java.util.List;

@Repository
public interface MukellefRepository extends JpaRepository <WS_Mukellef_S, Integer> {

    @Query("SELECT COALESCE(MAX(m.id), 0) FROM WS_Mukellef_S m")
    int findMaxId();

    //
    @Query("SELECT m.id FROM WS_Mukellef_S m")
    List<Integer> findAllIds();
}
