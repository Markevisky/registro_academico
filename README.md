# Sistema Acadêmico em Java

## Introdução
Sistema acadêmico desenvolvido em Java puro demonstrando conceitos de Programação Orientada a Objetos como herança, polimorfismo, classes abstratas e interfaces.

## Estrutura do projeto
```
src/
└── br/
    └── edu/
        └── sistema/
            ├── Pessoa.java      # Classe abstrata base
            ├── Aluno.java       # Herda de Pessoa
            ├── Professor.java   # Herda de Pessoa
            ├── Avaliacao.java   # Interface para sistema de notas
            ├── Curso.java       # Implementa Avaliacao
            └── Main.java        # Classe principal
```

## Classes e conceitos

### Classe Abstrata: Pessoa
- Atributos: nome, identidade, dataNascimento
- Método abstrato: imprimirInformacoes()
- Base para Aluno e Professor

### Classe Aluno (extends Pessoa)
- Atributos adicionais: matricula, cursoAtual
- Implementa imprimirInformacoes()

### Classe Professor (extends Pessoa)
- Atributos adicionais: departamento, area
- Implementa imprimirInformacoes()

### Interface Avaliacao
- registrarNota(String matriculaAluno, double nota)
- calcularMedia(String matriculaAluno)
- relatorioMedias()

### Classe Curso (implements Avaliacao)
- Gerencia alunos e notas
- Usa HashMap para armazenar notas por matrícula
- Implementa todos os métodos da interface Avaliacao

## Como executar
O projeto é compilado e executado com o seguinte comando:
```bash
javac -d bin src/br/edu/sistema/*.java ; java -cp bin br.edu.sistema.Main
(PowerShell)
javac -d bin src/br/edu/sistema/*.java && java -cp bin br.edu.sistema.Main  
(MacOS e Linux)
```

## Dependencias
- Java (GraalVM 21)
- Sem dependências externas
