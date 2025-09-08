import axios from "axios";

export const useWorkoutActions = (userId, fetchDashboard) => {
    const addWorkout = (formData, onSuccess, onError) => {
        axios
            .post(`/api/users/workouts/${userId}`, formData)
            .then(() => {
                fetchDashboard();
                onSuccess?.();
            })
            .catch((err) => {
                console.error("Error adding workout:", err);
                onError?.(err);
            });
    };

    const deleteWorkout = (workoutId) => {
        axios
            .delete(`/api/users/workouts/${userId}/${workoutId}`)
            .then(() => fetchDashboard())
            .catch((err) => console.error("Error deleting workout:", err));
    };

    return { addWorkout, deleteWorkout };
};
