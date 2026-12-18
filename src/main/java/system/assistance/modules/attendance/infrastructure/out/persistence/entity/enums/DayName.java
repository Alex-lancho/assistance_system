package system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums;

import java.time.DayOfWeek;

public enum DayName {
    LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO;

    public static DayName from(DayOfWeek dayOfWeek){
        return switch (dayOfWeek){
            case MONDAY    -> LUNES;
            case TUESDAY   -> MARTES;
            case WEDNESDAY -> MIERCOLES;
            case THURSDAY  -> JUEVES;
            case FRIDAY    -> VIERNES;
            case SATURDAY  -> SABADO;
            case SUNDAY    -> DOMINGO;
        };
    }
}
