# Processo de Aceite de Riscos - Meu Instrutor

**Versão:** 1.0
**Data:** 22/07/2026
**Propósito:** definir como riscos residuais são avaliados, aceitos, revisados ou encerrados.
**Responsável:** Wiliam Thiago Braz Da Cunha

## Autoridade aprovadora

Wiliam Thiago Braz Da Cunha é a autoridade aprovadora de aceite de risco para o projeto. Quando também for responsável pelo tratamento, o registro deve declarar esse acúmulo de funções e justificar a decisão.

## Regras

- Riscos P0 não podem ser aceitos para uso de dados pessoais reais, homologação ou release. Devem ser tratados e verificados antes de qualquer liberação.
- Riscos P1, P2 e P3 só podem ser aceitos de forma temporária, com justificativa, controles compensatórios, prazo de expiração e plano de tratamento.
- A ausência de aceite não suspende a obrigação de tratar o risco até seu prazo registrado.
- O aceite expira na data definida ou imediatamente se houver alteração de escopo, incidente, novo achado relevante ou descumprimento dos controles compensatórios.
- Riscos relacionados a órgão, instituição, base legal ou dados pessoais devem ser reavaliados após a conclusão de `GOV-004` e antes de qualquer uso de dados reais.

## Fluxo

1. Registrar o risco no `docs/registro-de-riscos.md` com identificação, prioridade, tratamento, responsável e prazo.
2. Anexar evidência técnica da avaliação e indicar o risco residual após os controles existentes.
3. Solicitar aceite somente quando o tratamento não puder ser concluído no prazo ou quando restar risco residual relevante.
4. Registrar decisão de aceitar, rejeitar ou prorrogar, incluindo justificativa, controles compensatórios, data de expiração e autoridade aprovadora.
5. Revisar o aceite antes da expiração e encerrar o registro somente após evidência verificável de tratamento.

## Registro mínimo de aceite

| Campo | Obrigatório |
|---|---|
| ID do risco e descrição | Sim |
| Prioridade e impacto residual | Sim |
| Justificativa | Sim |
| Controles compensatórios | Sim |
| Prazo de expiração | Sim |
| Plano de tratamento | Sim |
| Autoridade aprovadora e data | Sim |
| Evidência de revisão ou encerramento | Sim |
