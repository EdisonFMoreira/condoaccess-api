package br.com.condoaccess.entities;

import br.com.condoaccess.entities.enums.PackageStatus;
import jakarta.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

@Entity
@Table (name = "tb_package")
public class Package implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String trackingCode;
    private String description;
    private Instant arrivalDate;
    private Instant pickupDate;
    private Integer status;

    @ManyToOne
    @JoinColumn(name = "apartment_id")
    private Apartment apartment;

    @ManyToOne
    @JoinColumn(name = "picked_up_by_id")
    private Resident pickedUpBy;

    public Package (){

    }

    public Package(Long id, String trackingCode, String description, Instant arrivalDate, Instant pickupDate, PackageStatus status, Apartment apartment, Resident pickedUpBy) {
        this.id = id;
        this.trackingCode = trackingCode;
        this.description = description;
        this.arrivalDate = arrivalDate;
        this.pickupDate = pickupDate;
        setStatus(status);
        this.apartment = apartment;
        this.pickedUpBy = pickedUpBy;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrackingCode() {
        return trackingCode;
    }

    public void setTrackingCode(String trackingCode) {
        this.trackingCode = trackingCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Instant getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(Instant arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public Instant getPickupDate() {
        return pickupDate;
    }

    public void setPickupDate(Instant pickupDate) {
        this.pickupDate = pickupDate;
    }

    public PackageStatus getStatus() {
        return PackageStatus.valueOf(status);
    }

    public void setStatus(PackageStatus status) {
        if (status != null) {
            this.status = status.getCode();
        }
    }

    public Apartment getApartment() {
        return apartment;
    }

    public void setApartment(Apartment apartment) {
        this.apartment = apartment;
    }

    public Resident getPickedUpBy() {
        return pickedUpBy;
    }

    public void setPickedUpBy(Resident pickedUpBy) {
        this.pickedUpBy = pickedUpBy;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Package aPackage = (Package) o;
        return Objects.equals(id, aPackage.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
