import axios from 'axios';
import { useState } from "react";
function ProductCard({ product, cartItems,fetchCart }) {
  const isInCart = cartItems.some(
    item => item.product.id === product.id
  );
  const addToCart = async () => {

    try {
      const token = localStorage.getItem("token");

      await axios.post(
        `http://localhost:8081/cart/add/product/${product.id}`,
        {},
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }
      );
      fetchCart();
      
      alert("Added to cart ✅");

    } catch (err) {
      console.error("Add to cart failed", err);
    }
  }
  return (
    <div className="bg-white rounded-2xl shadow-lg overflow-hidden hover:shadow-xl transition">

      <div className="h-52 overflow-hidden">
       {console.log(product.thumbnail)}
        <img
          src={product.thumbnail}
          alt={product.title}
          className="w-full h-full object-cover"
        />
      </div>

      <div className="p-5">
        <h3 className="text-lg font-semibold mb-2">
          {product.title}
        </h3>

        <p className="text-xl font-bold text-[#667eea] mb-3">
          ₹ {product.price}
        </p>
      {isInCart ? (
        <button className="w-full bg-green-500 text-white px-4 py-2 rounded-xl">
          Added to cart
        </button>
      ) : (
        <button onClick={addToCart} className="w-full bg-[#667eea] text-white py-2 rounded-xl hover:bg-[#5a67d8] transition">
          Add to Cart
        </button>
      )}
      </div>
    </div>
  );
}

export default ProductCard;