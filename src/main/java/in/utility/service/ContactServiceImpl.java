package in.utility.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import in.utility.dto.ContactRequest;
import in.utility.entity.ContactEntity;
import in.utility.exception.DuplicateResourceException;
import in.utility.repo.ContactRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements ContactService {

    private static final Logger log =
            LoggerFactory.getLogger(ContactServiceImpl.class);

    
    private final ContactRepository repository;
    
    public ContactServiceImpl(ContactRepository repository) {
		super();
		this.repository = repository;
	}

    // ================= CREATE =================

    

	@Override
    public ContactEntity createApplication(ContactRequest request) {

        // Business Rule:
        // If same email has status = false → don't allow new record
        if (repository.existsByEmailIdAndStatusFalse(request.getEmailId())) {

            log.warn("Previous request still in progress for email: {}",
                    request.getEmailId());

            throw new DuplicateResourceException(
                    "Your previous request is still in progress."
            );
        }

        ContactEntity entity = ContactEntity.builder()
                .name(request.getName())
                .emailId(request.getEmailId())
                .mobileNo(request.getMobileNo())
                .description(request.getDescription())
                .applicationName(request.getApplicationName())
                .status(false)
                .build();

        log.info("Creating new application for email: {}",
                request.getEmailId());

        return repository.save(entity);
    }

    // ================= GET ALL =================

    @Override
    public List<ContactEntity> getAllApplications() {

        log.info("Fetching all applications");

        return repository.findAll();
    }

    // ================= UPDATE STATUS =================

    @Override
    public ContactEntity updateStatus(Long id, Boolean status) {

        ContactEntity entity = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Application not found with id: {}", id);
                    return new RuntimeException(
                            "Application not found with id: " + id);
                });

        entity.setStatus(status);

        log.info("Updated status for id {} to {}", id, status);

        return repository.save(entity);
    }
}
