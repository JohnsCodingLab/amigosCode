package com.johnscodinglab.content_calender.repository;

import com.johnscodinglab.content_calender.model.Content;
import com.johnscodinglab.content_calender.model.Status;
import com.johnscodinglab.content_calender.model.Type;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ContentCollectionRepository {
    private final List<Content> content = new ArrayList<>();

    public ContentCollectionRepository() {

    }

    public List<Content> findAll() {
        return content;
    }

    public Optional<Content> findById(Integer id) {
        return content.stream()
                .filter(c -> c.id().equals(id))
                .findFirst();
    }

    public void save(Content c) {
        content.add(c);
    }

    public boolean existsById(Integer id) {
        return content.stream().filter(c -> c.id().equals(id)).count() == 1;
    }

    @PostConstruct
    private void init() {
        Content c = new Content(1,
                "new blog post",
                "my first blog",
                Status.IDEA,
                Type.ARTICLE,
                LocalDateTime.now(),
                null,
                "");
        content.add(c);
    }


}
