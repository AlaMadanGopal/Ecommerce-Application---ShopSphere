import { Link,useNavigate } from "react-router-dom";

function Navbar() {
  const navigate = useNavigate();
  const token = localStorage.getItem("token");
  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/login");
  };

  return (
    <nav className="bg-white shadow-sm fixed w-full z-50">
      <div className="max-w-7xl mx-auto px-6 py-4 flex justify-between items-center">
        
        {/* Logo */}
        
        <Link 
            to="/" 
            className="text-gray-700 hover:text-[#667eea] transition"
          >
            <h2 className="text-2xl font-bold text-[#667eea]">
          ShopSphere
        </h2>
          </Link>

        {/* Links */}
        <div className="space-x-8 font-medium">
          <Link 
            to="/products" 
            className="bg-[#667eea] text-white px-5 py-2 rounded-xl hover:bg-[#5a67d8] transition"
          >
            Products
          </Link>
          <Link 
            to="/cart" 
            className="text-white text-2xl p-2 transition"
          >
            🛒
          </Link>
          {!token && (
          <>
          <Link 
            to="/login" 
            className="bg-[#667eea] text-white px-5 py-2 rounded-xl hover:bg-[#5a67d8] transition"
          >
            Login
          </Link>

          <Link 
            to="/register" 
            className="bg-[#667eea] text-white px-5 py-2 rounded-xl hover:bg-[#5a67d8] transition"
          >
            Register
          </Link>
          </>
          )}

          {token && (
          <button
            onClick={handleLogout}
            className="bg-red-600 hover:bg-red-700 text-white px-5 py-2 rounded-xl"
          >
            Logout
          </button>
        )}
        </div>
      </div>
    </nav>
  );
}

export default Navbar;