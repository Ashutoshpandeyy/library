package com.todo.library.controller;

import com.todo.library.dto.BookResponse;
import com.todo.library.mapper.BookMapper;
import com.todo.library.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class RecommendationController {
    private final RecommendationService recommendationService;

    @PostMapping("/{userId}/reading-list/{bookId}")
    public ResponseEntity<String> addToReadingList(@PathVariable Long userId, @PathVariable Long bookId) {
        recommendationService.addToReadingList(userId, bookId);
        return ResponseEntity.ok("Book added to reading list");
    }

    @PostMapping("/{userId}/read/{bookId}")
    public ResponseEntity<String> markAsRead(@PathVariable Long userId, @PathVariable Long bookId) {
        recommendationService.markAsRead(userId, bookId);
        return ResponseEntity.ok("Book marked as read");
    }

    @GetMapping("/{userId}/recommendations")
    public List<BookResponse> getRecommendations(@PathVariable Long userId) {
        return recommendationService.recommendBooks(userId)
                .stream()
                .map(book -> BookMapper.toResponse(book))
                .toList();
    }
}

