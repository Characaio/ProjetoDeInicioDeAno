let token = localStorage.getItem("token");
let urlDoPost = localStorage.getItem('urlDoPost')


document.addEventListener("DOMContentLoaded", () => {
    const _token = localStorage.getItem("token");
    if (!_token) {
        //localStorage.removeItem("token");
        //window.location.href = "/FrontEnd/Html/AuthPages/login.html";
    }
})
urlDoPost = localStorage.getItem("urlDoPost");
localStorage.setItem("urlDoPost", window.location.origin);

if (urlDoPost == null || urlDoPost === "http://localhost:63342") {
    urlDoPost = "http://localhost:8080"
}
console.log("aaaa" + urlDoPost);

async function criar_requisicao(Url, options = {}) {
    const token = localStorage.getItem("token");

    const headers = {
        ...(options.headers || {})
    };

    const urlObj = new URL(Url);
    const path = urlObj.pathname;

    if (token) {
        headers.Authorization = `Bearer ${token}`;
    }


    const response = await fetch(Url, {
        ...options,
        headers
    });

    if (response.status === 401 || response.status === 403) {
        //localStorage.removeItem("token");
        // window.location.href = "/FrontEnd/Html/AuthPages/login.html"
        return
    }

    console.log("Autorizeação : ", headers.Authorization);
    console.log("PATH:", path);
    console.log("TOKEN:", token);
    console.log("VAI MANDAR AUTH?", token && !path.startsWith("/auth"));
    localStorage.setItem("token", token);


    return response;
}

function pegar_URL_com_id(id){
    return urlDoPost + "/post/" + id;
}
function pegar_URL_dos_posts(){
    return urlDoPost + "/post"
}

function pegar_url_do_login(){

    return urlDoPost + "/auth/login"
}
function pegar_url_do_register(){
    return urlDoPost + "/auth/register"
}

async function pegar_posts(){
    let paragrafo = document.getElementById("paragrafo");
    try {
        const response = await criar_requisicao(pegar_URL_dos_posts());
        if (!response.ok) {
            paragrafo.innerText = "Erro Ao Carregar"
            throw new Error(`Response status: ${response.status}`);
        }
        const result = await response.json();
        let resultado = result;
        paragrafo.innerText = JSON.stringify(resultado,null,2);
    } catch (error) {
        paragrafo.innerText = "Erro Ao Carregar"
        console.error(error.message);
    }
}

async function pegar_post_em_JSON(id){
    console.log(pegar_URL_com_id(id));
    try {
        const response = await criar_requisicao(pegar_URL_com_id(id));
        if (!response.ok) {
            throw new Error(`Response status: ${response.status}`);
        }
        const resultado = await response.json();
        if (resultado == null) {
            throw new Error(`post Invalido: ${resultado}`);
        }
        return resultado;
    } catch (error) {
        console.error(error.message);

    }
}


async function pegar_post(id){
    let paragrafo = document.getElementById("paragrafo");
    console.log(pegar_URL_com_id(id));
    try {
        const response = await criar_requisicao(pegar_URL_com_id(id));
        if (!response.ok) {
            paragrafo.innerText = "Id Invalido";
            throw new Error(`Response status: ${response.status}`);
        }
        const resultado = await response.json();
        if (resultado == null) {
            paragrafo.innerText = "Id Invalido";
            throw new Error(`post Invalido: ${resultado}`);
        }
        paragrafo.innerText = JSON.stringify(resultado,null,2);
    } catch (error) {
        console.error(error.message);
        paragrafo.innerText = "Id Invalido";
    }
}

async function postar_post(data){
    let resultado = document.getElementById("resultado");
    console.log(data);
    try {
        let res = await criar_requisicao(pegar_URL_dos_posts(), {
            method: "POST",
            body: data
        })
        let json = await res.json()
        if (json == null) {
            resultado.innerText = "Request Invalido"
            throw new Error(`Request Invalido: ${json};`);
        }
        resultado.innerText = "Request Valida e ela foi Postada"
        console.log(json)

    } catch(error){
        resultado.innerText = "Request Invalido"
        console.error(error.message);
    }
}

async function atualizar_post(id,data){
    let resultado = document.getElementById("resultado")
    resultado.innerText = "Dados Invalido"
    try{
        res = await criar_requisicao(pegar_URL_com_id(id), {
            method: "PATCH",
            body: data
        })
        json = await res.json()
        if (json == null) {
            throw new Error("Algum Campo Invalido")
        }
        resultado.innerText = "Post Atualizado"
    } catch(error){
        console.log(error.message())

    }
}

async function deletar_post(id){
    let resultado = document.getElementById("resultado");
    try {
        let res = await criar_requisicao(pegar_URL_com_id(id), {
            method: "DELETE"
        })
        json = await res.json();
        if (json == null) {
            throw new Error(`Id Invalido, Id Usado foi : ${id}`)
        }
        resultado.innerText = `Post na posição ${id} foi apagado`
    } catch(error){
        console.log(error.message);
        resultado.innerText = "Request Invalido"
    }
}

async function cadastrar_usuario(_data){
    let resultado = document.getElementById("resultado");
    try{

        let res = await criar_requisicao(pegar_url_do_register(), {
            method: "POST",
            headers:{
                "Content-Type": "application/json"
            },
            body: JSON.stringify(_data,)
        })
        const data = await parseResponse(res);
        if (!res.ok) {
            throw new Error(data || `primeiro ${res.status} `);
        }
        const token = await data.token
        console.log("token" + token)
        localStorage.setItem("token", token)

        alert("Token " + token)
        mudar_de_pagina("/FrontEnd/Html/PaginaHome.html",1)
    } catch(error){
        console.log(error.message)
        alert(error.message)
    }
}
async function logar_usuario(_data){
    try{
        let res = await criar_requisicao(pegar_url_do_login(), {
            method: "POST",
            headers:{
                "Content-Type": "application/json"
            },
            body: JSON.stringify(_data)
        })

        const data = await parseResponse(res);

        const token = data.token;

        if (!res.ok){
            console.log("status " + res.status);
            throw new Error(data || `segundo ${res.status} `)
        }
        localStorage.setItem("token",token);

        mudar_de_pagina("/FrontEnd/Html/PaginaHome.html",1)

    } catch(error){
        console.log(error.message);
    }
}

async function parseResponse(res) {
    const contentType = res.headers.get("content-type");

    if (contentType && contentType.includes("application/json")) {
        return await res.json();
    }

    if (contentType && contentType.includes("text/plain")) {
        return await res.text();
    }

    return null;
}

