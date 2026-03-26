package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.enums.HouseType;

@Entity
@Table(name = "houses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class House {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "house_gen")
    @SequenceGenerator(name = "house_gen", sequenceName = "house_seq", allocationSize = 1)
    private Long id;

    private HouseType houseType;
    private int price;
    private double rating;
    private String description;
    private int room;
    private boolean furniture;

    // Many-to-One with Owner BI
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;

    // One-to-One with Address UNI
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    // One-to-One with RentInfo UNI
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "rent_info_id")
    private RentInfo rentInfo;

    public House(HouseType houseType, int price, double rating, String description, int room, boolean furniture) {
        this.houseType = houseType;
        this.price = price;
        this.rating = rating;
        this.description = description;
        this.room = room;
        this.furniture = furniture;
    }
}