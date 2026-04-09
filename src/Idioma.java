public enum Idioma {
    ESPANOL, INGLES, PORTUGUES, FRANCES, ALEMAN, ITALIANO;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}