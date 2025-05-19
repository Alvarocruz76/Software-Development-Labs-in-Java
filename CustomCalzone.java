import java.util.ArrayList;

public class CustomCalzone implements ICalzone {
    // Constructor to initialize the calzone with a name
    private ArrayList<String> stuffings = new ArrayList<String>();
    private String _name;  
    private boolean _online=false;
    private boolean _walkin=false;  
    public CustomCalzone(String name) {
        _name = name;
    }

    // Add a stuffing to the calzone
    public void addStuffing(String stuffing) {
       stuffings.add(stuffing);
    }
    @Override
    public String toString(){
        String strCal = "";
        strCal += _name+"\n";
        strCal += "stuffings\n";
    for(String s:stuffings){
        strCal+="\t"+s+"\n";
    }
        strCal+="Online Order? = "+_online+"\n";
        strCal+="Walkin Order? = "+_walkin+"\n";
        
        return strCal;
    }

    @Override
    public void orderonline(boolean bOnline){
        _online=bOnline;
    }
    @Override
    public void orderwalkin(boolean bWalkin){
        _walkin=bWalkin;
    }
}