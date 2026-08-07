import axios from 'axios';
import { store } from '../store';
import { logout } from '../store/slices/authSlice';
import { addToast } from '../store/slices/notificationSlice';

let isSessionExpiredToastShown = false;

export const apiClient = axios.create({
  baseURL: '/api/v1',
  headers: {
    'Content-Type': 'application/json',
  },
  timeout: 15000,
});

// Request interceptor to attach JWT token & normalize URLs
apiClient.interceptors.request.use(
  (config) => {
    // Normalize URL if service caller included leading /api/v1
    if (config.url) {
      if (config.url.startsWith('/api/v1/')) {
        config.url = config.url.substring(7);
      } else if (config.url.startsWith('api/v1/')) {
        config.url = config.url.substring(6);
      }
    }

    const state = store.getState();
    const token = state.auth.token || localStorage.getItem('jwt_token');
    if (token && config.headers) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

// Response interceptor for error handling & token expiry
apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    const status = error.response?.status;
    const message = error.response?.data?.message || error.message || 'API request failed';

    if (status === 401) {
      const state = store.getState();
      const token = state.auth.token || localStorage.getItem('jwt_token');

      // Do not perform hard logout when using demo/mock tokens in dev mode
      if (token && token.startsWith('mock-jwt-')) {
        return Promise.reject(error);
      }

      // Deduplicate session expired toast and logout action across parallel requests
      if (state.auth.isAuthenticated && !isSessionExpiredToastShown) {
        isSessionExpiredToastShown = true;
        store.dispatch(logout());
        store.dispatch(
          addToast({
            message: 'Session expired. Please log in again.',
            type: 'warning',
          })
        );
        setTimeout(() => {
          isSessionExpiredToastShown = false;
        }, 5000);
      }
    } else if (status >= 500) {
      store.dispatch(
        addToast({
          message: `Server Error: ${message}`,
          type: 'error',
        })
      );
    }
    return Promise.reject(error);
  }
);
