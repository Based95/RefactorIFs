public class Covid {

    public static String covid(float bodyTemperature, boolean difficultyBreathing,
                               boolean diabetes, boolean cancer, boolean isPregnant,
                               boolean isOver60yearsold, boolean hepatic,
                               boolean kidneyDisease, boolean respiratoryDisease, String provincia) {


        boolean isRiskGroup = diabetes || cancer || isPregnant || isOver60yearsold ||
                hepatic || kidneyDisease || respiratoryDisease;


        if (bodyTemperature >= 38) {
            if (difficultyBreathing || isRiskGroup) {
                return "/diagnostico/" + provincia;
            }
            return "/cuarentena/";
        }

        return "/diagnostico_bueno/";
    }
}