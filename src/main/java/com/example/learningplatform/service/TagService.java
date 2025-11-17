package com.example.learningplatform.service;

import com.example.learningplatform.entity.Tag;
import com.example.learningplatform.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagService {

    private final TagRepository tagRepository;

    public Tag createTag(Tag tag) {
        return tagRepository.save(tag);
    }

    public Tag getTag(Long id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Тег не найден"));
    }

    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }

    public Tag updateTag(Long id, Tag updatedTag) {
        Tag existing = tagRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Тег не найден"));

        existing.setName(updatedTag.getName());
        return tagRepository.save(existing);
    }

    public void deleteTag(Long id) {
        if (!tagRepository.existsById(id)) {
            throw new IllegalArgumentException("Тег не найден");
        }
        tagRepository.deleteById(id);
    }
}
