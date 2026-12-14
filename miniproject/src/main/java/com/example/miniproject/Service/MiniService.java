
package com.example.miniproject.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.miniproject.DAO.MiniDAO;
import com.example.miniproject.Model.MiniEntity;

@Service
public class MiniService {

    public final MiniDAO dao;

    public MiniService(MiniDAO dao) {
        this.dao = dao;
    }

    public MiniEntity add(MiniEntity name) {
        return dao.savename(name);
    }
    public List<MiniEntity> displayby()
    {
        return dao.display();
    }
}
