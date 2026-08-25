// This changes is from local main
// This changes is from main

package constant;

public enum Waits {

    PAGE_LOAD(30),
    IMPLICIT_WAIT(30),
    EXPLICIT_WAIT(60);

    public int code;

    Waits(int code){
        this.code = code;
    }

    public int getCode(){
        return code;
    }
}
