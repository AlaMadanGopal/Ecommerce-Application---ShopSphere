import Navbar from "../components/Navbar";
import ProductCard from "../components/ProductCard";
import { useNavigate } from "react-router-dom";

function Home() {
  const navigate = useNavigate();
  const products = [
    { id: 1, name: "Laptop", price: 75000 },
    { id: 2, name: "Headphones", price: 2500 },
    { id: 3, name: "Smart Watch", price: 5000 },
    { id: 4, name: "Mobile Phone", price: 30000 },
  ];

  return (
    <div className="bg-gray-100 min-h-screen">
      <Navbar />

      {/* Hero Section */}
      <section className="bg-gradient-to-br from-[#667eea] to-[#764ba2] text-white py-24 text-center">
        <h1 className="text-5xl font-bold mb-6">Welcome to MyShop</h1>
        <p className="text-lg mb-8">Best products at best prices</p>
        <button onClick={() => navigate("/products")} className="bg-white text-[#667eea] px-8 py-3 rounded-full font-semibold hover:bg-gray-200 transition">
          Shop Now
        </button>
      </section>

      {/* Product Section */}
      <section className="max-w-6xl mx-auto px-6 py-16">
        <h2 className="text-3xl font-bold text-center mb-12">
          Featured Products
        </h2>

        {/* <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-8">
          {products.map((product) => (
            <ProductCard key={product.id} product={product} />
          ))}
        </div> */}
      </section>

      {/* Footer */}
      <footer className="bg-gray-900 text-white text-center py-6">
        © 2026 MyShop. All Rights Reserved.
      </footer>
    </div>
  );
}

export default Home;