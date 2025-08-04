package com.example.devops_academy.controller;

import com.example.devops_academy.dto.ItemDTO;
import com.example.devops_academy.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping(value = "/api")

public class ItemController {

    @Autowired
    private ItemService itemService;

    @GetMapping("/item")
    public List<ItemDTO> items() {
        return itemService.getAllItems();
    }
}
