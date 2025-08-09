package com.matrix.Project.repository;

import com.matrix.Project.model.entity.SubSubCategory;
import feign.Param;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubSubCategoryRepository extends JpaRepository<SubSubCategory,Integer> {
    boolean existsByName(String name);
    @Query("SELECT s FROM SubSubCategory s LEFT JOIN FETCH s.products WHERE s.id = :id")
    Optional<SubSubCategory> findByIdWithProducts(@Param("id") Integer id);
    @EntityGraph(attributePaths = "products")
    List<SubSubCategory> findAll();
}
