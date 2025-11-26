package todolist

import DTO.TaskDTO
import grails.testing.gorm.DataTest
import grails.testing.services.ServiceUnitTest
import spock.lang.Specification

class TaskServiceSpec extends Specification implements ServiceUnitTest<TaskService>, DataTest{

    @Override
    Class<?>[] getDomainClassesToMock() {
        [Task] as Class<?>[]
    }

    void "create new task"() {
        given:
        TaskDTO taskDTO = new TaskDTO(
                "Estudar a prova",
                "Revisar capítulos 3 e 4 do livro",
                "2025-11-29",
                2,
                "Estudos",
                "TODO",
                true,
                "2025-11-27",
                "14:30"
        )
        when:
        Task result = service.save(taskDTO)

        then:
        taskDTO.name.equals(result.name)
    }

    void "create new task with past date"() {
        given:
        TaskDTO taskDTO = new TaskDTO(
                "Estudar a prova",
                "Revisar capítulos 3 e 4 do livro",
                "2025-11-25",
                2,
                "Estudos",
                "TODO",
                true,
                "2025-11-27",
                "14:30"
        )
        when:
        Task result = service.save(taskDTO)

        then:
        thrown(Exception)
    }

    void "update a task"() {
        given:
        TaskDTO taskDTO= new TaskDTO(
                "Estudar para prova",
                "Revisar capítulos 3 e 4 do livro",
                "2025-11-29",
                2,
                "Estudos",
                "TODO",
                true,
                "2025-11-27",
                "14:30"
        )

        TaskDTO taskDTOToUpdate = new TaskDTO(
                "Estudar a lista de exercicio",
                "Revisar capítulos 3 e 4 do livro",
                "2025-11-29",
                2,
                "Estudos",
                "TODO",
                true,
                "2025-11-27",
                "14:30"
        )

        when:
        service.save(taskDTO)
        Task result = service.update(1, taskDTOToUpdate)

        then:
        result.name.equals(taskDTOToUpdate.name)
    }
}
