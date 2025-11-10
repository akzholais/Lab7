package com.example.demo.Service.impl;

import com.example.demo.Dto.MusicTrackDto;
import com.example.demo.Entity.MusicTrack;
import com.example.demo.Repositories.MusicTrackRepository;
import com.example.demo.Service.MusicTrackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MusicTrackServiceImpl implements MusicTrackService {

    private final MusicTrackRepository musicTrackRepository;

    @Override
    public List<MusicTrackDto> getTracks() {
        List<MusicTrack> tracks = musicTrackRepository.findAll();
        List<MusicTrackDto> trackDtoList = new ArrayList<>();
        for (MusicTrack track : tracks) {
            MusicTrackDto dto = toDto(track);
            trackDtoList.add(dto);
        }
        return trackDtoList;
    }

    @Override
    public MusicTrackDto addTrack(MusicTrackDto dto) {
        MusicTrack track = toEntity(dto);
        MusicTrack createdTrack = musicTrackRepository.save(track);
        MusicTrackDto createdTrackDto = toDto(createdTrack);
        return createdTrackDto;
    }

    @Override
    public MusicTrackDto getTrack(Long id) {
        MusicTrack track = musicTrackRepository.findById(id).orElse(null);
        if (track == null) {
            return null;
        }
        MusicTrackDto dto = toDto(track);
        return dto;
    }

    @Override
    public MusicTrackDto updateTrack(Long id, MusicTrackDto dto) {
        MusicTrackDto checkTrack = getTrack(id);
        if (checkTrack == null) {
            return null;
        }
        MusicTrack track = toEntity(dto);
        track.setId(id);
        MusicTrack updatedTrack = musicTrackRepository.save(track);
        MusicTrackDto updatedTrackDto = toDto(updatedTrack);
        return updatedTrackDto;
    }

    @Override
    public boolean deleteTrack(Long id) {
        MusicTrackDto checkTrack = getTrack(id);
        if (checkTrack == null) {
            return false;
        }
        musicTrackRepository.deleteById(id);
        return true;
    }

    private MusicTrackDto toDto(MusicTrack track) {
        MusicTrackDto trackDto = new MusicTrackDto();
        trackDto.setId(track.getId());
        trackDto.setTrackTitle(track.getTitle());
        trackDto.setTrackArtist(track.getArtist());
        trackDto.setTrackGenre(track.getGenre());
        trackDto.setYear(track.getYear());
        return trackDto;
    }

    private MusicTrack toEntity(MusicTrackDto dto) {
        MusicTrack track = new MusicTrack();
        track.setId(dto.getId());
        track.setTitle(dto.getTrackTitle());
        track.setArtist(dto.getTrackArtist());
        track.setGenre(dto.getTrackGenre());
        track.setYear(dto.getYear());
        return track;
    }
}
