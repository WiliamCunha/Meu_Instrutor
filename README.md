# Meu Instrutor

Aplicativo Android em desenvolvimento para apoiar a gestao do processo de formacao de condutores.

> Status: prototipo em desenvolvimento, nao homologado para producao e sem autorizacao para uso de dados pessoais reais.

## Escopo atual

O MVP previsto inclui autenticacao local, usuarios, clientes/alunos, instrutores, processos CNH, sessao, auditoria e exportacoes controladas. As capacidades existentes possuem status parcial enquanto os controles de seguranca, privacidade, migracao, autorizacao e testes obrigatorios permanecem abertos.

Consulte `docs/documentacao-funcional-original.md` para requisitos e status detalhado, e `docs/todo-desenvolvimento.md` para o backlog priorizado.

## Pre-requisitos

- JDK 17.
- Android Studio com Android SDK Platform 34 e Build Tools correspondentes.
- Dispositivo ou emulador Android para testes instrumentados, quando aplicavel.
- Acesso a internet na primeira execucao para resolucao das dependencias Gradle.

O projeto usa o Gradle Wrapper. Nao e necessario instalar Gradle globalmente.

## Configuracao

1. Abra o diretorio do projeto no Android Studio.
2. Configure o caminho do Android SDK em `local.properties`, que permanece fora do versionamento.
3. Aguarde a sincronizacao do Gradle.
4. Use apenas dados ficticios para desenvolvimento e testes.

Configuracao principal atual:

- `compileSdk` e `targetSdk`: 34.
- `minSdk`: 26.
- Kotlin: 2.1.0.
- Room: 2.6.1.
- UI: Jetpack Compose com Material 3.

## Build e testes

No Linux ou macOS:

```bash
./gradlew --no-daemon -Pkotlin.incremental=false compileDebugKotlin
./gradlew --no-daemon -Pkotlin.incremental=false testDebugUnitTest
./gradlew --no-daemon -Pkotlin.incremental=false lintDebug
```

No Windows PowerShell:

```powershell
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
.\gradlew.bat compileDebugKotlin --no-daemon '-Pkotlin.incremental=false' --console=plain
```

A automacao definida em `.github/workflows/android-ci.yml` executa compilacao, testes unitarios e lint em pull requests para `main`. Ela deve ser integrada por pull request antes de produzir verificacoes remotas.

## Arquitetura

A arquitetura alvo e:

```text
UI Compose -> ViewModel -> Casos de uso -> Contratos de repositorio -> Data -> Room/DataStore
```

- `ui`: telas Compose, navegacao, ViewModels e componentes visuais.
- `domain`: modelos, regras, casos de uso e contratos independentes de Android.
- `data`: Room, DAOs, entidades, DataStore e implementacoes de repositorio.
- `docs`: backlog, plano, auditoria, riscos e evidencias de governanca.

A refatoracao para essa separacao ainda esta em andamento. Entidades Room nao devem ser expostas diretamente pela UI quando divergirem do modelo de dominio.

## Seguranca e privacidade

- Nunca adicione senhas, tokens, chaves, keystores ou dados reais ao repositorio.
- Nao use dados pessoais reais no aplicativo.
- Os riscos P0 de credenciais, migracoes, backup, sessao e auditoria ainda bloqueiam qualquer uso real.
- Relate falhas de seguranca sem expor detalhes sensiveis em issues publicas; siga `docs/canais-de-comunicacao-e-suporte.md`.

## Contribuicao

Use branches curtas no formato `task/<ID>-<descricao-curta>`. Cada alteracao deve referenciar a tarefa do backlog, incluir testes e atualizar a documentacao aplicavel. As regras completas estao em `docs/politica-de-branches.md`.
