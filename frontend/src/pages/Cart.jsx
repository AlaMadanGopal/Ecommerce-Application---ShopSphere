import React, { useEffect, useState } from "react";
import axios from "axios";
import Navbar from "../components/Navbar";
const Cart = () => {
  const [cartItems, setCartItems] = useState([]);
  const token = localStorage.getItem("token"); // JWT stored in localStorage


  // Fetch cart items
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
    fetchCart();
  }, []);

  // Update quantity
  const updateQty = async (id, qty) => {
    try {
      await axios.patch(`http://localhost:8081/cart/update/${id}?qty=${qty}`, {}, {
        headers: { Authorization: `Bearer ${token}` },
      });
      fetchCart(); // Refresh cart
    } catch (err) {
      console.error("Failed to update quantity", err);
    }
  };

  // Remove item
  const removeItem = async (id) => {
    try {
      console.log(id);
      await axios.delete(`http://localhost:8081/cart/remove/${id}`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      fetchCart(); // Refresh cart
    } catch (err) {
      console.error("Failed to remove item", err);
    }
  };

  // Total price
  const total = cartItems.reduce((acc, item) => acc + item.product.price * item.quantity, 0);

  return (
    <div className="bg-gray-100 min-h-screen">
      <Navbar />

      <div className="pt-24 px-6 max-w-6xl mx-auto pb-10">
        <h1 className="text-3xl font-bold mb-6 text-gray-800">
          Your Cart 🛒
        </h1>

        {cartItems.length === 0 ? (
          <p className="text-gray-500 text-center mt-20 text-lg">
            Your cart is empty
          </p>
        ) : (
          <div className="space-y-5">
            {cartItems.map((item) => (
              <div
                key={item.id}
                className="flex items-center justify-between bg-white p-5 rounded-2xl shadow-md hover:shadow-lg transition"
              >
                <div className="flex items-center space-x-5">
                  <img
                    src={item.product.thumbnail}
                    alt={item.product.name}
                    className="w-24 h-24 object-cover rounded-xl border"
                  />

                  <div>
                    <h2 className="text-lg font-semibold text-gray-800">
                      {item.product.name}
                    </h2>

                    <p className="text-[#667eea] font-bold mt-1">
                      ₹ {item.product.price}
                    </p>

                    <div className="flex items-center mt-3 space-x-3">
                      <button
                        onClick={() => updateQty(item.id, item.quantity - 1)}
                        disabled={item.quantity <= 1}
                        className="px-3 py-1 bg-gray-200 rounded-lg hover:bg-gray-300 disabled:opacity-50"
                      >
                        -
                      </button>

                      <span className="font-semibold text-gray-700">
                        {item.quantity}
                      </span>

                      <button
                        onClick={() => updateQty(item.id, item.quantity + 1)}
                        className="px-3 py-1 bg-gray-200 rounded-lg hover:bg-gray-300"
                      >
                        +
                      </button>
                    </div>
                  </div>
                </div>

                <button
                  onClick={() => removeItem(item.id)}
                  className="px-4 py-2 bg-red-500 text-white rounded-xl hover:bg-red-600 transition"
                >
                  Remove
                </button>
              </div>
            ))}

            <div className="mt-6 flex flex-col items-end gap-3">


              <p className="text-xl font-bold text-gray-800">
                Total: ₹ {total.toFixed(2)}
              </p>


              <button
                className="w-full bg-[#667eea] text-white py-3 rounded-xl hover:bg-[#5a67d8] transition"
              >
                Checkout
              </button>

            </div>

          </div>
        )}
      </div>
    </div>
  );
};

export default Cart;