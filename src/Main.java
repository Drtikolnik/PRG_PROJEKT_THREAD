import java.awt.*;

void main() {


    Thread ostep = new Thread(()->{
        try {
            System.out.println("Princ Oštěp říká, že má hotovo.");
            Thread.currentThread().sleep(500);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    });

    Thread dan = new Thread(()->{
        try {
            System.out.println("Princ Dan dochystal hostinu.");
            Thread.currentThread().sleep(500);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    });

    Thread kuba = new Thread(()-> {
        try {
            System.out.println("Princ Kuba Přivítal všchny hosty.");
            Thread.currentThread().sleep(500);
        }catch (InterruptedException e) {
            e.printStackTrace();
        }


    });


    ostep.start();
    dan.start();
    kuba.start();

    try{
        ostep.join();
        dan.join();
        kuba.join();
        System.out.println("Královna Jíťa děkuje za přípravy a zahajuje ples.");
    }
    catch(Exception e){
        System.err.println(e);
    }

    ZakleteDvere misa = new ZakleteDvere("Míša",10,99);
    ZakleteDvere lukas = new ZakleteDvere("Lukáš", 100, 200);
    ZakleteDvere vasek = new ZakleteDvere("Vašek", 300, 500);
    ZakleteDvere stepan = new ZakleteDvere("Štěpán",700,800);

    Thread misaThread = new Thread(misa);
    Thread lukasThread = new Thread(lukas);
    Thread vasekThread = new Thread(vasek);
    Thread stepanThread = new Thread(stepan);

    misaThread.start();
    lukasThread.start();
    stepanThread.start();
    vasekThread.start();


    try{
        misaThread.join();
        lukasThread.join();
        vasekThread.join();
        stepanThread.join();
        System.out.println("Všechny chodby byly prozkoumány.");
    }
    catch(Exception e){
        System.err.println(e);
    }

}
