package com.example.campusswap;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
public class SwapRequestController {

    private final SwapRequestRepository swapRequestRepository;

    public SwapRequestController(SwapRequestRepository swapRequestRepository) {
        this.swapRequestRepository = swapRequestRepository;
    }
    @PostMapping
    public SwapRequest createRequest(@RequestBody SwapRequest request) {
        return swapRequestRepository.save(request);
    }
    @GetMapping
    public List<SwapRequest> getAllRequests() {
        return swapRequestRepository.findAll();
    }
    @PutMapping("/{id}/status")
    public SwapRequest updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        SwapRequest request = swapRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        request.setStatus(status);

        return swapRequestRepository.save(request);
    }

}