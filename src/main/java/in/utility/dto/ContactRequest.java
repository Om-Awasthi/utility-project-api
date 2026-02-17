package in.utility.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ContactRequest {

	@NotBlank(message = "Name is mandatory")
    @Size(max = 100, message = "Name must be less than 100 characters")
    private String name;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email format")
    private String emailId;

    @NotBlank(message = "Mobile number is mandatory")
    @Pattern(
        regexp = "^[6-9]\\d{9}$",
        message = "Invalid mobile number"
    )
    private String mobileNo;

    @Size(max = 500, message = "Description must be less than 500 characters")
    private String description;

    @NotBlank(message = "Application name is mandatory")
    @Size(max = 100, message = "Application name must be less than 100 characters")
    private String applicationName;

    public ContactRequest() {}

    // 🔹 All-args constructor (optional)
    public ContactRequest(String name, String emailId, String mobileNo,
                          String description, String applicationName) {
        this.name = name;
        this.emailId = emailId;
        this.mobileNo = mobileNo;
        this.description = description;
        this.applicationName = applicationName;
    }

    // ================== GETTERS & SETTERS ==================

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    // ================== MANUAL BUILDER ==================

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private String name;
        private String emailId;
        private String mobileNo;
        private String description;
        private String applicationName;

        private Builder() {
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

        public ContactRequest build() {
            return new ContactRequest();
        }
    }
}
