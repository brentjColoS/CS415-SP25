import { pageStyle } from '../utils/styles'
import { useEffect, useState } from 'react';
import { getWorkers, assignWorker, createWorker , unassignWorker } from '../services/dataService';
import ClickList from '../components/ClickList'
import { darkGrayContainerStyle, grayContainerStyle } from '../utils/styles'
import LocationID from '../utils/location';

const Workers = () => {

    const [workers, setWorkers] = useState([]);
    const [selectedAssignProjectId, setSelectedAssignProjectId] = useState('');
    const [selectedUnassignProjectId, setSelectedUnassignProjectId] = useState('');
    const [name, setName] = useState('');
    const [salary, setSalary] = useState('');
    const [qualifications, setQualifications] = useState('');
    const active = LocationID('workers', workers, 'name');
  
    useEffect(() => { getWorkers().then(setWorkers) }, []);
  
    const handleAssign = async (workerName) => {
      if (!selectedAssignProjectId) {
        alert('Need project ID');
        return;
      }
      try {
        await assignWorker(workerName, selectedAssignProjectId);
        alert('Assigned');
        getWorkers().then(setWorkers);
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
        getWorkers().then(setWorkers);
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

    const WorkerBody = (worker) => {
      return (
        <div style={grayContainerStyle}>
          <ClickList list={[`Salary: ${worker.salary}`]} styles={darkGrayContainerStyle} path="/salary" />
          <ClickList list={[`Workload: ${worker.workload}`]} styles={darkGrayContainerStyle} path="/workload" />
          <div>Qualifications:</div>
          <ClickList list={worker.qualifications || []} styles={darkGrayContainerStyle} path="/qualifications"/>
          { worker.projects ? <div>Projects: </div> : null }
          <ClickList list={worker.projects} styles={darkGrayContainerStyle} path="/projects" />
          <button onClick={(e) => { e.stopPropagation(); handleAssign(worker.name); }}>Assign</button>
          <button onClick={(e) => { e.stopPropagation(); handleUnassign(worker.name); }}>Unassign</button>
        </div>
      );
    };

    const Worker = (worker, isActive) => (
      <div>
        <div>{worker.name}</div>
        {isActive ? WorkerBody(worker) : null}
      </div>
    );
    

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
          </div>
          
          <div style={{ marginTop: '30px' }}>
          <h3>Project ID</h3>
          
          <div style={{ marginBottom: '20px' }}>
            <input
              type="text"
              placeholder="Enter Project ID"
              value={selectedUnassignProjectId}
              onChange={(e) => {
                setSelectedUnassignProjectId(e.target.value)
                setSelectedAssignProjectId(e.target.value)
              }}
            />
          </div>
          </div>
          <ClickList active={active} list={workers} item={Worker} path="/workers" id="name" />
        </div>
      
      
    );
  };

export default Workers