import { Button, colors, InputAdornment, TextField } from "@mui/material";
import { useState } from "react";
import { FaUserCircle } from "react-icons/fa";
import "../css/LoginPage.css";
import { useNavigate } from "react-router-dom";
import { PiPasswordBold } from "react-icons/pi";
import axios from "axios";

function LoginPage() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const BASE_URL = "http://localhost:8080/authenticate";

  interface AuthRequest {
    username: String;
    password: String;
  }

  async function authenticate(reqbody: AuthRequest) {
    try {
      const response = await axios.post(BASE_URL, reqbody);

      if (response.status == 200) {
        navigate("/home");
      }
    } catch (error) {
      console.error(error);
    }
  }

  function submitForm(): AuthRequest {
    return {
      username,
      password,
    };
  }

  return (
    <div className="login center flex-column">
      <h1
        style={{
          color: colors.common.white,
        }}
      >
        REGISTER
      </h1>

      <div className="login-form flex-row center">
        <TextField
          className="input"
          id="username"
          type="text"
          placeholder="Username"
          value={username}
          onChange={(e) => {
            setUsername(e.target.value);
          }}
          slotProps={{
            input: {
              startAdornment: (
                <InputAdornment position="start">
                  <FaUserCircle />
                </InputAdornment>
              ),
            },
          }}
          variant="standard"
        />
        <TextField
          className="input"
          id="password"
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => {
            setPassword(e.target.value);
          }}
          slotProps={{
            input: {
              startAdornment: (
                <InputAdornment position="start">
                  <PiPasswordBold />
                </InputAdornment>
              ),
            },
          }}
          variant="standard"
        />
      </div>
      <div className="center" style={{ marginTop: 7 }}>
        <Button
          sx={{
            color: colors.green[500],
            backgroundColor: colors.blueGrey[500],
          }}
          onClick={() => {
            navigate("/register");
          }}
        >
          REGISTER
        </Button>
        <Button
          onClick={() => {
            authenticate(submitForm());
          }}
          sx={{
            color: colors.green[300],
            backgroundColor: colors.deepOrange[500],
            marginLeft: "5px",
          }}
        >
          BEGIN SHOPPING
        </Button>
      </div>
    </div>
  );
}

export default LoginPage;
