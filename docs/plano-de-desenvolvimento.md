# Plano de desenvolvimento — App Meu Instrutor

**Versão:** 1.0
**Data-base:** 21/07/2026
**Situação inicial:** protótipo Android em desenvolvimento, não homologado para produção
**Documentos de entrada:** proposta funcional do sistema e `docs/auditoria-tecnica.md`

## 1. Objetivo do plano

Evoluir o projeto atual para um aplicativo Android confiável, seguro, testável e documentado, capaz de atender inicialmente à gestão do processo de formação de condutores e, em uma segunda etapa, ao escopo institucional ampliado de instrutores, alunos, aulas, frequência, avaliações, relatórios e auditoria.

O plano não considera uma funcionalidade concluída apenas porque está descrita. Cada entrega somente muda para **Concluída** quando código, testes, documentação e evidências satisfizerem seus critérios de aceite.

## 2. Princípios de execução

1. Segurança, privacidade e acessibilidade fazem parte da definição de pronto.
2. Requisitos devem ser rastreáveis até código, teste e evidência de homologação.
3. Regras de negócio ficam no domínio/casos de uso, não em telas ou DAOs.
4. Alterações críticas e auditoria devem ser atômicas.
5. Dados pessoais reais não serão usados antes da conclusão das correções críticas.
6. Entregas serão pequenas, reversíveis e validadas continuamente.
7. O escopo implementado deve ser descrito com precisão; capacidades futuras serão marcadas como planejadas.

## 3. Escopo por produto

### 3.1 MVP seguro — processo de formação/CNH

O MVP aproveitará o código já existente e incluirá:

- Autenticação local segura.
- Gestão de usuários e perfis.
- Gestão de clientes/alunos.
- Gestão de instrutores.
- Gestão do processo de CNH e suas etapas.
- Sessão com expiração.
- Auditoria transacional de autenticação e alterações críticas.
- Exportação controlada de relatórios de auditoria.
- Exclusão/inativação e retenção de dados conforme política definida.
- Política de privacidade, termos e solicitação de exclusão de conta.

### 3.2 Produto institucional ampliado

Após homologação do MVP:

- Cadastro de turmas e aulas.
- Vínculo entre instrutores, aulas e alunos.
- Frequência.
- Avaliações e desempenho.
- Situação funcional do instrutor e do aluno.
- Relatórios operacionais e gerenciais.
- Perfil Auditor/Gestor somente leitura.
- Integração remota institucional.
- Sincronização, operação offline e resolução de conflitos, se necessárias.
- Integração com login institucional ou GOV.BR, quando aplicável.

### 3.3 Fora de escopo até decisão formal

- Pagamentos.
- Geolocalização contínua.
- Biometria própria ou reconhecimento facial.
- Mensageria entre usuários.
- Inteligência artificial para avaliação.
- Compartilhamento com terceiros.

Qualquer inclusão exige análise de finalidade, segurança, privacidade, custo e base legal.

## 4. Papéis e responsabilidades

| Papel | Responsabilidades mínimas |
|---|---|
| Responsável do produto | Priorizar escopo, aprovar requisitos e aceitar entregas |
| Analista de negócio | Detalhar fluxos, regras, exceções e rastreabilidade |
| Desenvolvimento Android | Implementar UI, domínio, persistência e testes |
| Segurança/privacidade | Modelo de ameaça, controles, revisão LGPD e incidentes |
| UX/acessibilidade | Pesquisa, protótipos e validação inclusiva |
| QA | Estratégia, automação, regressão e evidências |
| Infraestrutura/backend | API, identidade, ambientes, observabilidade e continuidade |
| Encarregado/controlador | Bases legais, direitos, retenção e RIPD, quando aplicável |
| Homologador institucional | Validar normas específicas do órgão e autorizar produção |

Em equipe pequena uma pessoa pode acumular papéis, mas aprovações e evidências continuam necessárias.

## 5. Arquitetura-alvo

### 5.1 Camadas

```text
UI Compose
  -> ViewModel + UiState/UiEvent
    -> Casos de uso
      -> Interfaces de repositório (domain)
        -> Implementações (data)
          -> Room / DataStore / API
```

### 5.2 Responsabilidades

- **UI:** renderizar estado, coletar entrada e emitir ações; sem regra de negócio.
- **ViewModel:** coordenar casos de uso e expor estado imutável.
- **Domain:** entidades de domínio, políticas, casos de uso e contratos de repositório; sem dependência Android.
- **Data:** entidades Room, DAOs, mapeadores, repositórios, DataStore e clientes remotos.
- **Core:** relógio, geração de IDs, criptografia, logging, dispatchers e resultados compartilhados por interfaces testáveis.

### 5.3 Decisões obrigatórias

- Usar composição de dependências única; Hilt pode ser adotado, mas não é requisito.
- Adotar navegação tipada e argumentos validados.
- Representar estado com tipos explícitos, evitando booleanos de evento e `!!`.
- Usar `RoomDatabase.withTransaction` para operação crítica + auditoria.
- Não expor entidade Room diretamente à UI quando o domínio divergir do armazenamento.
- Injetar relógio para testes de sessão e auditoria.
- Preparar banco remoto somente após definir autoridade dos dados e conflitos.

## 6. Modelo funcional consolidado

### 6.1 Perfis propostos

| Perfil | Permissões propostas |
|---|---|
| Administrador | Usuários, configurações, instrutores, alunos/clientes, processos e auditoria |
| Atendente | Cadastro e atualização operacional conforme política |
| Instrutor | Consulta atribuída e operações instrucionais autorizadas |
| Aluno/Usuário | Consulta somente dos próprios dados e solicitações permitidas |
| Auditor/Gestor | Consulta de relatórios e auditorias, sem mutação operacional |

Será criada uma matriz completa `recurso × ação × perfil`. Ocultar uma tela não será considerado controle de autorização.

### 6.2 Entidades do MVP

- Usuário.
- Cliente/Aluno.
- Instrutor.
- Processo CNH.
- Configuração de sessão.
- Evento de auditoria.
- Solicitação de exclusão/retenção, caso necessária.

### 6.3 Entidades da expansão

- Turma.
- Aula.
- Matrícula/vínculo aluno-turma.
- Frequência.
- Avaliação.
- Resultado/desempenho.
- Anexo, apenas se houver necessidade comprovada.

### 6.4 Regras mínimas

- CPF e e-mail normalizados e únicos conforme política do sistema.
- Instrutor inativo não registra aula ou avaliação.
- Aluno inativo não recebe nova avaliação.
- Usuário comum só acessa os próprios dados.
- Mudança crítica gera evento de auditoria na mesma transação.
- Exclusão lógica é usada quando houver obrigação de preservar histórico.
- Exclusão definitiva atende política de retenção e direitos aplicáveis.
- Auditoria é append-only para usuários comuns e administrativos.
- Toda transição de processo possui origem, destino, responsável, data e justificativa quando exigida.

## 7. Roadmap de desenvolvimento

Os prazos são estimativas para uma equipe pequena com um desenvolvedor Android, apoio parcial de QA/UX e disponibilidade do responsável do produto. Devem ser recalibrados após refinamento.

### Fase 0 — Governança e baseline (1 semana)

**Objetivo:** criar uma base controlada antes de novas funcionalidades.

Entregas:

- Congelar e identificar a versão auditada.
- Resolver arquivos locais não versionados e definir estratégia de branches.
- Renomear `applicationId`, namespace e nome do projeto para identificador definitivo.
- Criar `README`, `CHANGELOG`, guia de contribuição e histórico documental.
- Definir ambientes `debug`, `staging` e `release`.
- Centralizar versões no catálogo e alinhar Kotlin/KSP/Room/Compose.
- Configurar formatação, lint Kotlin e análise estática.
- Criar pipeline com build, testes e lint.
- Criar matriz requisito–entrega–teste.

Critérios de saída:

- Build limpo e reproduzível em máquina nova/CI.
- Nenhuma dependência duplicada ou versão incompatível conhecida.
- Branch principal protegida por verificações automáticas.
- Documentação diferencia claramente implementado e planejado.

### Fase 1 — Segurança e dados críticos (2 a 3 semanas)

**Objetivo:** eliminar os riscos P0/P1 antes de ampliar o produto.

Entregas:

- Substituir SHA-256 por KDF adequada com salt e custo versionado.
- Planejar migração segura dos hashes existentes.
- Implementar comparação segura e política de senha.
- Definir bootstrap controlado do primeiro administrador.
- Corrigir validação e persistência da sessão.
- Remover migração destrutiva do release.
- Habilitar exportação e versionamento de schemas Room.
- Implementar e testar migrações.
- Definir backup: desabilitar ou excluir banco e sessão sensíveis.
- Restringir FileProvider ao diretório de exportações.
- Criar chaves estrangeiras, índices e política de exclusão.
- Agrupar mutações e auditorias em transações.
- Impedir alteração/exclusão comum de eventos de auditoria.
- Criar limitação progressiva de tentativas de autenticação.

Critérios de saída:

- Nenhuma senha nova usa SHA-256 simples.
- Migração preserva dados de uma versão suportada.
- Falha na auditoria reverte a operação crítica.
- Backup/restauração não reativa sessão nem expõe dados proibidos.
- Testes cobrem autenticação, migração, relacionamentos e rollback.

### Fase 2 — Refatoração arquitetural (2 a 3 semanas)

**Objetivo:** tornar regras testáveis e reduzir acoplamento.

Entregas:

- Criar interfaces de repositório no domínio.
- Extrair casos de uso de usuário, cliente, instrutor, processo e sessão.
- Criar mapeadores entre entidades Room e modelos de domínio.
- Centralizar a composição de dependências.
- Padronizar `UiState`, `UiEvent` e erros de domínio.
- Preservar `CancellationException` e registrar falhas sem dados pessoais.
- Remover casts não verificados, pacotes inconsistentes e conversores duplicados.
- Remover `!!` em fluxos recuperáveis.
- Atualizar APIs Compose obsoletas.

Critérios de saída:

- ViewModels não chamam DAOs nem contêm regras de persistência.
- Casos de uso principais executam em testes JVM.
- Estados de loading, sucesso, vazio e erro são explícitos.
- Nenhuma regra crítica depende exclusivamente da navegação.

### Fase 3 — Consolidação do MVP funcional (3 a 4 semanas)

**Objetivo:** finalizar corretamente as capacidades já iniciadas.

Entregas:

- CRUD/inativação de usuários, clientes e instrutores.
- Matriz de autorização aplicada aos casos de uso.
- Fluxo completo de processo CNH e transições válidas.
- Histórico consistente por cliente, instrutor e processo.
- Perfil Auditor/Gestor somente leitura.
- Pesquisa, ordenação, filtro e paginação quando necessárias.
- Exportação CSV/PDF com controle de acesso, minimização e limpeza do arquivo.
- Confirmações para ações destrutivas e mensagens recuperáveis.
- Tela de política de privacidade, termos e informações da versão.
- Fluxo de solicitação de exclusão de conta/dados.

Critérios de saída:

- Todos os requisitos do MVP têm critérios Given/When/Then e testes.
- Perfis não conseguem executar ações proibidas nem por chamada direta do caso de uso.
- Exportações não incluem campos além do necessário.
- Auditoria registra ator, ação, alvo, instante, resultado e origem autorizada.

### Fase 4 — Privacidade, acessibilidade e qualidade (2 a 3 semanas)

**Objetivo:** preparar homologação com evidências.

Entregas de privacidade:

- Inventário de dados e fluxo de tratamento.
- Finalidade e base legal por operação, validadas pelo responsável competente.
- Política de privacidade e termos de uso.
- Prazos de retenção e procedimentos de descarte.
- Processo de direitos do titular.
- RIPD quando indicado.
- Plano de resposta e comunicação de incidentes.
- Formulário Data Safety preparado e consistente com o app.

Entregas de acessibilidade/UX:

- Semântica e descrições para leitor de tela.
- Ordem de foco e navegação previsíveis.
- Contraste, tamanho de toque e fontes escaláveis.
- Suporte a orientação, telas compactas e grandes.
- Testes com TalkBack, teclado, fonte ampliada e tema claro/escuro.
- Pesquisa e teste de usabilidade com representantes dos perfis.

Entregas de qualidade:

- Testes unitários, integração Room, UI e instrumentados.
- Teste de rotação, restauração de estado e processo encerrado.
- Testes em versões Android mínima, intermediária e atual.
- Baseline de desempenho e ausência de ANR nos fluxos principais.

Critérios de saída:

- Política e comportamento real são consistentes.
- Nenhuma barreira crítica de acessibilidade conhecida.
- Zero falha crítica/alta aberta.
- Cenários críticos automatizados e relatório de homologação produzido.

### Fase 5 — Expansão: aulas, frequência e avaliações (4 a 6 semanas)

**Objetivo:** implementar o escopo presente na proposta, mas ausente no código.

Ordem recomendada:

1. Refinar regras e protótipos.
2. Modelar turma, aula, matrícula e situação.
3. Implementar cadastro e agenda de aulas.
4. Implementar frequência com justificativas e correções auditadas.
5. Implementar avaliações e desempenho.
6. Aplicar regras de instrutor/aluno ativo.
7. Criar relatórios operacionais.
8. Executar testes e homologação por perfil.

Critérios de saída:

- Não existe frequência sem vínculo válido com aula/aluno.
- Avaliação referencia aluno, aula, avaliador, critério e data.
- Correções preservam histórico.
- Instrutores e alunos inativos são bloqueados conforme regra.
- Relatórios reconciliam com os dados de origem.

### Fase 6 — Backend e integração institucional (6 a 10 semanas)

**Objetivo:** adicionar serviço remoto somente quando a necessidade e a governança estiverem definidas.

Pré-requisitos:

- Definição de autoridade dos dados.
- Contrato de API e modelo de identidade.
- Ambientes e responsáveis operacionais.
- Política de retenção, logs e continuidade.
- Análise de risco e aprovação institucional.

Entregas:

- API autenticada e autorizada no servidor.
- TLS e gestão segura de tokens.
- Autorização no backend para toda operação.
- Sincronização idempotente e estratégia de conflitos.
- Logs técnicos sem credenciais/PII indevida.
- Rate limiting, observabilidade e alertas.
- Backup, restauração e testes de desastre.
- Migração de conta local para identidade institucional, se aplicável.

Critérios de saída:

- Testes de contrato e autorização negativa passam.
- Restauração é testada, não apenas configurada.
- RPO, RTO, SLA e responsáveis estão documentados.
- Teste de segurança independente não possui achado crítico/alto aberto.

### Fase 7 — Release e homologação institucional (2 a 3 semanas)

**Objetivo:** produzir uma versão assinada, rastreável e aprovada.

Entregas:

- Atualizar `compileSdk` e `targetSdk` conforme requisito vigente da loja.
- Configurar assinatura fora do repositório.
- Habilitar e validar R8/resource shrinking para release.
- Gerar SBOM/lista de dependências e revisar licenças.
- Executar testes de regressão, segurança, privacidade e acessibilidade.
- Preencher Data Safety e publicar política de privacidade.
- Disponibilizar exclusão de conta interna e externa, quando aplicável.
- Preparar ficha da loja, suporte, notas de versão e canal de incidentes.
- Obter termos de aceite e homologação.
- Se aplicativo federal, cumprir o processo de registro na conta única GOV.BR.

Gate de produção:

- Build release assinado e reproduzível.
- Zero vulnerabilidade crítica/alta conhecida sem aceite formal de risco.
- Migração e rollback validados.
- Política de privacidade publicada e acessível no app.
- Aprovação de produto, QA, segurança/privacidade e órgão responsável.

## 8. Backlog priorizado

### P0 — Bloqueia uso com dados reais

- SEC-001: substituir hash de senha.
- DATA-001: remover migração destrutiva do release.
- DATA-002: versionar schemas e criar migrações.
- PRIV-001: corrigir backup de banco e sessão.
- AUD-001: tornar mutação e auditoria transacionais.
- DATA-003: estabelecer integridade referencial.
- AUTH-001: tornar bootstrap de administrador atômico e controlado.

### P1 — Bloqueia homologação

- AUTH-002: matriz de autorização no domínio.
- AUTH-003: endurecer sessão e tentativas de login.
- PRIV-002: inventário, finalidade, base legal e retenção.
- PRIV-003: política de privacidade e direitos do titular.
- PRIV-004: exclusão de conta e dados.
- TEST-001: suíte para regras e migrações.
- BUILD-001: alinhar versões e CI.
- ACCESS-001: auditoria de acessibilidade.
- DOC-001: rastreabilidade de requisitos.

### P2 — Necessário para qualidade sustentável

- ARCH-001: casos de uso e contratos de domínio.
- ARCH-002: composição única de dependências.
- UI-001: estado e eventos tipados.
- REL-001: exportações mínimas e seguras.
- OBS-001: logging e diagnóstico sem PII.
- PERF-001: baselines de inicialização e fluidez.
- DOC-002: diagramas reais e dicionário de dados.

### P3 — Evolução do produto

- CLASS-001: turmas e aulas.
- FREQ-001: frequência.
- EVAL-001: avaliações e desempenho.
- REPORT-001: relatórios gerenciais.
- API-001: backend institucional.
- SYNC-001: sincronização offline, se necessária.

## 9. Estratégia de testes

### 9.1 Pirâmide mínima

- **Unitários:** validadores, casos de uso, políticas de perfil, sessão e transições.
- **Integração:** DAOs, transações, constraints, migrações e repositórios.
- **UI Compose:** estados, validações, navegação e acessibilidade semântica.
- **Instrumentados/E2E:** login, cadastro, processo, auditoria, exclusão e restauração.
- **Não funcionais:** segurança, desempenho, acessibilidade, backup e recuperação.

### 9.2 Casos críticos obrigatórios

- Senha correta/incorreta, hash legado e bloqueio progressivo.
- Primeiro administrador concorrente.
- Sessão expirada, inválida, renovada e restaurada.
- Acesso negado para cada perfil.
- Duplicidade concorrente de CPF/e-mail.
- Rollback quando auditoria falha.
- Migração com dados representativos.
- Exclusão lógica, definitiva e retenção.
- Argumento de rota ausente ou registro removido.
- Exportação e compartilhamento apenas por usuário autorizado.

### 9.3 Metas

- 100% dos casos de uso críticos com cenários de sucesso e falha.
- Cobertura de linhas é indicador auxiliar, não critério isolado.
- Zero teste instável aceito na branch principal.
- Toda correção de defeito recebe teste de regressão.

## 10. Segurança e privacidade por desenho

### 10.1 Modelo de ameaça

Avaliar pelo menos:

- Perda/roubo do dispositivo.
- Extração do banco e backup.
- Tentativa de adivinhar senhas.
- Usuário autenticado excedendo privilégios.
- Manipulação de dados locais.
- Exportação indevida de relatório.
- Registro de dados pessoais em logs.
- Aplicativo modificado ou dispositivo comprometido.
- Interceptação e repetição de requisições quando houver backend.

### 10.2 Controles mínimos

- KDF de senha adequada ou identidade remota institucional.
- Privilégio mínimo e autorização em cada operação.
- Dados mínimos e retenção definida.
- Auditoria imutável e transacional.
- Segredos fora do código/repositório.
- TLS e tokens de curta duração no backend.
- Proteção de backup e compartilhamento.
- Atualização periódica de dependências.
- Processo de vulnerabilidade e incidentes.

### 10.3 Artefatos de privacidade

- Inventário de dados.
- Mapa de fluxo.
- Matriz finalidade × dado × perfil × retenção × base legal.
- Política de privacidade.
- Termos de uso.
- Procedimento de direitos do titular.
- RIPD, quando aplicável.
- Registro de decisões e aceite de riscos.

## 11. Acessibilidade e UX

### Critérios mínimos por tela

- Todos os controles têm nome, função, estado e ação compreensíveis.
- Conteúdo não depende somente de cor.
- Contraste e tamanho de toque são verificados.
- Texto suporta ampliação sem truncar ações críticas.
- Ordem de foco acompanha a ordem visual/lógica.
- Erros informam campo, causa e correção.
- Fluxo funciona com TalkBack e teclado quando aplicável.
- Layout suporta diferentes larguras e orientação.

### Evidências

- Checklist por tela.
- Resultado de scanner automatizado.
- Gravação ou ata de testes assistivos.
- Relatório de teste com usuários.
- Registro das exceções aprovadas.

## 12. Documentação obrigatória

### Produto e negócio

- Visão e escopo versionados.
- Catálogo de requisitos funcionais e não funcionais.
- Regras de negócio e critérios Given/When/Then.
- Matriz de perfis e permissões.
- Manual do usuário compatível com a versão entregue.

### Técnica

- README de configuração e execução.
- Decisões arquiteturais (ADRs).
- Diagramas C4/UML reais e atualizados.
- Modelo entidade-relacionamento e dicionário de dados.
- Contratos de API.
- Guia de build, release, migração e rollback.
- Runbook de operação e incidentes.

### Qualidade e conformidade

- Plano e relatório de testes.
- Matriz requisito → implementação → teste → evidência.
- Relatório de acessibilidade.
- Inventário de dados e documentos de privacidade.
- Modelo de ameaça e relatório de segurança.
- Registro de riscos e aceitações formais.
- Termo de homologação e notas de versão.

## 13. Definition of Ready

Uma história pode entrar em desenvolvimento quando:

- Objetivo e usuário beneficiado estão claros.
- Regras, entradas, saídas e exceções foram descritas.
- Critérios de aceite são testáveis.
- Impactos em dados, segurança, privacidade e acessibilidade foram avaliados.
- Dependências e desenho de UI estão disponíveis.
- Estratégia de teste foi definida.

## 14. Definition of Done

Uma entrega somente está pronta quando:

- Código revisado e integrado.
- Build, lint e testes passam.
- Casos de sucesso, erro e autorização estão cobertos.
- Sem achado crítico/alto novo.
- Acessibilidade verificada.
- Migração e rollback cobertos quando houver alteração de dados.
- Documentação e matriz de rastreabilidade atualizadas.
- Telemetria/logs não expõem dados pessoais.
- Critérios de aceite foram homologados.

## 15. Estratégia de branches e releases

- Branch principal sempre liberável e protegida.
- Branch curta por entrega/correção.
- Pull request com revisão e verificações automáticas.
- Versões seguindo `MAJOR.MINOR.PATCH` após estabilização do produto.
- Versionamento interno Android sempre crescente.
- Release notes relacionando requisitos, correções, migrações e riscos.
- Tags assinadas e artefatos reproduzíveis quando possível.
- Segredos, keystores e credenciais nunca versionados.

## 16. Indicadores

### Qualidade

- Taxa de sucesso do pipeline.
- Defeitos por release e reincidência.
- Tempo para corrigir vulnerabilidades.
- Testes instáveis.
- Crash-free users/sessions quando houver telemetria consentida.
- ANRs e tempo dos principais fluxos.

### Produto

- Conclusão de tarefas por perfil.
- Abandono por etapa.
- Erros de validação recorrentes.
- Satisfação e chamados de suporte.

### Conformidade

- Requisitos com rastreabilidade completa.
- Telas validadas em acessibilidade.
- Solicitações de titulares atendidas no prazo definido.
- Riscos críticos/altos abertos.
- Testes de restauração e incidentes realizados.

## 17. Riscos do projeto

| Risco | Probabilidade | Impacto | Resposta |
|---|---:|---:|---|
| Escopo documental maior que a capacidade da equipe | Alta | Alto | Separar MVP e expansão; priorização formal |
| Uso precoce de dados pessoais reais | Média | Crítico | Proibir até conclusão da Fase 1 e aprovação de privacidade |
| Perda de dados em alteração de schema | Alta | Crítico | Migrações versionadas, backup controlado e testes |
| Auditoria inconsistente | Alta | Alto | Transações e trilha append-only |
| Autorização apenas na UI | Média | Alto | Aplicar política nos casos de uso/backend |
| Dependência de uma única pessoa | Alta | Alto | Documentação, revisão e automação |
| Backend iniciado sem governança | Média | Alto | Gate formal antes da Fase 6 |
| Declarações institucionais sem evidência | Alta | Alto | Revisão documental e homologação formal |

## 18. Cronograma indicativo

| Marco | Fases | Duração estimada acumulada |
|---|---|---:|
| Baseline confiável | 0 | 1 semana |
| Segurança crítica resolvida | 0–1 | 3–4 semanas |
| Arquitetura testável | 0–2 | 5–7 semanas |
| MVP funcional | 0–3 | 8–11 semanas |
| MVP candidato à homologação | 0–4 | 10–14 semanas |
| Escopo instrucional ampliado | 0–5 | 14–20 semanas |
| Integração institucional | 0–6 | 20–30 semanas |
| Release homologado | 0–7 | 22–33 semanas |

As estimativas não substituem refinamento. Integração com órgão público, parecer de privacidade e disponibilidade de homologadores podem ampliar o prazo.

## 19. Primeiras duas iterações

### Iteração 1

- Corrigir catálogo e versões Kotlin/KSP/Room/Compose.
- Configurar CI com compilação, lint e testes.
- Definir identificador definitivo do aplicativo.
- Criar matriz de requisitos e marcar funcionalidades não implementadas.
- Projetar KDF e migração de credenciais.
- Projetar schemas e migrações Room.
- Definir política de backup e retenção inicial.

### Iteração 2

- Implementar credenciais seguras.
- Implementar migração Room e testes.
- Implementar transação de cliente + auditoria como padrão.
- Replicar padrão para instrutor, processo e usuário.
- Corrigir sessão e bootstrap administrativo.
- Criar primeiros testes de autorização e rollback.
- Atualizar documentação com evidências reais.

## 20. Decisão de liberação

Até a conclusão das Fases 1 a 4, a identificação oficial do produto deve permanecer:

> **Protótipo em desenvolvimento — não homologado para produção e sem autorização para uso com dados pessoais reais.**

O status “Pronto para Uso Institucional” somente poderá ser usado após o gate da Fase 7 e aprovação explícita do órgão responsável.
