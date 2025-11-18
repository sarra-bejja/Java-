public interface IDepartement <T>{
    public void ajouterDepartement(T t);
    public boolean RechercherDepartement(T t);
    public boolean RechercherDepartement(String nomdep);
    public void supprimerDepartement(T t);
    public void affichierDepartement();
    public void trierDepartementParId();
    public void trierDepartementParNomEtNombreEmployes();


}
