# Firebase Configuration

## Setup Instructions

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project named "Prepify"
3. Add Android app to your Firebase project
4. Download `google-services.json`
5. Place it in `app/` directory

## Firebase Services to Enable

- ✅ Authentication (Email/Password)
- ✅ Firestore Database
- ✅ Storage
- ✅ Cloud Messaging
- ✅ Realtime Database (for online status)

## Firestore Database Structure

```
users/
  {userId}
    - username
    - email
    - role (STUDENT/ADMIN/MASTER_ADMIN)
    - studyHourGoal
    - isActive
    - isBanned

notes/
  {noteId}
    - userId
    - title
    - content
    - subject
    - isPinned

tasks/
  {taskId}
    - userId
    - title
    - dueDate
    - isCompleted
    - priority

events/
  {eventId}
    - userId
    - title
    - startTime
    - endTime

admin_messages/
  {messageId}
    - senderId
    - content
    - mediaUrls
    - timestamp
```

## Firebase Security Rules

Configure Firestore rules to allow:
- Users can only read/write their own data
- Admins can read all user data
- Master admin has full access
