package com.ubisam.exam13.api.addresses;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.ubisam.exam13.domain.Address;

import io.u2ware.common.docs.MockMvcRestDocs;

@Component
public class AddressDocs extends MockMvcRestDocs {

    public Address newEntity(String... entity) {

        Address address = new Address();
        address.setAddressName(entity.length > 0 ? entity[0] : super.randomText("addressName"));
        address.setAddressEmail(entity.length > 1 ? entity[1] : super.randomText("addressEmail"));
        address.setAddressPhone(entity.length > 2 ? entity[2] : super.randomText("addressPhone"));

        return address;
    }

    public Map<String, Object> updateEntity(Map<String, Object> entity, String name) {

        entity.put("addressName", name);
        return entity;
    }

}
