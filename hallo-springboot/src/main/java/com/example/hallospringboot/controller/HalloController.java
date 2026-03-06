package com.example.hallospringboot.controller;

import dev.danvega.jps.todo.JpsTodoClient;
import dev.danvega.jps.todo.Todo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class HalloController {

    JpsTodoClient jpsTodoClient;

    public HalloController(JpsTodoClient jpsTodoClient) {
        this.jpsTodoClient = jpsTodoClient;
    }
    @GetMapping("/findAll")
    public List<Todo> findAll(){
        System.out.println("Hallo findAll");
        return jpsTodoClient.findAll();
    }
    @GetMapping("/hallo")
    public String hallo(){
        System.out.println("Hallo hallo");
        return "Hallo hallo";
    }
}
