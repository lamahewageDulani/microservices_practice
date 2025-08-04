package com.example.devops_academy.repo;

import com.example.devops_academy.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepo extends JpaRepository <Item, Integer> {
}
