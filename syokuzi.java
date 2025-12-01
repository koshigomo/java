class Meal{
    private String _breakfast;
    public void setBreakFast(String breakfast){
        _breakfast=breakfast;
    }
    private String _lunch;
    public void setLunch(String lunch){
        _lunch=lunch;
    }
    private String _dinner;
    public void setDinner(String dinner){
        _dinner=dinner;
    }
    public String getBreakFast(){
        return _breakfast;
    }
    public String getLunch(){
        return _lunch;
    }
    public String getDinner(){
        return _dinner;
    }
    public void prepareBreakFast(String breakfast){
        setBreakFast(breakfast);
        System.out.println("今日の朝食は"+getBreakFast()+"です");
    }
    public void prepareLunch(String lunch){
        setLunch(lunch);
        System.out.println("今日の昼食は"+getLunch()+"です");
    }
    public void prepareDinner(String dinner){
        setDinner(dinner);
        System.out.println("今日の夕飯は"+getDinner()+"です");
    }
    public void eatBreakFast(){
        System.out.println(getBreakFast()+"をいただきました");
    }
    public void eatLunch(){
        System.out.println(getLunch()+"をいただきました");
    }
    public void eatDinner(){
        System.out.println(getDinner()+"をいただきました");
    }
    public void DailyMeal(String breakfast,String lunch,String dinner){
        prepareBreakFast(breakfast);
        eatBreakFast();
        prepareLunch(lunch);
        eatLunch();
        prepareDinner(dinner);
        eatDinner();

    }
}
class Test{
    public static void main(String[] args) {
        Meal m=new Meal();
        m.DailyMeal("トースト","タコライス","お寿司");
    }
}