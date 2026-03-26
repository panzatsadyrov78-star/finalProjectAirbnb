package org.example.service.serviceImpl;

import org.example.entity.Address;
import org.example.repository.AddressRepository;
import org.example.repository.repositoryImpl.AddressRepositoryImpl;
import org.example.service.AddressService;

import java.util.List;

public class AddressServiceImpl implements AddressService {
    private final AddressRepository addressRepository = new AddressRepositoryImpl();

    @Override
    public Address getAddressById(Long id) {
        return addressRepository.getAddressById(id);
    }

    @Override
    public List<Address> getAllAddress() {

        return addressRepository.getAllAddress();
    }

    @Override
    public void updateAddress(Long id, Address address) {
        addressRepository.updateAddress(id, address);

    }

    @Override
    public void deleteAddress(Long id) {
        addressRepository.deleteAddress(id);

    }

    @Override
    public void getAddressByAgency(Long id) {
        addressRepository.getAddressByAgency(id);

    }

    @Override
    public List<Address> getAllWithAgency() {
        return addressRepository.getAllWithAgency();
    }

    @Override
    public void assignAddressToAgency(Long agencyId, Long addressId) {
        addressRepository.assignAddressToAgency(agencyId, addressId);

    }

    @Override
    public Long countAddressByCity(String city) {
       return addressRepository.countAddressByCity(city);

    }

}
