package todolist

class UrlMappings {

    static mappings = {
        "/$controller/$action?/$id?(.$format)?"{
            constraints {
                // apply constraints here
            }
        }

        //"/tasks"(view:"/index")
        "500"(view:'/error')
        "404"(view:'/notFound')
        get "/tasks"(controller:"task", action:"findAll")
        get "/tasks/$id"(controller:"task", action:"findById")
        post "/tasks"(controller:"task", action:"create")
        put "/tasks/$id"(controller:"task", action:"update")
        delete "/tasks/$id"(controller:"task", action:"delete")

        get "/alarms" (controller:"alarm", action: "verifyAlarms")
    }
}
