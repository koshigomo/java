class Pokemon{
    String name;
    String type;
    int level;
    Pokemon(String _name,String _type,int _level){
        name = _name;
        type = _type;
        level = _level;
    }

    void show(){
        System.out.println(name+"は"+type+"タイプでレベルは"+level+"です");
    }
}
class PokemonBook{
    public static void main(String[] args) {
        Pokemon page1 = new Pokemon("ゼニガメ","みず",5);
        Pokemon page2 = new Pokemon("ピカチュウ","でんき",7);

        page1.show();
        page2.show();

    }
}