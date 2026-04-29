const API = "http://localhost:8080";

function cadastrarCliente() {
    const nome = document.getElementById("nomeCliente").value;
    const email = document.getElementById("emailCliente").value;

    if (!nome || !email) {
        alert("Preencha todos os campos!");
        return;
    }

    fetch(`${API}/clientes`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ nome, email })
    })
    .then(res => {
        if (!res.ok) throw new Error("Erro ao cadastrar cliente");
        return res.json();
    })
    .then(() => alert("Cliente cadastrado!"))
    .catch(err => alert(err.message));
}


function cadastrarPedido() {
    const descricao = document.getElementById("descricaoPedido").value;
    const valorTotal = document.getElementById("valorPedido").value;
    const clienteId = document.getElementById("clienteId").value;

    if (!descricao || !valorTotal || !clienteId) {
        alert("Preencha todos os campos!");
        return;
    }

    fetch(`${API}/pedidos`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            descricao,
            valorTotal,
            clienteId
        })
    })
    .then(res => {
        if (!res.ok) throw new Error("Erro ao cadastrar pedido");
        return res.json();
    })
    .then(() => alert("Pedido cadastrado!"))
    .catch(err => alert(err.message));
}

function listarClientes() {
    fetch(`${API}/clientes`)
        .then(res => res.json())
        .then(data => {
            document.getElementById("lista").textContent =
                JSON.stringify(data, null, 2);
        });
}

function listarPedidos() {
    fetch(`${API}/pedidos`)
        .then(res => res.json())
        .then(data => {
            document.getElementById("lista").textContent =
                JSON.stringify(data, null, 2);
        });
}


function buscarCliente() {
    const nome = document.getElementById("buscaNome").value;

    fetch(`${API}/clientes/buscar?nome=${nome}`)
        .then(res => res.json())
        .then(data => {
            document.getElementById("resultadoBusca").innerHTML =
                JSON.stringify(data, null, 2);
        })
        .catch(() => {
            alert("Erro na busca");
        });
}