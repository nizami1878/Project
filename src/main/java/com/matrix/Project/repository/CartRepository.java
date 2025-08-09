package com.matrix.Project.repository;

import com.matrix.Project.model.entity.Cart;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
   Optional<Cart> findByCustomerId(Integer customerId);
   @Query("SELECT c FROM Cart c LEFT JOIN FETCH c.items WHERE c.id = :id")
   Optional<Cart> findByIdWithItems(@Param("id") Integer id);
   @Query("SELECT DISTINCT c FROM Cart c LEFT JOIN FETCH c.items")
   List<Cart> findAllWithItems();
}
