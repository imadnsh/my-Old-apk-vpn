package p000;

import java.util.Collection;
import java.util.List;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class A00 {
    /* renamed from: a */
    public static final boolean m18a(String str, List list) {
        A00 a00 = B00.f741c;
        if (str != null) {
            Locale locale = Locale.ROOT;
            String m35723i = AbstractC8432xM.m35723i(locale, "ROOT", str, locale, "toLowerCase(...)");
            List<String> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (String str2 : list2) {
                    Locale locale2 = Locale.ROOT;
                    if (AbstractC13814x12.m35631y0(m35723i, AbstractC8432xM.m35723i(locale2, "ROOT", str2, locale2, "toLowerCase(...)"), false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
