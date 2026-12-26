package ua.kpi.expensetracker.controller;

import java.time.Instant;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.kpi.expensetracker.dto.LivenessResponse;
import ua.kpi.expensetracker.dto.ReadinessResponse;

@RestController
@RequestMapping("/healthz")
public class HealthController {

    @GetMapping("/live")
    public ResponseEntity<LivenessResponse> liveness() {
        LivenessResponse response = new LivenessResponse(
                "alive",
                Instant.now().toString()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ready")
    public ResponseEntity<ReadinessResponse> readiness() {
        ReadinessResponse response = new ReadinessResponse(
                "ready",
                "not_connected_yet",
                Instant.now().toString()
        );
        return ResponseEntity.ok(response);
    }
}