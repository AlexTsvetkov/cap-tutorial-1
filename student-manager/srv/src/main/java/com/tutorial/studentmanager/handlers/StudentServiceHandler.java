package com.tutorial.studentmanager.handlers;

import cds.gen.studentservice.Students;
import cds.gen.studentservice.Students_;
import com.sap.cds.services.cds.CqnService;
import com.sap.cds.services.handler.EventHandler;
import com.sap.cds.services.handler.annotations.Before;
import com.sap.cds.services.handler.annotations.ServiceName;
import org.springframework.stereotype.Component;

@Component
@ServiceName("StudentService")
public class StudentServiceHandler implements EventHandler {

    @Before(event = {CqnService.EVENT_CREATE, CqnService.EVENT_UPDATE}, entity = Students_.CDS_NAME)
    public void validateEmail(Students student) {
        String email = student.getEmail();
        if (email != null && !email.contains("@")) {
            throw new com.sap.cds.services.ServiceException(
                    com.sap.cds.services.ErrorStatuses.BAD_REQUEST,
                    "Invalid email format: " + email + ". Email must contain '@' character."
            );
        }
    }
}