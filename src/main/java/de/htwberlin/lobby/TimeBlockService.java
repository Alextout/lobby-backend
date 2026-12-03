package de.htwberlin.lobby;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TimeBlockService {

    @Autowired
    private TimeBlockRepository repo;

    public TimeBlock save(TimeBlock timeBlock) {
        return repo.save(timeBlock);
    }

    public TimeBlock getTimeBlockById(long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("TimeBlock with id " + id + " not found"));
    }

    public List<TimeBlock> getAllTimeBlocks() {
        return repo.findAll();
    }
}
