import axios from "axios";
import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import { login } from "../store/authSlice";
import "./styles/Login.css";

function Login() {
    const [formData, setFormData] = useState({ email: "", password: "" });
    const [error, setError] = useState("");
    const [type, setType] = useState("password");

    const navigate = useNavigate();
    const dispatch = useDispatch();
    const user = useSelector((state) => state.auth.user);

    useEffect(() => {
        if (user) {
            navigate(`/dashboard/${user.userId}`);
        }
    }, [user, navigate]);

    const handleToggle = () => {
        setType(prev => prev === "password" ? "text" : "password");
    };

    const handleSubmit = (e) => {
        e.preventDefault();
        axios
            .post(`/api/users/login`, formData)
            .then((res) => {
                dispatch(login(res.data));
                navigate(`/dashboard/${res.data.userId}`);
            })
            .catch((err) => {
                setError(err.response?.data?.message || "Login failed. Please try again.");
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
                <div className="password-wrapper">
                    <input
                        type={type}
                        placeholder="Password"
                        value={formData.password}
                        onChange={(e) => setFormData({ ...formData, password: e.target.value })}
                        required
                    />
                    <button type="button" className="toggle-btn" onClick={handleToggle}>
                        {type === "password" ? "Show" : "Hide"}
                    </button>
                </div>

                <button type="submit">Login</button>
            </form>
            {error && <p className="error-message">{error}</p>}
        </div>
    );
}

export default Login;