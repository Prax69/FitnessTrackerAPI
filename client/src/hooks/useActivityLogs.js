import { useEffect, useState } from "react";
import axios from "axios";

const useActivityLogs = (userId) => {
  const [activityLogs, setActivityLogs] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    if (!userId) return;

    const fetchLogs = async () => {
      setLoading(true);
      try {
        const response = await axios.get(`/api/users/activity-logs/${userId}`);
        setActivityLogs(response.data);
        setError(null);
      } catch (err) {
        console.error("Error fetching activity logs:", err);
        setError("Failed to load activity logs");
      } finally {
        setLoading(false);
      }
    };

    fetchLogs();
  }, [userId]);

  return { activityLogs, loading, error };
};

export default useActivityLogs;