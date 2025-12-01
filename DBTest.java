abstract class DBAccess{
    public abstract void connect();
    public abstract void execute();
}

class OracleAccess extends DBAccess{
    public void connect(){
        System.out.println("oracleに接続");
    }

    public void execute(){
        System.out.println("oracleに対してSQLに実行");
    }
}
class MySQLAccess extends DBAccess{
    public void connect(){
        System.out.println("MySQLに接続");
    }
    public void execute(){
        System.out.println("MySQLに対してSQLの実行");
    }
}
class Executer{
    private DBAccess _db;
    public Executer(DBAccess db){
        _db = db;
    }

    public void doDB(){
        _db.connect();
        _db.execute();
    }
}
public class DBTest{
    public static void main(String[] args) {
        Executer db1 = new Executer(new OracleAccess());
        Executer db2 = new Executer(new MySQLAccess());
        db1.doDB();
        db2.doDB();
    }
}