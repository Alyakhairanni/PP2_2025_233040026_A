package modul10;

// Import disesuaikan dengan nama folder dan file di screenshot Anda
import modul10.view.mahasiswaView; 
import modul10.controller.mahasiswaController;

public class Main {
    public static void main(String[] args) {
        mahasiswaView view = new mahasiswaView();
        
        new mahasiswaController(view);

        view.setVisible(true);
    }
}