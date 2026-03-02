package dataDrivenTesting;

	import java.io.FileReader;
	import java.io.IOException;

	import org.json.simple.JSONObject;
	import org.json.simple.parser.JSONParser;
	import org.json.simple.parser.ParseException;

	public class ReadingDataFromJson {
		public static void main(String[] args) throws IOException, ParseException {
			FileReader reader= new FileReader("./src/test/resources/commondata.json");
			JSONParser jsonparser=new JSONParser();
			Object javaObject=jsonparser.parse(reader);
			JSONObject obj=(JSONObject)javaObject;
			String value=obj.get("browser").toString();
			System.out.println(value);
		}
	}


