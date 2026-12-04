package com.royalrumble.repo;
import com.royalrumble.domain.Entrant; import java.util.List; import org.springframework.data.jpa.repository.JpaRepository;
public interface EntrantRepository extends JpaRepository<Entrant,Long> { List<Entrant> findByTournamentIdOrderByEntryOrder(Long tournamentId); }
