package com.ubisam.exam13.domain;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "example_address")
public class Address {

    @Id
    @GeneratedValue
    private Long id;

    private String addressName;
    private String addressEmail;
    private String addressPhone;

    // 한 개의 주소는 여러 개의 주소목록에 들어감.
    // @ManyToMany
    // private List<AddressGroup> addressGroupList;

}
