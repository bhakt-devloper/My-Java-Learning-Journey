package OOPS.Association;
class college {
    private String collegeName;
    private int estyear;
    private final department dept;

    public college(String collegeName, int estyear, String deptname, String hodname) {
        this.collegeName = collegeName;
        this.estyear = estyear;
        dept = new department(deptname, hodname);
    }
    private class department {
        private String deptname;
        private String hodname;


        public department(String deptname, String hodname) {
            this.deptname = deptname;
            this.hodname = hodname;
        }

        public String toString(){
            return "deptname name: " + this.deptname + ", hodname name: " + this.hodname;
        }
    }

        public void showdetails() {
            System.out.println("college name: " + collegeName + ", established year: "+estyear);
            System.out.println("department details: "+dept);
        }
    }
public class Composition {
    public static void main(String[] args) {
        college coll = new college("IIT dehli",1993,"CSE","Mr. kumar");
        coll.showdetails();
    }
}
