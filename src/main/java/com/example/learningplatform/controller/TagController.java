package com.example.learningplatform.controller;

import com.example.learningplatform.entity.Tag;
import com.example.learningplatform.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @PostMapping
    public Tag create(@RequestBody Tag tag) {
        return tagService.createTag(tag);
    }

    @GetMapping("/{id}")
    public Tag get(@PathVariable Long id) {
        return tagService.getTag(id);
    }

    @GetMapping
    public List<Tag> getAll() {
        return tagService.getAllTags();
    }

    @PutMapping("/{id}")
    public Tag update(@PathVariable Long id, @RequestBody Tag updated) {
        return tagService.updateTag(id, updated);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        tagService.deleteTag(id);
        return "Тег удалён";
    }
}
