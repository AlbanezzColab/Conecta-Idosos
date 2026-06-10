# Conecta Idosos

Projeto em Java (console) desenvolvido como trabalho de 1º semestre de Análise e Desenvolvimento de Sistemas.  
O objetivo é ajudar na integração e no bem-estar de pessoas idosas, oferecendo um catálogo de atividades/serviços e um cadastro de idosos para facilitar o acesso a essas atividades.

---

## Objetivo do sistema

O sistema permite:

- Cadastrar, listar, buscar, atualizar e excluir **atividades/serviços para idosos**  
  (associações, centros de beleza, eventos, entretenimento, biblioteca local etc.).
- Cadastrar, listar, buscar, atualizar e excluir **idosos**, com seus dados básicos e preferências.

Os dados são salvos em arquivos texto no formato CSV:

- `atividades.csv` – registra as atividades/serviços.
- `idosos.csv` – registra os idosos cadastrados.

Dessa forma, mesmo fechando o programa, as informações continuam gravadas.

---

## Tecnologias e conceitos utilizados

- Linguagem: **Java**
- Tipo de aplicação: **linha de comando** (sem interface gráfica)
- Conceitos de Algoritmos e Lógica de Programação (conforme apostila da Profª Lucília Ribeiro) [file:9]:
  - Estrutura sequencial: entrada, processamento e saída.
  - Estruturas condicionais: `if`, `else`, `switch`.
  - Estruturas de repetição: `while`.
  - Vetores/listas: uso de `ArrayList` para armazenar registros em memória.
  - Registros: classes `Atividade` e `Idoso` com vários campos (equivalente a “registro”).
  - Modularização: separação em pacotes `modelo`, `repositorio`, `servico`, `menu`.
  - Arquivos texto: leitura e escrita com `Scanner`, `File` e `Formatter`, como nos exemplos de `clientes.txt`. [file:1][file:3]

---

## Estrutura de pastas

```text
ConectaIdosos/
 ├─ README.md
 ├─ atividades.csv      (criado/atualizado automaticamente pelo sistema)
 ├─ idosos.csv          (criado/atualizado automaticamente pelo sistema)
 └─ src/
     └─ conectaidosos/
         ├─ Main.java
         ├─ menu/
         │   └─ MenuPrincipal.java
         ├─ modelo/
         │   ├─ Atividade.java
         │   └─ Idoso.java
         ├─ repositorio/
         │   ├─ AtividadeRepositorio.java
         │   └─ IdosoRepositorio.java
         └─ servico/
             ├─ AtividadeServico.java
             └─ IdosoServico.java
```

---

## Funcionalidades

### Atividades/Serviços

Cada atividade tem:

- ID (gerado automaticamente)
- Título
- Categoria (associação, centro de beleza, evento, entretenimento, biblioteca)
- Descrição
- Endereço
- Contato (telefone/e-mail)
- Tipo de acesso (presencial/online)
- Público-alvo

Operações disponíveis (CRUD):

- Cadastrar atividade/serviço
- Listar todas as atividades/serviços
- Buscar atividade por ID
- Atualizar atividade
- Excluir atividade

### Idosos

Cada idoso tem:

- ID (gerado automaticamente)
- Nome
- Idade
- Telefone
- Cidade
- Preferências de atividades (ex.: caminhada, leitura, dança)
- Observações de saúde

Operações disponíveis (CRUD):

- Cadastrar idoso
- Listar idosos
- Buscar idoso por ID
- Atualizar dados do idoso
- Excluir idoso

---

## Como compilar e executar no terminal (Windows)

### 1. Acessar a pasta `src`

No Prompt de Comando:

```bat
cd "C:\Users\Usuario\Documents\Faculdade\Algoritmos\AED\Conecta Idosos\ConectaIdosos\src"
```

(ajuste o caminho se seu diretório for diferente; as aspas são por causa do espaço em “Conecta Idosos”).

### 2. Compilar os arquivos `.java`

Ainda dentro de `src`, execute:

```bat
javac conectaidosos\Main.java conectaidosos\menu\MenuPrincipal.java conectaidosos\modelo\Atividade.java conectaidosos\modelo\Idoso.java conectaidosos\repositorio\AtividadeRepositorio.java conectaidosos\repositorio\IdosoRepositorio.java conectaidosos\servico\AtividadeServico.java conectaidosos\servico\IdosoServico.java
```

Se não aparecer nenhuma mensagem de erro, os `.class` foram gerados.

### 3. Executar o programa

Ainda em `src`:

```bat
java conectaidosos.Main
```

O menu principal será exibido no terminal, com opções de CRUD para atividades e idosos.

Os arquivos `atividades.csv` e `idosos.csv` serão criados automaticamente na pasta raiz `ConectaIdosos/` quando os primeiros registros forem salvos.

---

## Observações

- Não utilize `;` (ponto e vírgula) dentro de textos de título, descrição, nome etc., pois o formato CSV usa `;` como separador de campos.
- Se os arquivos `atividades.csv` ou `idosos.csv` forem apagados, o sistema continua funcionando, mas os dados anteriores são perdidos.
- O código foi escrito em estilo simples, adequado para 1º semestre, focando em lógica, estruturas básicas e uso de arquivos texto.ecutar) costuma dar mais erro em laboratório e o que você faria se o comando `java conectaidosos.Main` não rodasse de primeira?