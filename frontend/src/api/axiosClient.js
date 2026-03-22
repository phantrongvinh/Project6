import axios from 'axios'

const axiostClient = axios.create({
  baseURL: 'http://localhost:8080/api/v1',
  timeout: 5000,
  responseType: 'json',
  headers: {
    'Content-Type': 'application/json',
  },
})

axiostClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  },
)

axiostClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if ((error.response && error.response.status === 401) || error.response.status === 403) {
      localStorage.removeItem('token')
      window.location.href = '/login'
    }
  },
)
