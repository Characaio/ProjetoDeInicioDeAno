let botHome


let botVisGeral
let botVisUnica
let botPostar
let botUpdtPost
let botDltPost
let botHealth
let estado = localStorage.getItem('estado')



let botaoAtual = Number(localStorage.getItem('botaoAtual'))



let HeaderContent =
    `
        <button id="botHome" onClick="mudar_de_pagina('PaginaHome.html',1)"> Home</button>
        <button id="botVisGeral" onClick="mudar_de_pagina('PaginaVisGeral.html',2)">Visualizar Posts</button>
        <button id="botVisUnica" onClick="mudar_de_pagina('PaginaVisUnica.html',3)">Visualizar Posts Especificos</button>
        <button id="botPostar" onClick="mudar_de_pagina('PaginaPost.html',4)">Postagem De Posts</button>
        <button id="botUpdtPost" onClick="mudar_de_pagina('PaginaUpdate.html',5)">Atualizar Posts</button>
        <button id="botDltPost" onClick="mudar_de_pagina('PaginaDelete.html',6)">Deletar Post</button>
        <button id="botHealth" onClick="mudar_de_pagina('PaginaHealth.html',7)">Verificar Status</button>
        <Label>API esta: <span id ="estadoDaApi"> Verificando...</span> </Label>
        <hr>    
`

let EscolhaDeIdContent1 =
    `
    <label for="IdEscolhido">Id Escolhido: <input type="number" id="IdEscolhido"> </label>
    <br><br>
    <button onclick="vai()">Carregar Dados</button> <span id="resultado"></span>
`

let EscolhaDeIdContent2 =
    `
    <label for="IdEscolhido">Id Escolhido: <input type="number" id="IdEscolhido"> </label>
    <br><br>
    <button onclick="vai()">Apagar Dados</button> <span id="resultado"></span>
`



document.addEventListener("DOMContentLoaded", ev => {
    let Header = document.getElementById('header')
    let EscolhaDeId1 = document.getElementById("EscolhaDeId1")
    let EscolhaDeId2 = document.getElementById("EscolhaDeId2")
    if (EscolhaDeId1 != null){
        EscolhaDeId1.innerHTML = EscolhaDeIdContent1;
    }
    if (EscolhaDeId2 != null){
        EscolhaDeId2.innerHTML = EscolhaDeIdContent2;
    }
    Header.innerHTML = HeaderContent
    botHome = document.getElementById("botHome")
    botVisGeral = document.getElementById("botVisGeral")
    botVisUnica = document.getElementById("botVisUnica")
    botPostar = document.getElementById("botPostar")
    botUpdtPost = document.getElementById("botUpdtPost")
    botDltPost = document.getElementById("botDltPost")
    botHealth = document.getElementById("botHealth")
    estado = document.getElementById("estadoDaApi")
    comecar_health()
    atualizar_header()
})

function comecar_health(){
    estado.innerText = localStorage.getItem('estado')
    setInterval(async () => {
        try {
            let res = await fetch("http://localhost:8080/_health");
            let json = await res.json();

            if (json.status === "UP") {
                localStorage.setItem("estado","Online")
                estado.innerText = localStorage.getItem("estado")
            } else {
                localStorage.setItem("estado","Com Problemas")
                estado.innerText = localStorage.getItem("estado")
            }
        } catch {
            localStorage.setItem("estado","Offline")
            estado.innerText = localStorage.getItem("estado")
        }
    }, 1000)
};


function mudar_de_pagina(pagina, numeroDoBotao) {
    window.location.href = pagina;
    localStorage.setItem("botaoAtual",numeroDoBotao)
    console.log(botaoAtual);
    atualizar_header()
}

function atualizar_header() {
    for (let bot of [botHome, botVisGeral, botVisUnica, botPostar, botUpdtPost, botDltPost,botHealth]) {
        bot.style.backgroundColor = "grey";
    }
    if (botaoAtual === 1) {
        botHome.style.backgroundColor = "blue"
    } else if (botaoAtual === 2) {
        botVisGeral.style.backgroundColor = "blue"
    } else if (botaoAtual === 3) {
        botVisUnica.style.backgroundColor = "blue"
    } else if (botaoAtual === 4) {
        botPostar.style.backgroundColor = "blue"
    } else if (botaoAtual === 5) {
        botUpdtPost.style.backgroundColor = "blue"
    } else if (botaoAtual === 6) {
        botDltPost.style.backgroundColor = "blue"
    } else if(botaoAtual === 7){
        botHealth.style.backgroundColor = "blue"
    }
}