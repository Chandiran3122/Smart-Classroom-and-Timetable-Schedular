import { createSlice, PayloadAction } from '@reduxjs/toolkit';

export type TimetableGridMode = 'WEEKLY' | 'DAILY' | 'MONTHLY' | 'MATRIX';

export interface TimetableState {
  selectedTimetableId: string;
  viewMode: TimetableGridMode;
  selectedDay: string;
  departmentFilter: string;
  roomFilter: string;
  facultyFilter: string;
  highlightedConflictId: string | null;
  isGaModalOpen: boolean;
  isConflictModalOpen: boolean;
}

const initialState: TimetableState = {
  selectedTimetableId: 'tt-draft-01',
  viewMode: 'WEEKLY',
  selectedDay: 'MONDAY',
  departmentFilter: 'ALL',
  roomFilter: 'ALL',
  facultyFilter: 'ALL',
  highlightedConflictId: null,
  isGaModalOpen: false,
  isConflictModalOpen: false,
};

const timetableSlice = createSlice({
  name: 'timetable',
  initialState,
  reducers: {
    setSelectedTimetableId: (state, action: PayloadAction<string>) => {
      state.selectedTimetableId = action.payload;
    },
    setViewMode: (state, action: PayloadAction<TimetableGridMode>) => {
      state.viewMode = action.payload;
    },
    setSelectedDay: (state, action: PayloadAction<string>) => {
      state.selectedDay = action.payload;
    },
    setDepartmentFilter: (state, action: PayloadAction<string>) => {
      state.departmentFilter = action.payload;
    },
    setRoomFilter: (state, action: PayloadAction<string>) => {
      state.roomFilter = action.payload;
    },
    setFacultyFilter: (state, action: PayloadAction<string>) => {
      state.facultyFilter = action.payload;
    },
    setHighlightedConflictId: (state, action: PayloadAction<string | null>) => {
      state.highlightedConflictId = action.payload;
    },
    setGaModalOpen: (state, action: PayloadAction<boolean>) => {
      state.isGaModalOpen = action.payload;
    },
    setConflictModalOpen: (state, action: PayloadAction<boolean>) => {
      state.isConflictModalOpen = action.payload;
    },
  },
});

export const {
  setSelectedTimetableId,
  setViewMode,
  setSelectedDay,
  setDepartmentFilter,
  setRoomFilter,
  setFacultyFilter,
  setHighlightedConflictId,
  setGaModalOpen,
  setConflictModalOpen,
} = timetableSlice.actions;

export default timetableSlice.reducer;
