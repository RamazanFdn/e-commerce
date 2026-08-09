import "../css/RegisterPage.css";
import { Button, InputAdornment, TextField } from "@mui/material";
import { FaUserCircle } from "react-icons/fa";
import { MdAlternateEmail } from "react-icons/md";
import { PiPasswordBold, PiPasswordFill } from "react-icons/pi";

import { BsCalendar2Date } from "react-icons/bs";
import { useState } from "react";

import axios from "axios";

function RegisterPage() {
  const [username, setUsername] = useState("");
  const [email, setEmail] = useState("");
  const [birthDate, setBirthdate] = useState("");
  const [password, setPassword] = useState("");
  const [confirmPassword, setConfirmPassword] = useState("");

  const BASE_URL = "http://localhost:8080/register";

  function clearForm() {
    setUsername("");
    setEmail("");
    setBirthdate("");
    setPassword("");
    setConfirmPassword("");
  }

  interface RegisterRequest {
    username: string;
    email: string;
    password: string;
    birthDate: string;
  }

  function submitForm(): RegisterRequest {
    return {
      username,
      email,
      password,
      birthDate,
    };
  }

  async function register(reqbody: RegisterRequest) {
    try {
      console.log(reqbody);
      const response = await axios.post(BASE_URL, reqbody);

      console.log(response.data);
    } catch (error) {
      console.error(error);
    }
  }
  return (
    <div className="register center">
      <div>
        <form action="submit">
          <div className="register-form flex-column">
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
              id="email"
              className="input"
              placeholder="Email"
              type="email"
              value={email}
              onChange={(e) => {
                setEmail(e.target.value);
              }}
              slotProps={{
                input: {
                  startAdornment: (
                    <InputAdornment position="start">
                      <MdAlternateEmail />
                    </InputAdornment>
                  ),
                },
              }}
              variant="standard"
            />
            <TextField
              id="birthdate"
              className="input"
              type="date"
              value={birthDate}
              onChange={(e) => {
                setBirthdate(e.target.value);
              }}
              slotProps={{
                input: {
                  startAdornment: (
                    <InputAdornment position="start">
                      <BsCalendar2Date />
                    </InputAdornment>
                  ),
                },
              }}
              variant="standard"
            />
            <TextField
              id="password"
              className="input"
              placeholder="Password"
              type="password"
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
            <TextField
              id="confirm-password"
              className="input"
              placeholder="Confirm Password"
              type="password"
              value={confirmPassword}
              onChange={(e) => {
                setConfirmPassword(e.target.value);
              }}
              slotProps={{
                input: {
                  startAdornment: (
                    <InputAdornment position="start">
                      <PiPasswordFill />
                    </InputAdornment>
                  ),
                },
              }}
              variant="standard"
            />
          </div>
          <div className="register-buttons flex-row">
            <Button
              className="register-btn"
              onClick={() => {
                register(submitForm());
              }}
            >
              Register
            </Button>
            <Button className="clear-btn" onClick={clearForm}>
              Clear
            </Button>
          </div>
        </form>
      </div>
    </div>
  );
}

export default RegisterPage;
