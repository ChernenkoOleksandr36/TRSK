package ua.kpi.expensetracker.controller;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.Instant;
import javax.sql.DataSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.kpi.expensetracker.dto.LivenessResponse;
import ua.kpi.expensetracker.dto.ReadinessResponse;

@RestController
@RequestMapping("/healthz")
public class HealthController {

    private final DataSource dataSource;

    public HealthController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/live")
    public ResponseEntity<LivenessResponse> live() {
        return ResponseEntity.ok(new LivenessResponse("alive", Instant.now().toString()));
    }

    @GetMapping("/ready")
    public ResponseEntity<ReadinessResponse> ready() {
        try (Connection connection = dataSource.getConnection()) {
            if (connection.isValid(2)) {
                return ResponseEntity.ok(
                        new ReadinessResponse("ready", "connected", Instant.now().toString())
                );
            }
        } catch (SQLException ignored) {
            // Fall through to 503 response
        }
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(
                new ReadinessResponse("not_ready", "disconnected", Instant.now().toString())
        );
    }
}