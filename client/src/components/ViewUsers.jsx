import React, { useEffect } from "react";
import { useSelector, useDispatch } from "react-redux";
import { fetchUsers, deleteUser, openAddModal } from "../store/userSlice";
import "./styles/ViewUsers.css";
import { NavLink } from "react-router-dom";
import AddUser from "./AddUser";

const ViewUsers = () => {
  const dispatch = useDispatch();
  const { list, loading, showAddModal } = useSelector((state) => state.users);

  useEffect(() => {
    dispatch(fetchUsers());
  }, [dispatch]);

  return (
    <div className="container">
      <div className="table-header">
        <button className="add-user-btn" onClick={() => dispatch(openAddModal())}>
          <span style={{ fontSize: "18px", fontWeight: "bold" }}>+</span> Add User
        </button>
      </div>

      {loading ? (
        <p>Loading...</p>
      ) : list.length > 0 ? (
        <table className="user-table">
          <thead>
            <tr>
              <th>User ID</th>
              <th>Name</th>
              <th>Email</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {list.map((user, index) => (
              <tr key={index}>
                <td>{user.userId}</td>
                <td>{user.username}</td>
                <td>{user.email}</td>
                <td>
                  <NavLink to={`/dashboard/${user.userId}`} className="dashboard-link">
                    Dashboard
                  </NavLink>
                  <button
                    className="delete-btn"
                    onClick={() => dispatch(deleteUser(user.userId))}
                  >
                    Delete
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      ) : (
        <p>No users available</p>
      )}

      {/* AddUser modal controlled via Redux */}
      {showAddModal && <AddUser />}
    </div>
  );
};

export default ViewUsers;
