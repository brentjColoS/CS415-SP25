import { useEffect, useState } from 'react'
import { useLocation } from 'react-router-dom'
import ClickList from '../components/ClickList'
import { getQualifications, createQualification } from '../services/dataService' 
import LocationID from '../utils/location'
import { darkGrayContainerStyle, grayContainerStyle, pageStyle } from '../utils/styles'

const Qualification = (qualification, active) => {
    return (
        <div>
            <div>{qualification.description}</div>
            {active === true ? QualificationBody(qualification) : null}
        </div>
    )
}

const QualificationBody = (qualification) => {
    return (
        <div style={grayContainerStyle}>
            <div>Description: {qualification.description}</div>
            Workers: <ClickList list={qualification.workers} styles={darkGrayContainerStyle} path="/workers" />
        </div>
    )
}

const Qualifications = () => {
    const [qualifications, setQualifications] = useState([])
    const [newQualification, setNewQualification] = useState('')
    const location = useLocation()

    const refreshQualifications = async () => {
        const updated = await getQualifications()
        setQualifications(updated)
    }

    useEffect(() => { 
        refreshQualifications()
    }, [location.pathname])

    const active = LocationID('qualifications', qualifications, 'description')

    const handleCreate = async (e) => {
        e.preventDefault()
        if (newQualification.trim() === '') return

        try {
            await createQualification(newQualification)
            await refreshQualifications()
            setNewQualification('')
        } catch (error) {
            console.error('Error creating qualification:', error)
            alert('Failed to create qualification. Please try again.')
        }
    }

    return (
        <div style={pageStyle}>
            <h1>
                This page displays a table containing all the qualifications.
            </h1>
            <form onSubmit={handleCreate}>
                <input 
                    type="text" 
                    value={newQualification} 
                    onChange={(e) => setNewQualification(e.target.value)} 
                    placeholder="Enter new qualification" 
                />
                <button type="submit">Add Qualification</button>
            </form>
            <ClickList active={active} list={qualifications} item={Qualification} path='/qualifications' id='description' />
        </div>
    )
}

export default Qualifications