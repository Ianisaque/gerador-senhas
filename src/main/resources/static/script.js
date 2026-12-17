const slider = document.getElementById('tamanho');
const valorTamanho = document.getElementById('valorTamanho');
const resultado = document.getElementById('resultado');

// Atualiza o número do slider na tela
slider.addEventListener('input', () => {
  valorTamanho.textContent = slider.value;
});

// Ação do botão
document.getElementById('gerar').addEventListener('click', async () => {
  resultado.style.color = "";
  resultado.textContent = "Gerando...";

  const params = new URLSearchParams({
    tamanho: slider.value,
    maiusculas: document.getElementById('maiusculas').checked,
    minusculas: document.getElementById('minusculas').checked,
    numeros: document.getElementById('numeros').checked,
    simbolos: document.getElementById('simbolos').checked
  });

  try {
    const resposta = await fetch(`/api/senha?${params}`);
    
    if (!resposta.ok) throw new Error('Erro na API');
    
    const dados = await resposta.json();
    resultado.textContent = dados.senha; // Mostra a senha gerada pelo Java
  } catch (erro) {
    resultado.textContent = "Erro ao gerar senha.";
    resultado.style.color = "red";
  }
});
