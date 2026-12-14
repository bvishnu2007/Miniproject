
package com.example.miniproject.DAO;

import java.util.List;

import org.springframework.stereotype.Component;
import com.example.miniproject.Model.MiniEntity;
import com.example.miniproject.Repository.MiniRepository;

@Component
public class MiniDAO {

    public final MiniRepository repo;

    public MiniDAO(MiniRepository repo) {
        this.repo = repo;
    }

    public MiniEntity savename(MiniEntity name) {
        return repo.save(name);
    }
    public List<MiniEntity> display()
    {
        return repo.findAll();
    }
}
