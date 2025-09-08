import React from "react";
import { useParams } from "react-router-dom";
import "./styles/ActivityLogs.css";
import useActivityLogs from "../hooks/useActivityLogs";

const ActivityLogs = () => {
  const { userId } = useParams();
  const { activityLogs, loading, error } = useActivityLogs(userId);

  if (loading) return <p>Loading activity logs...</p>;
  if (error) return <p className="error">{error}</p>;

  return (
    <div className="activity-logs-container">
      <h3>Activity Logs</h3>
      {activityLogs.length > 0 ? (
        <table className="activity-table">
          <thead>
            <tr>
              <th>Details</th>
              <th>Date & Time</th>
            </tr>
          </thead>
          <tbody>
            {activityLogs.map((log) => (
              <tr key={log.logId}>
                <td>{log.details}</td>
                <td>{new Date(log.dateTime).toLocaleString()}</td>
              </tr>
            ))}
          </tbody>
        </table>
      ) : (
        <p className="no-logs">No activity logs available</p>
      )}
    </div>
  );
};

export default ActivityLogs;
