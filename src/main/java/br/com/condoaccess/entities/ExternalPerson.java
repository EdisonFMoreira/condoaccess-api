package br.com.condoaccess.entities;

import br.com.condoaccess.entities.enums.PersonType;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table (name = "tb_external_person")
public class ExternalPerson implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true)
    private String document;
    private String phone;
    private String company;
    private Integer type;

    public ExternalPerson(){

    }

    public ExternalPerson(Long id, String name, String document, String phone, String company, PersonType type) {
        this.id = id;
        this.name = name;
        this.document = document;
        this.phone = phone;
        this.company = company;
        setType(type);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public PersonType getType() {
        return PersonType.valueOf(type);
    }

    public void setType(PersonType type) {
        if (type != null) {
            this.type = type.getCode();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ExternalPerson that = (ExternalPerson) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
