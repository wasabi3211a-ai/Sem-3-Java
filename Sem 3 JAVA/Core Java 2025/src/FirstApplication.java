
     class Dog {
         private String name;
         private int age;
         private double weight;
         private String food;

         String getName() {
             return name;
         }

         int getAge() {
             return age;
         }

         double getWeight() {
             return weight;
         }

         String getFood() {
             return food;
         }

         void setName(String n) {
             name = n;
         }

         void setAge(int a) {
             age = a;
         }

         void setWeight(double w) {
             weight = w;
         }

         void setFood(String f) {
             food = f;
         }
     }
  public class FirstApplication {
        public void main(String[] args) {
            Dog mydog = new Dog();
            mydog.setName("Fido");
            mydog.setAge(12);
            mydog.setWeight(8.0);
            mydog.setFood("Meat");

            System.out.println("My Dog Name Is :" + mydog.getName());
            System.out.println("My Dog Age Is :" + mydog.getAge());
            System.out.println("My Dog Weight Is :" + mydog.getWeight());
            System.out.println("My Dog Eats :" + mydog.getFood());


        }
  }






