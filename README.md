Telemetry Analyzer Project
By: Kaden Werts
Email: ktwerts@gmail.com

HOW TO RUN:
Run In IntelliJ -> Run Dashboard.java
Ensure that the telemetry_test.csv and dark-theme.css files are in the resources folder

Known Warnings:
Maven vulnerable dependency in pom.xml, it is the latest version, and it is a personal project, so I'm not concerned for security
Dashboard java field can be converted into local variable, left it global for when I do implement .ibt parsing

This project analyzes the telemetry, or data from a session of racing. This Project uses fake data to simulate what it would look like if this pulled from iRacing's .ibt files.
Reads and visualizes lap performance, such as speed, throttle and brake percentage, as well as what gear the car is in.
My next step with this project will be to parse .ibt files and translate them for this program to read and pull the appropriate metadata.

Link to project:

How It's Made:
Tech used: Java, JavaFX

This is my first true personal project where I wanted to incorporate backend and frontend. For my first project I wanted to think of something that related to a hobby of mine that I could build. I don't have much frontend experience so it was fun and challenging to design a UI that incorporates the backend side of things and I look forward to challenging myself more with this. As for the backend, I focused mainly on using fake data, as creating a parser for .ibt files is an entirely new challenge that I can learn more about to implement, with the fake data I was able to create an object that served as what is in a lap, then created corresponding classes to fill in that information by defining what a session is. Next, what is a lap? etc.

When doing this project, a big thing was organizing the UI and controlling how much code would repeat, then opting to sort them into methods to improve readability. There were a few instances where I would write code, then later move it into a helper method to clean it up and organize it.

Lessons Learned:
After completing this project, I learned how to parse a .csv file and take that information to simulate what real telemetry from .ibt files would give. Ensuring that the backend logic was working properly and testing it in main, before moving on to design the UI. With the UI, I learned how to refactor large classes into modular components to display for the user in a neat way. I did attempt to sort Dashboard into smaller classes inside the UI folder after writing everything, about halfway through and checking an error log of 125 I decided to keep everything inside dashboard and just sort it by different types instead. However, I first attempted to place everything back using CTRL+Z to find that the amount of undos isn't that much. Thankfully, I discovered that IntelliJ has a local history, so I was able to go through and pick the build that had everything in place and was functional.