package br.com.condoaccess.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

@Entity
@Table (name = "tb_access_log")
public class AccessLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Instant entryTime;
    private Instant exitTime;
    private String notes;

    @ManyToOne
    @JoinColumn(name = "apartment_id")
    private Apartment apartment;

    @ManyToOne
    @JoinColumn(name = "external_person_id")
    private ExternalPerson externalPerson;

    public AccessLog (){

    }

    public AccessLog(Long id, Instant entryTime, String notes, Instant exitTime, Apartment apartment, ExternalPerson externalPerson) {
        this.id = id;
        this.entryTime = entryTime;
        this.notes = notes;
        this.exitTime = exitTime;
        this.apartment = apartment;
        this.externalPerson = externalPerson;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(Instant entryTime) {
        this.entryTime = entryTime;
    }

    public Instant getExitTime() {
        return exitTime;
    }

    public void setExitTime(Instant exitTime) {
        this.exitTime = exitTime;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Apartment getApartment() {
        return apartment;
    }

    public void setApartment(Apartment apartment) {
        this.apartment = apartment;
    }

    public ExternalPerson getExternalPerson() {
        return externalPerson;
    }

    public void setExternalPerson(ExternalPerson externalPerson) {
        this.externalPerson = externalPerson;
    }

    public Long getDurationInMinutes() {
        if (entryTime != null && exitTime != null) {
            return java.time.Duration.between(entryTime, exitTime).toMinutes();
        }
        return null;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AccessLog accessLog = (AccessLog) o;
        return Objects.equals(id, accessLog.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
