import { useEffect, useState } from "react";
import axios from "axios";

export const useDashboardData = (userId, intervalMs = 60000) => {
    const [dashboardData, setDashboardData] = useState(null);

    const fetchDashboard = () => {
        if (!userId) return;
        axios
            .get(`/api/dashboard/workouts/${userId}`)
            .then((res) => setDashboardData(res.data))
            .catch((err) => console.error("Error fetching dashboard:", err));
    };

    useEffect(() => {
        fetchDashboard();
        const interval = setInterval(fetchDashboard, intervalMs);
        return () => clearInterval(interval);
    }, [userId]);

    return { dashboardData, fetchDashboard };
};
