package com.example.campusswap;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

@Entity
public class SwapRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "Item ID is required")
    private Long itemId;

    @NotBlank(message = "Requester name is required")
    private String requesterName;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    private String requesterEmail;

    @NotBlank(message = "Request type is required")
    @Pattern(regexp = "(?i)BUY|SELL|BORROW|EXCHANGE",
            message = "Request type must be BUY, SELL, BORROW or EXCHANGE")
    private String requestType;
    private String status = "PENDING";

    public SwapRequest() {
    }

    public SwapRequest(Long itemId, String requesterName,
                       String requesterEmail, String requestType) {
        this.itemId = itemId;
        this.requesterName = requesterName;
        this.requesterEmail = requesterEmail;
        this.requestType = requestType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public void setRequesterName(String requesterName) {
        this.requesterName = requesterName;
    }

    public String getRequesterEmail() {
        return requesterEmail;
    }

    public void setRequesterEmail(String requesterEmail) {
        this.requesterEmail = requesterEmail;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
