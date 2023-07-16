package com.partaloski.common.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Entity
@Table(name="families")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Family {
    @Id
    UUID id;

    String name;
    String code;

    @OneToMany
    @JoinColumn(name="id")
    List<User> familyMembers;
}
