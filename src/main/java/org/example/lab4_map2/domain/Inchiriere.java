package org.example.lab4_map2.domain;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Inchiriere extends Entity {
    private Masina masina;
    private Date dataInceput;
    private Date dataSfarsit;

    public Inchiriere() {
    }

    public Inchiriere(int id, Masina masina, Date dataInceput, Date dataSfarsit) {
        super(id);
        this.masina = masina;
        this.dataInceput = dataInceput;
        this.dataSfarsit = dataSfarsit;
    }

    public Inchiriere(String[] data) {
        super(Integer.parseInt(data[0]));
        this.masina = new Masina(new String[] { data[1], data[2], data[3] });
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
            this.dataInceput = dateFormat.parse(data[4]);
            this.dataSfarsit = dateFormat.parse(data[5]);
        } catch (ParseException e) {
            throw new RuntimeException("Formatul datei este invalid: " + e.getMessage());
        }
    }

    public Masina getMasina() {
        return masina;
    }

    public void setMasina(Masina masina) {
        this.masina = masina;
    }

    public Date getDataInceput() {
        return dataInceput;
    }

    public void setDataInceput(Date dataInceput) {
        this.dataInceput = dataInceput;
    }

    public Date getDataSfarsit() {
        return dataSfarsit;
    }

    public void setDataSfarsit(Date dataSfarsit) {
        this.dataSfarsit = dataSfarsit;
    }

    @Override
    public String toString() {
        SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/y");
        return "Inchiriere{" +
                "id=" + getId() +
                ", " + masina +
                ", dataInceput=" + formatter.format(dataInceput) +
                ", dataSfarsit=" + formatter.format(dataSfarsit) +
                '}';
    }

    @Override
    public String getForDB() {
        return super.getForDB() + "/" + this.masina.getForDB() + "/" + this.dataInceput + "/" + this.dataSfarsit;
    }
}

// public String getForDB(){
// return this.getId() + ";" + this.getMasina() + ";" + this.getDataInceput() +
// ";" + this.getDataSfarsit();
// }
//
// }
