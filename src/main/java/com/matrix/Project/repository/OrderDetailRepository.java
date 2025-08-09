package com.matrix.Project.repository;

import com.matrix.Project.model.entity.OrderDetail;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer> {
    @Query("SELECT od FROM OrderDetail od " +
            "JOIN FETCH od.order " +
            "JOIN FETCH od.product " +
            "WHERE od.id = :id")
    Optional<OrderDetail> findByIdWithOrderAndProduct(@Param("id") Integer id);

    @Query("SELECT od FROM OrderDetail od " +
            "JOIN FETCH od.order " +
            "JOIN FETCH od.product")
    List<OrderDetail> findAllWithOrderAndProduct();
    @Query("SELECT od FROM OrderDetail od JOIN FETCH od.order o JOIN FETCH o.orderDetails WHERE od.id = :id")
    Optional<OrderDetail> findByIdWithOrder(@Param("id") Integer id);
}
