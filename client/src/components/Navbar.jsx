import { NavLink } from "react-router-dom";
import "./styles/Navbar.css";
import { useDispatch, useSelector } from "react-redux";
import { logout } from "../store/authSlice";

function Navbar() {
    const dispatch = useDispatch();
    const user = useSelector((state) => state.auth.user);

    const handleLogout = () => {
        dispatch(logout());
        window.location.href = "/login";
    };

    return (
        <nav className="navbar">
            <h2 className="navbar-logo">Fitness Tracker</h2>
            <ul className="navbar-links">
                <li>

                    {!user && (
                        <>
                            <NavLink to="/login" className="nav-link">Login</NavLink>
                            <span className="separator">|</span>
                            <NavLink to="/register" className="nav-link">Register</NavLink>
                        </>
                    )}
                    {user && (
                        <>
                            {/* <NavLink to="/" className="nav-link">Home</NavLink>
                            <span className="separator">|</span> */}

                            <NavLink to={`/dashboard/${user.userId}`} className="nav-link">
                                Dashboard
                            </NavLink>
                            <span className="separator">|</span>
                            <NavLink to={`/activity-logs/${user.userId}`}>
                                Activity Logs
                            </NavLink>
                            <span className="separator">|</span>
                            <button onClick={handleLogout}>Logout</button>
                        </>
                    )}
                </li>
            </ul>
        </nav>
    );
}

export default Navbar;
