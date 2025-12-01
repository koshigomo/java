package workman;

import tool.ToolInterface;

public class Carpenter extends WorkMan{
    public Carpenter(String name,ToolInterface tool){
        super(name, tool);
    }
    public void work(){
        System.out.println(getJobNeme()+"は、釘を");
        getTool().use();
    }
}