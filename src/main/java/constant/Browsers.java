
package constant;

public enum Browsers {

    CHROME("chrome"),
    FIREFOX("firefox"),
    EDGE("edge"),
    SAFARI("safari");

    public final String browser;

    Browsers(String browser){
        this.browser = browser;
    }

    public String getCode(){
        return browser;
    }
}
