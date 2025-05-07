import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import ClickList from '../components/ClickList';
import { getQualifications, createQualification } from '../services/dataService';
import LocationID from '../utils/location';
import { darkGrayContainerStyle, grayContainerStyle, pageStyle } from '../utils/styles';

const Qualification = ({ qualification, active }) => {
  return (
    <div style={{ padding: '10px', borderBottom: '1px solid #ccc' }}>
      <div style={{ fontWeight: active ? 'bold' : 'normal', fontSize: '18px' }}>
        {qualification.description}
      </div>
      {active ? <QualificationBody qualification={qualification} /> : null}
    </div>
  );
};

const QualificationBody = ({ qualification }) => {
  return (
    <div style={{ ...grayContainerStyle, padding: '15px', marginTop: '10px' }}>
      <h3 style={{ margin: '0 0 10px 0', fontSize: '16px' }}>Description:</h3>
      <p style={{ margin: '0 0 15px 0' }}>{qualification.description}</p>
      <h3 style={{ margin: '0 0 10px 0', fontSize: '16px' }}>Workers with this Qualification:</h3>
      {qualification.workers && qualification.workers.length > 0 ? (
        <ClickList
          list={qualification.workers}
          styles={darkGrayContainerStyle}
          path="/workers"
          renderItem={(worker) => (
            <div style={{ padding: '5px' }}>
              <Link to={`/workers/${worker}`} style={{ color: '#007bff', textDecoration: 'none' }}>
                {worker}
              </Link>
            </div>
          )}
        />
      ) : (
        <p style={{ color: '#666', fontStyle: 'italic' }}>No workers hold this qualification.</p>
      )}
      <Link to="/qualifications" style={{ display: 'inline-block', marginTop: '15px', color: '#007bff', textDecoration: 'none' }}>
        Back to Qualifications
      </Link>
    </div>
  );
};

const Qualifications = () => {
  const [qualifications, setQualifications] = useState([]);
  const [newQualification, setNewQualification] = useState('');
  const [error, setError] = useState(null);

  useEffect(() => {
    getQualifications()
      .then((data) => {
        setQualifications(data);
        setError(null);
      })
      .catch((err) => {
        console.error('Error fetching qualifications:', err);
        setError('Failed to load qualifications. Please try again.');
      });
  }, []);

  const active = LocationID('qualifications', qualifications, 'description');

  const handleCreate = async (e) => {
    e.preventDefault();
    if (newQualification.trim() === '') {
      alert('Qualification name cannot be empty.');
      return;
    }

    try {
      const createdQualification = await createQualification(newQualification);
      const newQualificationObject = createdQualification.description
        ? createdQualification
        : { description: newQualification, workers: [] };
      setQualifications([...qualifications, newQualificationObject].sort((a, b) => a.description.localeCompare(b.description)));
      setNewQualification('');
    } catch (error) {
      console.error('Error creating qualification:', error);
      alert('Failed to create qualification. Please try again.');
    }
  };

  if (error) {
    return (
      <div style={pageStyle}>
        <h1>Qualifications</h1>
        <p style={{ color: 'red' }}>{error}</p>
      </div>
    );
  }

  return (
    <div style={pageStyle}>
      <h1>Qualifications</h1>
      <form onSubmit={handleCreate} style={{ marginBottom: '20px' }}>
        <input
          type="text"
          value={newQualification}
          onChange={(e) => setNewQualification(e.target.value)}
          placeholder="Enter new qualification"
          style={{ padding: '5px', marginRight: '10px' }}
        />
        <button type="submit" style={{ padding: '5px 10px' }}>
          Add Qualification
        </button>
      </form>
      {qualifications.length > 0 ? (
        <ClickList
          active={active}
          list={qualifications}
          item={Qualification}
          path="/qualifications"
          id="description"
        />
      ) : (
        <p>No qualifications available.</p>
      )}
    </div>
  );
};

export default Qualifications;