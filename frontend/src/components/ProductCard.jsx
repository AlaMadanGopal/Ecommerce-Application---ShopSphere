function ProductCard({ product }) {
  return (
    <div className="bg-white rounded-2xl shadow-lg overflow-hidden hover:shadow-xl transition">

      <div className="h-52 overflow-hidden">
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

        <button className="w-full bg-[#667eea] text-white py-2 rounded-xl hover:bg-[#5a67d8] transition">
          Add to Cart
        </button>
      </div>
    </div>
  );
}

export default ProductCard;