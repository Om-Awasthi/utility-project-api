package in.utility.rest;

import in.utility.dto.ContactRequest;
import in.utility.entity.ContactEntity;
import in.utility.service.ContactService;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/applications")
public class ContactRestController {

    private static final Logger log =
            LoggerFactory.getLogger(ContactRestController.class);

    private final ContactService service;

    // Constructor Injection (Best Practice)
    public ContactRestController(ContactService service) {
        this.service = service;
    }

    // ================= CREATE =================

    @PostMapping
    public ResponseEntity<ContactEntity> createApplication(
            @Valid @RequestBody ContactRequest request) {

        log.info("POST /api/v1/applications called for email: {}",
                request.getEmailId());

        ContactEntity savedEntity = service.createApplication(request);

        return new ResponseEntity<>(savedEntity, HttpStatus.CREATED);
    }

    // ================= GET ALL =================

    @GetMapping
    public ResponseEntity<List<ContactEntity>> getApplications() {

        log.info("GET /api/v1/applications called");

        return ResponseEntity.ok(service.getAllApplications());
    }

    // ================= UPDATE STATUS =================

    @PatchMapping("/{id}/status")
    public ResponseEntity<ContactEntity> updateStatus(
            @PathVariable Long id,
            @RequestParam Boolean status) {

        log.info("PATCH /api/v1/applications/{}/status called with status={}",
                id, status);

        ContactEntity updatedEntity = service.updateStatus(id, status);

        return ResponseEntity.ok(updatedEntity);
    }
}
