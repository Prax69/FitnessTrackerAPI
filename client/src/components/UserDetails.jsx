import React, { useEffect, useState } from "react";
import axios from "axios";
import { useParams } from "react-router-dom";
import "./styles/UserDetails.css";


const UserDetails = () => {
    const [workouts, setWorkouts] = useState([]);

    const initFormState = {
        name: "",
        duration: "",
        caloriesBurned: "",
        description: "",
        numberOfExercises: "",
        dateAndTime: ""
    };

    const { userId } = useParams();

    const [formData, setFormData] = useState(initFormState);

    const handleOnChange = (key, value) => {
        setFormData((prev) => ({ ...prev, [key]: value }));
    };

    const fetchData = async () => {
        try {
            const response = await axios.get(`/api/users/workouts/${userId}`);
            setWorkouts(response.data);
            console.log("Data fetched:", response.data);
        } catch (error) {
            console.error("Error fetching data:", error);
        }
    };

    useEffect(() => {
        fetchData();
        console.log("User ID from props:", userId);
    }, [userId]);

    const handleSubmit = async (e) => {
        e.preventDefault();

        const newWorkout = {
            name: formData.name,
            duration: parseInt(formData.duration, 10),
            caloriesBurned: parseInt(formData.caloriesBurned, 10),
            description: formData.description,
            numberOfExercises: parseInt(formData.numberOfExercises, 10),
            userId,
            dateAndTime: formData.dateAndTime
        };

        console.log("user id is: ", userId);

        try {
            const response = await axios.post(`/api/users/workouts/${userId}`, newWorkout);
            console.log("Workout added:", response.data);

            setWorkouts((prev) => [...prev, response.data]);

            setFormData(initFormState);
        } catch (error) {
            console.error("Error adding workout:", error);
        }
    };

    const handleDelete = async (workoutId) => {
        try {
            await axios.delete(`/api/users/workouts/${userId}/${workoutId}`);
            setWorkouts((prev) => prev.filter((workout) => workout.workoutId !== workoutId));
        } catch (error) {
            console.error("Error deleting workout:", error);
        }
    };

    const handleChange = (key, value) => {
        setFormData((prev) => ({ ...prev, [key]: value }));
    };

    return (
        <div className="user-details">
            <h2>User Details for ID: {userId}</h2>
            <h3>Workouts for this user:</h3>
            <ul>
                {workouts.map((workout) => (
                    <li key={workout.workoutId}>
                        <strong>{workout.name}</strong> - {workout.duration} min,{" "}
                        {workout.caloriesBurned} cal, {workout.numberOfExercises} exercises
                        <br />
                        {workout.description}
                        <button onClick={() => handleDelete(workout.workoutId)}>Delete</button>
                    </li>
                ))}
            </ul>

            <h3>Add New Workout</h3>
            <form onSubmit={handleSubmit}>
                <input
                    type="text"
                    placeholder="Workout Name"
                    value={formData.name}
                    onChange={(e) => handleOnChange("name", e.target.value)}
                    required
                />
                <input
                    type="number"
                    placeholder="Duration (minutes)"
                    value={formData.duration}
                    onChange={(e) => handleChange("duration", e.target.value)}
                    required
                />
                <input
                    type="number"
                    placeholder="Calories Burned"
                    value={formData.caloriesBurned}
                    onChange={(e) => handleChange("caloriesBurned", e.target.value)}
                />
                <input
                    type="text"
                    placeholder="Description"
                    value={formData.description}
                    onChange={(e) => handleChange("description", e.target.value)}
                />
                <input
                    type="number"
                    placeholder="Number of Exercises"
                    value={formData.numberOfExercises}
                    onChange={(e) => handleChange("numberOfExercises", e.target.value)}
                />
                <input
                    type="text"
                    placeholder="Date and Time in YYYY-MM-DDTHH:MM:SS"
                    value={formData.dateAndTime}
                    onChange={(e) => handleChange("dateAndTime", e.target.value)}
                />

                <button type="submit">Add Workout</button>
            </form>
        </div>
    );
};

export default UserDetails;