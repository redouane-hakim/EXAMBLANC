package ma.xproce.exam.metier.manager;


import ma.xproce.exam.dao.entities.Conference;
import ma.xproce.exam.dao.repositories.ConferenceRepository;
import ma.xproce.exam.metier.service.ConferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class ConferenceManager  implements ConferenceService {

    @Autowired
    ConferenceRepository conferenceRepository;

    public ConferenceManager(ConferenceRepository conferenceRepository) {
        this.conferenceRepository = conferenceRepository;
    }

    @Override
    public List<Conference> findByDate(LocalDate date){
        return conferenceRepository.findAll().stream()
                .filter(conference -> conference.getDate().equals(date))
                .toList();
    }
    @Override
    public List<Conference> findByHeureDebut(LocalTime heureDebut){
        return conferenceRepository.findAll().stream()
                .filter(conference -> conference.getHeureDebut().equals(heureDebut))
                .toList();
    }
    @Override
    public List<Conference> findByHeureFin(LocalTime heureFin){
        return conferenceRepository.findAll().stream()
                .filter(conference -> conference.getHeureFin().equals(heureFin))
                .toList();
    }
    @Override
    public Conference findById(Long id){
        return conferenceRepository.findById(id).orElse(null);
    }
    @Override
    public List<Conference> findAll(){
        return conferenceRepository.findAll();
    }
    @Override
    public Conference save(Conference conference){
        return conferenceRepository.save(conference);
    }
    @Override
    public boolean deleteById(Long id){
        try {
            conferenceRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
