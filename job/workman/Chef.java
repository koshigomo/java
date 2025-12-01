package workman;

import tool.ToolInterface;

public class Chef extends WorkMan{
    public Chef(String name, ToolInterface tool){
        super(name, tool);
    }
    public void work(){
        System.out.println(getJobNeme()+"は、料理を");
        getTool().use();
    }
}