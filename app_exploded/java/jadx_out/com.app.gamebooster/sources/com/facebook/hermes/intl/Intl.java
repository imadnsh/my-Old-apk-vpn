package com.facebook.hermes.intl;

import android.icu.lang.UCharacter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p000.AbstractC9028Gz0;
import p000.InterfaceC7539kV;
import p000.NQ0;
import p000.QF0;

@InterfaceC7539kV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class Intl {
    @InterfaceC7539kV
    public static List<String> getCanonicalLocales(List<String> list) throws JSRangeErrorException {
        if (list.size() == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str == null) {
                throw new JSRangeErrorException("Incorrect locale information provided");
            }
            if (str.isEmpty()) {
                throw new JSRangeErrorException("Incorrect locale information provided");
            }
            String m4980f = QF0.m5990v(str).m4980f();
            if (!m4980f.isEmpty() && !arrayList.contains(m4980f)) {
                arrayList.add(m4980f);
            }
        }
        return arrayList;
    }

    @InterfaceC7539kV
    public static String toLocaleLowerCase(List<String> list, String str) throws JSRangeErrorException {
        NQ0 nq0 = (NQ0) AbstractC9028Gz0.m2843A((String[]) list.toArray(new String[list.size()])).f21692b;
        nq0.m4976b();
        return UCharacter.toLowerCase(nq0.f10121a, str);
    }

    @InterfaceC7539kV
    public static String toLocaleUpperCase(List<String> list, String str) throws JSRangeErrorException {
        NQ0 nq0 = (NQ0) AbstractC9028Gz0.m2843A((String[]) list.toArray(new String[list.size()])).f21692b;
        nq0.m4976b();
        return UCharacter.toUpperCase(nq0.f10121a, str);
    }
}
