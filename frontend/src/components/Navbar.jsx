import { Link } from "react-router-dom";

function Navbar() {
  return (
    <nav className="bg-white shadow-sm fixed w-full z-50">
      <div className="max-w-7xl mx-auto px-6 py-4 flex justify-between items-center">
        
        {/* Logo */}
        
        <Link 
            to="/" 
            className="text-gray-700 hover:text-[#667eea] transition"
          >
            <h2 className="text-2xl font-bold text-[#667eea]">
          MyShop
        </h2>
          </Link>

        {/* Links */}
        <div className="space-x-8 font-medium">
          
          <Link 
            to="/cart" 
            className="text-gray-700 text-xl hover:text-[#667eea] transition"
          >
            Cart
          </Link>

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
        </div>
      </div>
    </nav>
  );
}

export default Navbar;