package com.ubisam.exam13.api.addressGroups;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.ubisam.exam13.domain.AddressGroup;

import io.u2ware.common.docs.MockMvcRestDocs;

@Component
public class AddressGroupDocs extends MockMvcRestDocs {

    public AddressGroup newEntity(String... entity) {

        AddressGroup addressGroup = new AddressGroup();
        addressGroup.setAddressGroupName(entity.length > 0 ? entity[0] : super.randomText("addressGroupName"));
        addressGroup.setAddressGroupDescription(entity.length > 1 ? entity[1] : super.randomText("addressGroupEmail"));
        return addressGroup;
    }

    public Map<String, Object> updateEntity(Map<String, Object> entity, String name) {

        entity.put("addressGroupNames", name);
        return entity;
    }

    public Map<String, Object> setSearchName(String name) {

        Map<String, Object> entity = new HashMap<>();
        entity.put("searchName", name);
        return entity;
    }

    public Map<String, Object> setSearchDescription(String description) {

        Map<String, Object> entity = new HashMap<>();
        entity.put("searchDescription", description);
        return entity;
    }

}
