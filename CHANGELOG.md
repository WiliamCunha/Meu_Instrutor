# Changelog

Todas as alteracoes relevantes do Meu Instrutor serao registradas neste arquivo.

O aplicativo permanece um prototipo em desenvolvimento, sem homologacao e sem autorizacao para dados pessoais reais. Nenhuma secao deste arquivo representa release de producao.

## Convencao de versoes

As versoes publicas seguirao `MAJOR.MINOR.PATCH` apos a estabilizacao do produto:

- `MAJOR`: mudanca incompativel ou nova linha de produto.
- `MINOR`: funcionalidade compativel aprovada para o produto.
- `PATCH`: correcao compativel de defeito ou seguranca.

O `versionCode` Android e sempre crescente e independente do `versionName`. Alteracoes de schema, migracoes, riscos, requisitos e testes devem ser relacionadas na secao correspondente.

## [Unreleased]

### Added

- Documentacao de governanca, riscos, aceite de riscos, cadencia, canais de suporte e rastreabilidade.
- README e guia de contribuicao.
- Automacao Android CI para compilacao, testes unitarios e lint, pendente de integracao por pull request.

### Changed

- Branch principal local e remota definida como `main`.
- Protecao de `main` configurada com revisao obrigatoria e check `Build, Unit Tests and Lint`.
- Escopo funcional consolidado e capacidades classificadas como parciais, planejadas ou bloqueadas.

### Security

- Documentado bloqueio de dados pessoais reais enquanto riscos P0 e gates de seguranca e privacidade estiverem abertos.
- Corrigida declaracao documental indevida de uso institucional.

## Baseline inicial

- Kotlin, KSP, Room e Material 3 foram alinhados conforme as evidencias de `BUILD-001` a `BUILD-005`.
- O codigo existente continua sob revisao e nao representa aceite funcional, de seguranca ou de privacidade.
