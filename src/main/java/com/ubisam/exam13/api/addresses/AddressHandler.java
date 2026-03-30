package com.ubisam.exam13.api.addresses;

import org.springframework.data.rest.core.annotation.HandleAfterCreate;
import org.springframework.data.rest.core.annotation.HandleAfterDelete;
import org.springframework.data.rest.core.annotation.HandleAfterSave;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.HandleBeforeDelete;
import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

import com.ubisam.exam13.domain.Address;

@Component
@RepositoryEventHandler
public class AddressHandler {

    @HandleBeforeCreate
    public void HandleBeforeCreate(Address a) throws Exception {
        // 로그 코드 작성
        // 테스트에서는 System.out.println을 사용하지만 실제로는 LOG 사용
        System.out.println("[HandleBeforeCreate] " + a);

    }

    @HandleAfterCreate
    public void afterCreate(Address a) throws Exception {
        // 로그 코드 작성 (Auditing)
        // 테스트에는 sysout으로 작성하나 실제는 log 사용
        System.out.println("[HandleAfterCreate]" + a);

    }

    @HandleBeforeSave
    public void beforeSave(Address a) throws Exception {
        // 로그 코드 작성 (Auditing)
        // 테스트에는 sysout으로 작성하나 실제는 log 사용
        System.out.println("[HandlebeforeSave]" + a);

    }

    @HandleAfterSave
    public void afterSave(Address a) throws Exception {
        // 로그 코드 작성 (Auditing)
        // 테스트에는 sysout으로 작성하나 실제는 log 사용
        System.out.println("[HandleAfterSave]" + a);

    }

    @HandleBeforeDelete
    public void beforeDelete(Address a) throws Exception {
        // 로그 코드 작성 (Auditing)
        // 테스트에는 sysout으로 작성하나 실제는 log 사용
        System.out.println("[HandlebeforeDelete]" + a);

    }

    @HandleAfterDelete
    public void afterDelete(Address a) throws Exception {
        // 로그 코드 작성 (Auditing)
        // 테스트에는 sysout으로 작성하나 실제는 log 사용
        System.out.println("[HandleAfterSave]" + a);

    }

}
