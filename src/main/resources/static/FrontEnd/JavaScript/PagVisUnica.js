localStorage.setItem("botaoAtual", 3)
botaoAtual = Number(localStorage.getItem("botaoAtual"));

async function vai(){
    let valor = document.getElementById("IdEscolhido").value;
    await pegar_post(valor);
    setInterval(async () =>{
        try{
            await pegar_post(valor)
        } catch(error){
            console.log(error)
        }

    },2000)
}