package org.example.service.serviceImpl;

import org.example.entity.Agency;
import org.example.repository.AgencyRepository;
import org.example.repository.repositoryImpl.AgencyRepositoryImpl;
import org.example.service.AgencyService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AgencyServiceImpl implements AgencyService {
    private final AgencyRepository agencyRepository=new AgencyRepositoryImpl();
    @Override
    public void createAgency(Agency agency) {
            agencyRepository.createAgency(agency);
        }


    @Override
    public Agency getAgencyById(Long id) {
       return agencyRepository.getAgencyById(id);
    }

    @Override
    public List<Agency> getAllAgency() {
        return agencyRepository.getAllAgency();
    }

    @Override
    public void updateAgency(Long id, Agency agency) {
        agencyRepository.updateAgency(id,agency);

    }

    @Override
    public void deleteAgency(Long id) {
        agencyRepository.deleteAgency(id);
    }

    @Override
    public Map<String, List<Agency>> groupByRegion() {
        List<Object[]> list = agencyRepository.groupByRegionRaw();

        return list.stream()
                .collect(Collectors.groupingBy(
                        obj -> (String) obj[0], // region
                        Collectors.mapping(obj -> (Agency) obj[1], Collectors.toList())));
    }


}
