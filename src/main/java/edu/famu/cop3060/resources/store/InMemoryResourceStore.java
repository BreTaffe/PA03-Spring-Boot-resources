package edu.famu.cop3060.resources.store;

import edu.famu.cop3060.resources.dto.ResourceDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class InMemoryResourceStore {

    private static final Logger log = LoggerFactory.getLogger(InMemoryResourceStore.class);

    private final Map<String, ResourceDTO> byId = new HashMap<>();
    private final List<ResourceDTO> all = new ArrayList<>();

    public InMemoryResourceStore() {
        // Seed 6 realistic entries
        seed(new ResourceDTO("res-1", "Math Tutoring", "Tutoring", "Library Room 201",
                "https://campus.edu/resources/math-tutoring", List.of("math", "homework", "calculus")));

        seed(new ResourceDTO("res-2", "Writing Center", "Tutoring", "Student Center 101",
                "https://campus.edu/resources/writing-center", List.of("writing", "essays", "grammar")));

        seed(new ResourceDTO("res-3", "Computer Lab A", "Lab", "Engineering Building 12",
                "https://campus.edu/resources/comp-lab-a", List.of("computers", "printing", "software")));

        seed(new ResourceDTO("res-4", "Academic Advising", "Advising", "Advising Office 3",
                "https://campus.edu/resources/advising", List.of("scheduling", "degree planning")));

        seed(new ResourceDTO("res-5", "Physics Help Room", "Tutoring", "Science Center 45",
                "https://campus.edu/resources/physics-help", List.of("physics", "labs", "exam prep")));

        seed(new ResourceDTO("res-6", "Media Lab", "Lab", "Fine Arts Building 2",
                "https://campus.edu/resources/media-lab", List.of("audio", "video", "editing")));

        log.info("InMemoryResourceStore seeded with {} resources", all.size());
    }

    private void seed(ResourceDTO r) {
        byId.put(r.id(), r);
        all.add(r);
    }

    public List<ResourceDTO> findAll() {
        return List.copyOf(all);
    }

    public Optional<ResourceDTO> findById(String id) {
        return Optional.ofNullable(byId.get(id));
    }

    public List<ResourceDTO> findByFilters(Optional<String> category, Optional<String> q) {
        var stream = all.stream();

        if (category.isPresent()) {
            String cat = category.get();
            stream = stream.filter(r -> r.category() != null && r.category().equalsIgnoreCase(cat));
        }

        if (q.isPresent()) {
            String qlc = q.get().toLowerCase(Locale.ROOT);
            stream = stream.filter(r -> {
                boolean nameMatches = r.name() != null && r.name().toLowerCase(Locale.ROOT).contains(qlc);
                boolean tagsMatch = r.tags() != null && r.tags().stream()
                        .anyMatch(t -> t.toLowerCase(Locale.ROOT).contains(qlc));
                return nameMatches || tagsMatch;
            });
        }

        return stream.collect(Collectors.toList());
    }

}

