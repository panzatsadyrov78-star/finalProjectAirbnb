package org.example.service;

import org.example.entity.Agency;

import java.util.List;
import java.util.Map;

public interface AgencyService {
    void createAgency(Agency agency);
    Agency getAgencyById(Long Id);
    List<Agency> getAllAgency();
    void updateAgency (Long Id,Agency agency);
    void deleteAgency(Long id);

    //Ар бир регион жана ошол региондун агентсволары баары чыксын Map<String, List<Agency>> groupByRegion.
    Map<String, List<Agency>> groupByRegion();



}
