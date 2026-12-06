# Grade Manager — Requirements

## 1. Gerenciamento acadêmico

### RF01 — Gerenciamento de períodos e disciplinas

O sistema deve permitir que o usuário cadastre, consulte, edite e remova períodos acadêmicos e as disciplinas associadas a eles.

### RF02 — Reutilização de disciplinas

O sistema deve permitir que uma mesma disciplina seja cadastrada em diferentes períodos acadêmicos, sem restrições decorrentes de seu nome.

### RF03 — Gerenciadores de notas configuráveis

O sistema deve permitir que o usuário crie gerenciadores de notas configuráveis para se adaptar ao modelo de avaliação utilizado por sua instituição de ensino, sem exigir qualquer vínculo entre o Grade Manager e essa instituição.

### RF04 — Configurações de avaliação

O sistema deve oferecer configurações predefinidas e personalizáveis para os gerenciadores de notas.

Até o momento, as configurações identificadas são:

- Escala de notas.
- Média de aprovação.

### RF05 — Gerenciamento de avaliações

O sistema deve permitir que o usuário registre, consulte, edite e remova avaliações em cada disciplina, associando uma descrição e uma nota a cada avaliação.

### RF06 — Cálculo automático de resultados

O sistema deve calcular automaticamente os resultados acadêmicos com base nas avaliações registradas e nas configurações do gerenciador de notas associado.

### RF07 — Visualização do desempenho acadêmico

O sistema deve apresentar informações que permitam ao estudante acompanhar seu desempenho, incluindo:

- Situação da disciplina: aprovado, reprovado ou em andamento.
- Quanto falta para alcançar a média de aprovação.
- Histórico da evolução das notas.
- Visão geral do desempenho no período acadêmico.

### RF08 — Metas pessoais de desempenho

O sistema deve permitir que o usuário estabeleça metas pessoais de desempenho, definindo notas alvo para suas disciplinas e acompanhando seu progresso em relação a elas.

As metas são independentes dos critérios de aprovação definidos pelo gerenciador de notas.

## 2. Usuários e contas

### RF09 — Cadastro de usuários

O sistema deve permitir que estudantes criem contas individuais informando nome, endereço de e-mail e senha.

### RF10 — Gerenciamento de informações da conta

O sistema deve permitir que o usuário consulte e altere seu nome, endereço de e-mail e senha.

As alterações de endereço de e-mail e senha devem exigir um mecanismo de verificação de identidade que impeça modificações não autorizadas.

### RF11 — Recuperação de senha

O sistema deve permitir que o usuário recupere o acesso à sua conta caso esqueça sua senha, por meio de um processo seguro de redefinição.

### RF12 — Exclusão de conta

O sistema deve permitir que o usuário solicite a exclusão de sua conta, removendo também os dados acadêmicos associados a ela.

Registros financeiros e transacionais poderão ser preservados quando sua conservação for exigida pela legislação aplicável.

### RF13 — Isolamento dos dados dos usuários

O sistema deve garantir que cada usuário tenha acesso somente aos seus próprios dados acadêmicos e informações de conta, impedindo que outros usuários visualizem ou modifiquem esses dados sem autorização.

### RF14 — Autenticação de usuários

O sistema deve permitir que usuários acessem suas contas por meio de endereço de e-mail e senha, mantendo a sessão ativa até que o usuário encerre a sessão ou ela expire.

## 3. Planos e Assinaturas

### RF15 — Consulta de planos

O sistema deve permitir que os usuários consultem os planos disponíveis e suas respectivas funcionalidades.

### RF16 — Contratação de planos

O sistema deve permitir que os usuários contratem planos pagos por meio de assinaturas com cobrança recorrente mensal.

### RF17 — Gerenciamento de assinaturas

O sistema deve permitir que os usuários consultem o plano atual, seu status e as informações relacionadas à assinatura.

### RF18 — Alteração de plano

O sistema deve permitir que os usuários alterem seu plano, podendo escolher entre as opções disponíveis.

### RF19 — Cancelamento de assinatura

O sistema deve permitir que os usuários cancelem suas assinaturas. Após o cancelamento, os benefícios do plano contratado devem permanecer disponíveis até o fim do período já pago.

### RF20 — Encerramento por falta de pagamento

Caso uma cobrança não seja paga, o sistema deve encerrar a assinatura ao término do período já quitado, sem conceder período adicional de tolerância. O usuário deve retornar ao plano gratuito.

### RF21 — Processamento de pagamentos

O sistema deve permitir o processamento e o acompanhamento dos pagamentos relacionados às assinaturas.

### RF22 — Reembolsos

O sistema deve permitir a realização de reembolsos nas situações aplicáveis, respeitando os direitos do consumidor e a legislação vigente.
