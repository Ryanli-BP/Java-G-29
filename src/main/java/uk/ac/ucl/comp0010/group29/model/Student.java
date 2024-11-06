/**
 * This class represents a student entity in the database.
 *
 * @version 1.0
 * @author Jennifer
 */
package uk.ac.ucl.comp0010.group29.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;
import uk.ac.ucl.comp0010.group29.exception.NoGradeAvailableException;
import uk.ac.ucl.comp0010.group29.exception.NoRegistrationException;

@Entity
public class Student {

    /** initialize. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String username;
    private String email;

    @OneToMany(mappedBy = "student")
    private List<Grade> grades = new ArrayList<>();

    @OneToMany(mappedBy = "student")
    private List<Registration> registrations = new ArrayList<>();


    /**
     * Constructor with parameters
     *
     * @param firstName Student's first name
     * @param lastName Student's last name
     * @param username Student's username
     * @param email Student's email
     */
    public Student(String firstName, String lastName, String username, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.email = email;
    }

    /**
     * Default Constructor
     */
    public Student() {
    }

    /** Getters and Setters */
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public float computeAverage() {
        return (float) grades.stream()
                .mapToInt(Grade::getScore)
                .average()
                .orElseThrow();
    }

    public void addGrade(Grade grade) {
        grades.add(grade);
    }

    public Grade getGrade(Module module) throws NoGradeAvailableException {
        return grades.stream()
                .filter(grade -> grade.getModule().equals(module))
                .findFirst()
                .orElseThrow(() -> new NoGradeAvailableException("No grade available for module: " + module.getCode()));
    }

    public void registerModule(Module module) {
        boolean isRegistered = registrations.stream()
                .anyMatch(registration -> registration.getModule().equals(module));
        if (isRegistered) {
            throw new NoRegistrationException("Module already registered: " + module.getCode());
        }
        Registration registration = new Registration(this, module);
        registrations.add(registration);
        module.getRegistrations().add(registration);
    }
}
