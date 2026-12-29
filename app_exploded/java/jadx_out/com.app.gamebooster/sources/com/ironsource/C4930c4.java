package com.ironsource;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import com.ironsource.C5126m4;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.AbstractC8207tz;

/* renamed from: com.ironsource.c4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4930c4 {

    /* renamed from: a */
    public static final C4930c4 f34594a = new C4930c4();

    /* renamed from: b */
    private static final int f34595b = 536870912;

    /* renamed from: c */
    private static final int f34596c = Integer.MIN_VALUE;

    /* renamed from: d */
    @SuppressLint({"InlinedApi"})
    private static final LinkedHashMap<Integer, String> f34597d;

    /* renamed from: e */
    private static final int f34598e;

    static {
        Pair[] pairArr = {new Pair(512, "uiMode"), new Pair(1073741824, "fontScale"), new Pair(268435456, "fontWeight"), new Pair(4096, "density"), new Pair(4, "locale"), new Pair(8192, "layoutDirection"), new Pair(256, "screenLayout"), new Pair(2048, "smallestScreenSize"), new Pair(1024, "screenSize"), new Pair(128, C5126m4.i.f35979n), new Pair(16, "keyboard"), new Pair(32, "keyboardHidden"), new Pair(64, "navigation"), new Pair(8, "touchscreen"), new Pair(16384, "colorMode"), new Pair(1, "mcc"), new Pair(2, "mnc"), new Pair(32768, "grammaticalGender"), new Pair(Integer.MIN_VALUE, "assetsPaths")};
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>(AbstractC11112gW0.m29786e0(19));
        AbstractC10949fW0.m29444q0(linkedHashMap, pairArr);
        f34597d = linkedHashMap;
        Set<Integer> keySet = linkedHashMap.keySet();
        AbstractC10379bz0.m10864p(keySet, "<get-keys>(...)");
        int i = 0;
        for (Integer num : keySet) {
            AbstractC10379bz0.m10862n(num);
            i |= num.intValue();
        }
        f34598e = i;
    }

    private C4930c4() {
    }

    /* renamed from: a */
    public static final String m21291a(Configuration configuration, Configuration configuration2) {
        AbstractC10379bz0.m10865q(configuration2, "current");
        return configuration == null ? "unknown" : f34594a.m21292a(configuration.diff(configuration2));
    }

    /* renamed from: a */
    public final String m21292a(int i) {
        int i2 = i & (-536870913);
        if (i2 == 0) {
            return "none";
        }
        LinkedHashMap<Integer, String> linkedHashMap = f34597d;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<Integer, String> entry : linkedHashMap.entrySet()) {
            if ((entry.getKey().intValue() & i2) != 0) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList m34826v1 = AbstractC8207tz.m34826v1(linkedHashMap2.values());
        if ((i2 & (~f34598e)) != 0) {
            m34826v1.add(C5266r2.f37146d);
        }
        return AbstractC8207tz.m34802X0(m34826v1, "_", null, null, null, 62);
    }
}
