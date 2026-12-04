package main;
public class defaultValues {
    public static final String projectName = "new .NET project";
    static final String projectRoot = System.getProperty("user.home");
    static final String projectFolder = "/Desktop/";
    public static final String projectPath = projectRoot+projectFolder+projectName;
    
    
    public static final String[] projectTemplates = new String[] {
        "mvc",
        "webapp",
        "console",
        "web"
    };
 }
