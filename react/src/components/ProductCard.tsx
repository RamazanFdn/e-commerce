import { useState } from "react";
import "../css/ProductCard.css";

type Product = {
  description: string;
  active: boolean;
  available: boolean;
  brand: string;
  category: string;
  discount: number;
  featured: boolean;
  imageUrl: string;
  name: string;
  price: number;
  sku: string;
  slug: string;
  stock: number;
};

type ProductCardProps = {
  product: Product;
};

function ProductCard({ product }: ProductCardProps) {
  const [amount, setAmount] = useState(0);
  function increase() {
    if (amount < 20) {
      setAmount(amount + 1);
    }
  }
  function decrease() {
    if (amount > 0) {
      setAmount(amount - 1);
    }
  }

  return (
    <div className="product-card">
      <div className="product-image">
        <img src={product.imageUrl} alt={product.description} />
      </div>
      <h4 className="name">{product.brand}</h4>
      <p className="description">{product.description}</p>
      <p className="price">{product.price.toFixed(2)}</p>
      <div className="add-chart-buttons">
        <button onClick={decrease}>-</button>
        <span>{amount}</span>
        <button onClick={increase}>+</button>
      </div>
    </div>
  );
}

export default ProductCard;
