package org.example.repository;

import org.example.entity.House;

import java.util.List;

public interface HouseRepository {
    void createHouse(House house);
    House getHouseById(Long id);
    List<House>getAllHouse();
    void updateHouse(Long id,House house);
    void deleteHouse(Long id);
}
