package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.enums.Gender;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "owners")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "owner_gen")
    @SequenceGenerator(name = "owner_gen", sequenceName = "owner_seq", allocationSize = 1)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dateOfBirth;
    private Gender gender;

    // Many-to-Many связь с Agency, владеющая сторона
    @ManyToMany(cascade = {CascadeType.MERGE,
//            CascadeType.REMOVE,
            CascadeType.DETACH,
            CascadeType.REFRESH,
            CascadeType.PERSIST})
    @JoinTable(
            name = "agency_owners",
            joinColumns = @JoinColumn(name = "owner_id"),
            inverseJoinColumns = @JoinColumn(name = "agency_id")
    )
    private List<Agency> agencies = new ArrayList<>();

    // OneToMany with House BI
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private List<House> houses = new ArrayList<>();

    // OneToMany with RentInfo BI
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private List<RentInfo> rentInfo = new ArrayList<>();

    public Owner(String firstName, String lastName, String email, LocalDate dateOfBirth, Gender gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "\nOwner{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", gender=" + gender +
                ", agencies=" + agencies +
                ", houses=" + houses +
                ", rentInfo=" + rentInfo +
                '}';
    }
}