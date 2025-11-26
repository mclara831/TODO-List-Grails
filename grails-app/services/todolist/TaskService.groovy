package todolist

import DTO.TaskDTO
import entidades.Status
import grails.gorm.transactions.Transactional

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Transactional
class TaskService {

    List<Task> list() {
        return Task.list()
    }

    Task get(Serializable id) {
        Task task = Task.get(id)
        if (!task) throw new Exception("Task ${id} not found!")
        return task
    }

    Task save(TaskDTO taskDTO) {
        LocalDate endDate = LocalDate.parse(taskDTO.endDate)

        LocalDateTime alarmDate = null
        if (taskDTO.isAlarmActive) {
            alarmDate = extractAlarme(taskDTO)
        }
        isAlarmValid(endDate, alarmDate)

        Task task = mapToEntity(taskDTO, endDate, alarmDate)
        task.save()
        return task
    }

    private Task mapToEntity(TaskDTO taskDTO, LocalDate endDate, LocalDateTime alarmDate) {
        Task task = new Task()
        task.name = taskDTO.name
        task.description = taskDTO.description
        task.endDate = endDate
        task.priorityLevel = taskDTO.priorityLevel
        task.category = taskDTO.category
        task.status = findStatus(taskDTO.status)
        task.isAlarmActive = taskDTO.isAlarmActive
        task.alarm = alarmDate
        return task
    }

    Task update(Long id, TaskDTO taskDTO) {
        Task task = Task.get(id)
        if (!task) throw new Exception("Task ${id} not found!")

        LocalDate endDate = LocalDate.parse(taskDTO.endDate)

        LocalDateTime alarmDate = null
        if (taskDTO.isAlarmActive) {
            alarmDate = extractAlarme(taskDTO)
        }
        isAlarmValid(endDate, alarmDate)

        Task updated = mapToEntity(taskDTO, endDate, alarmDate)
        updated.id = task.getId()

        updated.save(flush: true, failOnError: true)
        return updated
    }

    void delete(Long id) {
        Task task = Task.get(id)
        if (!task) throw new Exception("Task ${id} not found!")
        task.delete()
    }

    private LocalDateTime extractAlarme(TaskDTO taskDTO) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        LocalDateTime alarmDate = LocalDateTime.parse(taskDTO.alarmDate + " " + taskDTO.alarmHour, formatter)
        return alarmDate
    }

    private Status findStatus(String status) {
        switch (status) {
            case "TODO":
                return Status.TODO
            case "DOING":
                return Status.DOING
            case "DONE":
                return Status.DONE
            default:
                return null
        }
    }

    private boolean isAlarmValid(LocalDate endDate, LocalDateTime alarm) {
        LocalDate today = LocalDate.now()
        if (endDate.isBefore(today)) throw new IllegalArgumentException("The end date cannot be earlier than today's date.")

        if (alarm != null) {
            LocalDate alarmDate = alarm.toLocalDate()
            if (alarmDate.isBefore(today)) throw new IllegalArgumentException("The alarm date cannot be earlier than today's date.")
            if (!alarmDate.isBefore(endDate)) throw new IllegalArgumentException("The alarm date must be earlier than the task's end date.")
        }
        return true
    }

}
