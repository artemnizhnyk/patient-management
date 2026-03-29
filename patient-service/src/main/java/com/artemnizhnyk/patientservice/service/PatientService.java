package com.artemnizhnyk.patientservice.service;

import com.artemnizhnyk.patientservice.dto.PatientRequestDto;
import com.artemnizhnyk.patientservice.mapper.PatientMapper;
import com.artemnizhnyk.patientservice.model.Patient;
import com.artemnizhnyk.patientservice.repository.PatientRepository;
import com.artemnizhnyk.patientservice.dto.PatientResponseDto;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public List<PatientResponseDto> getPatients() {
        List<Patient> patients = patientRepository.findAll();
        return patientMapper.toDto(patients);
    }

    public PatientResponseDto createPatient(PatientRequestDto patientRequestDto) {
        Patient newPatient = patientRepository.save(patientMapper.toEntity(patientRequestDto));
        return patientMapper.toDto(newPatient);
    }
}
