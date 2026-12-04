package com.royalrumble.repo;
import com.royalrumble.domain.Tournament; import org.springframework.data.jpa.repository.JpaRepository;
public interface TournamentRepository extends JpaRepository<Tournament,Long> {}
