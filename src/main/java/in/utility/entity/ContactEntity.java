package in.utility.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class ContactEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String emailId;   // removed unique=true (handled in service layer)

    @Column(nullable = false)
    private String mobileNo;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private String applicationName;

    @Column(nullable = false)
    private Boolean status = false;   // false = in progress, true = handled

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // ================== CONSTRUCTORS ==================

    // Required by JPA
    public ContactEntity() {
    }

    // Private constructor for Builder
    private ContactEntity(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.emailId = builder.emailId;
        this.mobileNo = builder.mobileNo;
        this.description = builder.description;
        this.applicationName = builder.applicationName;
        this.status = builder.status;
    }

    // ================== JPA LIFECYCLE ==================

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = false;
        }
    }

    // ================== GETTERS & SETTERS ==================

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmailId() {
        return emailId;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public String getDescription() {
        return description;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public Boolean getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    // ================== MANUAL BUILDER ==================

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private Long id;
        private String name;
        private String emailId;
        private String mobileNo;
        private String description;
        private String applicationName;
        private Boolean status;

        private Builder() {}

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder emailId(String emailId) {
            this.emailId = emailId;
            return this;
        }

        public Builder mobileNo(String mobileNo) {
            this.mobileNo = mobileNo;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder applicationName(String applicationName) {
            this.applicationName = applicationName;
            return this;
        }

        public Builder status(Boolean status) {
            this.status = status;
            return this;
        }

        public ContactEntity build() {
            return new ContactEntity(this);
        }
    }
}
