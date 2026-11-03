const { createApp } = Vue;

createApp({
  data() {
    return {
      empregados: [],
      novo: { nome: '', cargo: '', salario: '' },
      mensagem: '',
      houveErro: false,
      salvando: false
    };
  },

  methods: {
    async listar() {
      const resposta = await fetch('api/empregados');
      const dados = await resposta.json();

      if (!resposta.ok) {
        throw new Error(dados.erro || 'Não foi possível carregar os empregados.');
      }

      this.empregados = dados;
    },

    async cadastrar() {
      this.salvando = true;
      this.mensagem = '';
      this.houveErro = false;

      try {
        const resposta = await fetch('api/empregados', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(this.novo)
        });

        const dados = await resposta.json();

        if (!resposta.ok) {
          throw new Error(dados.erro || 'Erro ao cadastrar.');
        }

        // Mensagem retornada pelo Servlet
        this.mensagem = dados.mensagem;

        this.novo = { nome: '', cargo: '', salario: '' };

        // Atualiza a tabela consultando os dados do banco
        await this.listar();

      } catch (erro) {
        this.houveErro = true;
        this.mensagem = erro.message;

      } finally {
        this.salvando = false;
      }
    }
  },

  async mounted() {
    try {
      await this.listar();
    } catch (erro) {
      this.houveErro = true;
      this.mensagem = erro.message;
    }
  }

}).mount('#app');