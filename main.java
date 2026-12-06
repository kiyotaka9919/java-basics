package polymorphism;

public class main {

   public static void main(String[] args) {
triangle tri=new triangle();
//tri.draw();

       differentshapes(tri);

circle cir=new circle();
//c.draw();
       differentshapes(cir);



    }

    public static void differentshapes(shape s)
    {
        s.draw();
    }
}
