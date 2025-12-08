package com.setec.su14_23_api.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;

import com.setec.su14_23_api.models.Category;
import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    public Category findCategoryById(int id);

    public List<Category> findByNameContainingIgnoreCase(String name);

}
