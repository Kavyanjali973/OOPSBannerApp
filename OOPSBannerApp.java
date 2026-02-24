public class OOPSBannerApp {
    public static void main(String args[]){
<<<<<<< HEAD
<<<<<<< HEAD
     System.out.println("   ***   "+" "+"   ***    "+" "+"******   "+" "+"   *****");
    System.out.println(" **   ** "+" "+" **   ** "+" "+"**    ** "+" "+" **     ");
    System.out.println("**     **"+" "+"**     **"+" "+"**     **"+" "+"** "     );
    System.out.println("**     **"+" "+"**     **"+" "+"**    ** "+" "+" **     ");
    System.out.println("**     **"+" "+"**     **"+" "+"******   "+" "+"   ***  ");
    System.out.println("**     **"+" "+"**     **"+" "+"**       "+" "+"      **");
    System.out.println("**     **"+" "+"**     **"+" "+"**       "+" "+"       **");
    System.out.println(" **   **"+" "+"  **    ** "+" "+"**        "+" "+"     ** ");
    System.out.println("   ***   "+" "+"   ***   "+" "+"**        "+" "+"*****"  );
=======
    System.out.println(String.join(" ", "   ***   ", "   ***    ", "******   ", "   *****"));
    System.out.println(String.join(" ", " **   ** ", " **   ** ", "**    ** ", " **     "));
    System.out.println(String.join(" ", "**     **", "**     **", "**     **", "** "     ));
    System.out.println(String.join(" ", "**     **", "**     **", "**    ** ", " **     "));
    System.out.println(String.join(" ", "**     **", "**     **", "******   ", "   ***  "));
    System.out.println(String.join(" ", "**     **", "**     **", "**       ", "      **"));
    System.out.println(String.join(" ", "**     **", "**     **", "**       ", "       **"));
    System.out.println(String.join(" ", "**   **", "  **    ** ", "**        ", "     ** "));
    System.out.println(String.join(" ", "   ***   ", "   ***   ", "**        ", "*****"  ));
>>>>>>> feature/UC3
    }
    }

=======
       String[] lines = new String[8];
    lines[0]=String.join(" ", "   ***   ", "   ***    ", "******   ", "   *****");
    lines[1]=String.join(" ", " **   ** ", " **   ** ", "**    ** ", " **     ");
    lines[2]=String.join(" ", "**     **", "**     **", "**     **", "** "     );
    lines[3]=String.join(" ", "**     **", "**     **", "**    ** ", " **     ");
    lines[4]=String.join(" ", "**     **", "**     **", "******   ", "   ***  ");
    lines[5]=String.join(" ", "**     **", "**     **", "**       ", "       **");
    lines[6]=String.join(" ", "**   **", "  **    ** ", "**        ", "     ** ");
    lines[7]=String.join(" ", "   ***   ", "   ***   ", "**        ", "*****"  );
   for (String line : lines){
    System.out.println(line);
    }
}
}
>>>>>>> feature/UC4
