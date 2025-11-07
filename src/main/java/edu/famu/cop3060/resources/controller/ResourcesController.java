package edu.famu.cop3060.resources.controller;

import edu.famu.cop3060.resources.dto.ResourceDTO;
import edu.famu.cop3060.resources.service.ResourcesService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources")
public class ResourcesController {

    private static final Logger log = LoggerFactory.getLogger(ResourcesController.class);

    private final ResourcesService service;

    public ResourcesController(ResourcesService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ResourceDTO>> list(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String q,
            HttpServletRequest request
    ) {
        Optional<String> catOpt = Optional.ofNullable(category);
        Optional<String> qOpt = Optional.ofNullable(q);

        log.info("GET {} invoked with category={} q={}", request.getRequestURI(), category, q);
        List<ResourceDTO> results = service.findByFilters(catOpt, qOpt);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResourceDTO> getById(@PathVariable String id, HttpServletRequest request) {
        log.info("GET {} invoked", request.getRequestURI());
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}

