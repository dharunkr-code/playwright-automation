const XLSX = require('xlsx');
const path = require('path');

function getUserDataByScenario(scenario) {
  const filePath = path.resolve(__dirname, '../Resources/UserTestData.xlsx');
  const workbook = XLSX.readFile(filePath);
  const sheet = workbook.Sheets['UserData'];
  const rows = XLSX.utils.sheet_to_json(sheet, { defval: '' });

  const row = rows.find(r => r.Scenario === scenario);
  if (!row) throw new Error(`No row found for scenario "${scenario}" in UserTestData.xlsx`);

  return row;
}

module.exports = { getUserDataByScenario };