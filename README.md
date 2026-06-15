# poo-desafio-ong

Núcleo (Core) de um sistema de gestão para ONG, escrito em Java, aplicando os três pilares da Programação Orientada a Objetos.

## Pilares demonstrados

- **Encapsulamento** — `MembroONG` com atributos privados, getters/setters e regra de negócio no `setDiasAtuacao` (rejeita valores negativos).
- **Herança** — `Voluntario` e `Doador` herdam (`extends`) de `MembroONG` e sobrescrevem (`@Override`) o método `exibirResumo()`.
- **Composição** — `ProjetoSocial` **tem-um** `Voluntario` como líder (relação TEM-UM, não É-UM).

## Estrutura

| Arquivo | Papel |
|---|---|
| `MembroONG.java` | Superclasse base (encapsulamento) |
| `Voluntario.java` | Subclasse com atributo `setor` |
| `Doador.java` | Subclasse com atributo `valorDoadoMensal` |
| `ProjetoSocial.java` | Composição: contém o líder `Voluntario` |
| `SistemaMain.java` | Classe de teste com `main` |

## Como executar

```bash
javac *.java
java SistemaMain
```

## Saída esperada

```
[ERRO] Dias de atuacao nao pode ser negativo. Valor ignorado: -10
--- Resumo dos membros ---
Voluntario: Jose Mauricio | Setor: Aulas | Dias de atuacao: 120
Doador: Maria Helena | Status: Doador Ativo | Valor mensal: R$ 150.00

=== Projeto iniciado ===
Projeto: Reforco Escolar Comunitario | Meta de impacto: 80 pessoas
Lider responsavel: Jose Mauricio (Setor: Aulas)
```
