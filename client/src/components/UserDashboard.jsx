import { useParams } from "react-router-dom";
import { useState, useMemo } from "react";
import Modal from "./Modal";
import "./styles/UserDashboard.css";

import { useUser } from "../hooks/useUser";
import { useDashboardData } from "../hooks/useDashboardData";
import { useWorkoutActions } from "../hooks/useWorkoutActions";
import ConfirmDeleteModal from "./ConfirmDeleteModal";

const workoutFields = [
    { key: "name", placeholder: "Workout Name", required: true },
    { key: "duration", placeholder: "Duration (minutes)", type: "number", required: true },
    { key: "caloriesBurned", placeholder: "Calories Burned", type: "number" },
    { key: "description", placeholder: "Description" },
    { key: "numberOfExercises", placeholder: "Number of Exercises", type: "number" },
    { key: "dateAndTime", placeholder: "Date and Time", type: "datetime-local" },
];

function UserDashboard() {
    const { userId } = useParams();
    const user = useUser(userId);
    const { dashboardData, fetchDashboard, timeLeft } = useDashboardData(userId);
    const { addWorkout, deleteWorkout } = useWorkoutActions(userId, fetchDashboard);
    const [showModal, setShowModal] = useState(false);
    const [confirmDeleteModal, setConfirmDeleteModal] = useState({ isOpen: false, workoutId: null });
    const [formData, setFormData] = useState({
        workoutId: "",
        name: "",
        duration: "",
        caloriesBurned: "",
        description: "",
        numberOfExercises: "",
        dateAndTime: "",
    });
    const [searchQuery, setSearchQuery] = useState("");
    const [sortOrder, setSortOrder] = useState("desc");

    const filteredAndSortedWorkouts = useMemo(() => {
        if (!dashboardData?.recentWorkouts) return [];
        return dashboardData.recentWorkouts
            .filter((w) => w.name.toLowerCase().includes(searchQuery.toLowerCase()))
            .sort((a, b) => {
                const tA = new Date(a.dateAndTime).getTime();
                const tB = new Date(b.dateAndTime).getTime();
                return sortOrder === "asc" ? tA - tB : tB - tA;
            });
    }, [dashboardData, searchQuery, sortOrder]);

    const handleChange = (field, value) => {
        setFormData((prev) => ({ ...prev, [field]: value }));
    };

    const handleSubmit = (e) => {
        e.preventDefault();
        addWorkout(formData, () => {
            setShowModal(false);
            setFormData({
                workoutId: "",
                name: "",
                duration: "",
                caloriesBurned: "",
                description: "",
                numberOfExercises: "",
                dateAndTime: "",
            });
        });
    };

    const handleDeleteClick = (workoutId) => {
        setConfirmDeleteModal({ isOpen: true, workoutId });
    };

    const confirmDelete = () => {
        deleteWorkout(confirmDeleteModal.workoutId);
        setConfirmDeleteModal({ isOpen: false, workoutId: null });
    };

    if (!dashboardData) {
        return <p>Loading...</p>;
    }

    return (
        <div className="dashboard">
            <h2 className="dashboard-title">📊 {user}'s Dashboard Overview</h2>

            <div className="stats-container">
                <div className="stat-card">
                    <h3>Total Workouts</h3>
                    <p>{dashboardData.totalExercises}</p>
                </div>
                <div className="stat-card">
                    <h3>Calories Burned Today</h3>
                    <p>{dashboardData.totalCalories}</p>
                </div>
                <div className="stat-card">
                    <h3>Active Minutes Today</h3>
                    <p>{dashboardData.totalActiveTime}</p>
                </div>
            </div>

            <h3 className="section-title">Recent Workouts</h3>

            <div className="search-sort-container">
                <input
                    type="text"
                    placeholder="Search workouts by name"
                    className="search-bar"
                    value={searchQuery}
                    onChange={(e) => setSearchQuery(e.target.value)}
                />
                <button
                    className="sort-btn"
                    onClick={() => setSortOrder((prev) => (prev === "asc" ? "desc" : "asc"))}
                >
                    {sortOrder === "asc" ? "⬆ Sort Asc" : "⬇ Sort Desc"}
                </button>
            </div>

            <div className="workout-list">
                {(filteredAndSortedWorkouts.length > 0) ? (
                    filteredAndSortedWorkouts.map((w) => (
                        <div key={w.workoutId} className="workout-item">
                            <span>{w.name}</span>
                            <span>
                                {new Date(w.dateAndTime).toLocaleString("en-US", {
                                    weekday: "short",
                                    month: "short",
                                    day: "numeric",
                                    hour: "2-digit",
                                    minute: "2-digit",
                                    hour12: true,
                                })}
                            </span>
                            <span className="workout-duration">{w.duration} mins</span>
                            <button
                                className="delete-btn"
                                onClick={() => handleDeleteClick(w.workoutId)}
                            >
                                Delete
                            </button>
                        </div>
                    ))
                ) : (searchQuery != "") ? <p>No workouts found for "{searchQuery}"</p> : (
                    <p className="no-results">No workouts found</p>
                )}
            </div>

            <button className="add-btn" onClick={() => setShowModal(true)}>
                ➕ Add New Workout
            </button>
            <div className="refresh-timer">
                🔄 Refreshing in {timeLeft} second{timeLeft !== 1 ? "s" : ""}
            </div>

            {showModal && (
                <Modal
                    isOpen={showModal}
                    onClose={() => setShowModal(false)}
                    title="Add New Workout"
                    fields={workoutFields}
                    formData={formData}
                    onChange={handleChange}
                    onSubmit={handleSubmit}
                />
            )}

            <ConfirmDeleteModal
                isOpen={confirmDeleteModal.isOpen}
                onClose={() =>
                    setConfirmDeleteModal({ isOpen: false, workoutId: null })
                }
                onConfirm={confirmDelete}
            />
        </div>
    );
}
export default UserDashboard;