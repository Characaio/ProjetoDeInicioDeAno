localStorage.setItem("botaoAtual",4)
botaoAtual = Number(localStorage.getItem("botaoAtual"));

document.addEventListener('DOMContentLoaded', function() {
    try {
        mandar()
    } catch(error) {
        document.getElementById("resultado").innerText = "Deu Erro"
    }
})

function mandar(){

document.getElementById("formPost").addEventListener("submit", event => {
    event.preventDefault();

    let resultado = document.getElementById("resultado");

    let formData = new FormData()
    let title = document.getElementById("titulo").value;
    let criador = document.getElementById("criador").value;
    let conteudo = document.getElementById("conteudo").value;

    let tagsMarcadas = document.querySelectorAll("input[name=tags]:checked");
    let tags = Array.from(tagsMarcadas).map(cb => cb.value);
    try {
        if (title === "" || criador === "" || conteudo === "") {

            throw new Error("Request Invalida ");

        }
    } catch (error) {
        resultado.innerHTML = "Request Invalida";
        console.log(error);
        return;
    }


    let data = JSON.stringify({title, criador, conteudo, tags},null,2);


    let arquivos = document.getElementById("imagens").files;
    for (let i = 0; i < arquivos.length; i++) {
        formData.append("imagens", arquivos[i]);
    }
    formData.append('post', new Blob([data], { type: "application/json" }));

    postar_post(formData)

    console.log(`
            ${title} || ${criador} || ${conteudo} || ${tags}
            `)
})
    
}
