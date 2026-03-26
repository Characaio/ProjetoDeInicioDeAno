localStorage.setItem("botaoAtual", 6)
botaoAtual = Number(localStorage.getItem("botaoAtual"));

function vai(){
    let id = document.getElementById('IdEscolhido')
    deletar_post(id.value)
    id.value = ""
}