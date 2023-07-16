package com.partaloski.common.domain;

import com.partaloski.common.utils.helper.GeneratorHelper;
import com.partaloski.family.model.FamilyRequestModel;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

import static com.partaloski.common.utils.common.Constants.FAMILY_CODE_LENGTH;

@Data
@Entity
@Table(name="families")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Family extends PanacheEntityBase {
    @Id
    UUID id;

    String name;
    String code;

    @OneToMany
    @JoinColumn(name="id")
    List<User> familyMembers;

    public static List<String> getAllFamilyCodes(){
        return find("select families.code from families")
                .project(String.class)
                .list();
    }

    public static Optional<Family> findById(UUID id){
        return find("id", id).singleResultOptional();
    }

    public static Optional<Family> findByCode(String code){
        return find("code", code).singleResultOptional();
    }

    public static Optional<Family> findByFamilyName(String familyName){
        return find("name", familyName).singleResultOptional();
    }

    public static String generateReferralCode(){
        Set<String> codes = new HashSet<>(getAllFamilyCodes());

        while(true){
            var code = GeneratorHelper.generateRandomString(FAMILY_CODE_LENGTH);

            if(!codes.contains(code)){
                return code;
            }
        }
    }

    @Transactional
    public static Family createFamily(FamilyRequestModel familyRequestModel){
        Family family = Family.builder()
                .id(UUID.randomUUID())
                .code(generateReferralCode())
                .name(familyRequestModel.getName())
                .build();

        family.persist();

        return family;
    }
}
