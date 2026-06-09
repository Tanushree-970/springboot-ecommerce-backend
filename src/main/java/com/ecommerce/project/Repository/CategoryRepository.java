package com.ecommerce.project.Repository;

import com.ecommerce.project.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
//created repository and extended it with inbuilt jparepository
//then we are making use of Category and Long