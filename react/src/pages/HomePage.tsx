import Header from "../components/Header";
import Products from "../components/Products";
import "../css/HomePage.css";

function HomePage() {
  return (
    <>
      <div className="home-container">
        <Header></Header>
        <Products></Products>
      </div>
    </>
  );
}

export default HomePage;
