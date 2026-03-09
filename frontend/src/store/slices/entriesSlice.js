import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import { fetchEntries, createEntry, fetchEntryTypes } from '../../api/client';

export const loadEntries = createAsyncThunk(
  'entries/loadAll',
  async (_, { rejectWithValue }) => {
    try {
      return await fetchEntries();
    } catch (err) {
      return rejectWithValue(err.message);
    }
  }
);

export const addEntry = createAsyncThunk(
  'entries/add',
  async (payload, { rejectWithValue }) => {
    try {
      return await createEntry(payload);
    } catch (err) {
      return rejectWithValue(err.message);
    }
  }
);

export const loadEntryTypes = createAsyncThunk(
  'entries/loadTypes',
  async (_, { rejectWithValue }) => {
    try {
      return await fetchEntryTypes();
    } catch (err) {
      return rejectWithValue(err.message);
    }
  }
);

const entriesSlice = createSlice({
  name: 'entries',
  initialState: {
    items: [],
    types: [],
    loading: false,
    submitting: false,
    error: null,
  },
  reducers: {
    clearError(state) {
      state.error = null;
    },
  },
  extraReducers: (builder) => {
    builder
      // load entries
      .addCase(loadEntries.pending, (state) => { state.loading = true; state.error = null; })
      .addCase(loadEntries.fulfilled, (state, action) => {
        state.loading = false;
        state.items = action.payload;
      })
      .addCase(loadEntries.rejected, (state, action) => {
        state.loading = false;
        state.error = action.payload;
      })

      // add entry
      .addCase(addEntry.pending, (state) => { state.submitting = true; state.error = null; })
      .addCase(addEntry.fulfilled, (state, action) => {
        state.submitting = false;
        state.items = [action.payload, ...state.items];
      })
      .addCase(addEntry.rejected, (state, action) => {
        state.submitting = false;
        state.error = action.payload;
      })

      // load types
      .addCase(loadEntryTypes.fulfilled, (state, action) => {
        state.types = action.payload;
      });
  },
});

export const { clearError } = entriesSlice.actions;
export default entriesSlice.reducer;
