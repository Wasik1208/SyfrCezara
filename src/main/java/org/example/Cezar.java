package org.example;

public class Cezar {
    public int k;
    public String tekst;

    public Cezar(String tekst, int k){
        this.k = k;
        this.tekst = tekst;
    }

    public String szyfruj(){
        String wynik = "";

        for (int i = 0; i < tekst.length(); i++) {
            char znak = tekst.charAt(i);

            if (znak == ' '){
                    wynik += znak;
            }else{
                int kod = (int) znak;
                kod = kod + k;

                while (kod > 122){
                    kod -= 26;
                }

                while (kod < 97){
                    kod += 26;
                }
                wynik += (char)kod;
            }
        }
        return wynik;
    }
}
