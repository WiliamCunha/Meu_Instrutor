# Registro de Riscos - Meu Instrutor

**Versao:** 1.0
**Data:** 22/07/2026
**Proposito:** registrar os riscos tecnicos identificados, seus tratamentos, responsavel e prazo.
**Responsavel:** Wiliam Thiago Braz Da Cunha

## Criterio de prazo

- Riscos P0: tratamento concluido em ate 7 dias, ate 29/07/2026.
- Riscos P1: tratamento concluido em ate 21 dias, ate 12/08/2026.
- Riscos P2: tratamento concluido em ate 35 dias, ate 26/08/2026.
- Riscos P3: tratamento planejado ou reavaliado ate 18/09/2026.

Os prazos nao autorizam uso de dados pessoais reais nem representam aceite de risco. Qualquer alteracao de prazo exige o processo definido em `GOV-008`.

## Riscos Abertos

| ID | Risco | Prioridade | Tratamento | Responsavel | Prazo | Estado |
|---|---|---|---|---|---|---|
| RSK-001 | Hash de senha inadequado | P0 | Implementar KDF, salt individual, comparacao segura e migracao do formato legado. | Wiliam Thiago Braz Da Cunha | 29/07/2026 | Aberto |
| RSK-002 | Migracao destrutiva do banco | P0 | Remover fallback no release, exportar schemas e implementar testes de migracao. | Wiliam Thiago Braz Da Cunha | 29/07/2026 | Aberto |
| RSK-003 | Backup inclui dados pessoais e sessao | P1 | Desabilitar ou restringir backup e testar restauracao. | Wiliam Thiago Braz Da Cunha | 12/08/2026 | Aberto |
| RSK-004 | Mutacoes e auditoria nao sao atomicas | P1 | Executar mutacao e auditoria na mesma transacao Room e testar rollback. | Wiliam Thiago Braz Da Cunha | 12/08/2026 | Aberto |
| RSK-005 | Integridade referencial insuficiente | P1 | Adicionar foreign keys, indices, politicas de exclusao e testes de constraints. | Wiliam Thiago Braz Da Cunha | 12/08/2026 | Aberto |
| RSK-006 | Corrida na criacao do primeiro administrador | P1 | Definir bootstrap e tornar a decisao e insercao atomicas. | Wiliam Thiago Braz Da Cunha | 12/08/2026 | Aberto |
| RSK-007 | Dependencias e versoes inconsistentes residuais | P2 | Configurar formatter, lint, CI, SBOM, revisao de licencas e atualizacao controlada. | Wiliam Thiago Braz Da Cunha | 26/08/2026 | Aberto |
| RSK-008 | Sessao persistida nao validada de forma robusta | P2 | Validar estado, perfil, expiracao e limpar sessoes invalidas. | Wiliam Thiago Braz Da Cunha | 26/08/2026 | Aberto |
| RSK-009 | Falhas assincronas e estados de UI inconsistentes | P2 | Padronizar estados e erros, preservando cancelamento e evitando dados pessoais em logs. | Wiliam Thiago Braz Da Cunha | 26/08/2026 | Aberto |
| RSK-010 | Regras de dominio em ViewModels | P2 | Extrair casos de uso, contratos de repositorio e composicao unica. | Wiliam Thiago Braz Da Cunha | 26/08/2026 | Aberto |
| RSK-011 | Null assertions em fluxos recuperaveis | P2 | Validar argumentos e estados, oferecendo fallback seguro. | Wiliam Thiago Braz Da Cunha | 26/08/2026 | Aberto |
| RSK-012 | Build de release sem endurecimento | P2 | Configurar e validar R8, resource shrinking e comportamento de release. | Wiliam Thiago Braz Da Cunha | 26/08/2026 | Aberto |
| RSK-013 | Organizacao de pacotes inconsistente | P3 | Alinhar caminhos fisicos, packages e conversores apos os riscos prioritarios. | Wiliam Thiago Braz Da Cunha | 18/09/2026 | Aberto |
| RSK-014 | APIs obsoletas e cast nao verificado | P3 | Atualizar APIs Compose e factories no ciclo de refatoracao. | Wiliam Thiago Braz Da Cunha | 18/09/2026 | Aberto |
| RSK-015 | FileProvider com escopo excessivo | P3 | Restringir o provider a `exports/` e definir limpeza de temporarios. | Wiliam Thiago Braz Da Cunha | 18/09/2026 | Aberto |

## Fonte

Os riscos foram extraidos de `docs/auditoria-tecnica.md`. A conclusao de cada tratamento depende de evidencia verificavel nas tarefas correspondentes do backlog.
