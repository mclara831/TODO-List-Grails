package DTO

import entidades.Status

import java.time.LocalDate
import java.time.LocalDateTime

class AlarmDTO {
    Long taskId
    String taskName
    LocalDateTime alarmHour
    LocalDate endDate
    String message
    Status status

    AlarmDTO(Long taskId, String taskName, LocalDateTime alarmHour, LocalDate endDate, String message, Status status) {
        this.taskId = taskId
        this.taskName = taskName
        this.alarmHour = alarmHour
        this.endDate = endDate
        this.message = message
        this.status = status
    }
}
