# AGENTS.md — Diretrizes para desenvolvimento do Meu Instrutor

## 1. Propósito e fonte de verdade

Este repositório contém o aplicativo Android **Meu Instrutor**. O produto está em desenvolvimento e **não está homologado para produção**.

Antes de iniciar qualquer tarefa, consulte nesta ordem:

1. `docs/todo-desenvolvimento.md` — backlog operacional, prioridades, dependências e gates.
2. `docs/plano-de-desenvolvimento.md` — arquitetura, fases, escopo e critérios de aceite.
3. `docs/auditoria-tecnica.md` — riscos e correções já identificados.

Quando houver conflito, a segurança, a privacidade e os gates de liberação prevalecem. Nunca declare uma funcionalidade como pronta apenas porque ela consta na documentação; ela deve estar implementada, testada e evidenciada.

## 2. Regra de ouro

Trate o app como:

> **Protótipo em desenvolvimento — não homologado para produção e sem autorização para uso com dados pessoais reais.**

Não introduza dados pessoais reais, senhas reais, tokens, chaves, certificados, keystores ou dados institucionais no código, testes, commits, capturas de tela ou logs.

## 3. Como escolher e executar trabalho

1. Localize a próxima tarefa aberta no TODO respeitando prioridade e dependências.
2. Não inicie itens P1/P2/P3 que dependam de um P0 aberto.
3. Para cada alteração, relacione o ID da tarefa no branch, commit, pull request, testes e documentação.
4. Antes de alterar código, leia os arquivos afetados e preserve mudanças locais de outros autores.
5. Faça uma mudança pequena e coerente por vez; não misture refatoração ampla, funcionalidade e correção de segurança sem necessidade.
6. Atualize o TODO somente quando houver evidência verificável de conclusão.
7. Se a tarefa exigir decisão de negócio, base legal, política institucional, acesso externo ou homologação, pare e solicite direção ao responsável do produto.

## 4. Prioridades obrigatórias

Os itens P0 abaixo bloqueiam uso com dados reais e qualquer release:

- `SEC-001` a `SEC-015`: credenciais seguras, migração de hash e bootstrap administrativo.
- `AUTH-001` a `AUTH-003`: sessão consistente e tratamento seguro de perfil inválido.
- `DATA-001` a `DATA-008`: migrações Room, schemas e integridade referencial.
- `STORE-001` a `STORE-003`: proteção de backup e sessão.
- `AUD-001` a `AUD-005`: auditoria transacional e dados mínimos.
- `PRIV-001` a `PRIV-005`: inventário, finalidade, base legal e minimização.

Não adicionar aulas, frequência, avaliações, backend, integrações ou recursos “institucionais” antes de concluir as fases necessárias do MVP seguro.

## 5. Arquitetura esperada

Use o fluxo:

```text
UI Compose -> ViewModel -> Caso de uso -> Contrato de repositório -> Implementação data -> Room/DataStore/API
```

### Responsabilidades

- **UI:** renderiza estado, recebe interação e envia eventos. Não contém regra de negócio ou acesso a DAO.
- **ViewModel:** coordena casos de uso e expõe `UiState` imutável. Não implementa persistência nem regra de domínio complexa.
- **Domain:** modelos de domínio, políticas, validadores, casos de uso e interfaces. Não depende de Android, Room ou Compose.
- **Data:** entidades Room, DAOs, conversores, mapeadores, DataStore, API e implementações de repositório.
- **Core:** clock, dispatchers, resultados, logging seguro e serviços de credenciais via interfaces testáveis.

Não exponha entidades Room diretamente à UI quando elas não forem o modelo de domínio. Não centralize construção de dependências em várias telas; use uma única composição/injeção.

## 6. Regras de Kotlin e Compose

- Siga o estilo Kotlin oficial e prefira nomes em português consistentes com o domínio existente.
- Prefira `val`, imutabilidade, funções pequenas e tipos explícitos em fronteiras importantes.
- Não use `!!` em dados recuperáveis, argumentos de navegação ou estados de tela. Valide, exiba erro ou navegue para fallback.
- Não engula exceções. Preserve `CancellationException`; traduza falhas esperadas para erro de domínio/UI e registre causa técnica sem PII.
- Use `StateFlow` somente leitura para estado exposto e eventos próprios para ações de ocorrência única.
- Não faça I/O no thread principal.
- Não use `GlobalScope`, `runBlocking` em código de produção ou escopos sem ciclo de vida.
- Prefira navegação tipada e valide todos os argumentos de rota.
- Mantenha semântica, descrição de conteúdo, foco, contraste, alvo de toque e fontes ampliadas em toda tela nova ou alterada.

## 7. Segurança

### Credenciais

- É proibido criar ou manter novos hashes de senha com SHA-256 simples.
- Use apenas uma KDF adequada aprovada na tarefa `SEC-001`, com salt aleatório individual, parâmetros versionados e verificação segura.
- Nunca registre senha, hash, token, sessão ou CPF completo em logs.
- Não revele se um e-mail existe nas mensagens de autenticação.

### Autorização e sessão

- Ocultar uma rota ou botão não é autorização. A verificação deve acontecer no caso de uso e no backend, quando existir.
- A sessão deve validar identidade, perfil, estado de login e expiração.
- Valor de perfil inválido ou estado persistido corrompido não pode causar crash; limpe a sessão e retorne ao login.
- Toda ação crítica exige perfil autorizado e trilha de auditoria.

### Dados, backup e compartilhamento

- Não use `fallbackToDestructiveMigration()` em release.
- Toda alteração de schema exige migration, schema exportado e teste de migração.
- Preserve integridade com foreign keys, índices e política explícita de exclusão.
- Banco, credenciais e sessão não devem entrar em backup/restauração sem aprovação explícita de privacidade.
- Exporte arquivos apenas via `FileProvider` restrito ao diretório de exportação; limpe temporários e aplique privilégio mínimo.
- CSV deve ser protegido contra formula injection; relatórios devem minimizar dados pessoais.

### Auditoria

- Alteração crítica e evento de auditoria devem ocorrer na mesma transação Room.
- Auditoria deve registrar somente os dados necessários: ator, ação, alvo, instante, resultado e contexto mínimo.
- Eventos de auditoria são append-only para usuários do aplicativo.

## 8. Privacidade e LGPD

Antes de criar ou alterar qualquer campo de dado pessoal:

1. Identifique a finalidade.
2. Confirme necessidade e minimização.
3. Verifique base legal com o responsável competente.
4. Defina perfil de acesso, retenção, descarte e auditoria.
5. Atualize inventário de dados, política de privacidade e Data Safety quando aplicável.

Não implemente coleta em segundo plano, biometria, geolocalização, câmera, contatos, identificadores persistentes ou compartilhamento com terceiros sem decisão formal, avaliação de risco e documentação.

Se o app permitir criação de conta e for publicado na Google Play, mantenha caminho interno e recurso web externo para solicitação de exclusão de conta/dados, conforme as tarefas `DEL-*`.

## 9. Banco de dados

- DAOs devem conter acesso a dados; regras e autorização pertencem aos casos de uso.
- Toda operação que mude dados e gere auditoria deve usar transação.
- Nunca apague dado para “corrigir” teste ou schema sem autorização explícita e confirmação do alvo.
- Modelar inativação/exclusão lógica quando o histórico for exigido.
- Para novas entidades, definir: chave, relacionamentos, índices, constraints, retenção, migração, auditoria e testes antes da implementação.

## 10. Testes e validação

Uma tarefa não está concluída sem testes proporcionais ao risco:

- Regras e casos de uso: testes JVM unitários.
- Room, transactions, constraints e migrações: testes de integração.
- Fluxos Compose: testes de UI.
- Login, perfis, processo, exclusão e restauração: testes instrumentados/E2E.
- Mudança de schema: teste de migração obrigatório.
- Correção de defeito: teste de regressão obrigatório.

Execute, quando aplicável:

```powershell
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
.\gradlew.bat compileDebugKotlin --no-daemon '-Pkotlin.incremental=false' --console=plain
```

O cache incremental Kotlin já apresentou bloqueio de arquivos neste workspace. Se isso ocorrer, não apague diretórios de build ou cache sem confirmar o escopo e a segurança da operação. Registre o bloqueio e use compilação não incremental apenas como validação alternativa.

Antes de finalizar uma alteração, valide build, testes relevantes, lint, estado do Git e documentação correspondente.

## 11. Documentação e rastreabilidade

Mantenha estes documentos atualizados quando a mudança os afetar:

- `docs/todo-desenvolvimento.md`: status e evidência da tarefa.
- `docs/plano-de-desenvolvimento.md`: arquitetura, fase, escopo ou critérios alterados.
- `docs/auditoria-tecnica.md`: somente quando um achado for corrigido ou reavaliado com evidência.

Documentos novos devem ser Markdown em `docs/`, com título, data, versão, propósito e responsável quando conhecido.

Não declare “conforme LGPD”, “pronto para uso institucional”, “rastreabilidade completa”, “Clean Architecture concluída” ou funcionalidade não implementada sem evidência formal.

## 12. Release e homologação

Não crie release de produção enquanto qualquer gate P0/P1 aplicável estiver aberto.

Antes de release:

- Atualize `compileSdk`/`targetSdk` conforme requisito vigente.
- Gere e teste artefato release assinado, não apenas debug.
- Mantenha keystore e segredos fora do repositório.
- Valide R8/resource shrinking, migração, restauração e rollback.
- Execute regressão, segurança, privacidade e acessibilidade.
- Atualize Data Safety, política de privacidade, exclusão de conta, notas de versão e suporte.
- Obtenha aceite de produto, QA, segurança/privacidade e órgão competente.

O status “Pronto para Uso Institucional” somente é permitido após conclusão do Gate final de produção (`GO-*`).

## 13. Limites de ação para agentes

- Preserve alterações locais não relacionadas.
- Não execute comandos destrutivos, `git reset --hard`, exclusões recursivas ou alterações em massa sem autorização explícita.
- Não altere versão, schema, dados, política de backup ou credenciais sem testes e documentação.
- Não adicione dependência, SDK ou serviço externo sem avaliar licença, segurança, privacidade, necessidade e impacto no Data Safety.
- Não publique app, crie conta, envie dados, faça upload ou contacte terceiros sem autorização explícita.
- Quando houver dúvida entre rapidez e proteção de dados, escolha a solução segura e registre a pendência.

## 14. Definição de pronto

Uma alteração está pronta somente quando:

- Atende critérios de aceite e o ID da tarefa correspondente.
- Foi revisada e não introduz achado crítico/alto.
- Passa build, lint e testes relevantes.
- Possui teste de sucesso, falha e autorização quando aplicável.
- Preserva acessibilidade e não vaza dados em logs/exportações.
- Possui migration/rollback quando altera dados.
- Atualiza documentação, rastreabilidade e evidência.

Se qualquer condição não for atendida, a tarefa permanece em andamento ou bloqueada.
