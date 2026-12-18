public class B1 {
    public int phiguixe(double sogio){
        if(sogio <= 0 || sogio > 24)
            throw new IllegalArgumentException("so gio 0 hop le");
        if(sogio <= 2){
            return 5000;
        }
       else if(sogio <= 8){
            return 10000;
        }
            return 20000;
        }

}
