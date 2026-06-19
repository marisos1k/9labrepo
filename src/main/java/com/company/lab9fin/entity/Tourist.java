package com.company.lab9fin.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Collection;
import java.util.UUID;

@JmixEntity
@Table(name = "TOURIST", indexes = {
        @Index(name = "IDX_TOURIST_RESORT_BASE", columnList = "RESORT_BASE_ID")
})
@Entity
public class Tourist {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @Column(name = "FULL_NAME")
    private String fullName;

    @Column(name = "BIRTH_DATE")
    private LocalDate birthDate;

    @Column(name = "VISITED_COUNT")
    private Integer visitedCount;

    @JoinTable(name = "TOURIST_ROUTES_LINK",
            joinColumns = @JoinColumn(name = "TOURIST_ID"),
            inverseJoinColumns = @JoinColumn(name = "ROUTES_ID"))
    @ManyToMany
    private Collection<Routes> touristToRoutes;

    @JoinColumn(name = "RESORT_BASE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private ResortBase resortBase;

    public Collection<Routes> getTouristToRoutes() {
        return touristToRoutes;
    }

    public void setTouristToRoutes(Collection<Routes> touristToRoutes) {
        this.touristToRoutes = touristToRoutes;
    }

    public ResortBase getResortBase() {
        return resortBase;
    }

    public void setResortBase(ResortBase resortBase) {
        this.resortBase = resortBase;
    }

    public Integer getVisitedCount() {
        return visitedCount;
    }

    public void setVisitedCount(Integer visitedCount) {
        this.visitedCount = visitedCount;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}