package ma.xproce.exam.mapper;
import org.modelmapper.ModelMapper;
import ma.xproce.exam.dao.entities.Conference;
import ma.xproce.exam.dtos.ConferenceDto;
import org.springframework.stereotype.Component;

@Component
public class ConferenceMapper {
    ModelMapper modelMapper = new ModelMapper() ;


    public ConferenceDto fromStudentToStudentDTO(Conference conference){
        return this.modelMapper.map(conference, ConferenceDto.class);
    }

    public Conference fromStudentDTOToStudent(ConferenceDto conferenceDto){
        return this.modelMapper.map(conferenceDto, Conference.class);
    }
}
