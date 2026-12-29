package com.ironsource;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p000.AbstractC11112gW0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.C13157t00;

/* renamed from: com.ironsource.g6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5011g6 {

    /* renamed from: a */
    public static final C5011g6 f35103a = new C5011g6();

    /* renamed from: b */
    public static final String f35104b = "ext_";

    private C5011g6() {
    }

    /* renamed from: a */
    public final Map<String, String> m21798a(Bundle bundle) {
        Set<String> keySet;
        if (bundle == null || (keySet = bundle.keySet()) == null) {
            return C13157t00.f57499a;
        }
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(keySet, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        for (String str : keySet) {
            String m35202m = AbstractC8323vk.m35202m(f35104b, str);
            Object obj = bundle.get(str);
            linkedHashMap.put(m35202m, obj instanceof Iterable ? AbstractC8207tz.m34802X0((Iterable) obj, ", ", null, null, null, 62) : obj == null ? null : obj.toString());
        }
        return linkedHashMap;
    }
}
