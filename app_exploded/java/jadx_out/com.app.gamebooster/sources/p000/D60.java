package p000;

import java.lang.reflect.Field;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum D60 extends G60 {
    public D60() {
        super("LOWER_CASE_WITH_UNDERSCORES", 4);
    }

    @Override // p000.H60
    public final String translateName(Field field) {
        return G60.m2489a(field.getName(), '_').toLowerCase(Locale.ENGLISH);
    }
}
