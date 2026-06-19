package com.company.lab9fin.entity;

import io.jmix.core.entity.annotation.JmixGeneratedValue;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import jakarta.persistence.*;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@JmixEntity
@Table(name = "RESORT_BASE")
@Entity
public class ResortBase {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    private UUID id;

    @InstanceName
    @Column(name = "NAME")
    private String name;

    @OneToMany(mappedBy = "resortBase")
    private List<Tourist> touristLocated;

    @OneToMany(mappedBy = "resortBase")
    private Collection<Routes> routedBase;

    public void setRoutedBase(Collection<Routes> routedBase) {
        this.routedBase = routedBase;
    }

    public Collection<Routes> getRoutedBase() {
        return routedBase;
    }

    public List<Tourist> getTouristLocated() {
        return touristLocated;
    }

    public void setTouristLocated(List<Tourist> touristLocated) {
        this.touristLocated = touristLocated;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}