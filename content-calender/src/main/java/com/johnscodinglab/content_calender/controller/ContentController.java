package com.johnscodinglab.content_calender.controller;

import com.johnscodinglab.content_calender.model.Content;
import com.johnscodinglab.content_calender.repository.ContentCollectionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/content")
public class ContentController {
    private final ContentCollectionRepository repository;

    public ContentController(ContentCollectionRepository repository) {
        this.repository = repository;
    }

//    Requests
    @GetMapping("")
    public List<Content> getAllContents() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Content getContent(@PathVariable Integer id) {
        return repository
                .findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND
                        ));
    }

    @PostMapping("")
    public void createContent(@RequestBody Content content) {
        repository.save(content);
    }

    @PutMapping("/{id}")
    public void updateContent(@PathVariable Integer id, @RequestBody Content content) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Content not found");
        }
        repository.save(content);
    }
}
