# Política de Branches

**Versão:** 1.3
**Data:** 22/07/2026
**Propósito:** definir um fluxo de integração seguro, revisável e rastreável para o repositório.
**Responsável:** Wiliam Thiago Braz Da Cunha

## Branch principal

- `main` é a branch principal local e deve permanecer em estado integrável.
- A branch local foi renomeada de `master` para `main` em 22/07/2026. A branch remota `main` foi criada e definida como padrao no GitHub; a branch remota legada `origin/master` permanece inalterada.
- Não são permitidos commits diretos em `main` após a configuração da proteção no provedor Git.
- Integrações em `main` exigem revisão e verificações automáticas aprovadas.

## Protecao aplicada

- O repositorio foi tornado publico em 22/07/2026 por decisao do responsavel, apos verificacao do commit inicial quanto a padroes comuns de credenciais.
- A protecao de `main` exige uma aprovacao de pull request, invalida aprovacao apos novo push, exige o check `Build, Unit Tests and Lint`, exige historico linear e resolucao de conversas.
- A protecao tambem se aplica a administradores e bloqueia force-push e exclusao da branch.
- A automacao definida em `.github/workflows/android-ci.yml` deve ser incluida em uma pull request antes que o check obrigatorio possa concluir com sucesso.

## Branches de trabalho

- Cada alteração usa uma branch curta no formato `task/<ID>-<descricao-curta>`.
- O identificador da tarefa do backlog deve constar na branch, no commit, na pull request, nos testes e na evidência documental.
- Uma branch deve conter apenas um objetivo coerente; refatorações sem relação, funcionalidades e correções de segurança não devem ser misturadas.
- A branch deve ser removida após integração, preservando o histórico da pull request.

## Integração

- Toda pull request deve apresentar o ID da tarefa, descrição, riscos, testes executados e alterações de documentação.
- A revisão deve verificar segurança, privacidade, autorização, migrações, acessibilidade e impacto de manutenção quando aplicável.
- Falhas de build, lint ou testes bloqueiam a integração.
