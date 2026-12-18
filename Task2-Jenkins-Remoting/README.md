# Task 2 – Jenkins Remoting Project

## Overview
This project demonstrates Jenkins Remoting by connecting a Windows build agent to a Jenkins Controller using WebSocket communication.

## Technologies Used
- Jenkins 2.580.3
- Java JDK 21
- Windows 10
- Git and GitHub
- WebSocket

## Agent Configuration

| Setting | Value |
|---|---|
| Agent Name | Windows-Agent-01 |
| Remote Root | C:\JenkinsAgent |
| Label | windows-agent |
| Executors | 1 |
| Launch Method | WebSocket |

## Implementation
1. Installed and configured Jenkins.
2. Created a Windows build agent.
3. Connected the agent to the controller using WebSocket.
4. Created a Freestyle job.
5. Created a Jenkins Pipeline using Jenkinsfile.
6. Executed builds successfully on the agent.

## Verification
- Agent connection: Successful
- Freestyle Build: SUCCESS
- Jenkins Pipeline: SUCCESS

## Architecture Note
The Jenkins Controller and Agent were configured on the same physical Windows machine for this demonstration.

## Author
Rohan Pandey

CodeAlpha DevOps Internship – 2026–2027
