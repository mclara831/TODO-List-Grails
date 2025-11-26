# ✅ TODO-List — Implementação em Grails

Este projeto é a versão implementada em **Grails (Groovy)** do backend do repositório principal:  
👉 https://github.com/mclara831/TODO-List

A aplicação fornece uma API REST para gerenciamento de tarefas e verificação de alarmes vinculados às tarefas.

---

## 🚀 Tecnologias Utilizadas

- **Grails Framework**
- **Groovy**
- **GORM (Grails ORM)**
- **PostgreSQL / H2** (dependendo do ambiente)
- **Spock Framework** (testes)

---

## 📌 Estrutura do Projeto

A aplicação segue o padrão MVC do Grails:

- **TaskController** → controla requisições de Tarefas
- **AlarmController** → controla requisições de Alarmes
- **TaskService** e **AlarmService** → regras de negócio
- **Task** e **Status** → domínios
- **TaskDTO** e **AlarmDTO** → objetos de transferência de dados

---

## 📡 Endpoints da API

A seguir estão listados todos os endpoints disponíveis na aplicação.


### 📝 Tarefas (`/tasks`)

`GET /tasks`: Retorna uma lista completa de tarefas cadastradas.

`GET /tasks/{id}`: Retorna uma tarefa específica com base no ID informado.

`POST /tasks`

**Exemplo de payload:**

```json
{
  "name": "Estudar a prova",
  "description": "Revisar capítulos 3 e 4 do livro",
  "endDate": "2025-11-25",
  "priorityLevel": 2,
  "category": "Estudos",
  "status": "TODO",
  "isAlarmActive": true,
  "alarmDate": "2025-11-27",
  "alarmHour": "14:30"
}
```
`PUT /tasks/{id}`: Atualiza a tarefa com base no ID informado.

`DELETE /tasks/{id}`: Remove uma tarefa do banco de dados.

--- 
### ⏰ Alarmes (/alarms)

`GET /alarms`: Retorna uma lista de AlarmDTO com os alarmes que devem ser disparados.

Este endpoint verifica:
- tarefas com alarme ativado
- tarefas não concluídas
- alarmes no momento atual
- alarmes anteriores à data de término

---
## 📦 Como Executar o Projeto
```bash
  grails run-app
```
--- 
## 📚 Repositório Original

Este é o backend Grails relacionado ao projeto principal: https://github.com/mclara831/TODO-List

---
## Créditos

- Maria Clara Barbosa Fernandes