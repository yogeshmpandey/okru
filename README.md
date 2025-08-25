# okru 
Live at : [okru.app](https://okru.app)

This is a ***Measure What Matters*** meets ***Elephant In The Brain*** meets ***Atomic Habits*** effort to use personal OKRs that track System Metrics and positively decieve our silly brains. You can set your quarterly OKRs, pre-commit metrics, estimate possible failure modes and follow your friends.

Checkout the issues and the kanban for this project!

## What is this?
- Checkout the motivation behind okru : https://medium.com/@nuwandavek/okru-part-1-of-goals-friends-and-our-silly-brains-df2aac57a567
- Checkout the features of okru : https://medium.com/@nuwandavek/okru-part-2-features-dreams-and-promises-ef0ae394375a
```
For any feedback, comments or discussion, you can reach out to me at vivekaithal44[at]gmail[dot]com
```

## How to Develop Locally
- Pull repo; `npm install`
- `yarn start` to develop
- `yarn build` to build
- push to master; Github Actions will push to gh-pages

## Running with Docker

This application has been containerized and can be run using Docker.

### Prerequisites

- Docker
- Docker Compose (optional, for easier management)

### Using Docker

1.  **Build the Docker image:**
    ```sh
    docker build -t okrd-app .
    ```

2.  **Run the Docker container:**
    ```sh
    docker run -d -p 8080:80 --name okrd-app-container okrd-app
    ```
    The application will be available at `http://localhost:8080`.

### Using Docker Compose

For a simpler setup, you can use the provided `docker-compose.yml` file.

1.  **Build and run the container:**
    ```sh
    docker-compose up
    ```
    To run in detached mode, use `docker-compose up -d`.

    The application will be available at `http://localhost:8080`.

### Data Persistence

This is a frontend application that connects to Firebase for its backend and data storage. The Docker container is stateless, and all application data is persisted in the cloud via Firebase. There is no local data that needs to be persisted in a volume.
