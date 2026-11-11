package tpass;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

public class JSONN {
	@Test
	public void m1()throws FileNotFoundException, IOException, ParseException {
		JSONParser parse=new JSONParser();
		Object obj = parse.parse(new FileReader("./src/test/resources/data.json"));
		JSONObject jobj=(JSONObject)obj;
		System.out.println(jobj.get("browser"));
	}
}
