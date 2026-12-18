package system.assistance.modules.attendance.application.services.attendance;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import system.assistance.modules.attendance.application.exception.ResourceNotFoundException;
import system.assistance.modules.attendance.application.ports.in.attendance.RegisterAttendanceUseCase;
import system.assistance.modules.attendance.application.ports.out.AttendanceRepositoryPort;
import system.assistance.modules.attendance.application.ports.out.PersonRepositoryPort;
import system.assistance.modules.attendance.application.ports.out.ReaderRepositoryPort;
import system.assistance.modules.attendance.application.ports.out.StudentRepositoryPort;
import system.assistance.modules.attendance.domain.model.Attendance;
import system.assistance.modules.attendance.domain.model.Person;
import system.assistance.modules.attendance.domain.model.Reader;
import system.assistance.modules.attendance.domain.model.Student;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.attendance.RegisterRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.RegisterResponse;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.DayName;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class RegisterAttendanceService implements RegisterAttendanceUseCase {

    private final AttendanceRepositoryPort attendanceRepositoryPort;
    private final PersonRepositoryPort personRepositoryPort;
    private final ReaderRepositoryPort readerRepositoryPort;
    private final StudentRepositoryPort studentRepositoryPort;

    public RegisterAttendanceService(
            AttendanceRepositoryPort attendanceRepositoryPort,
            PersonRepositoryPort personRepositoryPort,
            ReaderRepositoryPort readerRepositoryPort,
            StudentRepositoryPort studentRepositoryPort
    ) {
        this.attendanceRepositoryPort = attendanceRepositoryPort;
        this.personRepositoryPort = personRepositoryPort;
        this.readerRepositoryPort = readerRepositoryPort;
        this.studentRepositoryPort = studentRepositoryPort;
    }

    @Override
    @Transactional
    public RegisterResponse execute(RegisterRequest request) {

        Reader reader = readerRepositoryPort.findByCode(request.readerCode()).orElseThrow(
            ()-> new ResourceNotFoundException("El lector no existe con el codigo enviado")
        );

        Person person = personRepositoryPort.findByCardCode(request.cardCode()).orElseThrow(
                ()-> new ResourceNotFoundException("No existe una persona asociada a la tarjeta")
        );

        Optional<Student> student = Optional
                .ofNullable(person.getStudentId())
                .map(studentId ->
                        studentRepositoryPort.findById(studentId).orElseThrow(
                                ()->new ResourceNotFoundException("El estudiante asosiado no existe")
                        )
                );



        Attendance attendance = new Attendance();
        attendance.setId(UUID.randomUUID());
        attendance.setType(request.type());
        attendance.setDateAttendance(request.date());
        attendance.setDay(DayName.from(request.date().getDayOfWeek()));
        attendance.setCreatedAt(LocalDateTime.now());
        attendance.setReaderId(reader.getId());
        attendance.setPersonId(person.getId());

        Attendance save = attendanceRepositoryPort.save(attendance);

        return new RegisterResponse(
                person.getName()+" "+person.getLastName(),
                person.getDni(),
                person.getImageUrl(),
                person.getGender(),
                person.getPhoneNumber(),
                person.getType(),
                student.map(Student::getCareer).orElse(null),
                student.map(Student::getEmail).orElse(null),
                student.map(Student::getCode).orElse(null),
                person.getCardCode(),
                person.getOccupation(),
                attendance.getDateAttendance(),
                attendance.getDay().name(),
                reader.getName(),
                reader.getAddress(),
                reader.getType().name()
        );
    }
}
