
import React, { useState, useEffect } from 'react';
import './App.css';
import axios from 'axios';

const App = () => {
  const [employees, setEmployees] = useState([]);
  const [filter, setFilter] = useState('');
  const [employeeData, setEmployeeData] = useState({ name: "", manager: "", salary: "" });
  const [showCancel, setShowCancel] = useState(false);
  const [errorMsg, setErrorMsg] = useState("");

  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const size = 3;


  // for pagination
  const fetchData = async () => {
  try {
         const res = await axios.get(`http://localhost:8080/pagination?page=${page}&size=${size}`);
         setEmployees(res.data.content);    // Directly store the list of employees
          setTotalPages(res.data.totalPages); // Store total pages from backend
      } 
       catch (err) 
      {
          console.error("Error fetching data", err);
      }
};


  useEffect(() => 
    {
       fetchData();
    }, [page]);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!employeeData.name || !employeeData.manager || !employeeData.salary) {
      setErrorMsg("All fields are required");
      return;
    }
    if (employeeData.empid) {
      await axios.patch(`http://localhost:8080/employee/${employeeData.empid}`, employeeData);
    } else {
      await axios.post("http://localhost:8080/employee", employeeData);
    }
    clearAll();
    fetchData();
  };

  const handleUpdate = emp => {
    setEmployeeData(emp);
    setShowCancel(true);
  };

  const handleDelete = async emp => {
    if (!window.confirm("Are you sure?")) return;
    await axios.delete(`http://localhost:8080/employee/${emp.empid}`);
    fetchData();
  };

  const handleCancel = () => {
    setEmployeeData({ name: "", manager: "", salary: "" });
    setShowCancel(false);
  };

  const clearAll = () => {
    setEmployeeData({ name: "", manager: "", salary: "" });
    setShowCancel(false);
  };

 const filtered = employees.filter(emp =>
  String(emp.empid).includes(filter) ||  //  empid safely converted to string
  emp.name.toLowerCase().includes(filter.toLowerCase()) ||
  emp.manager.toLowerCase().includes(filter.toLowerCase()) ||
  String(emp.salary).includes(filter)    //  salary also safely converted
);





  const handleChange = (e) => 
    {
         e.preventDefault();
         setEmployeeData({ ...employeeData,[e.target.name]: e.target.value});
         setErrorMsg("");
    };


  return (
    <div className="main-container">
      <h3>Full Stack Project using React And Spring Boot (Pagination)</h3>
      {errorMsg && <div className='errorMsg'><h4>{errorMsg}</h4></div>}
      <form className="add-panel" onSubmit={handleSubmit}>
        <div>
          <label>Name</label><br />
          <input name='name' value={employeeData.name}   onChange={handleChange}/>
        </div>
        <div>
          <label>Manager</label><br />
          <input name='manager' value={employeeData.manager}  onChange={handleChange} />
        </div>
        <div>
          <label>Salary</label><br />
          <input name='salary' value={employeeData.salary}  onChange={handleChange}/>
        </div>
        <button type="submit">{employeeData.empid ? "Update" : "Add"}</button>
        <button type="button" onClick={handleCancel} disabled={!showCancel}>Cancel</button>
      </form>

      <input type="search" placeholder="Search Employee Here"  value={filter} onChange={e => setFilter(e.target.value)}/>

      <table className="table">
        <thead>
          <tr>
            <th>EmployeeId</th><th>Name</th><th>Manager</th><th>Salary</th><th>Edit</th><th>Delete</th>
          </tr>
        </thead>
        <tbody>
          {filtered.length > 0 ? filtered.map(emp => (
            <tr key={emp.empid}>
              <td>{emp.empid}</td><td>{emp.name}</td><td>{emp.manager}</td><td>{emp.salary}</td>
              <td><button onClick={() => handleUpdate(emp)}>Edit</button></td>
              <td><button onClick={() => handleDelete(emp)}>Delete</button></td>
            </tr>
          )) : (
            <tr><td colSpan="6">No results found</td></tr>
          )}
        </tbody>
      </table>

      <div className="pagination">
        <button disabled={page === 0} onClick={() => setPage(p => p - 1)}>Prev</button>
        <span style={{ marginLeft: "10px", marginRight: "10px" }}>Page {page + 1} of {totalPages}</span>
        <button disabled={page + 1 === totalPages} onClick={() => setPage(p => p + 1)}>Next</button>
      </div>
    </div>
  );
};

export default App;
