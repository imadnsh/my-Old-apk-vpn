package p000;

import android.os.Trace;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"LZ02;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "expo-store-review_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z02 extends AbstractC12180n11 {
    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    public final C12672q11 mo438a() {
        Class cls;
        AbstractC6518em c0574Ii;
        String str;
        String str2;
        C0574Ii c0574Ii2;
        C0574Ii c0574Ii3;
        AbstractC13263th0.m34717h("[ExpoModulesCore] " + (Z02.class + ".ModuleDefinition"));
        try {
            C1585Xw c1585Xw = new C1585Xw(this, false);
            LinkedHashMap linkedHashMap = c1585Xw.f18120f;
            c1585Xw.f18125k = "ExpoStoreReview";
            String str3 = "isAvailableAsync";
            C7483je[] c7483jeArr = new C7483je[0];
            Y02 y02 = new Y02(this, 0);
            Class cls2 = Integer.TYPE;
            boolean equals = Boolean.class.equals(cls2);
            Class cls3 = Float.TYPE;
            Class cls4 = Double.TYPE;
            Class cls5 = Boolean.TYPE;
            if (equals) {
                cls = cls5;
                c0574Ii = new C7699mp(str3, c7483jeArr, y02, false, 3);
            } else if (Boolean.class.equals(cls5)) {
                cls = cls5;
                c0574Ii = new C7699mp(str3, c7483jeArr, y02, false, 0);
            } else if (Boolean.class.equals(cls4)) {
                cls = cls5;
                c0574Ii = new C7699mp(str3, c7483jeArr, y02, false, 1);
            } else if (Boolean.class.equals(cls3)) {
                cls = cls5;
                c0574Ii = new C7699mp(str3, c7483jeArr, y02, false, 2);
            } else if (Boolean.class.equals(String.class)) {
                cls = cls5;
                c0574Ii = new C7699mp(str3, c7483jeArr, y02, false, 4);
            } else {
                cls = cls5;
                c0574Ii = new C0574Ii("isAvailableAsync", c7483jeArr, y02);
            }
            linkedHashMap.put("isAvailableAsync", c0574Ii);
            if (InterfaceC11830kt1.class.equals(InterfaceC11830kt1.class)) {
                c0574Ii3 = new C0574Ii("requestReview", new C7483je[0], new C6645gh(this, 7));
                str2 = "requestReview";
            } else {
                GV0 gv0 = AbstractC7688me.f52619a;
                JF1 jf1 = IF1.f6249a;
                C7483je c7483je = (C7483je) AbstractC7688me.f52619a.get(new Pair(jf1.mo3768b(InterfaceC11830kt1.class), Boolean.FALSE));
                if (c7483je == null) {
                    c7483je = new C7483je(new C12723qL0(jf1.mo3768b(InterfaceC11830kt1.class), false, C11217h61.f46059s), null);
                }
                C7483je[] c7483jeArr2 = {c7483je};
                Y02 y022 = new Y02(this, 1);
                if (Ti2.class.equals(cls2)) {
                    str = "requestReview";
                    c0574Ii2 = new C7699mp(str, c7483jeArr2, y022, false, 3);
                } else {
                    str = "requestReview";
                    if (Ti2.class.equals(cls)) {
                        c0574Ii2 = new C7699mp(str, c7483jeArr2, y022, false, 0);
                    } else if (Ti2.class.equals(cls4)) {
                        c0574Ii2 = new C7699mp(str, c7483jeArr2, y022, false, 1);
                    } else if (Ti2.class.equals(cls3)) {
                        c0574Ii2 = new C7699mp(str, c7483jeArr2, y022, false, 2);
                    } else {
                        if (Ti2.class.equals(String.class)) {
                            c0574Ii2 = new C7699mp(str, c7483jeArr2, y022, false, 4);
                            str2 = str;
                        } else {
                            str2 = str;
                            c0574Ii2 = new C0574Ii(str2, c7483jeArr2, y022);
                        }
                        c0574Ii3 = c0574Ii2;
                    }
                }
                str2 = str;
                c0574Ii3 = c0574Ii2;
            }
            linkedHashMap.put(str2, c0574Ii3);
            C12672q11 m8308d = c1585Xw.m8308d();
            Trace.endSection();
            return m8308d;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
