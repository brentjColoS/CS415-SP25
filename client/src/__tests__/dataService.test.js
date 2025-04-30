import axios from 'axios';
  import { getProjects } from '../services/dataService';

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
  });