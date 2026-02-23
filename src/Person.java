import static java.lang.Character.getName;

public class Person {
    protected String name;

    public Person(String name){
        this.name = name;
    }


    interface Peformance {
        String checkPeformance();
    }

    class Student extends Person implements Peformance{
        public Student(String name) {
            super(name);
        }

        @Override
        public String checkPeformance() {
            return "";
        }
    }


}


