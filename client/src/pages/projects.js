import { useEffect, useState } from 'react'
import ClickList from '../components/ClickList'
import { getProjects } from '../services/dataService'
import { darkGrayContainerStyle, grayContainerStyle, pageStyle } from '../utils/styles'
import LocationID from '../utils/location'


const Projects = () => {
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
        return (
            <div style={grayContainerStyle}>
                Workers: <ClickList list={project.workers} styles={darkGrayContainerStyle} path="/workers" />
            </div>
        )
    }
  
    return (
        <div style={pageStyle}>
            <h1>
                This page displays a table containing all the projects.
            </h1>
            <ClickList active={active} list={projects} item={Project} path='/projects' id='name' />
        </div>
    )
}

export default Projects