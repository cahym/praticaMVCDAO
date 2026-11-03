<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Cadastro de Empregados</title>
  <link rel="stylesheet" href="css/style.css">
  <script src="https://unpkg.com/vue@3/dist/vue.global.prod.js"></script>
  <script src="js/empregadoApp.js" defer></script>
</head>
<body>
  <div id="app" class="container">
    <h2>Gestão de Empregados - MVC</h2>

    <form @submit.prevent="cadastrar">
      <input v-model.trim="novo.nome" placeholder="Nome" aria-label="Nome" required>
      <input v-model.trim="novo.cargo" placeholder="Cargo" aria-label="Cargo" required>
      <input v-model.number="novo.salario" type="number" step="0.01" min="0.01"
             placeholder="Salário" aria-label="Salário" required>
      <button type="submit" :disabled="salvando">{{ salvando ? 'Cadastrando...' : 'Cadastrar' }}</button>
    </form>

    <p v-if="mensagem" class="mensagem" :class="{ erro: houveErro }" role="status">{{ mensagem }}</p>
    <h3>Lista de Empregados</h3>
    <table>
      <thead>
        <tr><th>ID</th><th>Nome</th><th>Cargo</th><th>Salário</th></tr>
      </thead>
      <tbody>
        <tr v-for="e in empregados" :key="e.id">
          <td>{{ e.id }}</td>
          <td>{{ e.nome }}</td>
          <td>{{ e.cargo }}</td>
          <td>{{ e.salario.toFixed(2) }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</body>
</html>
