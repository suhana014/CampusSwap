package com.example.campusswap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/items")

public class ItemController {
    private final ItemRepository itemRepository;
    public ItemController(ItemRepository itemRepository){
      this.itemRepository=itemRepository;
    }

    @GetMapping
    public List<Item> getAllItems(){
        return itemRepository.findAll();
    }

    @PostMapping
    public Item addItem(@Valid @RequestBody Item item) {
        return itemRepository.save(item);
    }
}

