package todolist

import DTO.TaskDTO
import org.springframework.http.HttpStatus

class TaskController {

    TaskService taskService

    static allowedMethods = [list: "GET", create: "POST", update: "PUT", delete: "DELETE"]
    static responseFormats = ['json']

    def findAll() {
        try {
            List<Task> tasks = taskService.list()
            respond(tasks, status: HttpStatus.OK)
        } catch (Exception e) {
            e.printStackTrace()
            render(status: HttpStatus.BAD_REQUEST, text: "It wasn't possible to find all tasks!")
        }
    }

    def findById(Long id) {
        try {
            Task task = taskService.get(id)
            respond(task, status: HttpStatus.OK)
        } catch (Exception e) {
            e.printStackTrace()
            render(status: HttpStatus.NOT_FOUND, text: "Task ${id} not found!")
        }
    }

    def create() {
        try {
            TaskDTO taskDTO = request.JSON as TaskDTO
            Task task = taskService.save(taskDTO)
            respond(task, status: HttpStatus.CREATED)
        } catch (Exception e) {
            render(status: HttpStatus.INTERNAL_SERVER_ERROR, text: "It wasn't possible to create the task!\n"+e.getMessage())
            e.printStackTrace()
        }
    }

    def update(Long id) {
        try {
            TaskDTO taskDTO = request.JSON as TaskDTO
            Task task = taskService.update(id, taskDTO)
            respond(task, status: HttpStatus.OK)
        } catch (Exception e) {
            e.printStackTrace()
            render(status: HttpStatus.NOT_FOUND, text: "It wasn't possible to update the task ${id}!\n"+e.getMessage())
        }
    }

    def delete(Long id) {
        try {
            taskService.delete(id)
            respond(status: HttpStatus.NO_CONTENT)
        } catch (Exception e) {
            e.printStackTrace()
            render(status: HttpStatus.NOT_FOUND, text: "It wasn't possible to delete the task!")
        }
    }
}
