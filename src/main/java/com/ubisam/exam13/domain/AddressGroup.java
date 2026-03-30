package com.ubisam.exam13.domain;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;

@Data
@Entity
@Table(name = "example_address_group")
public class AddressGroup {

    @Id
    @GeneratedValue
    private Long id;

    private String addressGroupName;
    private String addressGroupDescription;

    // 하나의 주소 목록에 여러개의 address에 포함될 수 있음.
    // 여러 개의 목록에 하나의 주소가 포함될 수 있음.
    // @ManyToMany
    // private List<Address> addressList;

    @Transient
    private String searchName;

    @Transient
    private String searchDescription;

}
