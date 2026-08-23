import { useNavigate } from "react-router-dom";
import "../css/Header.css";
import logo from "../images/logo.png";
import { FaUserCircle } from "react-icons/fa";

function Header() {
  const navigate = useNavigate();

  return (
    <div className="header-container">
      <div className="header">
        <div className="logo">
          <img
            style={{ cursor: "pointer" }}
            src={logo}
            alt="e-commerce logo"
            onClick={() => {
              navigate("/home");
            }}
          />
          <span>e-commerce</span>
        </div>
        <div className="search-bar">
          <input type="text" placeholder="search for something" />
        </div>
        <div className="user-chart">
          <FaUserCircle />
        </div>
      </div>
    </div>
  );
}

export default Header;
