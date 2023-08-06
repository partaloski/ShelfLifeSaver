package com.partaloski.common.domain;

import static com.partaloski.common.utils.common.LoggerStringsContainer.*;
import static com.partaloski.product.utils.constants.ExceptionStringsContainer.NOT_FOUND_FAMILY_BY_ID;

import static java.util.Objects.isNull;

import com.partaloski.user.model.user.UserRegistrationModel;

import io.quarkus.elytron.security.common.BcryptUtil;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.runtime.annotations.RegisterForReflection;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@RegisterForReflection(targets = {UUID[].class})
public class User extends PanacheEntityBase {
    @Id UUID id;
    String username;
    String email;

    @Column(name = "first_name")
    String firstName;

    @Column(name = "last_name")
    String lastName;

    String password;

    @Column(name = "is_disabled")
    Boolean isDisabled;

    @Column(name = "family_id")
    UUID familyId;

    //    @ManyToOne
    //    @JoinColumn(name = "family_id")
    //    Family family;

    private static final Logger logger = LoggerFactory.getLogger(User.class);

    public static Optional<User> findUserById(UUID id) {
        Optional<User> user = find("id", id).singleResultOptional();

        if (user.isPresent() && Boolean.TRUE.equals(user.get().isDisabled)) {
            return Optional.empty();
        }

        return user;
    }

    @Transactional
    public static void setFamilyForUser(User user, Family family) {
        user.setFamilyId(family.getId());
        user.persist();
    }

    public static void deleteUserFamilyAndFamily(User user, List<User> usersWithFamily) {
        deleteUserFamilyAndSetNewFamily(user, usersWithFamily, null);
    }

    @Transactional
    public static void deleteUserFamilyAndSetNewFamily(
            User user, List<User> usersWithFamily, Family newFamily) {
        var family =
                Family.findById(user.getFamilyId())
                        .orElseThrow(
                                () ->
                                        new NotFoundException(
                                                String.format(
                                                        NOT_FOUND_FAMILY_BY_ID,
                                                        user.getFamilyId())));

        user.setFamilyId(isNull(newFamily) ? null : newFamily.getId());
        user.persist();

        if (!isNull(family) && usersWithFamily.size() <= 1) {
            family.delete();
        }
    }

    public static Optional<User> findUserByEmailOrUsername(String user) {
        var userWithEmail = findUserByEmail(user);

        if (userWithEmail.isPresent()) {
            return userWithEmail;
        }

        return findUserByUsername(user);
    }

    public static Optional<User> findUserByEmail(String email) {
        return find("email", email).singleResultOptional();
    }

    public static Optional<User> findUserByUsername(String username) {
        return find("username", username).singleResultOptional();
    }

    @Transactional
    public static User saveUser(UserRegistrationModel userRegistrationModel) {
        logger.info(USER_ENTITY_ENCRYPTING_PASSWORD);
        String rawPassword = userRegistrationModel.getPassword();
        String encryptedPassword = BcryptUtil.bcryptHash(rawPassword);

        User user =
                User.builder()
                        .id(UUID.randomUUID())
                        .firstName(userRegistrationModel.getFirstName())
                        .lastName(userRegistrationModel.getLastName())
                        .username(userRegistrationModel.getUsername())
                        .email(userRegistrationModel.getEmail())
                        .password(encryptedPassword)
                        .familyId(null)
                        .isDisabled(false)
                        .build();

        user.persist();
        logger.info(USER_ENTITY_PERSISTED_SUCCESSFULLY);

        return user;
    }

    public static List<User> findAllByFamily(UUID familyId) {
        return list("familyId", familyId);
    }
}
