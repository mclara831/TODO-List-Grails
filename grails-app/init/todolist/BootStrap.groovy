package todolist

class BootStrap {

    def init = { servletContext ->
        new Task(id: 1, title: "lavar", description: "roupa").save()
        new Task(id: 1, title: "lavar", description: "vasilha").save()
    }
    def destroy = {
    }
}
