# Auditoria técnica — Meu Instrutor

**Data:** 21/07/2026
**Escopo:** código Kotlin, Jetpack Compose, Room, DataStore, configuração Gradle, manifesto, recursos XML e testes existentes.
**Estado analisado:** diretório de trabalho local, incluindo arquivos modificados e ainda não versionados.

## Resumo executivo

O projeto apresenta uma separação inicial compreensível entre UI, ViewModels, repositórios, DAOs, entidades e domínio. O uso de `suspend`, `Flow`, `StateFlow`, índices únicos no Room e rotas protegidas é uma boa base. A compilação Kotlin de debug foi concluída com sucesso quando executada sem cache incremental.

Entretanto, o aplicativo ainda não está pronto para tratar dados pessoais e credenciais em produção. Os principais riscos são: senha armazenada com SHA-256 sem salt, migração destrutiva do banco, backup habilitado sem exclusão de dados sensíveis, operações de negócio/auditoria sem transação e cobertura de testes praticamente inexistente. Há ainda inconsistências de dependências e um desalinhamento confirmado entre Kotlin e KSP.

**Classificação geral:** risco alto para produção; aceitável apenas como protótipo em desenvolvimento.

## Pontos positivos

- Estrutura em camadas (`data`, `domain`, `ui`) e uso de repositórios para intermediar DAOs.
- Consultas reativas com `Flow` e estado de tela exposto, em parte, como `StateFlow` somente leitura.
- Restrições únicas para CPF/e-mail nas entidades de cliente e instrutor, e e-mail em usuário.
- Uso de `OnConflictStrategy.ABORT`, evitando sobrescrita silenciosa.
- Normalização de CPF, telefone e e-mail antes da persistência em vários fluxos.
- Uso de `FileProvider` não exportado e concessão temporária de URI.
- Rotas administrativas protegidas por perfil na navegação.

## Achados priorizados

### P0 — Crítico

#### 1. Hash de senha inadequado

**Evidência:** `ui/util/PasswordUtils.kt:9-18` usa SHA-256 puro, determinístico e sem salt; `UsuarioViewModel.kt:119` persiste esse resultado.
**Impacto:** hashes iguais revelam senhas iguais e ataques de dicionário/GPU podem recuperar senhas rapidamente se o banco for extraído. A comparação comum de `String` também não é uma primitiva de verificação de senha.
**Recomendação:** usar uma KDF apropriada, como Argon2id, scrypt ou PBKDF2-HMAC-SHA-256 com salt aleatório individual, fator de custo versionado e comparação em tempo constante. Migrar hashes legados no próximo login. Considerar Android Keystore para segredos locais, mas não como substituto da KDF.

#### 2. Migração destrutiva pode apagar todos os dados

**Evidência:** `data/local/database/AppDatabase.kt:33` desabilita exportação do schema e `:84` chama `fallbackToDestructiveMigration()`.
**Impacto:** ao encontrar uma versão sem caminho de migração, Room recria o banco, eliminando usuários, clientes, processos e auditorias.
**Recomendação:** remover o fallback de builds de produção, habilitar `exportSchema = true`, versionar schemas e implementar/testar `Migration` para cada alteração. Se o fallback for útil em desenvolvimento, condicioná-lo explicitamente ao build debug.

### P1 — Alto

#### 3. Dados pessoais e sessão podem entrar no backup do Android

**Evidência:** `AndroidManifest.xml:6` define `allowBackup="true"`; `backup_rules.xml` e `data_extraction_rules.xml` permanecem praticamente como modelos, sem exclusões. O banco contém CPF, e-mail, telefone, hashes e trilhas de auditoria; o DataStore contém identidade, perfil e expiração de sessão.
**Impacto:** dados sensíveis podem ser copiados/restaurados fora do ciclo de vida esperado, inclusive restaurando estado de sessão em outro dispositivo.
**Recomendação:** desabilitar backup ou definir inclusões mínimas e excluir o banco e `session_prefs`. Revisar o tratamento conforme LGPD, documentando finalidade, retenção e descarte.

#### 4. Alterações e registros de auditoria não são atômicos

**Evidência:** em `ClienteViewModel.kt:188-197`, a inserção ocorre antes da auditoria; em `:282-292`, exclusão e auditoria são chamadas separadamente. O mesmo padrão aparece em `InstrutorViewModel.kt:61-74` e em operações de processo. Não foi encontrada uma operação Room com `@Transaction` que agrupe esses passos.
**Impacto:** falha ou cancelamento entre chamadas deixa dados sem trilha, ou trilha incompatível com a operação. Isso reduz a confiabilidade da própria auditoria.
**Recomendação:** mover cada caso de uso para uma fronteira transacional na camada de dados/domínio (`RoomDatabase.withTransaction` ou DAO transacional), mantendo mutação e evento de auditoria na mesma transação.

#### 5. Integridade referencial insuficiente

**Evidência:** `ProcessoCNHEntity` guarda `clienteId` e `instrutorId` sem `ForeignKey`; entidades de auditoria também guardam IDs sem chaves estrangeiras ou índices correspondentes.
**Impacto:** é possível criar processos órfãos e excluir entidades ainda referenciadas. Consultas por relacionamento tendem a degradar sem índices.
**Recomendação:** declarar `ForeignKey` e índices para colunas de relacionamento, definir conscientemente `CASCADE`, `RESTRICT`, `SET NULL` ou preservação histórica. Para auditoria, geralmente preserve um retrato imutável dos dados relevantes em vez de depender apenas do registro vivo.

#### 6. Criação do primeiro administrador sofre condição de corrida

**Evidência:** `UsuarioViewModel.kt:97-119` conta usuários e depois insere, em operações independentes; se o total for zero, atribui `ADMIN`.
**Impacto:** duas criações concorrentes podem observar zero e gerar mais de um administrador inicial.
**Recomendação:** tornar decisão e inserção uma única transação e estabelecer uma regra de bootstrap explícita. Em ambiente real, cadastro público não deve poder controlar implicitamente a criação do administrador.

### P2 — Médio

#### 7. Versões e dependências estão inconsistentes

**Evidência:** a compilação informou repetidamente que `ksp-2.0.21-1.0.25` é antigo para Kotlin `2.1.0`. Room aparece simultaneamente como `2.6.1` e `room-runtime-android:2.8.4`; Material 3 é declarado duas vezes; algumas versões estão no catálogo e outras fixas no módulo.
**Impacto:** resolução difícil de reproduzir, incompatibilidades binárias, avisos escondendo defeitos e manutenção mais cara.
**Recomendação:** alinhar Kotlin/KSP, escolher uma única versão de Room e centralizar todas as versões no catálogo. Remover dependências duplicadas e o `composeOptions.kotlinCompilerExtensionVersion`, que pertence ao fluxo antigo quando já se usa o plugin Compose do Kotlin 2.x.

**Status em 21/07/2026:** parcialmente corrigido. KSP foi alinhado ao Kotlin 2.1.0, Room e Material 3 foram unificados e as versões de dependências do módulo foram centralizadas no catálogo. A compilação Kotlin e os testes unitários concluíram com sucesso; permanecem pendentes formatter, lint, CI, atualização controlada de dependências, SBOM e revisão de licenças.

#### 8. Estado de sessão não é validado de forma robusta

**Evidência:** `SessionManager.usuarioLogado()` (`:62-65`) considera apenas ID e tempo, ignorando `isLogged`; `PerfilUsuario.valueOf` em `:53` e `:97` pode lançar exceção se o valor persistido estiver inválido. O e-mail e o perfil ficam em Preferences DataStore sem criptografia.
**Impacto:** estados inconsistentes podem ser aceitos, dados restaurados/corrompidos podem derrubar o fluxo, e informações de identidade ficam expostas em armazenamento local comum.
**Recomendação:** modelar uma única fonte de verdade para autenticação, validar todos os campos, usar conversão segura (`enumValues().find` com fallback/limpeza), limpar sessão inválida e não persistir mais dados do que o necessário. Avaliar proteção criptográfica conforme o modelo de ameaça.

#### 9. Exceções e estados assíncronos são tratados de forma desigual

**Evidência:** `UsuarioViewModel` captura `Exception` e descarta a causa (`:127`, `:163`), enquanto várias operações de `ClienteViewModel` não possuem tratamento e podem falhar dentro de `viewModelScope.launch` sem produzir estado de erro. O booleano `_sucesso` não é consumido/resetado como evento.
**Impacto:** falhas ficam invisíveis, a UI pode permanecer em estado incorreto e eventos podem repetir após recomposição/reentrada.
**Recomendação:** adotar um estado de UI selado (`Idle/Loading/Success/Error`) ou resultados tipados, registrar causas sem PII, preservar `CancellationException` e modelar eventos pontuais com canal/flow apropriado.

#### 10. Regras de domínio estão parcialmente no ViewModel

**Evidência:** ViewModels de cliente e instrutor fazem normalização, validação, persistência e auditoria; `ClienteViewModel.kt` possui 311 linhas. `MainActivity` e `AppNavGraph` também montam dependências manualmente em mais de um local.
**Impacto:** casos de uso ficam difíceis de testar sem Android, responsabilidades crescem e instâncias podem divergir.
**Recomendação:** extrair casos de uso (cadastrar/editar/excluir/autenticar), injetar interfaces de repositório e centralizar composição de dependências. Hilt/Koin é opcional; uma composição manual única também resolve.

#### 11. Null assertions evitáveis na navegação e UI

**Evidência:** `AppNavGraph.kt:105` usa `startDestination!!` e `:208` usa `arguments!!`; telas de edição também usam `!!`.
**Impacto:** alterações de rota, restauração de estado ou dados removidos durante edição podem causar crash.
**Recomendação:** usar `requireNotNull` com mensagem apenas para invariantes internas; para entrada externa/estado recuperável, validar argumento e navegar para fallback ou exibir erro. Preferir APIs de navegação tipada.

#### 12. Configuração de release não está endurecida

**Evidência:** `app/build.gradle.kts:24` mantém `isMinifyEnabled = false`; não há configuração explícita de redução de recursos, assinatura ou separação clara de comportamento debug/release.
**Impacto:** APK maior e código mais simples de inspecionar; configurações de desenvolvimento podem chegar à produção.
**Recomendação:** criar configuração de release reproduzível, habilitar R8/resource shrinking após regras adequadas e separar flags sensíveis por build type. Ofuscação não corrige controles de segurança, mas aumenta o custo de engenharia reversa.

### P3 — Baixo

#### 13. Organização de pacotes e nomes é inconsistente

**Evidência:** `PasswordUtils.kt` está fisicamente em `ui/util`, mas declara `com.example.myapplication.util`; `MainActivity.kt` fica na raiz física e declara pacote `.ui`; existe import de `ClienteViewModelFactory` no pacote padrão. Há dois conversores de `AuditoriaAcao`, um chamado genericamente `Converters`.
**Impacto:** descoberta, refatoração e revisão ficam mais difíceis; pacote padrão reduz clareza.
**Recomendação:** alinhar caminhos e packages, eliminar pacote padrão, remover conversor redundante e adotar nomes específicos.

#### 14. APIs obsoletas e cast não verificado

**Evidência da compilação:** `Divider`, `ArrowBack`, `menuAnchor()` e a sobrecarga de `fallbackToDestructiveMigration()` estão obsoletos; `AppViewModelFactory.kt:14` contém cast não verificado.
**Recomendação:** migrar para `HorizontalDivider`, ícones `AutoMirrored`, nova assinatura de `menuAnchor` e factory com verificação explícita de classe ou factories específicas.

#### 15. FileProvider concede uma árvore mais ampla que o necessário

**Evidência:** `res/xml/file_paths.xml` expõe `external-files-path` com `path="."`.
**Impacto:** qualquer arquivo dentro da área externa privada pode futuramente ser compartilhado por engano se uma URI for concedida.
**Recomendação:** restringir a um subdiretório dedicado, por exemplo `exports/`, e criar arquivos temporários com retenção/limpeza definida.

## Testes e validações executadas

- `compileDebugKotlin --no-daemon -Pkotlin.incremental=false`: **sucesso**; foram observados o desalinhamento Kotlin/KSP, APIs obsoletas e um cast não verificado.
- `testDebugUnitTest lintDebug`: a execução conjunta não terminou por corrupção/bloqueio do cache incremental Kotlin (`Storage ... is already registered` e falha ao excluir saída de build). Esse resultado é de ambiente/cache e não prova falha do código.
- Os únicos testes encontrados são os exemplos gerados pelo template (`2 + 2` e verificação do package name); portanto, as regras do produto estão efetivamente sem cobertura automatizada.

## Plano de correção sugerido

1. **Antes de qualquer release:** corrigir hash de senha, migrações, backup, integridade referencial e atomicidade das auditorias.
2. **Em seguida:** alinhar dependências/KSP e criar testes para autenticação, validação de CPF/e-mail, perfis, sessão, migrações e transações.
3. **Depois:** extrair casos de uso, unificar estado de UI e composição de dependências, eliminar `!!` e exceções engolidas.
4. **Higiene contínua:** habilitar lint/testes no CI, versionar schemas Room e aplicar formatação/análise Kotlin (ktlint ou detekt) com regras acordadas pela equipe.

## Cobertura mínima recomendada

- `PasswordUtils`/serviço de credenciais: salt único, verificação, migração e entradas inválidas.
- `PessoaValidator`: CPFs válidos/inválidos, normalização e duplicidade entre os três tipos de pessoa.
- `SessionManager`: expiração, renovação, enum inválido, relógio no limite e limpeza.
- Room: migração da versão anterior, índices/foreign keys e rollback quando a auditoria falhar.
- ViewModels/casos de uso: sucesso, conflito, erro de persistência e cancelamento.
- Navegação: acesso por perfil, sessão expirada, argumento ausente e restauração de processo.

## Observação final

Esta é uma auditoria estática e de compilação do estado local em 21/07/2026. Não foram realizados teste de penetração, inspeção de APK release, teste em dispositivo/emulador, análise dinâmica de backup nem validação jurídica de LGPD. Esses itens devem preceder uma publicação que trate dados reais.
