package workman;

import tool.ToolInterface;

public class Doctor extends WorkMan{

    public Doctor(String nane,ToolInterface tool){
        super(nane, tool);
    }
    public void work(){
        System.out.println(getJobNeme()+"は注射器を");
        getTool().use();
    }

}