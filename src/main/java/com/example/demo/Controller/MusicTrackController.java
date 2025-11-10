package com.example.demo.Controller;

import com.example.demo.Dto.MusicTrackDto;
import com.example.demo.Service.MusicTrackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/track")
public class MusicTrackController {

    private final MusicTrackService musicTrackService;

    @GetMapping
    public ResponseEntity<?> getTracks() {
        List<MusicTrackDto> trackDtoList = musicTrackService.getTracks();
        if (trackDtoList.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(trackDtoList, HttpStatus.OK);
        }
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> getTrack(@PathVariable(value = "id") Long id) {
        MusicTrackDto trackDto = musicTrackService.getTrack(id);
        if (trackDto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(trackDto, HttpStatus.OK);
        }
    }

    @PostMapping
    public ResponseEntity<?> addTrack(@RequestBody MusicTrackDto trackDto) {
        MusicTrackDto createdTrackDto = musicTrackService.addTrack(trackDto);
        return new ResponseEntity<>(createdTrackDto, HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> updateTrack(@PathVariable(value = "id") Long id, @RequestBody MusicTrackDto trackDto) {
        MusicTrackDto updatedTrackDto = musicTrackService.updateTrack(id, trackDto);
        if (updatedTrackDto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(updatedTrackDto, HttpStatus.OK);
        }
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deleteTrack(@PathVariable(value = "id") Long id) {
        boolean deleted = musicTrackService.deleteTrack(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
