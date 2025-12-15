package com.springJpa.Service;

import com.springJpa.Repository.AppointmentRepository;
import com.springJpa.Repository.DoctorRepository;
import com.springJpa.Repository.PatientRepository;
import com.springJpa.entity.Appointment;
import com.springJpa.entity.Doctor;
import com.springJpa.entity.Patient;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public void createAppointmnet(Appointment appointment, Long doctor_id,Long patient_id){
        Doctor doctor=doctorRepository.findById(doctor_id).orElseThrow();
        Patient patient=patientRepository.findById(patient_id).orElseThrow();
        if(appointment.getId()!=null) throw new IllegalArgumentException("Appointment should not have ");
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        patient.getAppointment().add(appointment);
        doctor.getAppointments().add(appointment);
    }
}
