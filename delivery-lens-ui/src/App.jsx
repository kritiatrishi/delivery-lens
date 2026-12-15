import { useState } from 'react';
import './App.css';

export default function App() {
  const [sprintId, setSprintId] = useState(1);
  const [data, setData] = useState(null);
  const [error, setError] = useState(null);

  const load = () => {
    setError(null);

    fetch(`http://localhost:8081/metrics/sprint/${sprintId}/health`)
      .then((r) => {
        if (!r.ok) {
          throw new Error(`HTTP ${r.status}`);
        }
        return r.json();
      })
      .then((result) => setData(result))
      .catch((e) => setError(e.message));
  };

  return (
      <div style={{ display: 'flex', gap: '10px', alignItems: 'center' }}>
      <h1>DeliveryLens</h1>

      <input
        type="number"
        value={sprintId}
        onChange={(e) => setSprintId(e.target.value)}
      />

      <button onClick={load}>Check Health</button>

      {error && <p style={{ color: 'red' }}>{error}</p>}

      {data && (
        <pre>
          {JSON.stringify(data, null, 2)}
        </pre>
      )}
    </div>
  );
}
