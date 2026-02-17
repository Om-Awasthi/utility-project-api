package in.utility.service;
 

import java.util.List;

import in.utility.dto.ContactRequest;
import in.utility.entity.ContactEntity;

public interface ContactService {

    ContactEntity createApplication(ContactRequest request);

    List<ContactEntity> getAllApplications();
    
    ContactEntity updateStatus(Long id, Boolean status);
}
