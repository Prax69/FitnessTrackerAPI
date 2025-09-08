import React from 'react'
import { Navigate, useParams } from 'react-router-dom';

const ProtectedRoute = ({ children }) => {

    const loggedInUserId = localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")).userId : null;
    const { userId } = useParams();

    console.log(loggedInUserId, userId);

    if (!loggedInUserId) {
        return <Navigate to="/login" />;
    }

    if (loggedInUserId !== userId) {
        return <Navigate to={`/dashboard/${loggedInUserId}`} />;
    }
    return children;
}

export default ProtectedRoute