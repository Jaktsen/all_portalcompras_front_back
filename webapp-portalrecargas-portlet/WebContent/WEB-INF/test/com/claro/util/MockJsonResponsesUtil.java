package com.claro.util;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.runners.MockitoJUnitRunner;

import java.io.IOException;
import java.net.URISyntaxException;

import static org.junit.Assert.assertNotNull;

@RunWith(MockitoJUnitRunner.class)
public class MockJsonResponsesUtil {

  private final Logger logger = Logger.getLogger(this.getClass().getName());
  private static FileReader fileReader = new FileReader();

  public static String mockPivot = "mocks_pivot_ok.json";

  @Test
  public void testCargarJsonIntoString() throws IOException, URISyntaxException {
    logger.info("test");
    String mockResponse = fileReader.readFile(mockPivot);
    assertNotNull(mockResponse);
    logger.info(mockResponse);
  }

  public static String readMockJson(String path) throws IOException {
    return fileReader.readFile(path);
  }

}
