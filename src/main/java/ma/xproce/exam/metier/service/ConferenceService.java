package ma.xproce.exam.metier.service;


import ma.xproce.exam.dao.entities.Conference;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


public interface ConferenceService {
    public List<Conference> findByDate(LocalDate date);
    public List<Conference> findByHeureDebut(LocalTime heure_debut);
    public List<Conference> findByHeureFin(LocalTime heure_fin);
    public Conference findById(Long id);
    public List<Conference> findAll();
    public Conference save(Conference conference);
    public boolean deleteById(Long id);
}
