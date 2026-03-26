package org.example.service;

import org.example.entity.RentInfo;

import java.time.LocalDate;
import java.util.List;

public interface RentInfoService {
    public List<RentInfo> getByCheckOutBetweenDates(LocalDate start, LocalDate end);
    public Long countCurrentRentedHouses(Long agencyId);
}
