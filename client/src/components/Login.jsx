import axios from "axios";
import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import { login } from "../store/authSlice";
import "./styles/Login.css";

function Login() {
    const [formData, setFormData] = useState({ email: "", password: "" });

    const navigate = useNavigate();
    const dispatch = useDispatch();
    const user = useSelector((state) => state.auth.user);

    if (user !== null) {
        navigate(`/dashboard/${user.userId}`);
    }

    const handleSubmit = (e) => {
        e.preventDefault();
        axios
            .post(`/api/users/login`, formData)
            .then((res) => {
                dispatch(login(res.data));
                navigate(`/dashboard/${res.data.userId}`);
            })
            .catch((err) => {
                console.error("Login failed:", err);
            });
    };

    return (
        <div className="login-container">
            <h2>Login</h2>
            <form onSubmit={handleSubmit}>
                <input
                    type="email"
                    placeholder="Email"
                    value={formData.email}
                    onChange={(e) => setFormData({ ...formData, email: e.target.value })}
                    required
                />
                <input
                    type="password"
                    placeholder="Password"
                    value={formData.password}
                    onChange={(e) => setFormData({ ...formData, password: e.target.value })}
                    required
                />
                <button type="submit">Login</button>
            </form>
        </div>
    );
}
export default Login;