import { useEffect, useState } from "react";
import axios from "axios";

function App() {
  const [produtos, setProdutos] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/produtos")
        .then(response => {
          console.log(response.data);
          setProdutos(response.data);
        })
        .catch(error => {
          console.error("Erro ao buscar produtos:", error);
        });
  }, []);

  return (
      <div>
        <h1>Lista de Produtos</h1>

        {produtos.map(produto => (
            <div key={produto.id}>
              <p>{produto.nome}</p>
              <p>{produto.preco}</p>
            </div>
        ))}
      </div>
  );
}

export default App;