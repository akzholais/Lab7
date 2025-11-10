package com.example.demo.Dto;


import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MusicTrackDto {
    private Long id;
    private String trackTitle;
    private String trackArtist;
    private String trackGenre;
    private Integer year;
}
