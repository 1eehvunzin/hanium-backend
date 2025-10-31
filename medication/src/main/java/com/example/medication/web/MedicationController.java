package com.example.medication.web;

import com.example.medication.dto.MedicationCreateRequest;
import com.example.medication.dto.MedicationResponse;
import com.example.medication.dto.ScheduleResponse;
import com.example.medication.service.MedicationMockService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * MedicationController
 *
 * /medications 관련 REST API를 처리합니다.
 * (현재는 DB 없이 MedicationMockService를 사용)
 */
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/medications")
public class MedicationController {

    private final MedicationMockService service;

    // 생성자 주입
    public MedicationController(MedicationMockService service) {
        this.service = service;
    }

    // -----------------------------
    // ① 약 등록 (POST)
    // -----------------------------
    @PostMapping
    public ResponseEntity<MedicationResponse> createMedication(
            @RequestBody MedicationCreateRequest request) {
        MedicationResponse created = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // -----------------------------
    // ② 전체 약 조회 (GET)
    // -----------------------------
    @GetMapping
    public List<MedicationResponse> getAllMedications() {
        return service.findAll();
    }

    // -----------------------------
    // ③ 복용 체크 (PUT)
    // -----------------------------
    @PutMapping("/schedules/{scheduleId}/taken")
    public ScheduleResponse markAsTaken(@PathVariable Long scheduleId) {
        return service.markTaken(scheduleId);
    }

    // -----------------------------
    // ④ 약 삭제 (DELETE)
    // -----------------------------
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMedication(@PathVariable Long id) {
        service.delete(id);
    }
}

