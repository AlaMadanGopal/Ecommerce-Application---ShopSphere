import { BrowserRouter, Routes, Route } from "react-router-dom";
import Home from "./pages/Home";
import Login from "./pages/Login";
import Register from "./pages/Register";
import Products from "./pages/Products";
import Cart from "./pages/Cart";
import ProtectedRoute from "./ProtectedRoute";
function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={
      <ProtectedRoute>
              <Home />
            </ProtectedRoute>} />
        <Route path="/products" element={ <ProtectedRoute>
              <Products />
            </ProtectedRoute>} />
        <Route path="/cart" element={
       <ProtectedRoute>
              <Cart />
            </ProtectedRoute>} />
        
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;