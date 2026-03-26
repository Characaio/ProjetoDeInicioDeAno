async function atualizar() {
    try {
        const res = await fetch("/_health");
        const data = await res.json();

        document.getElementById("health").textContent =
            JSON.stringify(data, null, 2);
    } catch (error ){
        document.getElementById("health").textContent =
            JSON.stringify({status: "Down"})
    }
}

setInterval(atualizar, 1000);
atualizar();