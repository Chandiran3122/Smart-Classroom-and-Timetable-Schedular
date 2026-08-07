// Playwright End-to-End Automation Suite for Institutional Workflows

import { test, expect } from '@playwright/test';

test.describe('Smart Classroom & Timetable Scheduler - End-to-End Institutional Flows', () => {

  test('E2E Flow 1: Student Login -> View Timetable Grid -> Submit QR Attendance', async ({ page }) => {
    // 1. Navigate to Login
    await page.goto('http://localhost:3000/login');
    await expect(page).toHaveTitle(/AI Smart Classroom & Timetable Scheduler/);

    // 2. Select Student Demo Role
    await page.click('button:has-text("Student")');
    await page.click('button:has-text("Sign In to Portal")');

    // 3. Verify Student Dashboard Navigation
    await expect(page).toHaveURL(/.*student\/dashboard/);
    await expect(page.locator('h1')).toContainText('Alex Rivera');

    // 4. Trigger QR Scan Modal
    await page.click('button:has-text("Scan Attendance QR")');
    await expect(page.locator('h3')).toContainText('Smart QR Attendance Check-In');

    // 5. Submit Token
    await page.fill('input[placeholder*="QR-TOKEN"]', 'QR-TOKEN-SECURE-849201');
    await page.click('button:has-text("Verify Geofence")');
    await expect(page.locator('text=Attendance Verified')).toBeVisible();
  });

  test('E2E Flow 2: Admin Login -> Master Data -> AI Timetable GA Optimization', async ({ page }) => {
    await page.goto('http://localhost:3000/login');
    await page.click('button:has-text("Admin")');
    await page.click('button:has-text("Sign In to Portal")');

    // Admin Dashboard
    await expect(page).toHaveURL(/.*admin\/dashboard/);

    // Navigate to Timetable Planner
    await page.goto('http://localhost:3000/timetable/planner');
    await expect(page.locator('h1')).toContainText('Interactive Master Timetable Grid');

    // Open GA Console
    await page.click('button:has-text("GA Optimizer")');
    await expect(page.locator('h3')).toContainText('AI Genetic Algorithm');
  });
});
