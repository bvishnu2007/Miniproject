package com.example.miniproject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.miniproject.Model.MiniEntity;

public interface MiniRepository extends JpaRepository<MiniEntity,Integer> {

    
    
}
