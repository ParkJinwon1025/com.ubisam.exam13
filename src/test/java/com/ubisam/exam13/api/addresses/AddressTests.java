package com.ubisam.exam13.api.addresses;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.web.servlet.MockMvc;

import com.ubisam.exam13.domain.Address;

import io.u2ware.common.data.jpa.repository.query.JpaSpecificationBuilder;

import static io.u2ware.common.docs.MockMvcRestDocs.get;
import static io.u2ware.common.docs.MockMvcRestDocs.post;
import static io.u2ware.common.docs.MockMvcRestDocs.put;
import static io.u2ware.common.docs.MockMvcRestDocs.delete;
import static io.u2ware.common.docs.MockMvcRestDocs.result;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static io.u2ware.common.docs.MockMvcRestDocs.is2xx;
import static io.u2ware.common.docs.MockMvcRestDocs.print;

@SpringBootTest
@AutoConfigureMockMvc
public class AddressTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AddressDocs docs;

    @Autowired
    private AddressRepository addressRepository;

    // CRUD
    @Test
    public void contextLoads() throws Exception {

        // CRUD - C
        mockMvc.perform(post("/api/addresses").content(docs::newEntity, "주소명", "이메일"))
                .andDo(print()).andExpect(is2xx()).andDo(result(docs::context, "entity1"));

        // CRUD - R
        String uri = docs.context("entity1", "$._links.self.href");
        mockMvc.perform(get(uri)).andExpect(is2xx());

        // CRUD - U
        Map<String, Object> entity = docs.context("entity1", "$");
        mockMvc.perform(put(uri).content(docs::updateEntity, entity, "주소명1234")).andExpect(is2xx());

        // CRUD - D
        mockMvc.perform(delete(uri)).andExpect(is2xx());

    }

    // Handler
    @Test
    public void contextLoads2() throws Exception {
        Specification<Address> spec;
        List<Address> result;
        boolean hasResult;

        List<Address> addressList = new ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            addressList.add(docs.newEntity("주소명" + i, "이메일" + i, "전화번호" + i));
        }
        addressRepository.saveAll(addressList);

        // 1. 이름으로 검색
        JpaSpecificationBuilder<Address> query = JpaSpecificationBuilder.of(Address.class);
        spec = query.where().and().eq("addressName", "주소명12").build();
        result = addressRepository.findAll(spec);
        hasResult = result.stream().anyMatch(u -> "주소명12".equals(u.getAddressName()));
        assertEquals(true, hasResult);

        // 2. 이메일로 검색
        JpaSpecificationBuilder<Address> query1 = JpaSpecificationBuilder.of(Address.class);
        spec = query1.where().and().eq("addressEmail", "이메일23").build();
        result = addressRepository.findAll(spec);
        hasResult = result.stream().anyMatch(u -> "이메일23".equals(u.getAddressEmail()));
        assertEquals(true, hasResult);

        // 3. 전화번호로 검색
        JpaSpecificationBuilder<Address> query2 = JpaSpecificationBuilder.of(Address.class);
        spec = query2.where().and().eq("addressPhone", "전화번호34").build();
        result = addressRepository.findAll(spec);
        hasResult = result.stream().anyMatch(u -> "전화번호34".equals(u.getAddressPhone()));
        assertEquals(true, hasResult);

    }

    // Search
    @Test
    public void contextLoads3() throws Exception {

        List<Address> addressList = new ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            addressList.add(docs.newEntity("주소명" + i, "이메일" + i, "전화번호" + i));
        }
        addressRepository.saveAll(addressList);

        // 1. 이름으로 Search
        mockMvc.perform(get("/api/addresses/search/findByAddressName").param("addressName", "주소명1")).andExpect(is2xx());

        // 2. 이메일로 Search
        mockMvc.perform(get("/api/addresses/search/findByAddressEmail").param("addressEmail", "이메일33"))
                .andExpect(is2xx());

        // 3. 전화번호로 Search
        mockMvc.perform(get("/api/addresses/search/findByAddressPhone").param("addressPhone", "전화번호22"))
                .andExpect(is2xx());

        // 4. 페이지네이션 - 5개씩 8페이지
        mockMvc.perform(get("/api/addresses").param("size", "5")).andDo(print()).andExpect(is2xx());

        // 5. 정렬
        mockMvc.perform(get("/api/addresses").param("sort", "addressName,desc")).andDo(print()).andExpect(is2xx());

    }

}
