
import { useState } from 'react'

function QuestionForm({ onSubmitQuestion, loading }) {
  const [question, setQuestion] = useState('')
  const [provider, setProvider] = useState('GEMINI')

  const handleSubmit = (event) => {
    event.preventDefault()

    if (!question.trim()) {
      alert('Please enter a question')
      return
    }

    onSubmitQuestion(question, provider)
  }

  return (
    <div className="question-form-container">
      <h2>Ask Your Question</h2>

      <form onSubmit={handleSubmit}>
        <label htmlFor="question">Enter your question</label>

        <textarea
          id="question"
          placeholder="Type your question here..."
          value={question}
          onChange={(event) => setQuestion(event.target.value)}
          rows="5"
          disabled={loading}
        />

        <label htmlFor="provider">Select AI Provider</label>

        <select
          id="provider"
          value={provider}
          onChange={(event) => setProvider(event.target.value)}
          disabled={loading}
        >
          <option value="GEMINI">Gemini</option>
          <option value="GROQ">Groq (GPT-OSS 120B)</option>
        </select>

        <button type="submit" disabled={loading}>
          {loading ? 'Generating...' : 'Ask Question'}
        </button>
      </form>
    </div>
  )
}

export default QuestionForm