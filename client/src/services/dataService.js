import axios from 'axios'

const SERVER_ADDRESS = 'http://localhost:4567/api/'

export function getQualification(description) {
    return axios.get(SERVER_ADDRESS + 'qualifications/' + description).then((res) => JSON.parse(res.request.response))
}

export function getQualifications() {
    return axios.get(SERVER_ADDRESS + 'qualifications').then((res) => JSON.parse(res.request.response).sort((a, b) => a.description.localeCompare(b.description)))
}

export function createQualification(description) {
  return axios.post(SERVER_ADDRESS + 'qualifications/' + description, { description: description }).then((res) => res.data);
}

// WORKERS
export function getWorkers() {
    return axios.get(SERVER_ADDRESS + 'workers')
      .then((res) => res.data.sort((a, b) => a.name.localeCompare(b.name)));

}

export function getWorker(workerName) {
  return axios.get(SERVER_ADDRESS + 'workers/' + workerName)
    .then((res) => JSON.parse(res.request.response));
}
  
export function createWorker(workerData) {
    return axios.post(SERVER_ADDRESS + 'workers/' + workerData.name, workerData)
      .then((res) => res.data);
}
  
export function assignWorker(workerName, projectName) {
    return axios.put(SERVER_ADDRESS + 'assign', {
      worker: workerName,
      project: projectName
    }).then((res) => res.data);
}

export function unassignWorker(workerName, projectName) {
  return axios.put(SERVER_ADDRESS + 'unassign', {
      worker: workerName,
      project: projectName
  }).then((res) => res.data);
}

// project
export function startProject(projectName) {
    return axios.put(SERVER_ADDRESS + 'start', { name: projectName })
      .then((res) => JSON.parse(res.request.response));
}

export function getProjects() {
  return axios.get(SERVER_ADDRESS + 'projects')
    .then((res) => res.data.sort((a, b) => a.name.localeCompare(b.name))); //edited to parse the response.
}

export function getProject(projectName) {
  return axios.get(SERVER_ADDRESS + 'projects/' + projectName)
  .then((res) => JSON.parse(res.request.response));
}

export function createProject(projectData) {
  return axios.post(SERVER_ADDRESS + 'projects/' + projectData.name, projectData)
      .then((res) => JSON.parse(res.request.response));
}

export function finishProject(projectName) {
  return axios.post(SERVER_ADDRESS + 'finish', { name: projectName })
      .then((res) => JSON.parse(res.request.response));
}