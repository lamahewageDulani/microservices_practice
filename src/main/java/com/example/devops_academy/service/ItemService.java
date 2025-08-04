package com.example.devops_academy.service;

import com.example.devops_academy.dto.ItemDTO;
import com.example.devops_academy.model.Item;
import com.example.devops_academy.repo.ItemRepo;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import static java.lang.Character.getType;

@Service
@Transactional
public class ItemService {
    @Autowired //dependancy injection
    private ItemRepo itemRepo;

    @Autowired
    private ModelMapper modelMapper;

    public List<ItemDTO> getAllItems() {
        List<Item> itemList = itemRepo.findAll();
        return modelMapper.map(itemList, new TypeToken<List<ItemDTO>>(){}.getType());
    }
}
