package com.example.medication.service;

import com.example.medication.dto.MedicationCreateRequest;
import com.example.medication.dto.MedicationResponse;
import com.example.medication.dto.ScheduleResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/**
 * MedicationMockService
 *
 * 현재는 DB 없이 메모리(Map)에 데이터를 저장해서 CRUD 동작을 흉내냅니다.
 * 나중에 JPA로 교체할 예정.
 */
@Service
public class MedicationMockService {

    // 약 데이터를 임시로 저장할 Map (id → 약 정보)
    private final Map<Long, MedicationResponse> store = new HashMap<>();

    // id 자동 증가를 위한 시퀀스 변수
    private final AtomicLong medicationIdSeq = new AtomicLong(1);
    private final AtomicLong scheduleIdSeq = new AtomicLong(100);

    // -----------------------------
    // ① 약 등록 (Create)
    // -----------------------------
    public MedicationResponse create(MedicationCreateRequest request) {
        Long id = medicationIdSeq.getAndIncrement();

        // 스케줄 리스트 생성
        List<ScheduleResponse> schedules = new ArrayList<>();
        for (String time : request.getSchedules()) {
            schedules.add(new ScheduleResponse(scheduleIdSeq.getAndIncrement(), time, false));
        }

        // MedicationResponse 객체 생성
        MedicationResponse medication = new MedicationResponse();
        medication.setId(id);
        medication.setName(request.getName());
        medication.setDose(request.getDose());
        medication.setTiming(request.getTiming());
        medication.setSchedules(schedules);

        // Map에 저장
        store.put(id, medication);

        return medication;
    }

    // -----------------------------
    // ② 전체 약 조회 (Read All)
    // -----------------------------
    public List<MedicationResponse> findAll() {
        return new ArrayList<>(store.values());
    }

    // -----------------------------
    // ③ 복용 체크 (Update)
    // -----------------------------
    public ScheduleResponse markTaken(Long scheduleId) {
        for (MedicationResponse m : store.values()) {
            for (ScheduleResponse s : m.getSchedules()) {
                if (s.getId().equals(scheduleId)) {
                    s.setTaken(true);
                    return s;
                }
            }
        }
        throw new NoSuchElementException("Schedule not found with id: " + scheduleId);
    }

    // -----------------------------
    // ④ 약 삭제 (Delete)
    // -----------------------------
    public void delete(Long id) {
        if (store.remove(id) == null) {
            throw new NoSuchElementException("Medication not found with id: " + id);
        }
    }
}
