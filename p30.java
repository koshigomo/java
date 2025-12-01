import java.io.FileWriter;
import java.io.IOException;

class Test{
    public static void main(String[] args) {
        TextWriter t = new TextWriter();
        t.execute("こんにちは");
    }
}
class TextWriter{
    void execute(String data){
        try{
            FileWriter w = new FileWriter("test.txt");
            w.write(data);
            w.close();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}