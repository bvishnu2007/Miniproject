
package com.example.miniproject.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.miniproject.Model.MiniEntity;
import com.example.miniproject.Service.MiniService;

@RestController
public class MiniController {

    public final MiniService service;

    public MiniController(MiniService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public MiniEntity addby(@RequestBody MiniEntity name) {
        return service.add(name);
    }
    @GetMapping("/display")
    public List<MiniEntity> display()
    {
        return service.displayby();
    }
}
