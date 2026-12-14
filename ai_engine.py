from flask import Flask, request, jsonify
import cv2
import mediapipe as mp
import os

app = Flask(__name__)

mp_pose = mp.solutions.pose
pose = mp_pose.Pose()

@app.route('/analyze', methods=['POST'])
def analyze_video():
    data = request.json
    video_path = data.get('video_path')

    if not os.path.exists(video_path):
        return jsonify({"error": "File not found"}), 400

    cap = cv2.VideoCapture(video_path)
    
    frames = 0
    total_confidence = 0
    
    # Simple Analysis: Check posture confidence across frames
    while cap.isOpened():
        ret, frame = cap.read()
        if not ret:
            break
        
        frames += 1
        # Har 5th frame analyze karo speed ke liye
        if frames % 5 == 0:
            image_rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
            results = pose.process(image_rgb)
            
            if results.pose_landmarks:
                # Calculate average visibility of key joints (Shoulders, Hips)
                landmarks = results.pose_landmarks.landmark
                # Taking nose, shoulders, hips confidence
                points = [landmarks[0], landmarks[11], landmarks[12], landmarks[23], landmarks[24]]
                avg_conf = sum([p.visibility for p in points]) / len(points)
                total_confidence += avg_conf

    cap.release()

    # Calculate Score based on AI confidence (Mocking skill score)
    # Real world me yahan specific angle calculation hoti hai
    analyzed_frames = frames // 5
    if analyzed_frames > 0:
        final_score = (total_confidence / analyzed_frames) * 100
        # Thoda boost factor taaki score acha dikhe
        final_score = min(final_score * 1.2, 98.5) 
    else:
        final_score = 0

    # Generate Feedback
    feedback = "Good Form." if final_score > 80 else "Improve posture stability."

    return jsonify({
        "score": round(final_score, 1),
        "feedback": feedback,
        "metrics": {"frames_analyzed": frames}
    })

if __name__ == '__main__':
    print("🤖 AI Sports Engine Running on Port 5000...")
    app.run(port=5000)