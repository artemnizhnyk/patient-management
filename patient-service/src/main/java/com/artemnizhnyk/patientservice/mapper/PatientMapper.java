package com.artemnizhnyk.patientservice.mapper;

import com.artemnizhnyk.patientservice.dto.PatientRequestDto;
import com.artemnizhnyk.patientservice.dto.PatientResponseDto;
import com.artemnizhnyk.patientservice.model.Patient;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    PatientResponseDto toDto(final Patient patient);

    List<PatientResponseDto> toDto(final List<Patient> patients);

    Patient toEntity(final PatientRequestDto patientRequestDto);

}
