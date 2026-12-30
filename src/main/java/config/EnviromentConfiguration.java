package config;

import enumeration.DAOMode;
import enumeration.InterfaceMode;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class EnviromentConfiguration {

    private static EnviromentConfiguration instance;
    private DAOMode daoMode;
    private InterfaceMode interfaceMode;

    private EnviromentConfiguration(){
        Properties properties = new Properties();
        try(InputStream in = EnviromentConfiguration.class.getClassLoader().getResourceAsStream("config.properties")){
            if(in == null){
                setDefault();
                return;
            }
            properties.load(in);
            this.interfaceMode = InterfaceMode.valueOf(properties.getProperty("UI", "CLI").trim().toUpperCase());
            this.daoMode = DAOMode.valueOf(properties.getProperty("MODE", "DEMO").trim().toUpperCase());
        } catch (IOException | IllegalArgumentException e) {
            setDefault();
        }
    }

    private void setDefault(){
        this.daoMode = DAOMode.DEMO;
        this.interfaceMode = InterfaceMode.CLI;
    }

    public static synchronized EnviromentConfiguration getInstance(){
        if(instance == null) instance = new EnviromentConfiguration();
        return instance;
    }

    public InterfaceMode getInterfaceMode() {
        return this.interfaceMode;
    }

    public DAOMode getDaoMode() {
        return this.daoMode;
    }
}
