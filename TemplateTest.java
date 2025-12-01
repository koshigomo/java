class Test {
    public static void main(String[] args) {
        DB db1 = new OracleDB();
        DB db2 = new MySQL();
        db1.execute();
        db2.execute();
    }
    
}
abstract class DB {
    public final void execute () {
        connect();
        executeSQL();
        close();
    }
    public abstract void connect();
    public abstract void executeSQL();
    public abstract void close();
}
class OracleDB extends DB {
    public void connect() {
        System.out.println("Oracleに接続");
    }
    public void executeSQL() {
        System.out.println("Oracleに対してSQLを実行");
    }
    public void close() {
        System.out.println("Oracleから切断");
    }
}
class MySQL extends DB{

    public void connect() {
        System.out.println("MySQLに接続");
    }
    public void executeSQL() {
        System.out.println("MySQLに対してSQLを実行");
    }
    public void close() {
        System.out.println("MySQLから切断"); }
}