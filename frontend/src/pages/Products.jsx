import { useEffect, useState } from "react";
import ProductCard from "../components/ProductCard";
import Navbar from "../components/Navbar";
import axios from "axios";

function Products() {
  const [products, setProducts] = useState([]);
  const [cartItems, setCartItems] = useState([]);
  const token = localStorage.getItem("token"); 
  const fetchProducts = async () => {
      try {
        const res = await axios.get("http://localhost:8081/products", {
          headers: {
            Authorization: `Bearer ${token}`, 
          },
        });
        console.log(res)
        setProducts(res.data);
      } catch (err) {
        console.error("Failed to fetch products", err);
      }
    };
    const fetchCart = async () => {
    try {
      const res = await axios.get(`http://localhost:8081/cart/user`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      console.log(res.data);
      setCartItems(res.data);
    } catch (err) {
      console.error("Failed to fetch cart", err);
    }
  };
  useEffect(() => {
    
    
    fetchProducts();
    fetchCart();
  }, []);

  return (
    <>
    <Navbar/>
    <div className="pt-24 px-6 max-w-7xl mx-auto">
        
      <h1 className="text-3xl font-bold mb-8">All Products</h1>

      <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-8">
        {products.map(product => (

          <ProductCard key={product.id} product={product} cartItems={cartItems} fetchCart={fetchCart} />
        
        ))}
      </div>
    </div>
    </>
  );

}

export default Products;