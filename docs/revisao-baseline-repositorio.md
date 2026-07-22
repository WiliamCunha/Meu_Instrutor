# Revisão do Baseline do Repositório

**Versão:** 1.0
**Data:** 21/07/2026
**Propósito:** registrar a separação entre arquivos de produto e artefatos locais antes da continuidade do desenvolvimento.
**Responsável:** Wiliam Thiago Braz Da Cunha

## Classificação

| Categoria | Caminhos | Tratamento |
|---|---|---|
| Código e configuração do produto | `app/`, Gradle, manifesto e documentação | Manter para revisão e rastreamento por tarefa. |
| Dados de trabalho local do Kotlin | `.kotlin/` | Ignorar. |
| Saídas do mapeamento Graphify | `graphify-out/` | Ignorar e regenerar quando necessário. |
| Configuração local do OpenCode | `.opencode/` | Ignorar; não integra o build Android. |
| Configuração local do Android Studio | `.idea/` | Ignorar e remover somente do índice Git, preservando os arquivos locais. |

## Observações

- A remoção de `SeedDatabase.kt` permanece como mudança de produto pendente de revisão específica; não foi revertida ou descartada.
- As alterações de código existentes não foram consideradas aprovadas por esta classificação. Elas devem ser revisadas, testadas e associadas às tarefas correspondentes antes de commit.
- A próxima atividade é `REP-002`, com varredura de segredos, credenciais, keystores e dados pessoais reais antes de preparar arquivos para versionamento.
