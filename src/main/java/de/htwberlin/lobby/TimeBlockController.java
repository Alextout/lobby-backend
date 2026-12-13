package de.htwberlin.lobby;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TimeBlockController {

    @Autowired
    private TimeBlockService service;

    @PostMapping("/timeblocks")
    public TimeBlock createTimeBlock(@RequestBody TimeBlock timeBlock) {
        return service.save(timeBlock);
    }

    @GetMapping("/timeblocks/{id}")
    public TimeBlock getTimeBlock(@PathVariable long id) {
        return service.getTimeBlockById(id);
    }

    @GetMapping("/timeblocks")
    public List<TimeBlock> getAllTimeBlocks() {
        return service.getAllTimeBlocks();
    }

    @DeleteMapping("/timeblocks/{id}")
    public void deleteTimeBlock(@PathVariable long id) {
        service.deleteTimeBlock(id);
    }

    @PutMapping("/timeblocks/{id}")
    public TimeBlock updateTimeBlock(@PathVariable long id, @RequestBody TimeBlock timeBlock) {
        return service.updateTimeBlock(id, timeBlock);
    }
}
