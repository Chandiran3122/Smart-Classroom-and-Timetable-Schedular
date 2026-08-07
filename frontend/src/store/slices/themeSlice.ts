import { createSlice, PayloadAction } from '@reduxjs/toolkit';

export type ThemeMode = 'dark' | 'light';

export interface ThemeState {
  mode: ThemeMode;
  isSidebarCollapsed: boolean;
  isAiDrawerOpen: boolean;
  isNotificationCenterOpen: boolean;
}

const initialState: ThemeState = {
  mode: (localStorage.getItem('theme_mode') as ThemeMode) || 'dark',
  isSidebarCollapsed: false,
  isAiDrawerOpen: false,
  isNotificationCenterOpen: false,
};

const themeSlice = createSlice({
  name: 'theme',
  initialState,
  reducers: {
    toggleThemeMode: (state) => {
      state.mode = state.mode === 'dark' ? 'light' : 'dark';
      localStorage.setItem('theme_mode', state.mode);
      if (state.mode === 'dark') {
        document.documentElement.classList.add('dark');
      } else {
        document.documentElement.classList.remove('dark');
      }
    },
    setThemeMode: (state, action: PayloadAction<ThemeMode>) => {
      state.mode = action.payload;
      localStorage.setItem('theme_mode', state.mode);
      if (state.mode === 'dark') {
        document.documentElement.classList.add('dark');
      } else {
        document.documentElement.classList.remove('dark');
      }
    },
    toggleSidebar: (state) => {
      state.isSidebarCollapsed = !state.isSidebarCollapsed;
    },
    setSidebarCollapsed: (state, action: PayloadAction<boolean>) => {
      state.isSidebarCollapsed = action.payload;
    },
    toggleAiDrawer: (state) => {
      state.isAiDrawerOpen = !state.isAiDrawerOpen;
    },
    setAiDrawerOpen: (state, action: PayloadAction<boolean>) => {
      state.isAiDrawerOpen = action.payload;
    },
    toggleNotificationCenter: (state) => {
      state.isNotificationCenterOpen = !state.isNotificationCenterOpen;
    },
    setNotificationCenterOpen: (state, action: PayloadAction<boolean>) => {
      state.isNotificationCenterOpen = action.payload;
    },
  },
});

export const {
  toggleThemeMode,
  setThemeMode,
  toggleSidebar,
  setSidebarCollapsed,
  toggleAiDrawer,
  setAiDrawerOpen,
  toggleNotificationCenter,
  setNotificationCenterOpen,
} = themeSlice.actions;

export default themeSlice.reducer;
