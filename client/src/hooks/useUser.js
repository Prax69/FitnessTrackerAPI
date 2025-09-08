import { useEffect, useState } from "react";
import axios from "axios";

export const useUser = (userId) => {
    const [user, setUser] = useState("");

    useEffect(() => {
        if (!userId) return;

        axios.get(`/api/users/${userId}`)
            .then((res) => setUser(res.data.username))
            .catch((err) => console.error("Error fetching user:", err));
    }, [userId]);

    return user;
};
