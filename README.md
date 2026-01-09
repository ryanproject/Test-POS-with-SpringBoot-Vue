Development Phase
=================
Run Backend Process
1. Open Command Prompt, change directory to this project path
> cd C:\\Desktop\\test-pos\\backend

2. Run below command to start the Java Spring Boot 
> .\\mvnw spring-boot:run

Run Frontend Process
1. Open Command Prompt, change directory to this project path
> cd C:\\Desktop\\test-pos\\frontend

2. Run below command to start the VUE User Interface
> npm run dev

Run Concurrently Process
1. Change Dir to root path and run below command
> npm install concurrently --save-dev

2. Change the package.json content, adding below script
"scripts": {
    "start": "concurrently \"npm:frontend\" \"npm:backend\"",
    "frontend": "cd frontend && npm run serve",
    "backend": "cd backend && mvnw.cmd spring-boot:run"
  }

3. Run this command in root dir path
> npm run start