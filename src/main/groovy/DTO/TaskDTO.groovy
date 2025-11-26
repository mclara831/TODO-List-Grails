package DTO

class TaskDTO {
    String name
    String description
    String endDate
    Integer priorityLevel
    String category
    String status
    Boolean isAlarmActive
    String alarmDate
    String alarmHour

    TaskDTO(String name, String description, String endDate, Integer priorityLevel, String category, String status, Boolean isAlarmActive, String alarmDate, String alarmHour) {
        this.name = name
        this.description = description
        this.endDate = endDate
        this.priorityLevel = priorityLevel
        this.category = category
        this.status = status
        this.isAlarmActive = isAlarmActive
        this.alarmDate = alarmDate
        this.alarmHour = alarmHour
    }
}
