# Task Manager em Java (CLI + JavaFX)

Projeto de gerenciamento de tarefas desenvolvido em **Java**, com foco em **boas práticas de programação**, **arquitetura em camadas** e **persistência de dados em JSON**.  
O sistema possui **duas interfaces**:  
- **CLI (terminal)**  
- **Interface gráfica (JavaFX)**  


---

## Funcionalidades

- Adicionar tarefas
- Listar tarefas
- Concluir tarefas
- Remover tarefas
- Persistência automática em arquivo JSON
- Interface via terminal (CLI)
- Interface gráfica com JavaFX (GUI)

---

## Tecnologias Utilizadas

- **Java 21**
- **JavaFX**
- **Maven**
- **Gson (JSON)**
- **Programação Orientada a Objetos (POO)**

---

## Arquitetura do Projeto

O projeto foi estruturado seguindo o princípio de **separação de responsabilidades**:
model → Representação dos dados (Task)
repository → Persistência em arquivo JSON
service → Regras de negócio
ui → Interface com o usuário
ui.fx → Interface gráfica (JavaFX)


---

## Estrutura de Pastas

task-manager-java/
│
├── pom.xml
├── README.md
│
├── data/
│   └── tasks.json
│
├── src/
│   └── main/
│       └── java/
│           ├── model/
│           │   └── Task.java
│           │
│           ├── repository/
│           │   └── TaskRepository.java
│           │
│           ├── service/
│           │   └── TaskService.java
│           │
│           └── ui/
│               ├── cli/        (opcional)
│               │   └── Menu.java
│               │
│               └── fx/
│                   └── FxApp.java
│
└── target/   (gerado automaticamente pelo Maven)


---

## Como Executar o Projeto (JavaFX)

### Pré-requisitos

- Java 21 instalado
- Maven configurado no PATH (abra o link: "https://maven.apache.org/download.cgi" instale o: Binary zip archive	apache-maven-3.9.12-bin.zip), após isso, adicione o Maven ao PATH. 

# Para Windows: 
- abra o executar (Windows + R) e cole isso: "rundll32.exe sysdm.cpl,EditEnvironmentVariables", clique em PATH, clique em editar, clique em novo e coloque o caminho onde o maven e o bin está, por exemplo: "D:\Program Files\Downloads\maven\bin", depois é só dar ok e reiniciar a sua ferramenta de programação.

# Para Linux: 
- Abra o terminal, digite "echo $PATH" para ver uma variável específica, depois "nano ~/.bashrc" para editar essa variável, exemplo: " export MAVEN_HOME=/opt/maven " " export PATH=$PATH:$MAVEN_HOME/bin " depois para aplicar digite: " source ~/.bashrc ".



### Passos para rodar o programa:

# Para rodar com Interface Gráfica:
- digite no terminal da sua ferramenta de programação: " mvn clean javafx:run " (sem as aspas).

# Para rodar no terminal (Sem interface gráfica):
- No terminal, coloque o caminho onde o arquivo pom.xml está instalado, por exemplo: cd "D:\Ciência Da Computação\Java\Projetos\task-manager-java", após isso, digite no terminal: mvn exec:java '-Dexec.mainClass=ui.cli.CliMain'



### Persistência de Dados:
```bash
As tarefas são armazenadas no arquivo:
data/tasks.json
Os dados são carregados automaticamente ao iniciar o programa e salvos sempre que ocorre alguma alteração.

Objetivo do Projeto:

Consolidar fundamentos de Java
Praticar Programação Orientada a Objetos
Aplicar arquitetura em camadas
Trabalhar com arquivos JSON
Desenvolver interfaces gráficas com JavaFX

Possíveis Melhorias Futuras

Filtro de tarefas (concluídas / pendentes)
Edição de tarefas
Interface gráfica mais avançada (CSS no JavaFX)
Testes automatizados
Banco de dados (JPA / Hibernate)

Autor

Ryan Alves
Estudante de Ciência da Computação
Projeto desenvolvido para fins de aprendizado e portfólio profissional.
