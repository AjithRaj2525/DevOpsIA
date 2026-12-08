# Experiment: RESTful API Testing Using Postman

## Aim
To implement and test RESTful API requests using Postman by sending HTTP requests (GET, POST, PUT and DELETE) and validating the server responses.

## Software Requirements
- Postman
- Internet connection
- DummyJSON REST API

## Step 1: Open Postman
1. Open Postman.
2. Sign in or create an account if required.
3. Click **New Request**.
4. Select **HTTP Request**.

## Step 2: Test Successful Login (POST)

**Method:** POST

**URL:**
```text
https://dummyjson.com/auth/login
```

**Body:** Select Body → raw → JSON.

```json
{
    "username": "emilys",
    "password": "emilyspass"
}
```

Click **Send**.

**Expected Result:**
- Status Code: `200 OK`
- Response contains user details, access token and refresh token.
- Indicates successful authentication.

## Step 3: Test Invalid Login (POST)

**Method:** POST

**URL:**
```text
https://dummyjson.com/auth/login
```

**Body:** Select Body → raw → JSON.

```json
{
    "username": "wronguser",
    "password": "wrong123"
}
```

Click **Send**.

**Expected Result:**
- Status Code: `400 Bad Request`
- Response displays an authentication error.
- Indicates unsuccessful login.

## Step 4: Test Missing Fields (POST)

**Method:** POST

**URL:**
```text
https://dummyjson.com/auth/login
```

**Body:** Select Body → raw → JSON.

```json
{
    "username": "admin"
}
```

Click **Send**.

**Expected Result:**
- An error response is returned.
- The response indicates invalid or incomplete login credentials.

## Step 5: Test GET Request

**Method:** GET

**URL:**
```text
https://dummyjson.com/users/1
```

**Body:** Not required.

Click **Send**.

**Expected Result:**
- Status Code: `200 OK`
- Response displays user details in JSON format.

## Step 6: Test POST Request (Create Resource)

**Method:** POST

**URL:**
```text
https://dummyjson.com/posts/add
```

**Body:** Select Body → raw → JSON.

```json
{
    "title": "Postman API Testing",
    "body": "Testing REST API using Postman",
    "userId": 1
}
```

Click **Send**.

**Expected Result:**
- Status Code: `200 OK`
- Response displays the submitted post details and generated ID.

## Step 7: Test PUT Request (Update Resource)

**Method:** PUT

**URL:**
```text
https://dummyjson.com/posts/1
```

**Body:** Select Body → raw → JSON.

```json
{
    "title": "Updated Postman API Testing",
    "body": "Testing PUT request using Postman",
    "userId": 1
}
```

Click **Send**.

**Expected Result:**
- Status Code: `200 OK`
- Response displays the updated post details.

## Step 8: Test DELETE Request (Delete Resource)

**Method:** DELETE

**URL:**
```text
https://dummyjson.com/posts/1
```

**Body:** Not required.

Click **Send**.

**Expected Result:**
- Status Code: `200 OK`
- Response indicates successful deletion.

## Step 9: Validate API Responses

For every request, verify:
1. HTTP status code.
2. Response body.
3. Response data and error messages.
4. Whether the API performs the expected operation.

## Result

Successfully tested RESTful API requests using Postman, including GET, POST, PUT and DELETE operations. Login functionality was also tested with valid credentials, invalid credentials and missing fields.

## Note

DummyJSON is a demonstration API. POST, PUT and DELETE operations simulate changes and do not permanently modify the database.