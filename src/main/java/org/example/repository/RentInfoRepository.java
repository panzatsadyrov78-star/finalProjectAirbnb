package org.example.repository;

import org.example.entity.RentInfo;

import java.time.LocalDate;
import java.util.List;

public interface RentInfoRepository {
    public List<RentInfo> getByCheckOutBetweenDates(LocalDate start, LocalDate end);
    public Long countCurrentRentedHouses(Long agencyId);

}
