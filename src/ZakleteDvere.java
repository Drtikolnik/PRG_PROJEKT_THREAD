public class ZakleteDvere implements Runnable{

    private String jmeno;
    private int min;
    private int max;


    public ZakleteDvere(String jmeno, int min, int max){
        this.jmeno = jmeno;
        this.min = min;
        this.max = max;
    }



    @Override
    public void run() {
        int vysledek = 0;

        for(int i = min; i <= max; i++){


            String iString = String.valueOf(i);
            String obraceny = new StringBuilder(iString).reverse().toString();

            boolean prvocislo = true;
            if(i > 1) {
                for (int j = 2; j < Math.sqrt(i); j++) {
                    if (i % j == 0) {
                        prvocislo = false;
                    }
                }
            }


            boolean palindrom = obraceny.equals(iString);


            if(palindrom && prvocislo){
                vysledek = i;
                break;
            }

        }

        if(vysledek == 0){
            System.out.println("Princ "+ jmeno +" nevypočítal výsledek");
        }
        else{
            System.out.println("Princ "+ jmeno +" vypočítal výsledek: " + vysledek);
        }



    }

}
