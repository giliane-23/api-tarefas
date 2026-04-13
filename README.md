# 📌 API de Tarefas

API REST desenvolvida com **Spring Boot** para gerenciamento de tarefas.

---

## 🚀 Tecnologias utilizadas

- Java
- Spring Boot
- MySQL
- Maven

---

## 📌 Funcionalidades

✔ Criar tarefas  
✔ Listar todas as tarefas  
✔ Atualizar tarefas  
✔ Deletar tarefas  

---

## 📡 Endpoints

| Método | Endpoint | Descrição |
|--------|--------|-----------|
| GET | /tarefas | Listar tarefas |
| POST | /tarefas | Criar tarefa |
| PUT | /tarefas/{id} | Atualizar tarefa |
| DELETE | /tarefas/{id} | Deletar tarefa |

---

## 🧪 Exemplo de requisição

### Criar tarefa

```json
{
  "nome": "Estudar Spring Boot",
  "status": "PENDENTE"
}
