import { useEffect, useState } from 'react'
import ClickList from '../components/ClickList'
import { getProjects } from '../services/dataService'
import { createProject } from '../services/dataService'
import { finishProject } from '../services/dataService'
import { startProject } from '../services/dataService'
import { darkGrayContainerStyle, grayContainerStyle, pageStyle } from '../utils/styles'
import LocationID from '../utils/location'


const Projects = () => {
    const [name, setName] = useState('');
    const [qualifications, setQualifications] = useState([]);
    const [size, setSize] = useState('');
    const [projects, setProjects] = useState([])
    useEffect(() => { getProjects().then(setProjects) }, [])
    const active = LocationID('projects', projects, 'name')
    const Project = (project, active) => {
        return (
            <div>
                <div>{project.name}</div>
                {active === true ? ProjectBody(project) : null}
            </div>
        )
    }
    const ProjectBody = (project) => {
        const allQuals = project.qualifications || [];
        const missing = new Set(project.missingQualifications || []);
    
        return (
            <div>
                <button onClick={(e) => {
                    e.stopPropagation();
                    handleStartProject(project);
                }}>
                    Start Project
                </button>
                <button onClick={(e) => {
                    e.stopPropagation();
                    handleFinishProject(project);
                }}>
                    Finish Project
                </button>
                <div style={grayContainerStyle}>
                    <div><strong>Size:</strong> {project.size}</div>
                    <div><strong>Status:</strong> {project.status}</div>
                    <div><strong>Workers:</strong> <ClickList list={project.workers} styles={darkGrayContainerStyle} path="/workers" /></div>
                    <div><strong>Qualifications Required:</strong></div>
                    <ul>
                        {allQuals.map((q) => (
                            <li key={q} style={{ color: missing.has(q) ? 'red' : 'green' }}>{q}</li>
                        ))}
                    </ul>
                </div>
            </div>
        )
    }
    const ProjectSize = {
        SMALL: "SMALL",
        MEDIUM: "MEDIUM",
        BIG: "BIG"
    };
    const handleCreateProject = async (e) => {
        e.preventDefault();
        if (!name) {
        alert('Need name.');
        return;
        }
        const qualificationArray = qualifications ? qualifications.split(',').map(q => q.trim()) : [];
        const projectData = {
        name: name,
        size: size,
        qualifications: qualificationArray
        };
        try {
        await createProject(projectData);
        alert('Project created successfully!');
        setName('');
        setQualifications('');
        setSize('');
        getProjects().then(setProjects); 
        } catch (error) {
        console.error('Failed to create project:', error);
        alert('Failed to create project.');
        }
    };

    const handleFinishProject = async (project) => {
        try {
            await finishProject(project);
            alert('Project marked as finished.');
            getProjects().then(setProjects);
        } catch (error) {
            console.error('Failed to finish project:', error);
            alert('Failed to finish project.');
        }
    };

    const handleStartProject = async (project) => {
        try {
            await startProject(project);
            alert('Project marked as started.');
            getProjects().then(setProjects);
        } catch (error) {
            console.error('Failed to start project:', error);
            alert('Failed to start project.');
        }
    };
  
    return (
        <div style={pageStyle}>
            <h1>
                This page displays a table containing all the projects.
            </h1>
            <h2>Create New Project</h2>
            <form onSubmit={handleCreateProject}>
            <div>
                <input
                type="text"
                placeholder="Project Name"
                value={name}
                onChange={(e) => setName(e.target.value)}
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
            <div>
            <select value={size} onChange={(e) => setSize(e.target.value)}>
                <option value={null}>----</option>
                <option value={ProjectSize.SMALL}>SMALL</option>
                <option value={ProjectSize.MEDIUM}>MEDIUM</option>
                <option value={ProjectSize.BIG}>BIG</option>
            </select>
            </div>
            <button type="submit">Create Project</button>
            </form>
            <ClickList active={active} list={projects} item={Project} path='/projects' id='name' />
        </div>
    )
}

export default Projects