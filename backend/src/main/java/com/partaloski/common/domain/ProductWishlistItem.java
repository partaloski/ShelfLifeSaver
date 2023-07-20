package com.partaloski.common.domain;

import com.partaloski.common.model.common.FilterStatus;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.panache.common.Parameters;
import io.quarkus.runtime.annotations.RegisterForReflection;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static java.util.Objects.isNull;

@Entity
@Table(name="user_product_wishlist")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@RegisterForReflection(targets = {LocalDate[].class, LocalDate.class})
public class ProductWishlistItem extends PanacheEntityBase {
    @Id
    UUID id;

    int quantity;

    @ManyToOne
    @JoinColumn(name="user_id")
    User user;

    @ManyToOne
    @JoinColumn(name="product_id")
    Product product;

    private static List<ProductWishlistItem> findAllForUser(User user){
        return find(
                "select pw"
                        + "from ProductWishlistItem pw"
                        + "left join User u on u.id = pw.user_id"
                        + "where u.id = :id",
                Parameters.with(":id", user.getId())
        ).list();
    }

    public static List<ProductWishlistItem> findAllForUserAndFamily(User user){
        if(isNull(user.getFamily())){
            return findAllForUser(user);
        }

        return find(
                "select pw"
                        + "from User u"
                        + "left join Family f on f.id = u.family_id"
                        + "left join User fm on fm.family_id = f.id and fm.id != u.id"
                        + "left join ProductWishlistItem pw on pw.user_id = u.id or pw.user_id = fm.id"
                        + "where u.id = :id",
                Parameters.with(":id", user.getId())
        ).list();
    }
}
