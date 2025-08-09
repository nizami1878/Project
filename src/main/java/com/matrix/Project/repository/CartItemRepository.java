package com.matrix.Project.repository;

import com.matrix.Project.model.entity.CartItem;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
    @Query("SELECT ci FROM CartItem ci JOIN FETCH ci.product WHERE ci.cart.id = :cartId")
    List<CartItem> findByCartId(@Param("cartId") Integer cartId);

    @Query("SELECT ci FROM CartItem ci JOIN FETCH ci.product WHERE ci.id = :id")
   List<CartItem> findByIdWithProduct(@Param("id") Integer id);
}
