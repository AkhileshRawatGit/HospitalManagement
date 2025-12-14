package com.springJpa.Service;

import com.springJpa.Repository.InsuranceRepository;
import com.springJpa.Repository.PatientRepository;
import com.springJpa.entity.Insurance;
import com.springJpa.entity.Patient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private InsuranceRepository insuranceRepository;
    private PatientRepository patientRepository;

    public void assignInsuranceToPatient(Insurance insurance,Long patientId){
        Patient patient=patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);

        insurance.setPatient(patient);
    }

}
