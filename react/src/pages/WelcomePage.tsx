import { useNavigate } from "react-router-dom";
import "../css/WelcomePage.css";
import { Button, colors } from "@mui/material";
function WelcomePage() {
  const navigate = useNavigate();
  return (
    <div className="welcome flex-column">
      <div>
        <h1 style={{ margin: 0 }} className="flex-center">
          WELCOME
        </h1>
      </div>
      <div className="flex-row flex-center buttons">
        <Button
          sx={{
            color: colors.green[500],
            backgroundColor: colors.blueGrey[500],
            margin: 3,
          }}
          onClick={() => {
            navigate("/register");
          }}
        >
          REGISTER
        </Button>
        <Button
          sx={{
            color: colors.green[500],
            backgroundColor: colors.blueGrey[500],
          }}
          onClick={() => {
            navigate("/login");
          }}
        >
          LOGIN
        </Button>
      </div>
    </div>
  );
}

export default WelcomePage;
