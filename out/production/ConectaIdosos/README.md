# Conecta Idosos

Sistema em Java (linha de comando) desenvolvido como projeto de 1º semestre de Análise e Desenvolvimento de Sistemas.  
O objetivo é ajudar na integração e bem-estar de pessoas idosas, oferecendo um catálogo de atividades e serviços, como associações, centros de beleza, eventos, entretenimento e conexão com bibliotecas locais (e-books e audiobooks).

## Objetivo do sistema

Permitir que idosos cadastrem, consultem, atualizem e excluam atividades e serviços pensados para seu público, de forma simples, utilizando o terminal.

Principais funcionalidades (CRUD):

- Cadastrar atividade/serviço
- Listar atividades/serviços cadastrados
- Buscar atividade por ID
- Atualizar atividade existente
- Excluir atividade

Os dados são persistidos em um arquivo texto (`atividades.csv`), funcionando como uma base de dados simples.

## Tecnologias e conceitos utilizados

- Linguagem: **Java**
- Tipo de aplicação: **console** (sem interface gráfica)
- Conceitos de Algoritmos e Lógica de Programação:
    - Estrutura sequencial (entrada, processamento e saída)
    - Estruturas condicionais (`if/else`, `switch`)
    - Estruturas de repetição (`while`)
    - Vetores/listas (uso de `ArrayList` para armazenar atividades em memória)
    - Registros (classe `Atividade` com vários atributos)
    - Modularização (separação em pacotes: `modelo`, `repositorio`, `servico`, `menu`)
    - Arquivos texto (`Scanner` + `Formatter`) para leitura/escrita em `atividades.csv` [file:1][file:3]

## Estrutura de pastas

```text
ConectaIdosos/
 ├─ README.md
 ├─ atividades.csv         
 └─ src/
     └─ conectaidosos/
         ├─ Main.java
         ├─ menu/
         │   └─ MenuPrincipal.java
         ├─ modelo/
         │   └─ Atividade.java
         ├─ repositorio/
         │   └─ AtividadeRepositorio.java
         └─ servico/
             └─ AtividadeServico.java
```

## Como compilar e executar (terminal)

Pré-requisitos:
- Java JDK instalado (versão 8 ou superior)
- Variável de ambiente `JAVA_HOME` configurada (opcional, mas ajuda)
- Comandos `javac` e `java` funcionando no terminal

### 1. Entrar na pasta do projeto

No terminal, vá até a pasta raiz do projeto:

```bash
cd ConectaIdosos
```

### 2. Compilar os arquivos Java

Entre na pasta `src` e compile tudo:

```bash
cd src
javac conectaidosos/Main.java conectaidosos/menu/MenuPrincipal.java conectaidosos/modelo/Atividade.java conectaidosos/repositorio/AtividadeRepositorio.java conectaidosos/servico/AtividadeServico.java
```

Se quiser compilar todo o pacote de uma vez (dependendo do terminal/SO):

```bash
javac conectaidosos/**/*.java
```

Isso vai gerar arquivos `.class` (bytecode) nas mesmas pastas.

### 3. Executar o programa

Ainda dentro da pasta `src`, execute o `main`:

```bash
java conectaidosos.Main
```

Se tudo estiver certo, aparecerá o menu:

```text
===== Conecta Idosos =====
1 - Cadastrar atividade/serviço
2 - Listar atividades/serviços
3 - Buscar atividade por ID
4 - Atualizar atividade
5 - Excluir atividade
0 - Sair
Escolha uma opção:
```

O arquivo `atividades.csv` será criado automaticamente na pasta raiz (`ConectaIdosos/`) na primeira vez que alguma atividade for gravada.

## Observações importantes

- Não use `;` dentro dos textos de título, descrição, etc., pois o arquivo é separado por `;` (formato CSV simples).
- Se apagar o arquivo `atividades.csv`, os dados serão perdidos, mas o sistema continuará funcionando (ele cria de novo quando salvar).
- O sistema foi pensado para ser simples, focando em praticar os conteúdos vistos em Algoritmos, Laboratório de Programação e Engenharia de Software no 1º semestre. [file:9]

---

Quer praticar um pouco: você consegue dizer qual etapa do README (compilar ou executar) costuma dar mais erro em laboratório e o que você faria se o comando `java conectaidosos.Main` não rodasse de primeira?