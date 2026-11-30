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
