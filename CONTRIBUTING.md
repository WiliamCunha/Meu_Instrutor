# Contribuindo com Meu Instrutor

## Estado do projeto

O aplicativo e um prototipo em desenvolvimento. Nao use dados pessoais reais, credenciais reais, tokens, chaves, certificados ou keystores no codigo, testes, issues, pull requests ou commits.

Leia `AGENTS.md`, `docs/todo-desenvolvimento.md`, `docs/plano-de-desenvolvimento.md` e `docs/auditoria-tecnica.md` antes de iniciar uma tarefa.

## Escolha de tarefa

1. Selecione a proxima tarefa aberta conforme prioridade e dependencias do backlog.
2. Nao inicie escopo de aulas, frequencia, avaliacoes, backend ou integracoes antes dos gates aplicaveis.
3. Registre bloqueios que dependam de decisao de produto, instituicao, base legal ou acesso externo.
4. Mantenha uma alteracao coerente por branch e por pull request.

## Branches e commits

- Crie branches no formato `task/<ID>-<descricao-curta>` a partir de `main`.
- Inclua o ID da tarefa no commit, na pull request, nos testes e na evidencia documental.
- Nao envie commits diretamente para `main`.
- Nao misture refatoracoes amplas, novas funcionalidades e correcoes de seguranca sem relacao.

## Codigo

- Siga o estilo oficial do Kotlin e prefira `val`, imutabilidade e funcoes pequenas.
- Respeite o fluxo `UI -> ViewModel -> caso de uso -> repositorio -> data`.
- Nao exponha entidades Room diretamente na UI quando divergirem do dominio.
- Nao use `!!` para entradas recuperaveis, argumentos de navegacao ou estados de tela.
- Nao execute I/O na thread principal, nao use `GlobalScope` e preserve `CancellationException`.
- Aplique autorizacao nos casos de uso, nao apenas em telas ou rotas.
- Nunca introduza SHA-256 simples para novas senhas.

## Dados, seguranca e privacidade

- Alteracoes de schema exigem migration, schema exportado e teste de migracao.
- Operacoes criticas e seus eventos de auditoria devem ocorrer na mesma transacao.
- Nao registre senha, hash, token, sessao, CPF completo ou outro dado sensivel em logs.
- Antes de criar ou alterar dado pessoal, documente finalidade, necessidade, acesso, retencao e descarte.
- Exporte somente dados autorizados e use `FileProvider` restrito ao diretorio de exportacoes.

## Validacao local

Execute o conjunto aplicavel antes de abrir uma pull request:

```bash
./gradlew --no-daemon -Pkotlin.incremental=false compileDebugKotlin
./gradlew --no-daemon -Pkotlin.incremental=false testDebugUnitTest
./gradlew --no-daemon -Pkotlin.incremental=false lintDebug
```

Para alteracoes de seguranca, dados, sessao, navegacao ou UI, inclua testes proporcionais ao risco. Registre qualquer limitacao de ambiente ou falha de ferramenta na pull request.

## Pull requests

Inclua:

- ID da tarefa e objetivo da alteracao.
- Riscos de seguranca, privacidade, dados e acessibilidade avaliados.
- Testes executados e seus resultados.
- Alteracoes de schema, migration ou rollback, quando aplicavel.
- Atualizacoes de documentacao e evidencias no backlog.

A branch `main` exige revisao e o check `Build, Unit Tests and Lint`. A automacao deve estar presente na pull request para produzir esse check.
