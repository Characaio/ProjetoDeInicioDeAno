localStorage.setItem("botaoAtual", 5)
botaoAtual = Number(localStorage.getItem("botaoAtual"));
let idEscolhido
let Data
function vai(){
    criar_dados()
    idEscolhido = document.getElementById("IdEscolhido").value;

    inserir_dados(Data)
}

let CampoDosForms = `
        <form id="formPost">
            <label for="titulo">Titulo: <input id="titulo" type="text"></label><br><br>
            <label for="criador">Criador: <input id="criador" type="text"></label><br><br>
            <label for="conteudo">Conteudo: <input id="conteudo" type="text"></label><br><br>
            <fieldset>
                <legend>Tags</legend>
                <label><input type="checkbox" name="tags" value="Lindo"> Lindo</label>
                <label><input type="checkbox" name="tags" value="Foda"> Foda</label>
                <label><input type="checkbox" name="tags" value="Cadencioso"> Cadencioso</label>
                <br><br>
            </fieldset>
            <Label for="imagens">Imagens: <br><br> </Label><input id="imagens" type="file" multiple="multiple"> <br>

            <br>
            <button type="submit">Enviar</button> <span id="resultado"> </span>
        </form>
    `
function criar_dados(){
    let divForm = document.getElementById('DivDoForm');

    divForm.innerHTML = CampoDosForms;

    document.getElementById("formPost").addEventListener("submit",postar_update)

}

async function inserir_dados(){
    let Data = await pegar_post_em_JSON(idEscolhido)
    console.log(Data)
    let title = document.getElementById("titulo").value = Data.title;
    let criador = document.getElementById("criador").value = Data.criador;
    let conteudo = document.getElementById("conteudo").value = Data.conteudo;

    let tagsMarcadas = document.querySelectorAll("input[name=tags]");
    let TagsExistentes = Data.tags;

    tagsMarcadas.forEach(tag => {
        if (TagsExistentes.includes(tag.value)){
            tag.checked = true
        }
    })
}

async function postar_update() {
    document.getElementById("formPost").addEventListener("submit", event => {
        event.preventDefault();
        let formData = new FormData()
        let title = document.getElementById("titulo").value;
        let criador = document.getElementById("criador").value;
        let conteudo = document.getElementById("conteudo").value;

        let tagsMarcadas = document.querySelectorAll("input[name=tags]:checked");
        let tags = Array.from(tagsMarcadas).map(cb => cb.value)

        let data = JSON.stringify({
            title:title,
            criador:criador,
            conteudo:conteudo,
            tags:tags}
            , null, 2);

        formData.append('post', new Blob([data], {type: "application/json"}));

        let arquivos = document.getElementById("imagens").files;
        for (let i = 0; i < arquivos.length; i++) {
            formData.append("imagens", arquivos[i]);
        }

        atualizar_post(idEscolhido,formData)


    })
}