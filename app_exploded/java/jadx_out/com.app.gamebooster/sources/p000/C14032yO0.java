package p000;

import android.os.Trace;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"LyO0;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "expo-linear-gradient_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: yO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14032yO0 extends AbstractC12180n11 {
    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    public final C12672q11 mo438a() {
        C1585Xw c1585Xw;
        AbstractC13263th0.m34717h("[ExpoModulesCore] " + (C14032yO0.class + ".ModuleDefinition"));
        try {
            C1585Xw c1585Xw2 = new C1585Xw(this, false);
            c1585Xw2.f18125k = "ExpoLinearGradient";
            JF1 jf1 = IF1.f6249a;
            Xx2 xx2 = new Xx2(jf1.mo3768b(C14194zO0.class), new C12723qL0(jf1.mo3768b(C14194zO0.class), false, C0757LH.f8592x));
            Cg2.m1326i(xx2);
            C0529I c0529i = C0529I.f6133g;
            LinkedHashMap linkedHashMap = (LinkedHashMap) xx2.f18151d;
            GV0 gv0 = AbstractC7688me.f52619a;
            Pair pair = new Pair(jf1.mo3768b(int[].class), Boolean.FALSE);
            GV0 gv02 = AbstractC7688me.f52619a;
            C7483je c7483je = (C7483je) gv02.get(pair);
            if (c7483je == null) {
                c7483je = new C7483je(new C12723qL0(jf1.mo3768b(int[].class), false, C0757LH.f8593y), null);
            }
            linkedHashMap.put("colors", new C1937bD("colors", c7483je, c0529i));
            C0529I c0529i2 = C0529I.f6134h;
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) xx2.f18151d;
            XD0 mo3768b = jf1.mo3768b(float[].class);
            Boolean bool = Boolean.TRUE;
            C7483je c7483je2 = (C7483je) gv02.get(new Pair(mo3768b, bool));
            if (c7483je2 == null) {
                c1585Xw = c1585Xw2;
                c7483je2 = new C7483je(new C12723qL0(jf1.mo3768b(float[].class), true, C0757LH.f8594z), null);
            } else {
                c1585Xw = c1585Xw2;
            }
            linkedHashMap2.put("locations", new C1937bD("locations", c7483je2, c0529i2));
            C0529I c0529i3 = C0529I.f6135i;
            LinkedHashMap linkedHashMap3 = (LinkedHashMap) xx2.f18151d;
            C7483je c7483je3 = (C7483je) gv02.get(new Pair(jf1.mo3768b(Pair.class), bool));
            if (c7483je3 == null) {
                c7483je3 = new C7483je(new C12723qL0(jf1.mo3768b(Pair.class), true, C0757LH.f8565A), null);
            }
            linkedHashMap3.put("startPoint", new C1937bD("startPoint", c7483je3, c0529i3));
            C0529I c0529i4 = C0529I.f6136j;
            LinkedHashMap linkedHashMap4 = (LinkedHashMap) xx2.f18151d;
            C7483je c7483je4 = (C7483je) gv02.get(new Pair(jf1.mo3768b(Pair.class), bool));
            if (c7483je4 == null) {
                c7483je4 = new C7483je(new C12723qL0(jf1.mo3768b(Pair.class), true, C0757LH.f8566B), null);
            }
            linkedHashMap4.put("endPoint", new C1937bD("endPoint", c7483je4, c0529i4));
            C0529I c0529i5 = C0529I.f6137k;
            LinkedHashMap linkedHashMap5 = (LinkedHashMap) xx2.f18151d;
            C7483je c7483je5 = (C7483je) gv02.get(new Pair(jf1.mo3768b(float[].class), bool));
            if (c7483je5 == null) {
                c7483je5 = new C7483je(new C12723qL0(jf1.mo3768b(float[].class), true, C0757LH.f8567C), null);
            }
            linkedHashMap5.put("borderRadii", new C1937bD("borderRadii", c7483je5, c0529i5));
            C0529I c0529i6 = C0529I.f6138l;
            LinkedHashMap linkedHashMap6 = (LinkedHashMap) xx2.f18151d;
            C7483je c7483je6 = (C7483je) gv02.get(new Pair(jf1.mo3768b(Boolean.class), bool));
            if (c7483je6 == null) {
                c7483je6 = new C7483je(new C12723qL0(jf1.mo3768b(Boolean.class), true, C0757LH.f8568D), null);
            }
            linkedHashMap6.put("dither", new C1937bD("dither", c7483je6, c0529i6));
            C1585Xw c1585Xw3 = c1585Xw;
            c1585Xw3.m8314j(xx2.m8327D());
            C12672q11 m8308d = c1585Xw3.m8308d();
            Trace.endSection();
            return m8308d;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
