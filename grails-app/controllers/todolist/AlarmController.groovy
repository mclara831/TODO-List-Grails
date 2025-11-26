package todolist

import DTO.AlarmDTO
import org.springframework.http.HttpStatus

class AlarmController {

    AlarmService alarmService

    static allowedMethods = [verifyAlarms: "GET"]
    static responseFormats = ['json']

    def verifyAlarms() {
        try {
            List<AlarmDTO> alarms = alarmService.verifyAlarms()
            respond(alarms, status: HttpStatus.OK)
        } catch (Exception e) {
            e.printStackTrace()
            render(status: HttpStatus.BAD_REQUEST, text: "It wasn't possible to verify alarms!")
        }
    }

}
