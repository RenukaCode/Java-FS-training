import React,{useState} from 'react';

const ControlInput = () => {
    const [name, setName] = useState("");

    function handleChange(event){
        setName(event.target.value);
    }
  return (
    <div>
        <input type="text"
        placeholder='Enter your name'
        value={name}
        onChange={handleChange}
         />
         <h2>Your Name: {name}</h2>
    </div>
  )
}

export default ControlInput
