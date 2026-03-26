package org.example.service.serviceImpl;

import org.example.entity.RentInfo;
import org.example.repository.RentInfoRepository;
import org.example.repository.repositoryImpl.RentInfoRepositoryImpl;
import org.example.service.RentInfoService;

import java.time.LocalDate;
import java.util.List;

public class RentInfoServiceImpl implements RentInfoService {
    private final RentInfoRepository rentInfoRepository=new RentInfoRepositoryImpl();


    @Override
    public List<RentInfo> getByCheckOutBetweenDates(LocalDate start, LocalDate end) {
      return rentInfoRepository.getByCheckOutBetweenDates(start,end);
    }

    @Override
    public Long countCurrentRentedHouses(Long agencyId) {
      return rentInfoRepository.countCurrentRentedHouses(agencyId);
    }
}
