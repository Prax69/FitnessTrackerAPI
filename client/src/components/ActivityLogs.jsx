import { useParams } from "react-router-dom";
import useActivityLogs from "../hooks/useActivityLogs";
import { useState, useMemo, useRef, useEffect } from "react";
import "./styles/ActivityLogs.css";

const LOGS_PER_PAGE = 10;

const ActivityLogs = () => {
  const { userId } = useParams();
  const { activityLogs = [], loading, error } = useActivityLogs(userId);

  const [itemsToShow, setItemsToShow] = useState(LOGS_PER_PAGE);
  const [sortOrder, setSortOrder] = useState("desc");
  const loadMoreRef = useRef(null);

  const sortedLogs = useMemo(() => {
    if (!Array.isArray(activityLogs)) return [];
    const arr = [...activityLogs];
    arr.sort((a, b) => {
      const tA = new Date(a.dateTime).getTime();
      const tB = new Date(b.dateTime).getTime();
      return sortOrder === "asc" ? tA - tB : tB - tA;
    });
    return arr;
  }, [activityLogs, sortOrder]);

  useEffect(() => {
    setItemsToShow(LOGS_PER_PAGE);
    window.scrollTo({ top: 0, behavior: "smooth" });
  }, [sortedLogs, sortOrder]);

  const visibleLogs = sortedLogs.slice(0, itemsToShow);
  const hasMore = visibleLogs.length < sortedLogs.length;

  useEffect(() => {
    const el = loadMoreRef.current;
    if (!el) return;

    const observer = new IntersectionObserver(
      (entries) => {
        if (entries[0].isIntersecting && hasMore) {
          setItemsToShow((prev) => Math.min(prev + LOGS_PER_PAGE, sortedLogs.length));
        }
      },
      { root: null, rootMargin: "0px", threshold: 0.5 }
    );

    observer.observe(el);
    return () => observer.disconnect();
  }, [hasMore, sortedLogs.length]);

  const toggleSortOrder = () => {
    setSortOrder((s) => (s === "asc" ? "desc" : "asc"));
  };

  if (loading) return <p>Loading activity logs...</p>;
  if (error) return <p className="error">{error}</p>;

  return (
    <div className="activity-logs-container">
      <div className="activity-header">
        <h3>Activity Logs</h3>
        <button className="sort-btn" onClick={toggleSortOrder}>
          {sortOrder === "asc" ? "⬆ Show Latest First" : "⬇ Show Earliest First"}
        </button>
      </div>

      {visibleLogs.length > 0 ? (
        <>
          <table className="activity-table">
            <thead>
              <tr>
                <th>Details</th>
                <th>Date & Time</th>
              </tr>
            </thead>
            <tbody>
              {visibleLogs.map((log) => (
                <tr key={log.logId}>
                  <td>{log.details}</td>
                  <td>{new Date(log.dateTime).toLocaleString()}</td>
                </tr>
              ))}
            </tbody>
          </table>

          <div ref={loadMoreRef} className="scroll-sentinel">
            {hasMore ? "Loading more..." : ""}
          </div>
        </>
      ) : (
        <p className="no-logs">No activity logs available</p>
      )}
    </div>
  );
};

export default ActivityLogs;