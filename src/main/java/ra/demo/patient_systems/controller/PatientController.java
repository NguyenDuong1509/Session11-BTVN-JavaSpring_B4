package ra.demo.patient_systems.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ra.demo.patient_systems.model.Patient;
import ra.demo.patient_systems.service.PatientService;

@Slf4j
@RestController
@RequestMapping("api/v1/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient){

        return patientService.addPatient(patient);
    }

    @GetMapping
    public Iterable<Patient> getAll(){

        return patientService.getAllPatients();
    }
    @GetMapping("/error")
    public String testError(){
        int a = 10 / 0;
        return "OK";
    }
}
