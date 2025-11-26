package todolist

import entidades.Status

import java.time.LocalDate
import java.time.LocalDateTime

class Task {

    String name
    String description
    LocalDate endDate
    Integer priorityLevel
    String category
    Status status
    Boolean isAlarmActive
    LocalDateTime alarm

    Task(String name, String description, LocalDate endDate, Integer priorityLevel, String category, Status status, Boolean isAlarmActive, LocalDateTime alarm) {
        this.name = name
        this.description = description
        this.endDate = endDate
        this.priorityLevel = priorityLevel
        this.category = category
        this.status = status
        this.isAlarmActive = isAlarmActive
        this.alarm = alarm
    }

    static constraints = {
        column: alarm nullable: true
    }
}
