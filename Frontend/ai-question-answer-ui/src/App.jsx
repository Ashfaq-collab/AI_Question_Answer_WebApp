
import { useState } from 'react'
import './App.css'

import Header from './components/Header'
import QuestionForm from './components/QuestionForm'
import AnswerCard from './components/AnswerCard'
import { askQuestion } from './services/aiQuestionService'

function App() {
  const [answer, setAnswer] = useState('')
  const [provider, setProvider] = useState('')
  const [model, setModel] = useState('')

  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const handleQuestionSubmit = async (question, selectedProvider) => {
    setLoading(true)
    setError('')
    setAnswer('')

    try {
      const requestData = {
        question: question,
        provider: selectedProvider
      }

      const data = await askQuestion(requestData)

      setAnswer(data.answer)
      setProvider(data.provider)
      setModel(data.model)

    } catch (error) {
      console.error('Failed to get AI answer:', error)

      const errorMessage =
        error.response?.data?.message ||
        'Something went wrong. Please try again.'

      setError(errorMessage)

    } finally {
      setLoading(false)
    }
  }

  return (
    <>
      <Header />

      <QuestionForm
        onSubmitQuestion={handleQuestionSubmit}
        loading={loading}
      />

      {loading && <p>Generating answer... Please wait.</p>}

      {error && <p className="error-message">{error}</p>}

      {answer && (
        <AnswerCard
          answer={answer}
          provider={provider}
          model={model}
        />
      )}
    </>
  )
}

export default App
