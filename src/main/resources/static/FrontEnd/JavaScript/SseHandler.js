const eventSource = new EventSource("/stream")

eventSource.onmessage = function(event) {
    console.log("foi:", event.data);
    let valor = event.data
    if (valor.includes("AtualizarPostUnico")) {

        let id = Number(valor.at(-1))
        pegar_post(id)
    }


    if (valor === "AtualizarPost"){
        pegar_posts();

    }
}