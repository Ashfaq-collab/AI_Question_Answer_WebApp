
import axios from 'axios'

// Backend base URL
const API_BASE_URL = import.meta.env.VITE_API_BASE_URL

// Send question to Spring Boot backend
export const askQuestion = async (requestData) => {

  try {

    const response = await axios.post(
      `${API_BASE_URL}/api/qa/ask`,
      requestData
    )

    return response.data

  } catch (error) {

    console.error('API Error:', error)

    throw error

  }

}
