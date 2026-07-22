# Documentacao Funcional Original - Meu Instrutor

**Versao:** 1.0
**Data:** 22/07/2026
**Proposito:** consolidar a visao funcional original do aplicativo, separar o MVP do escopo futuro e registrar o estado conhecido de implementacao.
**Responsavel:** Wiliam Thiago Braz Da Cunha

## Origem e regra de leitura

Este documento foi consolidado a partir de `docs/plano-de-desenvolvimento.md`, `docs/todo-desenvolvimento.md` e `docs/auditoria-tecnica.md`, com apoio da estrutura de codigo atual. O status abaixo descreve evidencia tecnica disponivel, nao homologacao funcional, juridica ou institucional.

Classificacoes usadas:

- **Parcial:** ha codigo ou estrutura inicial, mas faltam controles, testes, criterios de aceite ou evidencias suficientes.
- **Planejado:** pertence ao escopo aprovado, mas nao possui implementacao comprovada.
- **Bloqueado:** depende de decisao, governanca ou condicao externa ainda aberta.

O aplicativo permanece um prototipo em desenvolvimento, sem autorizacao para dados pessoais reais e sem homologacao para producao.

## Visao do produto

Meu Instrutor e um aplicativo Android local para apoiar a gestao do processo de formacao de condutores. O MVP seguro concentra-se em usuarios, clientes/alunos, instrutores, processos CNH, sessao, auditoria e exportacoes controladas.

O produto ampliado pode incluir turmas, aulas, matriculas, frequencia, avaliacoes, desempenho e integracao institucional. Esses recursos nao devem ser iniciados antes dos gates de seguranca, dados, auditoria e privacidade aplicaveis.

## Perfis propostos

| Perfil | Objetivo funcional | Estado |
|---|---|---|
| Administrador | Gerir usuarios, configuracoes, cadastros, processos e auditoria. | Parcial |
| Atendente | Executar cadastros e atualizacoes autorizadas. | Planejado |
| Instrutor | Consultar atribuicoes e executar operacoes instrucionais autorizadas. | Parcial |
| Aluno/Usuario | Consultar somente os proprios dados e solicitacoes permitidas. | Planejado |
| Auditor/Gestor | Consultar relatorios e auditorias sem mutacao. | Planejado |

A matriz recurso x acao x perfil continua pendente em `AUTH-008`; ocultar telas nao constitui autorizacao.

## Requisitos do MVP

| ID | Requisito | Estado | Observacao de melhoria |
|---|---|---|---|
| RF-001 | Autenticar usuarios localmente. | Parcial | Substituir SHA-256 por KDF adequada, migrar hashes legados, limitar tentativas e evitar enumeracao de contas. |
| RF-002 | Manter sessao autenticada com expiracao e logout seguro. | Parcial | Validar identidade, perfil, estado de login e expiracao; limpar sessao invalida e impedir restauracao por backup. |
| RF-003 | Criar, editar, inativar e reativar usuarios conforme perfil autorizado. | Parcial | Tornar bootstrap administrativo atomico, aplicar autorizacao nos casos de uso e impedir remover o ultimo administrador valido. |
| RF-004 | Gerir clientes/alunos. | Parcial | Definir validacoes homologadas, inativacao, duplicidades, autorizacao e auditoria transacional. |
| RF-005 | Gerir instrutores. | Parcial | Definir inativacao, duplicidades, autorizacao e auditoria transacional. |
| RF-006 | Criar e acompanhar processos CNH e suas etapas. | Parcial | Formalizar maquina de estados, pre-condicoes, perfis autorizados, integridade referencial e transacoes de auditoria. |
| RF-007 | Registrar auditoria de autenticacao e alteracoes criticas. | Parcial | Definir evento unico, dados minimos, append-only e transacao unica com a mutacao. |
| RF-008 | Consultar e exportar informacoes de auditoria. | Parcial | Aplicar autorizacao, minimizacao, protecao contra formula injection, FileProvider restrito e limpeza de temporarios. |
| RF-009 | Solicitar exclusao de conta e dados. | Planejado | Definir identidade, retencao, eliminacao, anonimizacao e fluxo interno antes da implementacao. |
| RF-010 | Exibir politica de privacidade, termos e informacoes da versao. | Planejado | Depende de inventario de dados, finalidade, base legal e retencao aprovados. |

## Requisitos do escopo ampliado

| ID | Requisito | Estado | Pre-condicao |
|---|---|---|---|
| RF-011 | Gerir turmas, aulas e matriculas. | Planejado | Concluir MVP seguro e gates aplicaveis. |
| RF-012 | Registrar frequencia. | Planejado | Definir vinculo valido de aluno, aula e turma, com historico de correcoes. |
| RF-013 | Registrar avaliacoes e desempenho. | Planejado | Definir criterios, escalas, autorizacao e regras de arredondamento. |
| RF-014 | Gerar relatorios operacionais e gerenciais. | Planejado | Definir finalidade, publico, autorizacao e campos minimos. |
| RF-015 | Integrar servico remoto institucional. | Bloqueado | Requer necessidade aprovada, instituicao-alvo, contrato de API, identidade, privacidade e seguranca. |

## Requisitos nao funcionais prioritarios

| ID | Requisito | Estado | Criterio minimo |
|---|---|---|---|
| RNF-001 | Credenciais resistentes a ataques offline. | Pendente | KDF versionada, salt individual, comparacao segura, migracao e testes. |
| RNF-002 | Preservacao de dados em atualizacoes. | Pendente | Schemas exportados, migracoes versionadas, rollback e testes de migracao. |
| RNF-003 | Privacidade e backup seguro. | Pendente | Banco, credenciais e sessao excluidos de backup ou backup formalmente desabilitado. |
| RNF-004 | Autorizacao no dominio. | Pendente | Casos de uso recusam acoes proibidas mesmo sem a UI. |
| RNF-005 | Auditoria confiavel. | Pendente | Mutacao e evento ocorrem na mesma transacao, com dados minimos. |
| RNF-006 | Acessibilidade e estados recuperaveis. | Pendente | Semantica, foco, contraste, fontes ampliadas, erros e rotas validadas. |
| RNF-007 | Qualidade verificavel. | Pendente | Build, lint, testes relevantes e evidencias no pipeline. |

## Fora de escopo ate nova decisao

- Pagamentos.
- Geolocalizacao continua.
- Biometria propria ou reconhecimento facial.
- Mensageria entre usuarios.
- Inteligencia artificial para avaliacao.
- Compartilhamento com terceiros.
- Dados pessoais reais, enquanto os riscos P0 e os gates de seguranca e privacidade estiverem abertos.

## Criterios para evoluir o status

Uma funcionalidade parcial so pode ser marcada como implementada quando possuir criterios de aceite, autorizacao aplicavel, testes de sucesso e falha, evidencia de build e documentacao atualizada. Quando houver dados ou seguranca envolvidos, tambem deve satisfazer os itens correspondentes de migracao, backup, auditoria e privacidade.
