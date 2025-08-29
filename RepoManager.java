package SchoolManager;

import java.util.List;

public interface RepoManager {
    
    public SchoolObject createEntry(SchoolObject obj);
    
    public SchoolObject updateEntry(SchoolObject obj,String attribute,String value);
    
    public List<SchoolObject> queryEntry(String attr,String val);
    
    public SchoolObject deleteEntry(SchoolObject obj);
    
    public void viewEntries();
    
    public List<SchoolObject> getRepository();
    
}