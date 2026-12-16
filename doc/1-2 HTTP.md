# HTTP

## Introduction

**HTTP (Hypertext Transfer Protocol)** is an application-layer protocol used for communication between clients and servers. It follows a request-response model: a client sends an HTTP request, and the server processes it and returns an HTTP response.

HTTP is a **stateless protocol**. Each request is independent, and the server does not automatically maintain client state between requests. Applications can use cookies, sessions, or tokens to maintain state when needed.

### HTTP Versions

HTTP has evolved to improve performance, concurrency, and security.

| Version | Release Date | Transport | Key Features |
|---|-------------|---|---|
| HTTP/1.1 | Jan 1997    | TCP | Persistent connections by default, required `Host` header, chunked transfer encoding, and improved caching. |
| HTTP/2 | May 2015    | TCP | Binary framing, multiplexing, header compression (HPACK), and stream prioritization. |
| HTTP/3 | Jun 2022    | QUIC (UDP) | Uses QUIC streams to eliminate transport-level head-of-line blocking and provides built-in TLS 1.3 support. |

HTTP/1.1 is particularly important when implementing a simple HTTP server because its message format is relatively straightforward and can be parsed directly from a TCP connection.

HTTP/2 and HTTP/3 use different framing mechanisms, so they cannot be implemented by simply parsing HTTP/1.1 text messages.

## HTTP Message Format

### HTTP Request

An HTTP request contains **a request line**, **headers**, and **an optional body**.

Example:

```http
POST /users HTTP/1.1
Host: localhost:8080
Content-Type: application/json
Content-Length: 27
Connection: keep-alive

{"name":"Tom","age":25}
```

The request message starts with a Request Line, which contains three fields:

```text
POST /users HTTP/1.1
 |      |       |
Method  URI   Version
```

- **Method**: Defines the operation requested by the client, such as `GET`, `POST`, `PUT`, `DELETE`, and `HEAD`.
- **Request Target**: Identifies the resource being requested, such as `/users`.
- **HTTP Version**: Specifies the protocol version.

Common HTTP methods:

| Method  | Description                                             |
|---------|---------------------------------------------------------|
| GET     | Retrieve a resource.                                    |
| POST    | Submit data or create a resource.                       |
| PUT     | Replace a resource.                                     |
| PATCH   | Partially update a resource.                            |
| DELETE  | Delete a resource.                                      |
| HEAD    | Retrieve response headers without the response body.    |
| OPTIONS | Retrieve communication options supported by the server. |

Headers provide additional information about the request.

Some commonly used headers include:

| Header | Description |
|---|---|
| Host | Identifies the target host and port. |
| Content-Type | Specifies the media type of the request body. |
| Content-Length | Specifies the body length in bytes. |
| Accept | Specifies the media types accepted by the client. |
| Authorization | Carries authentication credentials. |
| Cookie | Sends cookies previously received from the server. |
| Connection | Controls connection-related behavior in HTTP/1.x. |

The message body is optional. For example, GET requests commonly have no body, while POST requests often carry JSON or form data.

### HTTP Response

An HTTP response contains **a status line**, **headers**, and **an optional body**.

Example:

```http
HTTP/1.1 201 Created
Content-Type: application/json
Content-Length: 23
Connection: keep-alive

{"id":1,"name":"Tom"}
```

The response message starts with a **Status Line**, which contains three fields:

```text
HTTP/1.1 201 Created
   |      |      |
Version  Status  Reason
         Code    Phrase
```

The status code indicates the result of processing the request.

HTTP status codes are grouped into five categories:

| Range | Category | Description |
|---|---|---|
| 1xx | Informational | Request processing continues. |
| 2xx | Success | Request was successfully processed. |
| 3xx | Redirection | Further action is required, usually to another URI. |
| 4xx | Client Error | The request contains an error or cannot be fulfilled. |
| 5xx | Server Error | The server failed to process a valid request. |

Common status codes include:

- `200 OK`: Request succeeded.
- `201 Created`: A resource was created.
- `301 Moved Permanently`: Resource has a permanent new URI.
- `302 Found`: Temporary redirection.
- `400 Bad Request`: Invalid request.
- `401 Unauthorized`: Authentication is required or has failed.
- `403 Forbidden`: Access is denied.
- `404 Not Found`: Resource does not exist.
- `500 Internal Server Error`: Unexpected server error.

Response headers describe the response and how the client should handle it.

| Header | Description |
|---|---|
| Content-Type | Specifies the response body's media type. |
| Content-Length | Specifies the body length in bytes. |
| Set-Cookie | Sends cookies to the client. |
| Cache-Control | Defines caching behavior. |
| Location | Specifies a redirection target. |
| Connection | Controls connection-related behavior in HTTP/1.x. |

The response body contains the returned data, such as HTML, JSON, images, or other content.

### HTTP in Wireshark

Below are the captured HTTP request and response packets when accessing the **GitLab server (Server)** via **Chrome (Client)**:

1. **HTTP Request:** The client sends an HTTP `GET` request to `http://192.168.65.29/`:

    <img src="img/1-2-http_request.png" alt="http_request" width="1000">

2. **HTTP Response:** The server replies with `302 Found`, redirecting the client to the sign-in page (`http://192.168.65.29/users/sign_in`):

    <img src="img/1-2-http_response.png" alt="http_response" width="1000">