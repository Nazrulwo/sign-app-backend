package sc.se.softcodesign.api;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sc.se.softcodesign.dto.request.VisitorLogoutRequest;
import sc.se.softcodesign.dto.response.BasicEmployeeDto;
import sc.se.softcodesign.dto.request.VisitDto;
import sc.se.softcodesign.dto.response.VisitResponseDto;
import sc.se.softcodesign.service.VisitService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/visitor")
@RequiredArgsConstructor
public class VisitorApi {

    private final VisitService visitService;

    @PostMapping("/create")
    public ResponseEntity<VisitResponseDto> createVisit(@RequestBody VisitDto visitDto) {
        return ResponseEntity.ok(visitService.createVisit(visitDto));
    }

    @GetMapping("/getallvisits")
    public ResponseEntity<List<VisitResponseDto>> getAllVisit() {
        return ResponseEntity.ok(visitService.getAllVisits());
    }

    @PatchMapping("/logout")
    public ResponseEntity<Map<String, Object>> logoutVisitorById(@NotNull @RequestBody VisitorLogoutRequest visitorLogoutRequest) {
        visitService.logoutVisitorById(visitorLogoutRequest.visitorId());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Logout successful.");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/getallvisitors")
    public ResponseEntity<List<VisitResponseDto>> getAllVisitors() {
        return ResponseEntity.ok(visitService.getAllVisitors());
    }

    @GetMapping("/employee/search")
    public ResponseEntity<List<BasicEmployeeDto>> searchEmployees(@RequestParam String name) {
        List<BasicEmployeeDto> employees = visitService.findEmployeesByName(name);
        return ResponseEntity.ok(employees);
    }
}
