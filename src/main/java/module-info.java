module sn.cheikh.Panierclient {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.persistence;
    requires org.hibernate.orm.core;
    requires java.sql;
    requires java.naming;

    opens sn.cheikh.panierclient to javafx.fxml;
    opens sn.cheikh.panierclient.Controller to javafx.fxml;
    opens sn.cheikh.panierclient.Model to org.hibernate.orm.core, javafx.base;
    opens sn.cheikh.panierclient.Utilitaire to javafx.fxml;

    exports sn.cheikh.panierclient;
    exports sn.cheikh.panierclient.Controller;
    exports sn.cheikh.panierclient.Model;
    exports sn.cheikh.panierclient.Service;
    exports sn.cheikh.panierclient.Repository;
    exports sn.cheikh.panierclient.Repository.Implementation;
    exports sn.cheikh.panierclient.Utilitaire;
    exports sn.cheikh.panierclient.config;
}