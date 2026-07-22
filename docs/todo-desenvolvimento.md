# TODO mestre de desenvolvimento — App Meu Instrutor

**Versão:** 1.0
**Data-base:** 21/07/2026
**Origem:** `docs/plano-de-desenvolvimento.md` e `docs/auditoria-tecnica.md`
**Status do produto:** protótipo não homologado; não usar dados pessoais reais

## Como usar este TODO

- Marcar `[x]` somente quando o critério de conclusão e a evidência existirem.
- Executar os blocos na ordem apresentada; itens com `Depende de` não devem ser antecipados.
- Usar o ID da tarefa em branch, commit, PR, teste e matriz de rastreabilidade.
- Registrar responsável, data e link da evidência na tabela de acompanhamento.
- Reabrir a tarefa se uma regressão invalidar sua evidência.

### Legenda

- **P0:** bloqueia dados reais e qualquer release.
- **P1:** bloqueia homologação.
- **P2:** necessário para manutenção e qualidade.
- **P3:** expansão funcional.
- **Evidência:** artefato mínimo que comprova a conclusão.

## 0. Decisões iniciais e governança

- [x] **GOV-001 [P0]** Nomear responsável pelo produto. Evidência: `docs/registro-de-decisoes-iniciais.md`, decisão de 21/07/2026: Wiliam Thiago Braz Da Cunha.
- [x] **GOV-002 [P0]** Nomear responsável técnico pelo aplicativo. Evidência: `docs/registro-de-decisoes-iniciais.md`, decisão de 21/07/2026: Wiliam Thiago Braz Da Cunha.
- [x] **GOV-003 [P1]** Identificar controlador, operador e encarregado de dados, quando aplicável. Evidência: `docs/registro-de-decisoes-iniciais.md`, decisão registrada em 22/07/2026.
- [ ] **GOV-004 [P1]** Identificar o órgão/instituição-alvo e seus normativos específicos.
- [x] **GOV-005 [P0]** Aprovar formalmente a separação entre MVP e escopo ampliado. Evidência: `docs/registro-de-decisoes-iniciais.md`, decisão de 21/07/2026.
- [x] **GOV-006 [P0]** Proibir dados pessoais reais até o gate de segurança e privacidade. Evidência: `docs/registro-de-decisoes-iniciais.md`, decisão de 21/07/2026.
- [x] **GOV-007 [P1]** Criar registro de riscos com responsável, prazo e tratamento. Evidência: `docs/registro-de-riscos.md`, registro criado em 22/07/2026.
- [x] **GOV-008 [P1]** Definir processo de aceite de risco e autoridade aprovadora. Evidência: `docs/processo-de-aceite-de-riscos.md`, processo registrado em 22/07/2026.
- [x] **GOV-009 [P2]** Definir cadência de planejamento, revisão e retrospectiva. Evidência: `docs/cadencia-de-desenvolvimento.md`, cadência aprovada em 22/07/2026.
- [x] **GOV-010 [P2]** Definir canais de comunicação, suporte e escalonamento. Evidência: `docs/canais-de-comunicacao-e-suporte.md`, canais aprovados em 22/07/2026.
- [x] **GOV-011 [P1]** Criar matriz de rastreabilidade requisito → tarefa → código → teste → evidência. Evidência: `docs/matriz-de-rastreabilidade.md`, matriz inicial criada em 22/07/2026.
- [x] **GOV-012 [P1]** Revisar a documentação original e marcar cada afirmação como implementada, parcial ou planejada. Evidência: `docs/documentacao-funcional-original.md`, consolidada em 22/07/2026.

**Gate G0:** responsáveis definidos, escopo aprovado, riscos registrados e uso de dados reais bloqueado.

## 1. Baseline do repositório

- [x] **REP-001 [P0]** Revisar todas as alterações locais e separar trabalho válido de arquivos gerados. Evidência: `docs/revisao-baseline-repositorio.md`, revisão de 21/07/2026.
- [x] **REP-002 [P0]** Garantir que nenhum segredo, senha, token, keystore ou dado real esteja versionado. Evidência: `docs/revisao-segredos-baseline.md`, varredura de 21/07/2026.
- [x] **REP-003 [P1]** Atualizar `.gitignore` para Android Studio, Gradle, Kotlin, artefatos e segredos. Evidência: regras verificadas em `.gitignore` em 21/07/2026.
- [x] **REP-004 [P1]** Definir branch principal e política de branches curtas. Evidência: `docs/politica-de-branches.md`, branch local `main` definida em 22/07/2026.
- [x] **REP-005 [P1]** Exigir revisão e verificações automáticas antes de integração. Evidência: proteção de `main` configurada no GitHub em 22/07/2026; política em `docs/politica-de-branches.md`.
- [x] **REP-006 [P2]** Criar `README.md` com pré-requisitos, configuração, build, teste e arquitetura. Evidência: `README.md`, criado em 22/07/2026.
- [x] **REP-007 [P2]** Criar `CONTRIBUTING.md` com padrões de código e fluxo de contribuição. Evidência: `CONTRIBUTING.md`, criado em 22/07/2026.
- [x] **REP-008 [P2]** Criar `CHANGELOG.md` e convenção de versões. Evidência: `CHANGELOG.md`, criado em 22/07/2026.
- [x] **REP-009 [P2]** Registrar decisões relevantes em `docs/adr/`. Evidência: `docs/adr/ADR-001-separacao-mvp-e-escopo-ampliado.md`, criada em 22/07/2026.
- [x] **REP-010 [P1]** Criar tag/commit identificando o baseline auditado. Evidência: commit `0937a37` e tag local `baseline-auditado-20260722`, criados em 22/07/2026.

## 2. Identidade e configuração do aplicativo

- [ ] **APP-001 [P1]** Definir nome institucional definitivo.
- [ ] **APP-002 [P1]** Substituir `com.example.myapplication` por namespace próprio e estável.
- [ ] **APP-003 [P1]** Definir `applicationId` definitivo, sem reutilizar identificador de teste.
- [ ] **APP-004 [P1]** Ajustar packages, diretórios, manifestos e testes após a renomeação.
- [ ] **APP-005 [P2]** Definir ícone, nome exibido e identidade visual aprovada.
- [ ] **APP-006 [P1]** Criar build types `debug`, `staging` e `release`.
- [ ] **APP-007 [P1]** Impedir flags e dados de desenvolvimento no release.
- [ ] **APP-008 [P2]** Definir `versionCode` crescente e `versionName` semântico.
- [ ] **APP-009 [P1]** Atualizar `compileSdk` e `targetSdk` para requisitos vigentes.
- [ ] **APP-010 [P2]** Documentar `minSdk` e impacto sobre dispositivos suportados.

## 3. Build, dependências e automação

- [x] **BUILD-001 [P0]** Alinhar versão do KSP à versão do Kotlin. Evidência: KSP `2.1.0-1.0.29` compatível com Kotlin `2.1.0`; compilação concluída em 21/07/2026.
- [x] **BUILD-002 [P0]** Escolher uma única versão de Room para runtime, KTX e compiler. Evidência: Room `2.6.1` centralizado no catálogo; compilação concluída em 21/07/2026.
- [x] **BUILD-003 [P1]** Remover declarações duplicadas de Material 3. Evidência: dependência única via BOM/catálogo; compilação concluída em 21/07/2026.
- [x] **BUILD-004 [P1]** Centralizar versões no catálogo `libs.versions.toml`. Evidência: versões de Navigation, DataStore, Room e Lifecycle ViewModel movidas para o catálogo; compilação e testes unitários concluídos em 21/07/2026.
- [x] **BUILD-005 [P1]** Remover configuração legada do compiler Compose incompatível com Kotlin 2.x. Evidência: plugin Compose do Kotlin mantido e bloco `composeOptions` removido; compilação concluída em 21/07/2026.
- [ ] **BUILD-006 [P1]** Atualizar dependências obsoletas após avaliação de compatibilidade.
- [ ] **BUILD-007 [P1]** Configurar formatter Kotlin e checagem automática.
- [ ] **BUILD-008 [P1]** Configurar Android Lint como gate.
- [ ] **BUILD-009 [P2]** Configurar detekt ou ferramenta equivalente.
- [ ] **BUILD-010 [P1]** Criar pipeline: assemble, unit tests, lint e relatório.
- [ ] **BUILD-011 [P1]** Adicionar testes instrumentados em executor com emulador/dispositivo.
- [ ] **BUILD-012 [P2]** Configurar atualização controlada de dependências.
- [ ] **BUILD-013 [P1]** Gerar lista/SBOM de dependências.
- [ ] **BUILD-014 [P1]** Revisar licenças de bibliotecas.
- [ ] **BUILD-015 [P1]** Confirmar build reproduzível em ambiente limpo.

**Gate G1:** build limpo, dependências coerentes, CI obrigatório e identidade definitiva.

## 4. Credenciais e autenticação

- [ ] **SEC-001 [P0]** Escolher KDF: Argon2id, scrypt ou PBKDF2-HMAC-SHA-256.
- [ ] **SEC-002 [P0]** Definir salt aleatório individual, custo e formato versionado do hash.
- [ ] **SEC-003 [P0]** Implementar serviço de geração e verificação de credenciais.
- [ ] **SEC-004 [P0]** Usar comparação em tempo constante onde aplicável.
- [ ] **SEC-005 [P0]** Implementar migração do SHA-256 legado no próximo login válido.
- [ ] **SEC-006 [P0]** Impedir criação de novas credenciais no formato legado.
- [ ] **SEC-007 [P1]** Definir política de tamanho, bloqueio de senhas comuns e mensagens seguras.
- [ ] **SEC-008 [P1]** Evitar regras arbitrárias que reduzam usabilidade sem benefício real.
- [ ] **SEC-009 [P1]** Implementar limitação progressiva de tentativas.
- [ ] **SEC-010 [P1]** Registrar tentativa e resultado sem registrar a senha.
- [ ] **SEC-011 [P0]** Tornar a criação do primeiro administrador atômica.
- [ ] **SEC-012 [P0]** Definir mecanismo controlado de bootstrap administrativo.
- [ ] **SEC-013 [P1]** Definir recuperação/redefinição de credenciais.
- [ ] **SEC-014 [P1]** Impedir enumeração de contas em mensagens de autenticação.
- [ ] **SEC-015 [P1]** Criar testes de hash, migração, login, concorrência e bloqueio.

## 5. Sessão e autorização

- [ ] **AUTH-001 [P0]** Definir uma única fonte de verdade para sessão autenticada.
- [ ] **AUTH-002 [P0]** Fazer `usuarioLogado` validar ID, estado, perfil e expiração.
- [ ] **AUTH-003 [P0]** Tratar perfil persistido inválido sem crash e limpar sessão insegura.
- [ ] **AUTH-004 [P1]** Injetar relógio para testar expiração e renovação.
- [ ] **AUTH-005 [P1]** Definir timeout por risco/perfil e limite institucional.
- [ ] **AUTH-006 [P1]** Limpar sessão no logout, expiração e inconsistência.
- [ ] **AUTH-007 [P1]** Impedir restauração de sessão por backup.
- [ ] **AUTH-008 [P1]** Criar matriz recurso × ação × perfil.
- [ ] **AUTH-009 [P1]** Aprovar os perfis ADMIN, ATENDENTE, INSTRUTOR, USUÁRIO/ALUNO e AUDITOR.
- [ ] **AUTH-010 [P1]** Aplicar autorização nos casos de uso, não apenas na navegação.
- [ ] **AUTH-011 [P1]** Criar testes negativos para cada ação proibida.
- [ ] **AUTH-012 [P1]** Garantir que Auditor/Gestor seja somente leitura.
- [ ] **AUTH-013 [P2]** Avaliar autenticação institucional/GOV.BR antes do backend.

## 6. Banco de dados e migrações

- [ ] **DATA-001 [P0]** Remover `fallbackToDestructiveMigration()` do release.
- [ ] **DATA-002 [P0]** Ativar `exportSchema = true`.
- [ ] **DATA-003 [P0]** Versionar schemas Room no repositório.
- [ ] **DATA-004 [P0]** Documentar schema atual como ponto de partida.
- [ ] **DATA-005 [P0]** Implementar migração de todas as versões suportadas.
- [ ] **DATA-006 [P0]** Testar migrações com dados representativos.
- [ ] **DATA-007 [P0]** Adicionar foreign keys de processo para cliente e instrutor.
- [ ] **DATA-008 [P0]** Definir `RESTRICT`, `CASCADE`, `SET NULL` ou preservação por relação.
- [ ] **DATA-009 [P1]** Adicionar índices nas colunas de relacionamento e consulta.
- [ ] **DATA-010 [P1]** Definir invariantes e constraints de cada tabela.
- [ ] **DATA-011 [P1]** Criar modelo de inativação/exclusão lógica.
- [ ] **DATA-012 [P1]** Registrar data, ator e justificativa de inativação.
- [ ] **DATA-013 [P1]** Definir exclusão definitiva e retenção.
- [ ] **DATA-014 [P2]** Criar dicionário de dados.
- [ ] **DATA-015 [P2]** Criar diagrama entidade-relacionamento real.
- [ ] **DATA-016 [P1]** Criar teste de concorrência para CPF/e-mail únicos.
- [ ] **DATA-017 [P1]** Criar procedimento e teste de rollback.

## 7. Backup, armazenamento e compartilhamento

- [ ] **STORE-001 [P0]** Decidir se backup Android será desabilitado ou minimizado.
- [ ] **STORE-002 [P0]** Excluir banco, credenciais e `session_prefs` de cloud backup.
- [ ] **STORE-003 [P0]** Excluir sessão de device transfer quando aplicável.
- [ ] **STORE-004 [P1]** Testar backup/restauração em dispositivo ou emulador.
- [ ] **STORE-005 [P1]** Restringir FileProvider a `exports/`.
- [ ] **STORE-006 [P1]** Criar arquivos exportados somente sob demanda.
- [ ] **STORE-007 [P1]** Limpar exportações temporárias após prazo definido.
- [ ] **STORE-008 [P1]** Compartilhar URI com permissão temporária mínima.
- [ ] **STORE-009 [P1]** Impedir exportação de campos não necessários.
- [ ] **STORE-010 [P2]** Avaliar proteção adicional de dados locais conforme modelo de ameaça.

## 8. Auditoria confiável

- [ ] **AUD-001 [P0]** Definir esquema único de evento de auditoria.
- [ ] **AUD-002 [P0]** Incluir ator, ação, alvo, data/hora, resultado e contexto mínimo.
- [ ] **AUD-003 [P0]** Não registrar senha, hash, token ou conteúdo sensível desnecessário.
- [ ] **AUD-004 [P0]** Tornar mutação e auditoria uma única transação Room.
- [ ] **AUD-005 [P0]** Aplicar transação a usuário, cliente, instrutor e processo.
- [ ] **AUD-006 [P1]** Tornar auditoria append-only para perfis do aplicativo.
- [ ] **AUD-007 [P1]** Definir retenção e acesso à auditoria.
- [ ] **AUD-008 [P1]** Preservar contexto histórico sem depender apenas do registro vivo.
- [ ] **AUD-009 [P1]** Registrar autenticação, logout, negação e tentativa suspeita.
- [ ] **AUD-010 [P1]** Testar rollback quando inserção da auditoria falhar.
- [ ] **AUD-011 [P1]** Testar filtros, ordenação e isolamento por perfil.
- [ ] **AUD-012 [P2]** Avaliar assinatura/encadeamento de eventos se o risco institucional exigir.

**Gate G2:** credenciais, sessão, dados, backup e auditoria corrigidos; testes P0 passando. Somente após privacidade aprovada considerar dados controlados de homologação.

## 9. Refatoração de arquitetura

- [ ] **ARCH-001 [P1]** Criar modelos de domínio independentes de Room.
- [ ] **ARCH-002 [P1]** Criar interfaces de repositório no domínio.
- [ ] **ARCH-003 [P1]** Criar mapeadores Entity ↔ Domain.
- [ ] **ARCH-004 [P1]** Extrair caso de uso de autenticação.
- [ ] **ARCH-005 [P1]** Extrair casos de uso de usuário.
- [ ] **ARCH-006 [P1]** Extrair casos de uso de cliente/aluno.
- [ ] **ARCH-007 [P1]** Extrair casos de uso de instrutor.
- [ ] **ARCH-008 [P1]** Extrair casos de uso de processo CNH.
- [ ] **ARCH-009 [P1]** Extrair casos de uso de sessão e auditoria.
- [ ] **ARCH-010 [P1]** Centralizar composição/injeção de dependências.
- [ ] **ARCH-011 [P2]** Decidir e registrar ADR sobre Hilt ou injeção manual.
- [ ] **ARCH-012 [P1]** Injetar dispatchers, relógio e geradores testáveis.
- [ ] **ARCH-013 [P1]** Padronizar resultados e erros de domínio.
- [ ] **ARCH-014 [P1]** Preservar `CancellationException`.
- [ ] **ARCH-015 [P2]** Alinhar packages e caminhos físicos.
- [ ] **ARCH-016 [P2]** Remover package padrão e imports inconsistentes.
- [ ] **ARCH-017 [P2]** Remover conversores duplicados.
- [ ] **ARCH-018 [P2]** Atualizar APIs Compose obsoletas.

## 10. Estado, navegação e tratamento de erros

- [ ] **UI-001 [P1]** Definir `UiState` por fluxo: idle/loading/content/empty/error.
- [ ] **UI-002 [P1]** Definir eventos pontuais sem booleanos persistentes.
- [ ] **UI-003 [P1]** Remover exceções engolidas e registrar causa sem PII.
- [ ] **UI-004 [P1]** Exibir erro recuperável com ação apropriada.
- [ ] **UI-005 [P1]** Remover `!!` em navegação e edição recuperáveis.
- [ ] **UI-006 [P1]** Validar argumentos de rota e fornecer fallback.
- [ ] **UI-007 [P2]** Adotar navegação tipada.
- [ ] **UI-008 [P1]** Tratar registro removido durante edição.
- [ ] **UI-009 [P1]** Preservar estado em rotação e recriação do processo.
- [ ] **UI-010 [P2]** Padronizar mensagens, confirmações e snackbars.
- [ ] **UI-011 [P1]** Exigir confirmação para ação destrutiva.
- [ ] **UI-012 [P2]** Remover telas, rotas e código morto não planejados.

## 11. MVP — usuários, clientes e instrutores

- [ ] **MVP-001 [P1]** Especificar criação, edição, inativação e reativação de usuário.
- [ ] **MVP-002 [P1]** Impedir remoção acidental do último administrador válido.
- [ ] **MVP-003 [P1]** Implementar atualização segura de perfil.
- [ ] **MVP-004 [P1]** Homologar validação e normalização de nome, CPF, e-mail e telefone.
- [ ] **MVP-005 [P1]** Implementar CRUD/inativação de cliente/aluno.
- [ ] **MVP-006 [P1]** Implementar CRUD/inativação de instrutor.
- [ ] **MVP-007 [P1]** Impedir duplicidade entre cliente, instrutor e usuário conforme regra aprovada.
- [ ] **MVP-008 [P1]** Implementar pesquisa, filtro e ordenação.
- [ ] **MVP-009 [P2]** Avaliar paginação para conjuntos grandes.
- [ ] **MVP-010 [P1]** Implementar histórico consistente por entidade.
- [ ] **MVP-011 [P1]** Criar critérios Given/When/Then para todos os fluxos.
- [ ] **MVP-012 [P1]** Automatizar casos de sucesso, conflito, falha e autorização.

## 12. MVP — processo CNH

- [ ] **CNH-001 [P1]** Aprovar tipos, status, etapas e transições válidas.
- [ ] **CNH-002 [P1]** Definir pré-condições de cada transição.
- [ ] **CNH-003 [P1]** Definir perfis autorizados por transição.
- [ ] **CNH-004 [P1]** Registrar origem, destino, ator, instante e justificativa.
- [ ] **CNH-005 [P1]** Implementar criação transacional do processo.
- [ ] **CNH-006 [P1]** Implementar avanço, retorno, cancelamento e conclusão.
- [ ] **CNH-007 [P1]** Impedir processo com cliente/instrutor inválido ou inativo.
- [ ] **CNH-008 [P1]** Exibir linha do tempo reconciliada com a auditoria.
- [ ] **CNH-009 [P1]** Testar máquina de estados completa.
- [ ] **CNH-010 [P2]** Documentar diagrama de estados real.

## 13. Relatórios e exportações do MVP

- [ ] **REL-001 [P1]** Definir finalidade, público e campos de cada relatório.
- [ ] **REL-002 [P1]** Aplicar autorização antes da consulta e exportação.
- [ ] **REL-003 [P1]** Minimizar CPF, e-mail e telefone no resultado.
- [ ] **REL-004 [P1]** Corrigir CSV contra formula injection.
- [ ] **REL-005 [P1]** Validar PDF para volume, paginação e caracteres.
- [ ] **REL-006 [P1]** Registrar auditoria da exportação.
- [ ] **REL-007 [P1]** Limpar arquivo temporário.
- [ ] **REL-008 [P1]** Testar compartilhamento somente via FileProvider restrito.
- [ ] **REL-009 [P2]** Criar testes golden/estruturais quando viável.

## 14. Privacidade e LGPD

- [ ] **PRIV-001 [P0]** Inventariar todos os dados pessoais tratados.
- [ ] **PRIV-002 [P0]** Mapear coleta, armazenamento, uso, exportação e descarte.
- [ ] **PRIV-003 [P0]** Definir finalidade específica de cada dado.
- [ ] **PRIV-004 [P0]** Definir base legal com responsável competente.
- [ ] **PRIV-005 [P0]** Aplicar minimização e remover campos sem necessidade.
- [ ] **PRIV-006 [P1]** Definir retenção por entidade e evento.
- [ ] **PRIV-007 [P1]** Definir anonimização quando aplicável.
- [ ] **PRIV-008 [P1]** Criar processo de acesso e correção pelo titular.
- [ ] **PRIV-009 [P1]** Criar processo de exclusão e oposição quando aplicável.
- [ ] **PRIV-010 [P1]** Tratar dados que precisam ser retidos por obrigação legítima.
- [ ] **PRIV-011 [P1]** Elaborar política de privacidade aderente ao comportamento real.
- [ ] **PRIV-012 [P1]** Elaborar termos de uso.
- [ ] **PRIV-013 [P1]** Exibir política e termos dentro do aplicativo.
- [ ] **PRIV-014 [P1]** Publicar política em URL pública adequada para a loja.
- [ ] **PRIV-015 [P1]** Elaborar RIPD quando indicado.
- [ ] **PRIV-016 [P1]** Criar plano de resposta e comunicação de incidente.
- [ ] **PRIV-017 [P1]** Criar canal de contato de privacidade.
- [ ] **PRIV-018 [P1]** Revisar terceiros/SDKs e seus tratamentos.
- [ ] **PRIV-019 [P1]** Preparar declaração Data Safety consistente.
- [ ] **PRIV-020 [P1]** Obter validação formal do responsável competente.

## 15. Exclusão de conta e dados

- [ ] **DEL-001 [P1]** Definir diferença entre inativação, exclusão lógica e eliminação.
- [ ] **DEL-002 [P1]** Implementar solicitação de exclusão dentro do app.
- [ ] **DEL-003 [P1]** Criar recurso web externo para solicitação, se houver publicação na Play.
- [ ] **DEL-004 [P1]** Confirmar identidade antes da operação.
- [ ] **DEL-005 [P1]** Informar dados eliminados e dados legalmente retidos.
- [ ] **DEL-006 [P1]** Eliminar ou anonimizar dados associados conforme política.
- [ ] **DEL-007 [P1]** Preservar somente auditoria/retensão legitimamente necessária.
- [ ] **DEL-008 [P1]** Auditar a solicitação sem reter dados excessivos.
- [ ] **DEL-009 [P1]** Testar o fluxo completo e seus prazos.

**Gate G3:** MVP funcional, autorização aplicada, privacidade documentada e exclusão operacional.

## 16. Acessibilidade e experiência

- [ ] **A11Y-001 [P1]** Criar inventário de telas e checklist de acessibilidade.
- [ ] **A11Y-002 [P1]** Fornecer nome, papel, estado e ação para controles.
- [ ] **A11Y-003 [P1]** Adicionar descrições úteis a ícones não decorativos.
- [ ] **A11Y-004 [P1]** Remover descrição redundante de elementos decorativos.
- [ ] **A11Y-005 [P1]** Validar ordem de foco.
- [ ] **A11Y-006 [P1]** Não depender somente de cor.
- [ ] **A11Y-007 [P1]** Validar contraste.
- [ ] **A11Y-008 [P1]** Validar alvos de toque.
- [ ] **A11Y-009 [P1]** Validar fonte ampliada sem perda de ação.
- [ ] **A11Y-010 [P1]** Validar TalkBack nos fluxos críticos.
- [ ] **A11Y-011 [P1]** Validar teclado e foco quando aplicável.
- [ ] **A11Y-012 [P1]** Validar orientação e diferentes larguras.
- [ ] **A11Y-013 [P1]** Validar tema claro/escuro e contraste dinâmico.
- [ ] **A11Y-014 [P1]** Executar scanner automatizado e tratar achados.
- [ ] **A11Y-015 [P1]** Realizar teste com usuários representativos.
- [ ] **A11Y-016 [P1]** Produzir relatório e evidências.

## 17. Estratégia e automação de testes

- [ ] **TEST-001 [P1]** Substituir testes de template por testes relevantes.
- [ ] **TEST-002 [P1]** Criar fixtures sem dados pessoais reais.
- [ ] **TEST-003 [P1]** Testar validadores de CPF, e-mail e normalização.
- [ ] **TEST-004 [P1]** Testar casos de uso de autenticação e sessão.
- [ ] **TEST-005 [P1]** Testar matriz de autorização.
- [ ] **TEST-006 [P1]** Testar casos de uso de usuário, cliente e instrutor.
- [ ] **TEST-007 [P1]** Testar transições de processo CNH.
- [ ] **TEST-008 [P1]** Testar DAOs, constraints e concorrência.
- [ ] **TEST-009 [P0]** Testar migrações Room.
- [ ] **TEST-010 [P0]** Testar rollback da auditoria.
- [ ] **TEST-011 [P1]** Testar ViewModels e estados de erro/loading.
- [ ] **TEST-012 [P1]** Testar navegação e argumentos inválidos.
- [ ] **TEST-013 [P1]** Testar Compose nos fluxos críticos.
- [ ] **TEST-014 [P1]** Criar E2E de login → operação → auditoria → logout.
- [ ] **TEST-015 [P1]** Testar rotação e restauração de processo.
- [ ] **TEST-016 [P1]** Testar Android mínimo, intermediário e atual.
- [ ] **TEST-017 [P1]** Executar regressão em cada release candidate.
- [ ] **TEST-018 [P1]** Proibir teste instável na branch principal.
- [ ] **TEST-019 [P2]** Publicar relatórios de teste no pipeline.
- [ ] **TEST-020 [P1]** Adicionar teste de regressão para cada bug corrigido.

## 18. Desempenho, estabilidade e observabilidade

- [ ] **QUAL-001 [P1]** Medir inicialização e principais interações.
- [ ] **QUAL-002 [P1]** Detectar trabalho de banco no thread principal.
- [ ] **QUAL-003 [P1]** Testar listas com volume representativo.
- [ ] **QUAL-004 [P1]** Monitorar crash e ANR de forma compatível com privacidade.
- [ ] **QUAL-005 [P1]** Definir logging técnico centralizado sem PII.
- [ ] **QUAL-006 [P1]** Remover stack traces e mensagens internas da UI de release.
- [ ] **QUAL-007 [P2]** Definir limites aceitáveis de tempo e memória.
- [ ] **QUAL-008 [P1]** Testar baixo armazenamento, interrupção e retomada.
- [ ] **QUAL-009 [P2]** Criar painel/relatório de indicadores após homologação.

## 19. Expansão: turmas e aulas

- [ ] **CLASS-001 [P3]** Refinar atores, fluxos, exceções e critérios de aceite.
- [ ] **CLASS-002 [P3]** Modelar Turma, Aula e Matrícula.
- [ ] **CLASS-003 [P3]** Definir relacionamentos, índices e retenção.
- [ ] **CLASS-004 [P3]** Definir agenda, duração, conflito e cancelamento.
- [ ] **CLASS-005 [P3]** Impedir aula para instrutor inativo.
- [ ] **CLASS-006 [P3]** Implementar casos de uso e autorização.
- [ ] **CLASS-007 [P3]** Implementar telas adaptativas e acessíveis.
- [ ] **CLASS-008 [P3]** Auditar criação, edição, cancelamento e conclusão.
- [ ] **CLASS-009 [P3]** Criar testes unitários, integração e UI.

## 20. Expansão: frequência

- [ ] **FREQ-001 [P3]** Definir estados de presença, ausência e justificativa.
- [ ] **FREQ-002 [P3]** Impedir frequência sem matrícula e aula válidas.
- [ ] **FREQ-003 [P3]** Definir quem registra e quem corrige.
- [ ] **FREQ-004 [P3]** Exigir justificativa para correção quando aplicável.
- [ ] **FREQ-005 [P3]** Preservar histórico de correções.
- [ ] **FREQ-006 [P3]** Implementar consolidação por aluno/turma/período.
- [ ] **FREQ-007 [P3]** Criar testes de concorrência e consistência.

## 21. Expansão: avaliações e desempenho

- [ ] **EVAL-001 [P3]** Definir critérios, escalas, pesos e aprovadores.
- [ ] **EVAL-002 [P3]** Relacionar avaliação a aluno, aula, avaliador e data.
- [ ] **EVAL-003 [P3]** Impedir avaliação de aluno/instrutor inativo conforme regra.
- [ ] **EVAL-004 [P3]** Definir correção, recurso e histórico.
- [ ] **EVAL-005 [P3]** Implementar cálculo de desempenho no domínio.
- [ ] **EVAL-006 [P3]** Auditar publicação e alteração de resultado.
- [ ] **EVAL-007 [P3]** Criar relatórios mínimos e autorizados.
- [ ] **EVAL-008 [P3]** Criar testes de regras e arredondamentos.

## 22. Backend e integração institucional

- [ ] **API-001 [P3]** Confirmar necessidade do backend e autoridade dos dados.
- [ ] **API-002 [P3]** Definir identidade institucional e ciclo de tokens.
- [ ] **API-003 [P3]** Definir contrato OpenAPI e versionamento.
- [ ] **API-004 [P3]** Criar ambientes desenvolvimento, homologação e produção.
- [ ] **API-005 [P3]** Implementar autenticação e autorização no servidor.
- [ ] **API-006 [P3]** Aplicar TLS e gestão segura de segredos.
- [ ] **API-007 [P3]** Implementar validação, idempotência e rate limiting.
- [ ] **API-008 [P3]** Definir sincronização e conflitos offline.
- [ ] **API-009 [P3]** Evitar PII em logs e métricas.
- [ ] **API-010 [P3]** Configurar observabilidade e alertas.
- [ ] **API-011 [P3]** Definir backup, RPO, RTO e restauração.
- [ ] **API-012 [P3]** Testar recuperação de desastre.
- [ ] **API-013 [P3]** Executar testes de contrato e autorização negativa.
- [ ] **API-014 [P3]** Executar avaliação de segurança independente.
- [ ] **API-015 [P3]** Documentar SLA, suporte e responsáveis.

**Gate G4:** escopo ampliado homologado e, se houver backend, segurança e continuidade comprovadas.

## 23. Documentação final

- [ ] **DOC-001 [P1]** Manter visão e escopo compatíveis com o produto real.
- [ ] **DOC-002 [P1]** Numerar e versionar requisitos funcionais/não funcionais.
- [ ] **DOC-003 [P1]** Documentar regras e fluxos alternativos.
- [ ] **DOC-004 [P1]** Atualizar matriz de perfis e permissões.
- [ ] **DOC-005 [P2]** Criar diagramas C4/UML reais.
- [ ] **DOC-006 [P2]** Atualizar DER e dicionário de dados.
- [ ] **DOC-007 [P1]** Criar manual do usuário por perfil.
- [ ] **DOC-008 [P1]** Criar guia de administrador.
- [ ] **DOC-009 [P1]** Criar guia de build, release e rollback.
- [ ] **DOC-010 [P1]** Criar runbook de operação e incidentes.
- [ ] **DOC-011 [P1]** Criar plano e relatório de testes.
- [ ] **DOC-012 [P1]** Criar relatório de acessibilidade.
- [ ] **DOC-013 [P1]** Criar relatório de segurança e riscos residuais.
- [ ] **DOC-014 [P1]** Atualizar matriz de rastreabilidade com evidências.
- [x] **DOC-015 [P1]** Remover a afirmação “Pronto para Uso Institucional” até homologação. Evidência: `docs/doumentacao.txt`, status corrigido em 22/07/2026.

## 24. Preparação do release

- [ ] **RELSE-001 [P1]** Configurar assinatura fora do repositório.
- [ ] **RELSE-002 [P1]** Definir custódia, backup e rotação da chave.
- [ ] **RELSE-003 [P1]** Habilitar R8 e resource shrinking no release.
- [ ] **RELSE-004 [P1]** Validar regras ProGuard/R8 para Room, Compose e serialização.
- [ ] **RELSE-005 [P1]** Gerar Android App Bundle assinado.
- [ ] **RELSE-006 [P1]** Testar o artefato release, não apenas debug.
- [ ] **RELSE-007 [P1]** Inspecionar manifesto e conteúdo do bundle.
- [ ] **RELSE-008 [P1]** Confirmar ausência de debug, endpoints e segredos.
- [ ] **RELSE-009 [P1]** Executar regressão, segurança, privacidade e acessibilidade.
- [ ] **RELSE-010 [P1]** Validar migração e rollback no release candidate.
- [ ] **RELSE-011 [P1]** Produzir notas de versão.
- [ ] **RELSE-012 [P1]** Obter aceite de produto e QA.
- [ ] **RELSE-013 [P1]** Obter aceite de segurança/privacidade.
- [ ] **RELSE-014 [P1]** Obter homologação institucional.

## 25. Google Play ou distribuição institucional

- [ ] **PLAY-001 [P1]** Definir distribuição: interna, privada ou pública.
- [ ] **PLAY-002 [P1]** Verificar políticas vigentes na data de submissão.
- [ ] **PLAY-003 [P1]** Preencher Data Safety com informações comprováveis.
- [ ] **PLAY-004 [P1]** Informar URL da política de privacidade.
- [ ] **PLAY-005 [P1]** Informar URL externa de exclusão de conta, quando exigida.
- [ ] **PLAY-006 [P1]** Preparar descrição, capturas e classificação indicativa.
- [ ] **PLAY-007 [P1]** Configurar contato de suporte e privacidade.
- [ ] **PLAY-008 [P1]** Executar teste interno e fechado antes de produção.
- [ ] **PLAY-009 [P1]** Tratar relatório de pré-lançamento.
- [ ] **PLAY-010 [P1]** Planejar rollout gradual e critérios de interrupção.
- [ ] **PLAY-011 [P1]** Se federal, registrar o app na conta única GOV.BR.
- [ ] **PLAY-012 [P1]** Se outro órgão, cumprir processo próprio de publicação e identidade.

## 26. Gate final de produção

- [ ] **GO-001 [P0]** Nenhum achado P0 aberto.
- [ ] **GO-002 [P1]** Nenhum achado crítico/alto sem aceite formal válido.
- [ ] **GO-003 [P1]** Pipeline integral verde.
- [ ] **GO-004 [P1]** Build release assinado e reproduzível.
- [ ] **GO-005 [P1]** Migração, restauração e rollback testados.
- [ ] **GO-006 [P1]** Política de privacidade publicada e consistente.
- [ ] **GO-007 [P1]** Exclusão de conta/dados operacional.
- [ ] **GO-008 [P1]** Relatório de acessibilidade aprovado.
- [ ] **GO-009 [P1]** Relatório de testes e homologação aprovado.
- [ ] **GO-010 [P1]** Suporte, incidentes e responsáveis ativos.
- [ ] **GO-011 [P1]** Termo de aceite assinado pela autoridade competente.
- [ ] **GO-012 [P1]** Alterar status documental para “Pronto para Uso Institucional” somente agora.

## 27. Publicação e pós-release

- [ ] **OPS-001 [P1]** Realizar rollout gradual.
- [ ] **OPS-002 [P1]** Monitorar crashes, ANRs, autenticação e migração.
- [ ] **OPS-003 [P1]** Manter canal de suporte e triagem.
- [ ] **OPS-004 [P1]** Executar processo de incidentes e vulnerabilidades.
- [ ] **OPS-005 [P1]** Atualizar dependências e SDK em calendário definido.
- [ ] **OPS-006 [P1]** Revisar Data Safety e política a cada mudança de dados/SDK.
- [ ] **OPS-007 [P1]** Testar restauração e continuidade periodicamente.
- [ ] **OPS-008 [P1]** Revisar acessos e perfis periodicamente.
- [ ] **OPS-009 [P1]** Revisar retenção e executar descarte.
- [ ] **OPS-010 [P2]** Medir satisfação, abandono e chamados.
- [ ] **OPS-011 [P1]** Publicar correções com teste de regressão.
- [ ] **OPS-012 [P1]** Realizar auditoria técnica e de privacidade periódica.
- [ ] **OPS-013 [P2]** Atualizar documentação e diagramas a cada release.

## 28. Sequência recomendada de execução imediata

1. GOV-001 a GOV-012.
2. REP-001 a REP-010.
3. APP-001 a APP-010.
4. BUILD-001 a BUILD-015.
5. SEC-001 a SEC-015.
6. AUTH-001 a AUTH-013.
7. DATA-001 a DATA-017.
8. STORE-001 a STORE-010.
9. AUD-001 a AUD-012.
10. PRIV-001 a PRIV-006 em paralelo ao refinamento técnico, sem liberar dados reais.
11. ARCH-001 a UI-012.
12. MVP-001 a REL-009.
13. PRIV-007 a DEL-009.
14. A11Y-001 a QUAL-009.
15. Executar Gate G3 e homologar o MVP.
16. Somente então iniciar CLASS, FREQ e EVAL.
17. Iniciar API apenas após aprovação formal de necessidade e governança.
18. Concluir documentação, release, distribuição e Gate final.
19. Executar atividades contínuas de OPS.

## 29. Modelo de acompanhamento

| ID | Responsável | Estado | Início | Prazo | Dependências | Evidência/PR | Observação |
|---|---|---|---|---|---|---|---|
| GOV-004 | Wiliam Thiago Braz Da Cunha | Bloqueado | 22/07/2026 | — | — | `docs/registro-de-decisoes-iniciais.md` | Órgão/instituição-alvo e normativos específicos ainda não definidos. |
| GOV-007 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | GOV-001, GOV-002 | `docs/registro-de-riscos.md` | Prazos definidos por prioridade; não representam aceite de risco. |
| GOV-008 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | GOV-007 | `docs/processo-de-aceite-de-riscos.md` | Riscos P0 não podem ser aceitos para uso de dados reais, homologação ou release. |
| GOV-009 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | GOV-001, GOV-002 | `docs/cadencia-de-desenvolvimento.md` | Planejamento e revisão semanais; retrospectiva mensal. |
| GOV-010 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | GOV-001, GOV-002 | `docs/canais-de-comunicacao-e-suporte.md` | GitHub definido como canal oficial de desenvolvimento e suporte técnico. |
| GOV-011 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | GOV-001 a GOV-010 | `docs/matriz-de-rastreabilidade.md` | Matriz inicial cobre governança, baseline e build concluído. |
| GOV-012 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | GOV-011 | `docs/documentacao-funcional-original.md` | Escopo consolidado e requisitos classificados como parcial, planejado ou bloqueado. |
| REP-004 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | GOV-005 | `docs/politica-de-branches.md` | Branch local renomeada para `main`; configuracao remota permanece pendente. |
| REP-005 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | Configuração GitHub | `docs/politica-de-branches.md` | Repositório público e proteção de `main` aplicadas; automação aguarda inclusão em pull request. |
| REP-006 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | BUILD-001 a BUILD-005 | `README.md` | Guia criado com pre-requisitos, configuracao, build, testes e arquitetura. |
| REP-007 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | REP-004, REP-005 | `CONTRIBUTING.md` | Padroes de codigo, seguranca, validacao e pull requests documentados. |
| REP-008 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | REP-006 | `CHANGELOG.md` | Convencao de versoes e alteracoes pendentes de release documentadas. |
| REP-009 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | GOV-005, GOV-006 | `docs/adr/ADR-001-separacao-mvp-e-escopo-ampliado.md` | Decisao de limitar o desenvolvimento imediato ao MVP seguro. |
| REP-010 | Wiliam Thiago Braz Da Cunha | Concluído | 22/07/2026 | 22/07/2026 | REP-001, REP-002 | Commit `0937a37`, tag `baseline-auditado-20260722` | Baseline compilado com sucesso; integracao depende de pull request revisada. |
| Ex.: BUILD-001 | A definir | Não iniciado | — | — | GOV-005 | — | Alinhar KSP/Kotlin |

Estados permitidos: `Não iniciado`, `Pronto`, `Em andamento`, `Em revisão`, `Bloqueado`, `Concluído`.

## 30. Regra de encerramento

Este TODO não termina na publicação. O projeto somente permanece conforme se segurança, privacidade, acessibilidade, dependências, testes, documentação e operação forem mantidos durante todo o ciclo de vida.
