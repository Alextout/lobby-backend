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

    public void deleteTimeBlock(long id) {
        repo.deleteById(id);
    }

    public TimeBlock updateTimeBlock(long id, TimeBlock updated){
        TimeBlock existing = getTimeBlockById(id);
        existing.setPersonName(updated.getPersonName());
        existing.setDayOfWeek(updated.getDayOfWeek());
        existing.setStartTime(updated.getStartTime());
        existing.setEndTime(updated.getEndTime());
        return repo.save(existing);
    }

    public TimeBlock getTimeBlockById(long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("TimeBlock with id " + id + " not found"));
    }

    public List<TimeBlock> getAllTimeBlocks() {
        return repo.findAll();
    }
}
