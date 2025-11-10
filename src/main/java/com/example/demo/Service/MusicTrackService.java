package com.example.demo.Service;

import com.example.demo.Dto.MusicTrackDto;
import java.util.List;

public interface MusicTrackService {
    List<MusicTrackDto> getTracks();
    MusicTrackDto addTrack(MusicTrackDto dto);
    MusicTrackDto getTrack(Long id);
    MusicTrackDto updateTrack(Long id, MusicTrackDto dto);
    boolean deleteTrack(Long id);
}
