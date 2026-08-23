import ProductCard from "./ProductCard";
import "../css/Products.css";
import { useEffect, useState } from "react";
import axios from "axios";

function Products() {
  const BASE_URL = "http://localhost:8080/";

  const [productList, setProductList] = useState<any[]>([]);

  const getProducts = async () => {
    try {
      const response = await axios.get(
        BASE_URL + "rest/api/product/list?size=100&sort=imageUrl,desc",
      );
      setProductList(response.data.content);
    } catch (error) {
      console.error("Products could not be fetched:", error);
    }
  };

  useEffect(() => {
    getProducts();
  }, []);

  return (
    <div className="products-container">
      {productList.map((product) => {
        return <ProductCard key={product.sku} product={product} />;
      })}
    </div>
  );
}

export default Products;
