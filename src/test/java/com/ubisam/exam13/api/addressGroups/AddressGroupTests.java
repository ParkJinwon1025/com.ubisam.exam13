package com.ubisam.exam13.api.addressGroups;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import com.ubisam.exam13.domain.AddressGroup;

import io.u2ware.common.data.jpa.repository.query.JpaSpecificationBuilder;

import static io.u2ware.common.docs.MockMvcRestDocs.post;
import static io.u2ware.common.docs.MockMvcRestDocs.get;
import static io.u2ware.common.docs.MockMvcRestDocs.put;
import static io.u2ware.common.docs.MockMvcRestDocs.delete;
import static io.u2ware.common.docs.MockMvcRestDocs.is2xx;
import static io.u2ware.common.docs.MockMvcRestDocs.print;
import static io.u2ware.common.docs.MockMvcRestDocs.result;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@SpringBootTest
@AutoConfigureMockMvc
public class AddressGroupTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AddressGroupDocs docs;

    @Autowired
    private AddressGroupRepository addressGroupRepository;

    // CRUD
    @Test
    public void contextLoads() throws Exception {

        // CRUD - C
        mockMvc.perform(post("/api/addressGroups").content(docs::newEntity, "groupName1", "This is group1"))
                .andDo(print()).andExpect(is2xx()).andDo(result(docs::context, "entity1"));

        // CRUD - R
        String uri = docs.context("entity1", "$._links.self.href");
        mockMvc.perform(post(uri)).andExpect(is2xx());

        // CRUD - U
        Map<String, Object> entity = docs.context("entity1", "$");
        mockMvc.perform(put(uri).content(docs::updateEntity, entity, "groupName11234")).andExpect(is2xx());

        // CRUD - D
        mockMvc.perform(delete(uri)).andExpect(is2xx());
    }

    // Handler
    @Test
    public void contextLoads2() throws Exception {

        List<AddressGroup> result;
        boolean hasResult;

        List<AddressGroup> addresGroupList = new ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            addresGroupList.add(docs.newEntity("groupName" + i, "groupDescription" + i));
        }
        addressGroupRepository.saveAll(addresGroupList);

        // 1. 그룹 이름으로 검색
        JpaSpecificationBuilder<AddressGroup> query = JpaSpecificationBuilder.of(AddressGroup.class);
        query.where().and().eq("addressGroupName", "groupName11");
        result = addressGroupRepository.findAll(query.build());
        hasResult = result.stream().anyMatch(u -> "groupName11".equals(u.getAddressGroupName()));
        assertEquals(true, hasResult);

        // 2. 그룹 설명으로 검색
        JpaSpecificationBuilder<AddressGroup> query1 = JpaSpecificationBuilder.of(AddressGroup.class);
        query1.where().and().eq("addressGroupDescription", "groupDescription22");
        result = addressGroupRepository.findAll(query1.build());
        hasResult = result.stream().anyMatch(u -> "groupDescription22".equals(u.getAddressGroupDescription()));
        assertEquals(true, hasResult);
    }

    // Search
    @Test
    public void contextLoads3() throws Exception {
        List<AddressGroup> addresGroupList = new ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            addresGroupList.add(docs.newEntity("groupName" + i, "groupDescription" + i));
        }
        addressGroupRepository.saveAll(addresGroupList);

        String uri = "/api/addressGroups/search";

        // 1. 그룹 이름으로 Search
        mockMvc.perform(post(uri).content(docs::setSearchName, "groupName12")).andExpect(is2xx());

        // 2. 그룹 설명으로 Search
        mockMvc.perform(post(uri).content(docs::setSearchDescription, "groupDescription34")).andExpect(is2xx());

        // 3. 페이지네이션 - 10개씩 4페이지
        mockMvc.perform(post(uri).param("size", "10")).andExpect(is2xx()).andDo(print());

        // 4. 정렬 - addressGroupName, desc
        mockMvc.perform(post(uri).param("sort", "addressGroupName,desc")).andDo(print()).andExpect(is2xx());

    }

}
