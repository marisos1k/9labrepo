package com.company.lab9fin.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.util.Collection;
import java.util.UUID;

@JmixEntity
@Table(name = "ROUTES", indexes = {
        @Index(name = "IDX_ROUTES_RESORT_BASE", columnList = "RESORT_BASE_ID")
})
@Entity
public class Routes {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    //    @ManyToMany(mappedBy = "touristToRoutes")
//    private Collection<Tourist> routesToTourist;
    @JoinTable(name = "TOURIST_ROUTES_LINK",
            joinColumns = @JoinColumn(name = "ROUTES_ID"),
            inverseJoinColumns = @JoinColumn(name = "TOURIST_ID"))
    @ManyToMany
    private Collection<Tourist> routesToTourist;

    @Column(name = "NUMBER_")
    private String number;

    @Column(name = "LEN")
    private Double length;

    @JoinColumn(name = "RESORT_BASE_ID")
    @ManyToOne(fetch = FetchType.LAZY)
    private ResortBase resortBase;

    public Collection<Tourist> getRoutesToTourist() {
        return routesToTourist;
    }

    public void setRoutesToTourist(Collection<Tourist> routesToTourist) {
        this.routesToTourist = routesToTourist;
    }

    public Double getLength() {
        return length;
    }

    public void setLength(Double length) {
        this.length = length;
    }

    public ResortBase getResortBase() {
        return resortBase;
    }

    public void setResortBase(ResortBase resortBase) {
        this.resortBase = resortBase;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}