package com.benchmark.rest.controller;

import com.benchmark.rest.model.Item;
import com.benchmark.rest.repository.ItemRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final ItemRepository itemRepository;

    public ItemController(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @GetMapping
    public Page<Item> getAll(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "20") int size,
                             @RequestParam(required = false) Long categoryId) {
        if (categoryId != null) {
            return itemRepository.findByCategoryId(categoryId, PageRequest.of(page, size));
        }
        return itemRepository.findAll(PageRequest.of(page, size));
    }

    @GetMapping("/{id}")
    public Optional<Item> getById(@PathVariable Long id) {
        return itemRepository.findById(id);
    }

    @PostMapping
    public Item create(@RequestBody Item item) {
        return itemRepository.save(item);
    }

    @PutMapping("/{id}")
    public Item update(@PathVariable Long id, @RequestBody Item newItem) {
        return itemRepository.findById(id).map(item -> {
            item.setName(newItem.getName());
            item.setPrice(newItem.getPrice());
            item.setStock(newItem.getStock());
            item.setCategory(newItem.getCategory());
            item.setUpdatedAt(newItem.getUpdatedAt());
            return itemRepository.save(item);
        }).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        itemRepository.deleteById(id);
    }
}
