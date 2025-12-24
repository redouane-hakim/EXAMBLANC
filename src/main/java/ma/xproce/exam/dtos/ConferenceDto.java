package ma.xproce.exam.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;
import java.time.LocalTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ConferenceDto  {
    String titre;
    String description;
    LocalDate date;
    LocalTime heureDebut;
    LocalTime heureFin;
}