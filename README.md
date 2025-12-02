# 🎬 CRUD de Filmes em Java (Console)

Projeto desenvolvido para aplicar conceitos de Programação Orientada a Objetos e boas práticas de arquitetura.  
O sistema realiza operações CRUD (Criar, Ler, Atualizar, Deletar) de **filmes**, usando Java e interação via console.

---

## 📁 Estrutura do Projeto

O projeto segue o padrão solicitado:

src/
└── main/
└── java/
├── model/
│ └── Filme.java
├── repository/
│ └── FilmeRepository.java
├── service/
│ └── FilmeService.java
└── app/
└── Main.java


### ✔ model
Define a entidade `Filme`.

### ✔ repository
Gerencia os dados em memória e implementa o CRUD.

### ✔ service
Aplica validações e regras de negócio.

### ✔ app
Realiza a interação com o usuário via console.

---

## 🔧 Funcionalidades

- ➕ **Cadastrar filme**
- 📄 **Listar filmes**
- ✏️ **Atualizar filme**
- 🗑️ **Excluir filme**
- 🔢 ID auto-incrementado
- ✔️ Validação de entrada (título, gênero, ano ≥ 1888)

---

## ▶️ Como Compilar e Executar

### Compilar (Windows)
```cmd
mkdir out
javac -d out src\main\java\model\*.java src\main\java\repository\*.java src\main\java\service\*.java src\main\java\app\*.java
Executar
cmd
Copiar código
java -cp out app.Main
🖥️ Exemplo de Execução
markdown
Copiar código
=== GERENCIADOR DE FILMES ===
1. Cadastrar filme
2. Listar filmes
3. Atualizar filme
4. Excluir filme
5. Sair

Escolha: 1
Título: Matrix
Gênero: Ficção Científica
Ano: 1999
Filme criado: Filme{id=1, titulo='Matrix', genero='Ficção Científica', ano=1999}
🧱 Tecnologias Utilizadas
Java 11+

POO

Arquitetura em camadas

Console (Scanner)

👤 Autor
Luis Otavio Silva Monteiro Franco
Ciencias da computação / 2 Periodo 