package com.wadehelquist.nownify;

import com.groupdocs.parser.Parser;
import com.groupdocs.parser.licensing.License;
import com.groupdocs.parser.data.TextReader;

import java.io.IOException;

// How to Extract Text from Markdown File in Java
// https://kb.groupdocs.com/parser/java/how-to-extract-text-from-markdown-file-in-java/

public class ExtractText {
    
    public static String fromFilePath(String filePath) throws IOException {
        // Main function to extract text from Markdown in Java
        // Remove the watermark in output
        License lic = new License();
        lic.setLicense("GroupDocs.Parser.lic");

        // Create an instance of Parser class
        try (Parser parser = new Parser(filePath)) {
            // Extract a text into the reader
            try (TextReader reader = parser.getText()) {
                // Return the extracted text
                // If text extraction isn't supported, a reader is null
                return reader.readToEnd();
            }
        }

    }

}