package p000;

import android.net.Uri;
import android.os.Trace;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"LB40;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "expo-linking_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class B40 extends AbstractC12180n11 {

    /* renamed from: d */
    public static Uri f803d;

    /* renamed from: e */
    public static final LinkedHashSet f804e = new LinkedHashSet();

    /* renamed from: c */
    public C0463H f805c;

    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    public final C12672q11 mo438a() {
        AbstractC13263th0.m34717h("[ExpoModulesCore] " + (B40.class + ".ModuleDefinition"));
        try {
            C1585Xw c1585Xw = new C1585Xw(this, false);
            ArrayList arrayList = c1585Xw.f18124j;
            c1585Xw.f18125k = "ExpoLinking";
            c1585Xw.m8306b("onURLReceived");
            C7483je[] c7483jeArr = new C7483je[0];
            LinkedHashMap linkedHashMap = AbstractC13533vI1.f58957a;
            JF1 jf1 = IF1.f6249a;
            C13370uI1 c13370uI1 = (C13370uI1) linkedHashMap.get(jf1.mo3768b(Object.class));
            if (c13370uI1 == null) {
                c13370uI1 = new C13370uI1(jf1.mo3768b(Object.class));
                linkedHashMap.put(jf1.mo3768b(Object.class), c13370uI1);
            }
            c1585Xw.f18118d.put("getLinkingURL", new C12845r42("getLinkingURL", c7483jeArr, c13370uI1, new C0824MH(15)));
            arrayList.add(new C20(B20.f771b, new U81(21), new A40(this, 0)));
            arrayList.add(new C20(B20.f772c, new U81(21), new A40(this, 1)));
            C12672q11 m8308d = c1585Xw.m8308d();
            Trace.endSection();
            return m8308d;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
