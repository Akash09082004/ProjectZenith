# ⚡ Project Zenith | AI-Powered Sports Talent Scouting

Upload a video, get a **Skill Score (0-100)** and biomechanical feedback. Zenith gives rural and underprivileged athletes a way to be discovered without traveling to a trial.

## Features
- **AI analysis:** MediaPipe extracts 33 body landmarks, and joint angles and stability are compared against a reference dataset of professional athletes
- **Instant feedback:** specific cues such as "Elbow not straight" or "Stance too wide"
- **Athlete dashboard:** score history, trend charts and global rank
- **Training recommendations:** drills matched to the score tier
- **Scout view:** filter athletes by sport, role, age and location, with player profiles and video proof
- **Mobile-friendly:** works in a browser on phones and low-end laptops

## Tech Stack
| Layer | Technology |
|---|---|
| Frontend | HTML, CSS, JavaScript, Chart.js |
| Backend | Java, Spring Boot, Maven |
| AI engine | Python, MediaPipe, OpenCV, Flask |
| Database | MySQL |

## How It Works
1. The athlete uploads a video (MP4/MOV, up to 500MB)
2. Spring Boot saves the file and calls the Flask AI service
3. The AI engine returns a score and feedback as JSON
4. Results are stored in MySQL and shown on the dashboard

## Sports Supported
Cricket (batting and bowling) and Athletics (sprinting), with a modular design for Football, Basketball and Tennis.

## Future Scope
3D multi-camera analysis, real-time on-device AR overlay, blockchain-based athlete passports, and a subscription portal for academies.
## Screenshots

| Landing Page | Athlete Dashboard |
|---|---|
| ![Landing Page](screenshots/landing-page.png) | ![Dashboard](screenshots/dashboard.png) |

| Global Talent Pool | About Page |
|---|---|
| ![Global Talent Pool](screenshots/global-talent-pool.png) | ![About Page](screenshots/about-page.png) |
## Team
Akash Singh, Vishal Chaudhary, Himanshu Rana, Prakash Singh

*B.Tech CSE (AI), G. L. Bajaj Institute of Technology & Management*
