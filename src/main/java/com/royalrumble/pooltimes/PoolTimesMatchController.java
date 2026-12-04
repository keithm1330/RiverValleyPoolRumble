package com.royalrumble.pooltimes;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pooltimes/matches")
public class PoolTimesMatchController {
    private final PoolTimesMatchService service;

    public PoolTimesMatchController(PoolTimesMatchService service) {
        this.service = service;
    }

    @GetMapping
    public List<Map<String, Object>> all() {
        return service.all().stream().map(service::view).toList();
    }

    @PostMapping
    public Map<String, Object> create(@RequestBody PoolTimesMatchService.CreateInput input) {
        PoolTimesMatchService.CreatedMatch created = service.create(input);
        Map<String, Object> result = service.view(created.match());
        result.put("creatorKey", created.creatorKey());
        return result;
    }

    @GetMapping("/{id}")
    public Map<String, Object> one(@PathVariable long id) {
        return service.view(service.get(id));
    }

    @PostMapping("/{id}/start")
    public Map<String, Object> start(@PathVariable long id,
            @RequestHeader(value = "X-Creator-Key", required = false) String key) {
        return service.view(service.start(id, key));
    }

    @PostMapping("/{id}/reset-shot-clock")
    public Map<String, Object> resetShotClock(@PathVariable long id,
            @RequestHeader(value = "X-Creator-Key", required = false) String key) {
        return service.view(service.resetShotClock(id, key));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> badRequest(IllegalArgumentException exception) {
        return ResponseEntity.badRequest().body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<Map<String, String>> forbidden(SecurityException exception) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("error", exception.getMessage()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id,
            @RequestHeader(value = "X-Creator-Key", required = false) String key) {
        service.delete(id, key);
        return ResponseEntity.noContent().build();
    }
}
