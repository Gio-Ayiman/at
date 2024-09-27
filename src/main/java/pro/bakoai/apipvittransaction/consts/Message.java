package pro.bakoai.apipvittransaction.consts;

public interface Message {
    String PAYMENT_PENDING = "Votre demande de paiement %s a été initiée avec succès et est en cours de traitement. Veuillez patienter le statut définitif de votre transaction";
    String PAYMENT_FAILED = "Votre demande de paiement %s a échoué";
    String GIVE_CHANGE_PAYMENT_SUCCESSFUL = "Votre transaction %s a été effectué avec succès";
    String GIVE_CHANGE_PAYMENT_FAILED = "Votre transaction %s a échoué";

}
