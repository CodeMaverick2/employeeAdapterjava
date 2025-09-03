package exercise;

public class EmployeeLdapAdapter implements Employee{
    EmployeeLDAP employeeLDAP;
    public EmployeeLdapAdapter(EmployeeLDAP employeeLDAP){
        this.employeeLDAP = employeeLDAP;
    }
    public String getId(){
        return employeeLDAP.get("uid");
    }
    public String getFirstName(){
        return employeeLDAP.get("givenName");
    }
    public String getLastName(){
        return employeeLDAP.get("sn");
    }
    public String getEmail(){
        return employeeLDAP.get("mail");
    }
}
