import { useState } from "react";
import { useDispatch } from "react-redux";
import { addUser, fetchUsers } from "../store/userSlice";
import { useNavigate } from "react-router-dom";
import "./styles/Register.css";

const Register = () => {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const [error, setError] = useState("");
  const initForm = { userId: 0, username: "", email: "", password: "" };
  const [formData, setFormData] = useState(initForm);

  const handleChange = (key, value) => {
    setFormData((prev) => ({ ...prev, [key]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await dispatch(addUser(formData)).unwrap();
      await dispatch(fetchUsers()).unwrap();
      setFormData(initForm);
      navigate("/login");
    } catch (err) {
      setError(err.response?.data?.message || "Register failed. Please try again.");
      setFormData(initForm);
    }
  };

  return (
    <div className="register-container">
      <h2>Create a New Account</h2>
      {error && <p className="error-message">{error}</p>}
      <form onSubmit={handleSubmit} className="register-form">
        <input
          type="number"
          placeholder="User ID"
          value={formData.userId}
          onChange={(e) => handleChange("userId", Number(e.target.value))}
          required
        />
        <input
          type="text"
          placeholder="Username"
          value={formData.username}
          onChange={(e) => handleChange("username", e.target.value)}
          required
        />
        <input
          type="email"
          placeholder="Email"
          value={formData.email}
          onChange={(e) => handleChange("email", e.target.value)}
          required
        />
        <input
          type="password"
          placeholder="Password"
          value={formData.password}
          onChange={(e) => handleChange("password", e.target.value)}
          required
        />
        <button type="submit">Register</button>
      </form>

      <p>
        Already have an account?{" "}
        <span
          className="link"
          onClick={() => navigate("/login")}
          style={{ cursor: "pointer", color: "blue" }}
        >
          Login here
        </span>
      </p>
    </div>
  );
};

export default Register;