
package com.example.college_event_management;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationRepository registrationRepository;

    public RegistrationController(
            RegistrationRepository registrationRepository) {
        this.registrationRepository = registrationRepository;
    }

    @GetMapping
    public List<Registration> getRegistrations() {
        return registrationRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> registerStudent(
            @RequestBody Registration registration) {

        if (registration.getStudentName() == null
                || registration.getStudentName().isBlank()
                || registration.getStudentEmail() == null
                || registration.getStudentEmail().isBlank()
                || registration.getEventId() == null) {

            return ResponseEntity.badRequest()
                    .body("Student name, email, and event ID are required.");
        }

        try {
            registration.setRegistrationId(null);

            Registration saved =
                    registrationRepository.save(registration);

            return ResponseEntity.status(HttpStatus.CREATED).body(saved);

        } catch (DataIntegrityViolationException ex) {
            return ResponseEntity.badRequest().body(
                    "Registration failed. Check the event and student details.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRegistration(
            @PathVariable Long id,
            @RequestBody Registration updatedRegistration) {

        if (updatedRegistration.getStudentName() == null
                || updatedRegistration.getStudentName().isBlank()
                || updatedRegistration.getStudentEmail() == null
                || updatedRegistration.getStudentEmail().isBlank()
                || updatedRegistration.getEventId() == null) {

            return ResponseEntity.badRequest()
                    .body("Student name, email, and event ID are required.");
        }

        try {
            Registration existing = registrationRepository
                    .findById(id).orElse(null);

            if (existing == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Registration not found.");
            }

            existing.setStudentName(updatedRegistration.getStudentName().trim());
            existing.setStudentEmail(updatedRegistration.getStudentEmail().trim());
            existing.setEventId(updatedRegistration.getEventId());

            return ResponseEntity.ok(
                    registrationRepository.save(existing));

        } catch (DataIntegrityViolationException ex) {
            return ResponseEntity.badRequest()
                    .body("Update failed. Check the registration details.");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRegistration(@PathVariable Long id) {

        if (!registrationRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Registration not found.");
        }

        registrationRepository.deleteById(id);

        return ResponseEntity.ok("Registration deleted successfully.");
    }
}
