class Database{
    String _sql;
    Database(String s){
        _sql = s;
    }
void addSql(String s){
    _sql = _sql.concat("\n"+s);
}
void display(){
    System.out.println(_sql+";");
}
}

public static void main(String[] args) {
    Database db = new Database("Select * from kokyaku");

    for (int i = 0;i<args.length;i++){
        db._sql = db._sql+args[i]+"\n";
    }

    db.addsql("where kname'九天社'");
    db.addsql("group by address");

    db.display();
}