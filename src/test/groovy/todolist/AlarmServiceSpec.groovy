package todolist

import DTO.AlarmDTO
import entidades.Status
import grails.testing.gorm.DataTest
import grails.testing.services.ServiceUnitTest
import spock.lang.Specification

import java.time.LocalDate
import java.time.LocalDateTime

class AlarmServiceSpec extends Specification implements ServiceUnitTest<AlarmService>, DataTest{

    Class<?>[] getDomainClassesToMock() {
        [Task] as Class<?>[]
    }

    void "verify alarms"() {
        given:
        Task task = new Task(
                "Estudar a prova",
                "Revisar capítulos 3 e 4 do livro",
                LocalDate.of(2025, 11, 29),
                2,
                "Estudos",
                Status.TODO,
                true,
                LocalDateTime.of(2025, 11, 26, 10, 49)
        )
        task.save()

        when:
        List<AlarmDTO> result = service.verifyAlarms()

        then:
        result[0].taskName.equals("Estudar a prova")
    }
}
