import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json'
  }
});

api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

export const authAPI = {
  register: (user) => api.post('/auth/register', user),
  login: (user) => api.post('/auth/login', user)
};

export const conversationAPI = {
  create: (conversation) => api.post('/conversations', conversation),
  getAll: () => api.get('/conversations'),
  getById: (id) => api.get(`/conversations/${id}`),
  update: (id, conversation) => api.put(`/conversations/${id}`, conversation),
  delete: (id) => api.delete(`/conversations/${id}`)
};

export const agentAPI = {
  create: (agent) => api.post('/agents', agent),
  getAll: () => api.get('/agents'),
  getById: (id) => api.get(`/agents/${id}`),
  update: (id, agent) => api.put(`/agents/${id}`, agent),
  delete: (id) => api.delete(`/agents/${id}`)
};

export const messageAPI = {
  create: (message) => api.post('/messages', message),
  getByConversation: (conversationId) => api.get(`/messages/conversation/${conversationId}`),
  delete: (id) => api.delete(`/messages/${id}`)
};

export default api;