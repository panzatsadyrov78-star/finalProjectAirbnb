package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "agencies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Agency {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "agency_gen")
    @SequenceGenerator(name = "agency_gen", sequenceName = "agency_seq", allocationSize = 1)
    private Long id;

    private String name;
    @Column(name = "phone_number",length = 13)
    private String phoneName;

    //  One-to-One with Address
    @OneToOne(cascade ={CascadeType.PERSIST,
    CascadeType.MERGE,
    CascadeType.DETACH,
    CascadeType.REFRESH,
    CascadeType.REMOVE})
    @JoinColumn(name = "address_id")
    private Address address;

    // Many-to-Many with Owner, BI
    @ManyToMany(mappedBy = "agencies", cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    private List<Owner> owners = new ArrayList<>();

    // One-to-Many with RentInfo UNI
    @OneToMany(cascade = CascadeType.REMOVE)
    @JoinColumn(name = "agency_id")
    private List<RentInfo> rentInfo = new ArrayList<>();

    public Agency(String name, String phoneName, Address address, List<Owner> owners, List<RentInfo> rentInfo) {
        this.name = name;
        this.phoneName = phoneName;
        this.address = address;
        this.owners = owners;
        this.rentInfo = rentInfo;
    }
// assign метод учун тузулгон конструктор.
    public Agency(String name, String phoneName) {
        this.name = name;
        this.phoneName = phoneName;

    }

    public Agency(String name, String phoneName, Address address) {
        this.name = name;
        this.phoneName = phoneName;
        this.address = address;
    }
}