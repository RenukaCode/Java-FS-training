import React from 'react'
import Count from './count';
import ControlInput from './ControlInput';
const App = () => {

  const students =[
    {
      id:1,
      name: "Jessy",
      age: 25,
      course: "Business"
    },
    {
      id:2,
      name: "Heisenberg",
      age: 50,
      course: "Chemistry"
    },
    {
      id:3,
      name: "Nacho",
      age: 28,
      course: "Mechanical Engineering"
    }
  ];

  return (
    <div>
      <h1>Student Dashboard</h1>
      {
        students.map((student)=>{
          return(
            <div>
            <h2>{student.name}</h2>
            <p>Age: {student.age}</p>
            <p>Course: {student.course}</p>
            </div>
          )
        })
      }
      <Count/>
      <ControlInput/>
    </div>
  )
}

export default App;
