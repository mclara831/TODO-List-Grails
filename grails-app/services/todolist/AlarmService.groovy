package todolist

import DTO.AlarmDTO
import entidades.Status
import grails.gorm.transactions.Transactional

import java.time.LocalDateTime

@Transactional
class AlarmService {

    List<AlarmDTO> verifyAlarms() {
        List<AlarmDTO> alarms = new ArrayList<>()

        List<Task> tasks = Task.findAll()
        if (tasks.isEmpty()) throw new Exception("There is no tasks to verify!")

        tasks.forEach(task -> {
            if (shouldTriggerAlarm(task)) {
                AlarmDTO dto = new AlarmDTO(
                        task.getId(),
                        task.getName(),
                        task.getAlarm(),
                        task.getEndDate(),
                        "O time for the task \"" + task.getName() + "\" is ending!",
                        task.getStatus()
                )
                alarms.add(dto)
            }
        })
        return alarms
    }

    private boolean shouldTriggerAlarm(Task task) {
        if (!task.getIsAlarmActive()) return false
        if (task.getStatus() == Status.DONE) return false

        LocalDateTime now = LocalDateTime.now().withSecond(0).withNano(0)

        LocalDateTime alarmTime = task.getAlarm().withSecond(0).withNano(0)
        LocalDateTime currentTime = now.withSecond(0).withNano(0)

        boolean isAlarmTimeReached = alarmTime.isBefore(currentTime) || alarmTime.isEqual(currentTime)
        boolean endDateValid = task.getEndDate().isAfter(task.getAlarm().toLocalDate())

        return isAlarmTimeReached && endDateValid
    }
}
