package com.partaloski.domain;

import com.partaloski.model.user.UserRegistrationModel;

import io.quarkus.elytron.security.common.BcryptUtil;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.persistence.*;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;
import java.util.UUID;

@Data
@Entity
@Table(name = "users")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@RegisterForReflection(targets = {UUID[].class})
public class User extends PanacheEntityBase {
    @Id UUID id;
    String username;
    String email;

    @Column(name="first_name")
    String firstName;
    @Column(name="last_name")
    String lastName;
    String password;
    @Column(name="is_disabled")
    Boolean isDisabled;

    @ManyToOne
    @JoinColumn(name = "family_id")
    Family family;


    private static final Logger logger = LoggerFactory.getLogger(User.class);

    public static Optional<User> findUserById(UUID id) {
        Optional<User> user = find("id", id).singleResultOptional();

        if (user.isPresent() && Boolean.TRUE.equals(user.get().isDisabled)) {
            return Optional.empty();
        }

        return user;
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
        logger.info("SAVING USER");
        String rawPassword = userRegistrationModel.getPassword();
        String encryptedPassword = BcryptUtil.bcryptHash(rawPassword);

        logger.info("ENCRYPTED PASSWORD");
        logger.info("Creating user object");

        User user =
                User.builder()
                        .id(UUID.randomUUID())
                        .firstName(userRegistrationModel.getFirstName())
                        .lastName(userRegistrationModel.getFirstName())
                        .username(userRegistrationModel.getUsername())
                        .email(userRegistrationModel.getEmail())
                        .password(encryptedPassword)
                        .family(null)
                        .isDisabled(false)
                        .build();
        logger.info("CREATED USER OBJECT");

        logger.info("PERSISTING USER OBJECT");
        user.persist();
        logger.info("PERSISTED USER OBJECT");

        return user;
    }
}
