package com.mohaned.reservehub.repository;

import com.mohaned.reservehub.model.Category;

public final class CategoryRepository extends InMemoryRepository<Category, Long> {
    public CategoryRepository(){
        super(Category::getId);
    }
}
