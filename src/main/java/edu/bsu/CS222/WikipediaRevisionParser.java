package edu.bsu.CS222;
import com.jayway.jsonpath.JsonPath;
import net.minidev.json.JSONArray;
import java.io.IOException;
import java.io.InputStream;

//Here is where all of the parsing happens

public class WikipediaRevisionParser {
    public String parse(InputStream testDataStream) throws IOException {
        JSONArray result = (JSONArray) JsonPath.read(testDataStream, "$..timestamp");
        return result.get(0).toString();
    }
    public JSONArray reverseInfo (JSONArray JSONList) throws IOException {
        JSONArray reverseInfoList = new JSONArray();
        for (int i = JSONList.size() - 1 ; i >= 0; i--) {
            reverseInfoList.add(JSONList.get(i));
        }
        return reverseInfoList;
    }
    public JSONArray parseUsers (InputStream testDataStream) throws IOException {
        return (JSONArray)  JsonPath.read(testDataStream, "$..revisions[*].user");
    }
    public JSONArray parseTime (InputStream testDataStream) throws IOException {
        return (JSONArray)  JsonPath.read(testDataStream, "$..revisions[*].timestamp");
    }


    public JSONArray redirect (InputStream testDataStream) throws IOException {
        JSONArray redirect = new JSONArray();
        if (redirect.isEmpty()) {
            return null;
        }else {
            return redirect;
        }
    }
}
