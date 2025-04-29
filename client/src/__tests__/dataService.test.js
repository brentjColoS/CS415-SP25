import axios from 'axios';
  import { getProjects } from '../services/dataService';

  jest.mock('axios');

  describe('dataService', () => {
    afterEach(() => {
      jest.clearAllMocks();
    });

    test('getProjects fetches and sorts projects', async () => {
      const mockProjects = [
        { name: 'Project B', size: 'MEDIUM', status: 'PLANNED', workers: ['Alice'], qualifications: ['Java'] },
        { name: 'Project A', size: 'BIG', status: 'ACTIVE', workers: ['Bob'], qualifications: ['Python'] },
      ];
      axios.get.mockResolvedValue({
        request: { response: JSON.stringify(mockProjects) },
      });

      const result = await getProjects();

      expect(axios.get).toHaveBeenCalledWith('http://localhost:4567/api/projects');
      expect(result).toEqual([
        { name: 'Project A', size: 'BIG', status: 'ACTIVE', workers: ['Bob'], qualifications: ['Python'] },
        { name: 'Project B', size: 'MEDIUM', status: 'PLANNED', workers: ['Alice'], qualifications: ['Java'] },
      ]);
    });

    test('getProjects handles errors', async () => {
      axios.get.mockRejectedValue(new Error('Network error'));

      await expect(getProjects()).rejects.toThrow('Network error');
      expect(axios.get).toHaveBeenCalledWith('http://localhost:4567/api/projects');
    });

    test('getProjects with res.data (alternative)', async () => {
      const mockProjects = [
        { name: 'Project B', size: 'MEDIUM', status: 'PLANNED', workers: ['Alice'], qualifications: ['Java'] },
        { name: 'Project A', size: 'BIG', status: 'ACTIVE', workers: ['Bob'], qualifications: ['Python'] },
      ];
      axios.get.mockResolvedValue({ data: mockProjects });

      jest.spyOn(axios, 'get').mockImplementationOnce(() =>
        Promise.resolve({ data: mockProjects })
      );

      const result = await getProjects();

      expect(axios.get).toHaveBeenCalledWith('http://localhost:4567/api/projects');
      expect(result).toEqual([
        { name: 'Project A', size: 'BIG', status: 'ACTIVE', workers: ['Bob'], qualifications: ['Python'] },
        { name: 'Project B', size: 'MEDIUM', status: 'PLANNED', workers: ['Alice'], qualifications: ['Java'] },
      ]);
    });
  });