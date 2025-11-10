package com.example.demo.Repositories;

import com.example.demo.Entity.MusicTrack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Repository
public interface MusicTrackRepository extends JpaRepository<MusicTrack, Long> {
}
