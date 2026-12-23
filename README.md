# Assignment2

1. What the program does:
This program is a small music app made in Java. It stores artists, songs, and playlists. Each song has one artist and keeps track of its plays and likes. Playlists store songs in a specific order, and the same song can be added to multiple playlists. If the input is incorrect, the program saves it as an unknown value instead of crashing.

2. How to compile and run:
javac -d out src/*.java (compiles)
java -cp out Main (runs the demo)
java -cp out LabTests (runs the tests)

3. Questions:
1) Why may getArtist() return the object itself, while getSongs() must return a new array?
getArtist() can return the original object because Artist is immutable, so its fields cannot be changed. But getSongs() should return a new array because arrays can be modified. If it returned the original array, someone could remove or change songs without using the add() method or following its checks. So, it returns a copy of the array instead.

2) Why is the link between Playlist and Song an aggregation?
A playlist only stores songs, but it doesn't create or own them. Songs are created separately and then added to playlists. Even if a song is removed, it still exists. Also, the same song can be added to different playlists; for example, "Shape of You" can be in both Study and Road Trip.

3) One bug I met and how I fixed it
The most complex part of the code is remove(). It shifts the later songs one cell left, sets the last used cell to null, and decreases count, so there are no gaps.

4. AI use
Tool: Claude, Gemini, ChatGPT
Used for: writing the code for LabTests, the README text, and help with compile errors.
  

Tests:
 
