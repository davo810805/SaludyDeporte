package app.desoft.cu.saludydeporte.ui.calculadora;

/** Lógica pura de IMC e ICC, sin dependencias de Android. */
public final class CalculadoraSalud {

    private CalculadoraSalud() {}

    public enum CategoriaImc {
        BAJO_PESO("Bajo peso"),
        NORMAL("Peso normal"),
        SOBREPESO("Sobrepeso"),
        OBESIDAD_1("Obesidad grado I"),
        OBESIDAD_2("Obesidad grado II"),
        OBESIDAD_3("Obesidad grado III");

        public final String nombre;
        CategoriaImc(String nombre) { this.nombre = nombre; }
    }

    public enum Sexo { HOMBRE, MUJER }

    public enum RiesgoIcc {
        BAJO("Riesgo bajo"),
        MODERADO("Riesgo moderado"),
        ALTO("Riesgo alto");

        public final String nombre;
        RiesgoIcc(String nombre) { this.nombre = nombre; }
    }

    public static final class ResultadoImc {
        public final double imc;
        public final CategoriaImc categoria;
        public final double pesoSanoMinKg;
        public final double pesoSanoMaxKg;
        /** Kilos a bajar para llegar a IMC 29,9 (si es <= 0, ya está fuera de obesidad). */
        public final double bajarParaSalirDeObesidadKg;
        /** Kilos a bajar para llegar a IMC 24,9 (si es <= 0, ya está en peso normal o menos). */
        public final double bajarParaPesoNormalKg;

        ResultadoImc(double imc, CategoriaImc categoria, double min, double max, double salir, double normal) {
            this.imc = imc;
            this.categoria = categoria;
            this.pesoSanoMinKg = min;
            this.pesoSanoMaxKg = max;
            this.bajarParaSalirDeObesidadKg = salir;
            this.bajarParaPesoNormalKg = normal;
        }
    }

    public static final class ResultadoIcc {
        public final double icc;
        public final RiesgoIcc riesgo;
        public final String referencia;

        ResultadoIcc(double icc, RiesgoIcc riesgo, String referencia) {
            this.icc = icc;
            this.riesgo = riesgo;
            this.referencia = referencia;
        }
    }

    /** Devuelve null si los datos están fuera de rango. */
    public static ResultadoImc calcularImc(double pesoKg, double estaturaCm) {
        double m = estaturaCm / 100.0;
        if (!Double.isFinite(pesoKg) || !Double.isFinite(estaturaCm)
                || pesoKg < 20.0 || pesoKg > 500.0 || m < 0.9 || m > 2.5) return null;
        double imc = pesoKg / (m * m);
        CategoriaImc cat;
        if (imc < 18.5) cat = CategoriaImc.BAJO_PESO;
        else if (imc < 25.0) cat = CategoriaImc.NORMAL;
        else if (imc < 30.0) cat = CategoriaImc.SOBREPESO;
        else if (imc < 35.0) cat = CategoriaImc.OBESIDAD_1;
        else if (imc < 40.0) cat = CategoriaImc.OBESIDAD_2;
        else cat = CategoriaImc.OBESIDAD_3;
        return new ResultadoImc(imc, cat,
                18.5 * m * m, 24.9 * m * m,
                pesoKg - 29.9 * m * m, pesoKg - 24.9 * m * m);
    }

    /** Cintura y cadera en la misma unidad (aquí cm). Devuelve null si están fuera de rango. */
    public static ResultadoIcc calcularIcc(double cinturaCm, double caderaCm, Sexo sexo) {
        if (sexo == null || !Double.isFinite(cinturaCm) || !Double.isFinite(caderaCm)
                || cinturaCm < 40.0 || cinturaCm > 250.0 || caderaCm < 50.0 || caderaCm > 250.0) return null;
        double icc = cinturaCm / caderaCm;
        double bajoHasta, altoDesde;
        String referencia;
        if (sexo == Sexo.HOMBRE) {
            bajoHasta = 0.90; altoDesde = 1.00;
            referencia = "Hombres: menos de 0,90 bajo, 0,90 a 0,99 moderado, 1,00 o más alto. La OMS define obesidad abdominal desde 0,90.";
        } else {
            bajoHasta = 0.80; altoDesde = 0.85;
            referencia = "Mujeres: menos de 0,80 bajo, 0,80 a 0,84 moderado, 0,85 o más alto. La OMS define obesidad abdominal desde 0,85.";
        }
        RiesgoIcc riesgo;
        if (icc < bajoHasta) riesgo = RiesgoIcc.BAJO;
        else if (icc < altoDesde) riesgo = RiesgoIcc.MODERADO;
        else riesgo = RiesgoIcc.ALTO;
        return new ResultadoIcc(icc, riesgo, referencia);
    }
}

