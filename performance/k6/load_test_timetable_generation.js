import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  stages: [
    { duration: '30s', target: 50 },  // Ramp up to 50 concurrent users
    { duration: '1m', target: 200 },  // Sustained load of 200 users
    { duration: '30s', target: 500 }, // Spike test to 500 users
    { duration: '30s', target: 0 },   // Ramp down
  ],
  thresholds: {
    http_req_duration: ['p(95)<100'], // 95% of requests must complete within 100ms
    http_req_failed: ['rate<0.01'],   // Error rate must be less than 1%
  },
};

const BASE_URL = 'http://localhost:8080/api/v1';

export default function () {
  // 1. Fetch Master Departments
  const deptRes = http.get(`${BASE_URL}/masterdata/departments`);
  check(deptRes, {
    'Departments status is 200': (r) => r.status === 200,
    'Departments response time < 50ms': (r) => r.timings.duration < 50,
  });

  // 2. Fetch Published Timetable Entries
  const timetableRes = http.get(`${BASE_URL}/timetables/tt-2026-cs5/entries`);
  check(timetableRes, {
    'Timetable entries status is 200': (r) => r.status === 200,
  });

  sleep(1);
}
