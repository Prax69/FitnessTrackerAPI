// import React, { useState } from "react";
// import { useDispatch } from "react-redux";
// import { addUser, fetchUsers, closeAddModal } from "../store/userSlice";

// const AddUser = ({ onClose }) => {
//     const dispatch = useDispatch();

//     const initForm = { userId: 0, username: "", email: "", password: "" };
//     const [formData, setFormData] = useState(initForm);

//     const handleClose = () => {
//         if (onClose) onClose();
//         else dispatch(closeAddModal());
//     };

//     const handleChange = (key, value) => {
//         setFormData((prev) => ({ ...prev, [key]: value }));
//     };

//     const handleSubmit = async (e) => {
//         e.preventDefault();
//         try {
//             await dispatch(addUser(formData));
//             await dispatch(fetchUsers());
//             handleClose();
//             setFormData(initForm);
//         } catch (err) {
//             console.error("Error adding user:", err);
//         }
//     };

//     return (

//         <form onSubmit={handleSubmit} className="add-user-form">
//             <input
//                 type="number"
//                 placeholder="User ID"
//                 value={formData.userId}
//                 onChange={(e) => handleChange("userId", Number(e.target.value))}
//                 required
//             />
//             <input
//                 type="text"
//                 placeholder="Username"
//                 value={formData.username}
//                 onChange={(e) => handleChange("username", e.target.value)}
//                 required
//             />
//             <input
//                 type="email"
//                 placeholder="Email"
//                 value={formData.email}
//                 onChange={(e) => handleChange("email", e.target.value)}
//                 required
//             />
//             <input
//                 type="password"
//                 placeholder="Password"
//                 value={formData.password}
//                 onChange={(e) => handleChange("password", e.target.value)}
//                 required
//             />

//             <div className="modal-actions">
//                 <button type="button" onClick={handleClose}>
//                     Cancel
//                 </button>
//                 <button type="submit">Register</button>
//             </div>
//         </form>

//     );
// };

// export default AddUser;
