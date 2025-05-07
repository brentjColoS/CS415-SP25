import axios from 'axios';
  import { createProject, createQualification, getProjects } from '../services/dataService';

  jest.mock('axios');

  describe('dataService', () => {
    afterEach(() => {
      jest.clearAllMocks();
    });

    test('getProjects fetches and sorts projects by name', async () => {
      const mockProjects = [
        { name: 'Website Redesign', size: 'LARGE', status: 'IN_PROGRESS', workers: ['Sarah', 'Mike'], qualifications: ['React', 'CSS'] },
        { name: 'Inventory System', size: 'MEDIUM', status: 'PLANNED', workers: ['Emma'], qualifications: ['SQL', 'Java'] },
      ];
      axios.get.mockResolvedValue({ data: mockProjects });

      const result = await getProjects();

      expect(axios.get).toHaveBeenCalledWith('http://localhost:4567/api/projects');
      expect(result).toEqual([
        { name: 'Inventory System', size: 'MEDIUM', status: 'PLANNED', workers: ['Emma'], qualifications: ['SQL', 'Java'] },
        { name: 'Website Redesign', size: 'LARGE', status: 'IN_PROGRESS', workers: ['Sarah', 'Mike'], qualifications: ['React', 'CSS'] },
      ]);
    });

    test('getProjects handles errors', async () => {
      axios.get.mockRejectedValue(new Error('Failed to connect to server'));

      await expect(getProjects()).rejects.toThrow('Failed to connect to server');
      expect(axios.get).toHaveBeenCalledWith('http://localhost:4567/api/projects');
    });

    test('createProject success and shows in table', async () => {
      axios.post.mockResolvedValue({
        request: { 
            response: JSON.stringify({
            name: 'testProj',
            qualifications: ['testQual'],
            size: 'LARGE'
          })
        }
      });
    
      axios.get.mockResolvedValueOnce({ data: [] })
                .mockResolvedValueOnce({ data: [
                  { name: 'testProj', qualifications: ['testQual'], size: 'LARGE' }
                ]});
      const resultQual = await createQualification("testQual");
      const projectData = {
        name: 'testProj',
        qualifications: ['testQual'],
        size: 'LARGE'
      };
      const result = await createProject(projectData);
    
      expect(result.name).toBe('testProj');
      expect(result.size).toBe('LARGE');
      expect(result.qualifications).toContain('testQual');
    });
  });