import java.util.HashMap;

public class JsonParser {
   
    private static StringScanner makeStringScanner(String s){
        s.trim();
        //s.replaceAll(" ", "");
        StringScanner json2 = new StringScanner(s);
        return json2;
    } 
    private static String keyReader(StringScanner json){
        StringBuilder sb = new StringBuilder();
        char c = json.nextChar();
        char prevc = c;
        do{
            sb.append(c);
            prevc = c;
            c = json.nextChar();
            
        }while( c != '\"' || prevc == '\\' );
        sb.append(c);
        String s = sb.substring(1,sb.length()-1);
        return s;
    }

    private static String valueReader(StringScanner json){
        StringBuilder sb = new StringBuilder();
        char t = json.nextChar();
        while(t != ',' && t != '}'){
            sb.append(t);
            t = json.nextChar();
        }
        String s = sb.toString();
        if (s.startsWith("\"")&&s.endsWith("\"")){
            s = sb.substring(1,sb.length()-1);
        }
        return s;
    }


    private static HashMap<String,String> objectReader(StringScanner json){
        HashMap<String,String> jsonMap = new HashMap<>(); 
        json.nextChar();
        while(json.hasNext()){
            String k = keyReader(json);
            String v = null;
            if(json.nextChar() == ':'){
                v = valueReader(json);
            }
            
        jsonMap.put(k, v);
        }
        return jsonMap;
    }
    public static HashMap<String,String>  jsonReader(String s){
        StringScanner myStringScanner = makeStringScanner(s);
        return objectReader(myStringScanner);
    }
    
   /*  public static void main(String[] args) {
        System.out.println(jsonReader("{\"username\":\"khodam\",\"password\":\"spclwcv\",\"wealth\":0}"));
        
    } */




    





}