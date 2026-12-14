package gaps.Second;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

public class Nulls {

    public static void main(String[] args) throws JsonProcessingException {

        Map<String, String> withNull = new HashMap<>();
        withNull.put("categoryName", "study");
        withNull.put("note", null);
        //{"categoryName": "study", "note": null} - clear the note
        System.out.println(new ObjectMapper().writeValueAsString(withNull));

        Map<String, String> withText = new HashMap<>();
        withText.put("categoryName", "study");
        withText.put("note", "null");
        //{categoryName": "study", "note": "null"} - store the word "null"
        System.out.println(new ObjectMapper().writeValueAsString(withText));

        Map<String, String> without = new HashMap<>();
        without.put("categoryName", "study");
        //{"categoryName": "study"} - "leave the note as it is" / refuse the request if note is mandatory
        System.out.println(new ObjectMapper().writeValueAsString(without));
    }


}
