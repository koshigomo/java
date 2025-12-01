package workman;

import tool.ToolInterface;
public abstract class WorkMan{
    private String jobname;
    private ToolInterface tool;

    public WorkMan(String name,ToolInterface tool){
        setJobName(name);
        setTool(tool);
    }
    //setter,getter
    public void setJobName(String jobname){
        this.jobname = jobname;
    }
    public String getJobNeme(){
        return jobname;
    }
    public void setTool(ToolInterface tool){
        this.tool = tool;
    }
    public ToolInterface getTool(){
        return tool;
    }
    public abstract void work();

}