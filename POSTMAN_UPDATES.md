# Postman Collection Updates for Dynamic Analytics

## Summary

The Postman collection has been updated to reflect the new dynamic project analytics structure.

## Key Changes

### Project Response Structure

**Old Structure (Hardcoded):**
```json
{
  "taskDetails": {
    "totalTask": 10,
    "countOfTodo": 3,
    "countOfInProgress": 5,
    "countOfDone": 2,
    "progress": 20
  }
}
```

**New Structure (Dynamic):**
```json
{
  "taskDetails": {
    "totalTasks": 15,
    "columnCounts": [
      {
        "boardColumnId": 1,
        "boardColumnKey": "TODO",
        "boardColumnName": "To Do",
        "taskCount": 5,
        "color": "#FF6B6B",
        "order": 1
      },
      {
        "boardColumnId": 2,
        "boardColumnKey": "IN_PROGRESS",
        "boardColumnName": "In Progress",
        "taskCount": 8,
        "color": "#4ECDC4",
        "order": 2
      },
      {
        "boardColumnId": 3,
        "boardColumnKey": "DONE",
        "boardColumnName": "Done",
        "taskCount": 2,
        "color": "#95E1D3",
        "order": 3
      }
    ]
  }
}
```

## Updated Endpoints

### 1. **GET /api/project** - Get All Projects
Returns an array of projects, each with dynamic `columnCounts` based on their configured board columns.

**Example Response:**
```json
[
  {
    "id": 1,
    "projectKey": "WEBAPP",
    "name": "Web Application",
    "description": "Main web application project for customer portal",
    "startDate": "2026-02-01",
    "dueDate": "2026-06-30",
    "isCompleted": false,
    "taskDetails": {
      "totalTasks": 15,
      "columnCounts": [
        {
          "boardColumnId": 1,
          "boardColumnKey": "TODO",
          "boardColumnName": "To Do",
          "taskCount": 5,
          "color": "#FF6B6B",
          "order": 1
        },
        {
          "boardColumnId": 2,
          "boardColumnKey": "IN_PROGRESS",
          "boardColumnName": "In Progress",
          "taskCount": 8,
          "color": "#4ECDC4",
          "order": 2
        },
        {
          "boardColumnId": 3,
          "boardColumnKey": "DONE",
          "boardColumnName": "Done",
          "taskCount": 2,
          "color": "#95E1D3",
          "order": 3
        }
      ]
    }
  }
]
```

### 2. **POST /api/project** - Create Project
Returns the created project with empty `columnCounts` (no tasks yet).

**Example Response:**
```json
{
  "id": 1,
  "projectKey": "WEBAPP",
  "name": "Web Application",
  "description": "Main web application project for customer portal",
  "startDate": "2026-02-01",
  "dueDate": "2026-06-30",
  "isCompleted": false,
  "taskDetails": {
    "totalTasks": 0,
    "columnCounts": []
  }
}
```

### 3. **PUT /api/project/{id}** - Update Project
Returns the updated project with empty `columnCounts`.

## Testing the New Structure

1. **Import the updated collection** into Postman
2. **Login** to get a JWT token
3. **Create a project** - Verify `taskDetails.columnCounts` is an empty array
4. **Create tasks** with different `boardColumnId` values (1, 2, 3)
5. **Get all projects** - Verify `columnCounts` shows task distribution across columns
6. **Check column customization** - Each project can have different column names/colors

## Notes

- The `columnCounts` array is **ordered** by the `order` field
- Columns with **0 tasks** are still included in the response
- Projects can have **custom column names and colors** via `ProjectBoardColumnConfig`
- Excluded columns (`isExcluded = true`) are **not** returned in the analytics

## Backward Compatibility

⚠️ **Breaking Change**: The old fields (`countOfTodo`, `countOfInProgress`, `countOfDone`, `progress`) have been removed.

Frontend applications need to be updated to use the new `columnCounts` array structure.
