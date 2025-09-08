import { useEffect } from 'react';
import { NavLink, useNavigate } from 'react-router-dom';

const Home = () => {
    const navigate = useNavigate();

    const loggedInUser = localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")).username : null;

    const loggedInUserId = localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")).userId : null;

    console.log("Logged in user ID:", loggedInUserId);
    console.log("Logged in user:", loggedInUser);

    useEffect(() => {
        if (!loggedInUser) {
            navigate('/login');
        }
    }, [loggedInUser, navigate]);

    return (
        <div>
            Hi, {loggedInUser}
            <br /> <br />
            {loggedInUserId &&
                <button>
                    <NavLink to={`/activity-logs/${loggedInUserId}`}>
                        View Activity Logs
                    </NavLink>
                </button>
            }
        </div>
    )
}

export default Home