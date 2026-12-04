Native mobile apps

App Overview

Developer: Jenni Halminen - 1408980

App title: Arithmetic Calculator

Core Functionalities: 

Basic UI - must
	
The calculator app has a clean layout and multiple functional buttons and text fields.

Basic interactivity - must
	
The buttons work as expected, entering two numbers and pressing plus 
adds the numbers together. The app shows clear error messages for
invalid actions, such as when the user is leaving one field empty when  
doing their calculation.

State management - must

Covered with orientation of the app. When rotating from landscape to
portrait the layout doesn’t break, nor does the data inserted get lost.

Architecture components - should

By using classes on my code and making the code easily readable, it 
Would be easy to add more screens to continue the app. It is also easy
To find out if there are any mistakes on the code.
 
Error handling - should

This app doesn’t need an internet connection, so it will not fail if the connection is dropped.

I used API level 37 when creating this app.


UI/UX Design & The View Layer

Orientation of the app

Here’s screenshots of my calculator app when it is in portrait mode, then calculation added to it and while there is a calculation the orientation has been turned landscape and it saves the result.

<img width="120" height="262" alt="cal1" src="https://github.com/user-attachments/assets/f61e3e21-d1e8-4113-8b5a-9390d35d357a" />
<img width="121" height="262" alt="cal2" src="https://github.com/user-attachments/assets/62ddd8d0-7a0e-4ffc-9160-9e76a29da5fa" />
<img width="743" height="340" alt="cal3" src="https://github.com/user-attachments/assets/dffb6acb-ee09-4b1f-bdc3-1708ba62bcd0" />


UI structure

The user interface is around Android View widgets shown in the activity_main.xml, which have separate portrait and landscape layout. A header TextView displays app title while EditText fields tvNum1 and tvNum2 receive decimal number inputs from the user. There are four button controls, Add, Sub, Mul and Div which capture users’ operation choices. An output TextView tvResult displays the value or an error message from CalculatorUiState.

State hoisting

The screen elements themselves, like the number boxes (tvNum1 and tvNum2), result text (tvResult), and operator buttons, show what they are told and pass clicks back. All the real state and calculation results live up in CalculatorViewModel inside CalculatorUiState and MainActivity watches it to update the screen, so answers stay put when the phone rotates. 

Responsive design

The app adapts dynamically across orientations using res/layout/activity_main.xml for portrait and res/layout-land/activity_main.xml for landscape with matching view IDs. Landscape places inputs, output, and operator buttons horizontally inside a ScrollView to prevent crowding or clipping, aligning with Material Design guidance through clear touch targets, spacing, and consistent hierarchy across screen sizes.


MVVM Architecture & State Management

The ViewModel

The app uses CalculatorViewModel to keep track of the screen state specifically the result text and whether there is an error inside CalculatorUiState. MainActivity reads these updates rather than changing them directly. Because the ViewModel is tied to the activity's lifecycle instead of a single screen draw, it stays alive when the phone rotates and keeps the current calculation on screen.

Unidirectional Data Flow (UDF)

When the user presses the button for example the “+”, MainActivity calls viewModel.calculate with the text from tvNum1 and tvNum2 and the chosen operator. CalculatorViewModel cleans up the text input and turns them into numbers, checks for invalid input and division by zero, it will then run the math and update uiState. MainActivity collects uiState inside repeatOnLifecycle(Lifecycle.State.STARTED) and updates tvResult.

The Model (Data Layer)

The calculations happen directly inside CalculatorViewModel when the app is open without a database, saved history or network nor it does connect to a web server. If a local database or web API were added later, a repository would manage that data and a Room entity could store past calculations.

Schemas

This app does not use a Room database or a web service, so there are no live database tables or network payloads in use. If calculation history or online sync were added later, a local record could store id, firstNumber, secondNumber, operator and result, matching those same fields in a simple JSON object.


Navigation & Resilience

The app has only one main screen (MainActivity using XML views), so there are no extra screens or route arguments to pass between views. Everything happens in one place, and state stays inside CalculatorViewModel.
Because the app runs locally without network calls or a database, those async errors do not happen. Instead, CalculatorViewModel checks for bad text input or dividing by zero right when a calculation runs, then updates CalculatorUiState (resultText and isError) so the screen can show a clear message to the user.


Privacy and Security Review 

Data Privacy & Permissions 

The calculator requests no system permissions and collects no personal or sensitive data. Following least privilege, it skips storage, location, and media access altogether, protecting privacy by not collecting extra data.

Storage & Transmission Security 

The app does not send data over the network, so there is no data in transit or HTTP/HTTPS traffic. Calculations stay in memory inside CalculatorViewModel instead of a database, file, or shared storage, so no sensitive data is saved on the device.

Compliance Assessment & Remediation 

The app meets basic privacy and data minimization goals with zero permissions and no stored history. Minor gaps relate to future expansion: input checks only catch empty fields, invalid text, and division by zero. If I later add saved data or a web service, I will tighten input validation, encrypt local storage, and use HTTPS.


Tool Review

I used a few different resources while building this app, with my main guide being a YouTube follow-along video on designing a simple calculator. For me, Android Basics with Compose felt overwhelming with a lot of reading and many links to navigate, whereas YouTube made it much easier to find the exact parts I needed. When things weren't working, I used Gemini to debug the code which helped a lot since some online tutorials are outdated. I have included screenshots of that later in this document. Going forward, I plan to stick with YouTube tutorials paired with Gemini for debugging.


AI Usage

For this project AI was very helpful for debugging the code. My key prompts with AI were about debugging  and getting me a working version from the tutorial and learning about the Android Studio and to explain terminology for this document as I was new for Android Studio or Kotlin.

At one point when I was asking some learning points for my document, for what some of the parts meant, it gave me a paragraph what I can write about that, but then I realized that I don’t even have those functions on my app that AI was talking about, so therefore I needed to write it in a different way, and talk about future plans what I could be making for the app. 

The second instance included me asking about the landscape orientation and how to have the screen rotation, it told me to change my already existing code and when I did the change the app was only synchronized for landscape mode and it didn’t have the vertical/portrait functionality anymore. It was luckily an easy fix to just create another file with the landscape mode.

I got all my design choices from the Youtube tutorial that is linked for this document, so AI wasn’t playing a part for that one apart from helping with the orientation.



References:

Computer Infinite (2025) How to Create a Simple Calculator App in Android Studio (Kotlin) | 4 Button UI Tutorial. 28 August. Available at: https://www.youtube.com/watch?v=N5TwHcsMlh4

AI usage: 

<img width="306" height="308" alt="AI1" src="https://github.com/user-attachments/assets/d7b37ea1-5c6a-46a6-bc97-fdb2db3ddea2" />
<img width="295" height="326" alt="AI2" src="https://github.com/user-attachments/assets/f7ad2b26-cd96-4992-80d2-50fe59acdfe4" />
<img width="282" height="165" alt="AI3" src="https://github.com/user-attachments/assets/6f2b371c-4a84-422c-ba8b-1126f8b9c1ae" />
<img width="307" height="177" alt="AI4" src="https://github.com/user-attachments/assets/dbf184be-005c-4ad8-b950-c237bb18deeb" />
<img width="345" height="335" alt="AI5" src="https://github.com/user-attachments/assets/42b61457-99b0-4a7b-8e9f-5baac9fc35c1" />
<img width="355" height="335" alt="AI6" src="https://github.com/user-attachments/assets/2e524633-b1aa-488a-b95d-a4d2c064f673" />
<img width="309" height="153" alt="AI7" src="https://github.com/user-attachments/assets/b878092c-1106-4de0-b639-652074a3ae9d" />
<img width="340" height="324" alt="AI8" src="https://github.com/user-attachments/assets/bdc07d84-6484-4d6e-8ff7-ce7cb64e3145" />
<img width="324" height="307" alt="AI9" src="https://github.com/user-attachments/assets/40cea501-7d61-41b6-83f7-aebff05b1b03" />
<img width="314" height="273" alt="AI10" src="https://github.com/user-attachments/assets/50562ad1-934c-4985-9113-714a354e4a0e" />
<img width="394" height="176" alt="AI11" src="https://github.com/user-attachments/assets/db083e49-1e19-4138-86aa-57fcae190d18" />
<img width="359" height="299" alt="AI12" src="https://github.com/user-attachments/assets/1193e683-058e-478e-ae4e-3e24128aef50" />
<img width="315" height="310" alt="AI13" src="https://github.com/user-attachments/assets/8ded5a57-d6ec-4f41-ac0d-0b1f710b9318" />
<img width="352" height="312" alt="AI14" src="https://github.com/user-attachments/assets/5ac8c9d3-e7f6-4b9a-941a-91011240a6ef" />
<img width="336" height="324" alt="AI15" src="https://github.com/user-attachments/assets/4436ea11-321e-4d12-ab13-3a1aedac0185" />
<img width="291" height="283" alt="AI16" src="https://github.com/user-attachments/assets/25ac817f-0620-4e41-be60-19991dfb02f3" />
