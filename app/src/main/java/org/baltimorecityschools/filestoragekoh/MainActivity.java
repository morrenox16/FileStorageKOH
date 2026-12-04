package org.baltimorecityschools.filestoragekoh;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        try {
            createFile();
            readFile();
            readAsset("assest1.json");
        } catch (IOException e) {
            Log.d("EEEEEEEEEEEEE", "IOException caught: " + e.toString());
        }

    }

    protected void createFile() throws IOException {
        // create empty file in phone file storage system into the system
        FileOutputStream fOut = openFileOutput("myFile.txt", Context.MODE_PRIVATE);

        // Define the text to save
        String contentsOfFile = "This is a test of file storage.";

        // get the bytes of the string and tell our f-o-s to write into the file
        fOut.write(contentsOfFile.getBytes());

        // end your connection
        fOut.close();
    }

    protected void readFile() throws IOException {
        // open the file for input
        FileInputStream fIn = openFileInput("myFile.txt");

        // create empty string to read in and store the contents of that file
        String fileBody = "";

        //loop to read each byte of the file, convert to a char and add to string
        int ch;
        while ((ch = fIn.read()) != -1) {
            fileBody += Character.toString((char) ch);
        }
        Log.d("AAAAAAAAAAA", "Your file contents were:");
        Log.d("AAAAAAAAAAA", fileBody);

        // ALWAYS close your connection
        fIn.close();


    }

    protected String readAsset(String filename) throws IOException{
        // this method reads a file located in the asset folder
        // and returns the content of that file as a string

        //temp string to hold our results
        String result = "";

        // open an input stream, and use the getAsset() method
        // to access the assets folder
        InputStream myIS = getAssets().open(filename);

        // number of bytes in our file
        int size = myIS.available();
        Log.d("file size", ""+size);

        // make a new byte in our files
        byte[] buffer = new byte[size];

        // read the bytes of our file and copy into array buffer
        myIS.read(buffer);

        // convert buffer array into a string
        result = new String(buffer);
        Log.d("contents of file", result);

        // return the result
        return result;




    }

}
