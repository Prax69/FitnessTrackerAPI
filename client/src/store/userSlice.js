import { createSlice, createAsyncThunk } from "@reduxjs/toolkit";
import axios from "axios";

// Async Thunks
export const fetchUsers = createAsyncThunk("users/fetchUsers", async () => {
  const response = await axios.get("/api/users");
  return response.data;
});

export const addUser = createAsyncThunk("users/addUser", async (newUser) => {
  await axios.post("/api/users", newUser)
    .then(res => {
      if (res.data == "") throw new Error('Failed to add user');
      newUser = res.data;
    }).catch(err => {
      console.log(err);
      throw err;
    });
  return newUser;
});

export const deleteUser = createAsyncThunk("users/deleteUser", async (userId) => {
  await axios.delete(`/api/users/${userId}`);
  return userId;
});

const userSlice = createSlice({
  name: "users",
  initialState: {
    list: [],
    loading: false,
    showAddModal: false,
  },
  reducers: {
    openAddModal: (state) => {
      state.showAddModal = true;
    },
    closeAddModal: (state) => {
      state.showAddModal = false;
    },
  },
  extraReducers: (builder) => {
    builder
      .addCase(fetchUsers.pending, (state) => {
        state.loading = true;
      })
      .addCase(fetchUsers.fulfilled, (state, action) => {
        state.loading = false;
        state.list = action.payload;
      })
      .addCase(addUser.fulfilled, (state, action) => {
        state.list.push(action.payload);
      })
      .addCase(deleteUser.fulfilled, (state, action) => {
        state.list = state.list.filter((u) => u.userId !== action.payload);
      });
  },
});

export const { openAddModal, closeAddModal } = userSlice.actions;
export default userSlice.reducer;