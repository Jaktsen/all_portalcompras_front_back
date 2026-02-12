package com.claro.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.junit.Before;

public class FileReader {

  private final Logger logger = Logger.getLogger(this.getClass().getName());

  public String readFile(String path) throws IOException {
    FileReader obj = new FileReader();
    InputStream instr = obj.getClass().getClassLoader()
        .getResourceAsStream(path);

    // reading the files with buffered reader
    InputStreamReader strrd = new InputStreamReader(instr);

    BufferedReader rr = new BufferedReader(strrd);

    String line;
    StringBuilder sb = new StringBuilder();

    // outputting each line of the file.
    while ((line = rr.readLine()) != null) {
      sb.append(line);
    }
    String mockResponse = sb.toString();
    logger.info("Mock Response: " + mockResponse);
    return mockResponse;
  }

}
