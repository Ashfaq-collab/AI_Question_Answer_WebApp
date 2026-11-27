
import ReactMarkdown from 'react-markdown'

function AnswerCard({ answer, provider, model }) {
  return (
    <div className="answer-card">
      <div className="answer-header">
        <h2>AI Answer</h2>
        <span className="provider-badge">{provider}</span>
      </div>

      <div className="answer-content">
        <ReactMarkdown>{answer}</ReactMarkdown>
      </div>

      <div className="answer-footer">
        <span>Model: {model}</span>
      </div>
    </div>
  )
}

export default AnswerCard
