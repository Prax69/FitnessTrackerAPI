import { useEffect, useState, useRef } from "react";
import axios from "axios";

export const useDashboardData = (userId, intervalMs = 60000) => {
    const [dashboardData, setDashboardData] = useState(null);
    const [timeLeft, setTimeLeft] = useState(intervalMs / 1000); 
    const intervalRef = useRef(null);
    const countdownRef = useRef(null);


    const fetchDashboard = () => {
        if (!userId) return;
        axios
            .get(`/api/dashboard/workouts/${userId}`)
            .then((res) => setDashboardData(res.data))
            .catch((err) => console.error("Error fetching dashboard:", err));
    };

    useEffect(() => {
        if (!userId) return;


        fetchDashboard();


        setTimeLeft(intervalMs / 1000);

        intervalRef.current = setInterval(() => {
            fetchDashboard();
            setTimeLeft(intervalMs / 1000);
        }, intervalMs);

        countdownRef.current = setInterval(() => {
            setTimeLeft((prev) => (prev > 0 ? prev - 1 : 0));
        }, 1000);

        return () => {
            clearInterval(intervalRef.current);
            clearInterval(countdownRef.current);
        };
    }, [userId, intervalMs]);

    return { dashboardData, fetchDashboard, timeLeft };
};
