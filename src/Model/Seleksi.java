/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author pc
 */
public class Seleksi {
    private int idSeleksi;
    private String nim;
    private int idDivisi;
    private String namaPewawancara;
    private int skor;
    private String statusAkhir;

    public int getIdSeleksi() {
        return idSeleksi;
    }

    public void setIdSeleksi(int idSeleksi) {
        this.idSeleksi = idSeleksi;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public int getIdDivisi() {
        return idDivisi;
    }

    public void setIdDivisi(int idDivisi) {
        this.idDivisi = idDivisi;
    }

    public String getNamaPewawancara() {
        return namaPewawancara;
    }

    public void setNamaPewawancara(String namaPewawancara) {
        this.namaPewawancara = namaPewawancara;
    }

    public int getSkor() {
        return skor;
    }

    public void setSkor(int skor) {
        this.skor = skor;
    }

    public String getStatusAkhir() {
        return statusAkhir;
    }

    public void setStatusAkhir(String statusAkhir) {
        this.statusAkhir = statusAkhir;
    }
}