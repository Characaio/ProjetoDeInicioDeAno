localStorage.setItem("botaoAtual",2)
botaoAtual = Number(localStorage.getItem("botaoAtual"));

pegar_posts()

setInterval(async () =>{
    try{
        pegar_posts()
    } catch(error){
        console.log(error)
    }

},2000)
