# 💰 JavaBank – Sistema Financeiro em Java

Um sistema financeiro simples em Java, desenvolvido como parte do projeto ágil utilizando Scrum.  
Permite realizar **login**, **depósitos**, **saques**, **extrato** e **controle de limite diário**, seguindo as regras de negócio definidas pelo guia do projeto.

---

## 👨‍💻 Autores                           
| Nome     | Perfil      | GitHub      |
|----------|---------------|-------------|
| Rodrigo  | [LinkedIn](www.linkedin.com/in/márcio-rodrigo-do-nascimento-364a65384)  | [Meu Baú](https://github.com/Rd-feriaza/)  |
| Erick    | [LinkedIn]()  | [Depósito]()  |
| Viviane  | [LinkedIn]()  | [Armário]()  |


---

## 🎯 Objetivo do Projeto
*O JavaBank simula operações bancárias básicas com foco em:*

- Validação de dados
- Regras de negócio claras
- Registro de operações
- Boas práticas de programação em Java
- Processo ágil (Scrum): cards, diagrama, documentação e apresentação

---

## 🏗️ Arquitetura do Sistema
*O projeto utiliza quatro classes principais:*

### **`Sistema`**
Controla:
- Login
- Menu principal
- Execução de depósito, saque e extrato

---

### **`Usuario`**
*Representa o usuário do sistema, contendo:*
- username
- senha
- conta (composição)

---

### **`Conta`**
*Armazena e gerencia:*
- saldo
- histórico de operações
- limite diário de saque
- regras de depósito e saque

---

### **`Operacao`**
*Registra:*
- tipo da operação (`DEPÓSITO` / `SAQUE`)
- valor
- data e hora da operação

---

### **`Main`**
- Contém o método `main()`  
- Responsável apenas por iniciar o sistema

---

## 🧪 Credenciais Padrão (para teste)
> **Usuário:** `admin`  
> **Senha:** `1234`

---

## 🧾 Funcionalidades
## ✔ Login

- Verifica usuário e senha

- Permite acesso ao menu principal

---

## ✔ Depósito

- Não aceita valores zerados ou negativos

- Valor é somado ao saldo

- Operação registrada no histórico

---

## ✔ Saque

- Bloqueado se saldo insuficiente

- Bloqueado se exceder limite diário

- Operação registrada no histórico


---

## ✔ Extrato

- Lista todas as operações realizadas (com data/hora)

- Mostra saldo atualizado

- Formato organizado e simples

---

## ✔ Sair

- Encerra o sistema com segurança

---

## 📏 Regras de Negócio
## `Depósito`

- Apenas valores positivos são aceitos

---

## `Saque`

- Não permite saldo negativo

- Não permite ultrapassar o limite diário (R$ 1000,00 por padrão)

---

## `Extrato`

- Todas as operações são registradas com data/hora

---

## 🧱 Diagrama de Classes (UML Simplificado)
#### Main ⮕ Sistema ⮕ Usuario ⮕ Conta ⮕ Operacao


| Classe    | Relação                 | Classe Relacionada |
|-----------|--------------------------|---------------------|
| **Main**      | inicializa               | **Sistema**             |
| **Sistema**   | usa                      | **Usuario**             |
| **Usuario**   | possui                   | **Conta**               |
| **Conta**     | contém várias operações  | **Operacao**            |



---

## ▶️ Como Executar

### **1. Compilar**
*Abra o terminal na pasta do projeto e rode:*

```sh
javac *.java

```

### **2. Executar**
*Digite no terminal:*

```sh
java main

