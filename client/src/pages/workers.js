import { pageStyle } from '../utils/styles'
import { useEffect, useState } from 'react';
import { getWorkers, assignWorker, createWorker , unassignWorker } from '../services/dataService';

const Workers = () => {

    const [workers, setWorkers] = useState([]);
    const [selectedAssignProjectId, setSelectedAssignProjectId] = useState('');
    const [selectedUnassignProjectId, setSelectedUnassignProjectId] = useState('');
    const [name, setName] = useState('');
    const [salary, setSalary] = useState('');
    const [qualifications, setQualifications] = useState('');
  
    useEffect(() => { getWorkers().then(setWorkers) }, []);
  
    const handleAssign = async (workerName) => {
        if (!selectedAssignProjectId) {
          alert('Need project ID');
          return;
        }
        try {
          await assignWorker(workerName, selectedAssignProjectId);
          alert('Assigned');
        } catch (error) {
          console.error('Assignment failed:', error);
          alert('Failed to assign');
        }
      };
      const handleUnassign = async (workerName) => {
        if (!selectedUnassignProjectId) {
          alert('Need project ID');
          return;
        }
        try {
          await unassignWorker(workerName, selectedUnassignProjectId);
          alert('Unassigned');
        } catch (error) {
          console.error('Unassignment failed:', error);
          alert('Failed to unassign');
        }
      };
        
  
    const handleCreateWorker = async (e) => {
      e.preventDefault();
      if (!name || !salary) {
        alert('Need name and salary.');
        return;
      }
      const qualificationArray = qualifications ? qualifications.split(',').map(q => q.trim()) : [];
      const workerData = {
        name: name,
        salary: Number(salary),
        qualifications: qualificationArray
      };
      try {
        await createWorker(workerData);
        alert('Worker created successfully!');
        setName('');
        setSalary('');
        setQualifications('');
        getWorkers().then(setWorkers); 
      } catch (error) {
        console.error('Failed to create worker:', error);
        alert('Failed to create worker.');
      }
    };
    return (
        <div style={pageStyle}>
        <h1>
          This page displays a table containing all the workers.
        </h1>
  
        <h2>Create New Worker</h2>
        <form onSubmit={handleCreateWorker}>
          <div>
            <input
              type="text"
              placeholder="Worker Name"
              value={name}
              onChange={(e) => setName(e.target.value)}
            />
          </div>
          <div>
            <input
              type="number"
              placeholder="Salary"
              value={salary}
              onChange={(e) => setSalary(e.target.value)}
            />
          </div>
          <div>
            <input
              type="text"
              placeholder="Qualifications (comma-separated)"
              value={qualifications}
              onChange={(e) => setQualifications(e.target.value)}
            />
          </div>
          <button type="submit">Create Worker</button>
        </form>
        
        <div style={{ marginTop: '30px' }}>
          <h2>Assign Worker to Project</h2>
          <div style={{ marginBottom: '20px' }}>
            <input
              type="text"
              placeholder="Enter Project ID"
              value={selectedAssignProjectId}
              onChange={(e) => setSelectedAssignProjectId(e.target.value)}
            />
          </div>
          </div>
          
          <div style={{ marginTop: '30px' }}>
          <h2>Unassign Worker from Project</h2>
          
          <div style={{ marginBottom: '20px' }}>
            <input
              type="text"
              placeholder="Enter Project ID"
              value={selectedUnassignProjectId}
              onChange={(e) => setSelectedUnassignProjectId(e.target.value)}
            />
          </div>
          </div>
          
  
          <table>
            <thead>
              <tr>
                <th>Name</th>
                <th>Salary</th>
                <th>Workload</th>
                <th>Projects</th>
                <th>Qualifications</th>
                <th>Assign</th>
                <th>Unassign</th>
              </tr>
            </thead>
            <tbody>
              {workers.map((worker) => (
                  <tr key={worker.id}>
                  <td>{worker.name}</td>
                  <td>{worker.salary}</td>
                  <td>{worker.workload}</td>
                  <td>{(worker.projects || []).join(', ')}</td>
                  <td>{(worker.qualifications || []).join(', ')}</td>
                  <td>
                    <button onClick={() => handleAssign(worker.name)}>
                      Assign to Project
                    </button>
                  </td>
                  <td>
                    <button onClick={() => handleUnassign(worker.name)}>
                      Unassign from Project
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      
      
    );
  };

export default Workers