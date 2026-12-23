package com.example.campusswap;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/requests")
public class SwapRequestController {

    private final SwapRequestRepository swapRequestRepository;

    public SwapRequestController(SwapRequestRepository swapRequestRepository) {
        this.swapRequestRepository = swapRequestRepository;
    }
    @PostMapping
    public SwapRequest createRequest(@Valid @RequestBody SwapRequest request){
        return swapRequestRepository.save(request);
    }
    @GetMapping
    public List<SwapRequest> getAllRequests() {
        return swapRequestRepository.findAll();
    }
    @GetMapping("/{id}")
    public SwapRequest getRequestById(@PathVariable Long id) {
        return swapRequestRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Request not found"));
    }
    @PutMapping("/{id}/status")
    public SwapRequest updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        SwapRequest request = swapRequestRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Request not found"));
        status = status.toUpperCase();
        if (!status.equals("PENDING") &&
                !status.equals("APPROVED") &&
                !status.equals("REJECTED")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid status. Use PENDING, APPROVED or REJECTED"
            );
        }
        request.setStatus(status);

        return swapRequestRepository.save(request);
    }

}