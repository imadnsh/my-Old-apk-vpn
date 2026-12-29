package p000;

import android.os.Trace;
import com.facebook.react.bridge.ReadableArray;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Li61;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: i61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11380i61 extends AbstractC12180n11 {
    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    public final C12672q11 mo438a() {
        AbstractC13263th0.m34717h("[ExpoModulesCore] " + (C11380i61.class + ".ModuleDefinition"));
        try {
            C1585Xw c1585Xw = new C1585Xw(this, false);
            c1585Xw.f18125k = "NativeModulesProxy";
            c1585Xw.f18116b = new C6733i2(this, 27);
            GV0 gv0 = AbstractC7688me.f52619a;
            JF1 jf1 = IF1.f6249a;
            XD0 mo3768b = jf1.mo3768b(String.class);
            Boolean bool = Boolean.FALSE;
            Pair pair = new Pair(mo3768b, bool);
            GV0 gv02 = AbstractC7688me.f52619a;
            C7483je c7483je = (C7483je) gv02.get(pair);
            if (c7483je == null) {
                c7483je = new C7483je(new C12723qL0(jf1.mo3768b(String.class), false, C11217h61.f46042b), null);
            }
            C7483je c7483je2 = (C7483je) gv02.get(new Pair(jf1.mo3768b(String.class), bool));
            if (c7483je2 == null) {
                c7483je2 = new C7483je(new C12723qL0(jf1.mo3768b(String.class), false, C11217h61.f46043c), null);
            }
            C7483je c7483je3 = (C7483je) gv02.get(new Pair(jf1.mo3768b(ReadableArray.class), bool));
            if (c7483je3 == null) {
                c7483je3 = new C7483je(new C12723qL0(jf1.mo3768b(ReadableArray.class), false, C11217h61.f46044d), null);
            }
            c1585Xw.f18120f.put("callMethod", new C0574Ii("callMethod", new C7483je[]{c7483je, c7483je2, c7483je3}, new C6645gh(this, 6)));
            C12672q11 m8308d = c1585Xw.m8308d();
            Trace.endSection();
            return m8308d;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
