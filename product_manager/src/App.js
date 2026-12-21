import "./App.css";
import { useEffect, useState } from "react";
import api from "./api";

function App() {
  const [products, setProducts] = useState([]);

const [product, setProduct] = useState({
  pId: "",
  pName: "",
  pDescription: "",
  pPrice: "",
  pQuantity: ""
});

  // Load all products
  const loadProducts = async () => {
    try {
      const response = await api.get("/products");
      setProducts(response.data);
    } catch (error) {
      console.error("Error loading products:", error);
    }
  };

  useEffect(() => {
    loadProducts();
  }, []);

  // Handle input changes
  const handleChange = (e) => {
    setProduct({
      ...product,
      [e.target.name]: e.target.value
    });
  };

const editProduct = (p) => {
  setProduct({
    pId: p.pId,
    pName: p.pName,
    pDescription: p.pDescription,
    pPrice: p.pPrice,
    pQuantity: p.pQuantity
  });
};

  // Save product
const saveProduct = async () => {
  try {

    if (product.pId) {
      // UPDATE
      await api.put(`/products/${product.pId}`, product);
    } else {
      // CREATE
      await api.post("/products", product);
    }

    setProduct({
      pId: "",
      pName: "",
      pDescription: "",
      pPrice: "",
      pQuantity: ""
    });

    loadProducts();

  } catch (error) {
    console.error("Error saving product:", error);
  }
};

const deleteProduct = async (id) => {
  try {
    await api.delete(`/products/${id}`);
    loadProducts();
  } catch (error) {
    console.error("Error deleting product:", error);
  }
};
const updateProduct = async (id) => {
  try {
    await api.get(`/products/${id}`);
    loadProducts();
  } catch (error) {
    console.error("Error deleting product:", error);
  }
};

  return (
    <div className="container" style={{ padding: "20px" }}>
      <h2>Product Manager</h2>

      <div style={{ marginBottom: "20px" }}>
        <input
          type="text"
          name="pName"
          placeholder="Product Name"
          value={product.pName}
          onChange={handleChange}
        />

        <br />
        <br />

        <input
          type="text"
          name="pDescription"
          placeholder="Product Description"
          value={product.pDescription}
          onChange={handleChange}
        />

        <br />
        <br />

        <input
          type="number"
          name="pPrice"
          placeholder="Price"
          value={product.pPrice}
          onChange={handleChange}
        />

        <br />
        <br />

        <input
          type="number"
          name="pQuantity"
          placeholder="Quantity"
          value={product.pQuantity}
          onChange={handleChange}
        />

        <br />
        <br />

<button onClick={saveProduct}>
  {product.pId ? "Update Product" : "Save Product"}
</button>
      </div>

      <hr />
<div className="table-container">
      <h3>Product List</h3>

      <table border="1" cellPadding="10" style={{ borderCollapse: "collapse" }}>
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Description</th>
            <th>Price</th>
            <th>Quantity</th>
            <th>Delete</th>
             <th>Edit</th>
          </tr>
        </thead>

        <tbody>
          {products.map((p) => (
            <tr key={p.pId}>
              <td>{p.pId}</td>
              <td>{p.pName}</td>
              <td>{p.pDescription}</td>
              <td>{p.pPrice}</td>
              <td>{p.pQuantity}</td>
              <td>
                <button onClick={() => deleteProduct(p.pId)}>
                  Delete
                </button>
              </td>
               <td>
                <button onClick={() => editProduct(p)}>
                  Edit
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
    </div>
  );
}


export default App;