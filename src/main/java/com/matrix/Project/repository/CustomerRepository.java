package com.matrix.Project.repository;

import com.matrix.Project.model.entity.Customer;
import feign.Param;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {
    boolean existsByEmail(String email);
    @Query("SELECT DISTINCT c FROM Customer c LEFT JOIN FETCH c.orders WHERE c.id = :id")
    Optional<Customer> findByIdWithAssociations(@Param("id") Integer id);

    @Query("SELECT DISTINCT c FROM Customer c LEFT JOIN FETCH c.orders")
    List<Customer> findAllWithAssociations();

    @EntityGraph(attributePaths = {"authorities"})
    Optional<Customer> findByUsername(String username);
    Optional<Customer> findByEmail(String email);

    boolean existsByUsername(String username);
}
