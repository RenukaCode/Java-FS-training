import React, {useState} from 'react';

const count = () => {
    const [cnt, setCnt] = useState(0);
    function increment(){
        setCnt(cnt+1);
    }
    function decrement(){
        setCnt(cnt-1);
    }
    function reset(){
        setCnt(0);
    }
  return (
    <div>
      <h1>Counter</h1>
      <h2>Count: {cnt}</h2>
      <button onClick={increment}>Increment</button>
      <button onClick={decrement}>Decrement</button>
      <button onClick={reset}>Reset</button>
    </div>
  )
}

export default count
