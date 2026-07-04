import { useState } from 'react';
import axios from 'axios';

function Form() {
  const [inputValue, setInputValue] = useState('');

  const handleFetch = async () => {
    try {
      // Replace with your actual endpoint path if it differs from /hello
      const response = await axios.get('https://symmetrical-space-sniffle-r9r6p67xpxgfpx75-8080.app.github.dev/hello'); 
      alert(`Backend response: ${response.data}`);
    } catch (error) {
      console.error(error);
      alert('Failed to connect to backend. Check CORS configuration.');
    }
  };

  return (
    <div>
      <input value={inputValue} onChange={(e) => setInputValue(e.target.value)} />
      <button onClick={handleFetch}>Fetch From Backend</button>
    </div>
  );
}

export default Form;