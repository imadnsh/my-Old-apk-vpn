package p000;

import android.os.Trace;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"LWF;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: WF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1476WF extends AbstractC12180n11 {
    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    public final C12672q11 mo438a() {
        String str;
        C0574Ii c0574Ii;
        C7699mp c7699mp;
        AbstractC13263th0.m34717h("[ExpoModulesCore] " + (C1476WF.class + ".ModuleDefinition"));
        try {
            C1585Xw c1585Xw = new C1585Xw(this, false);
            LinkedHashMap linkedHashMap = c1585Xw.f18118d;
            LinkedHashMap linkedHashMap2 = c1585Xw.f18122h;
            C13952xt1 c13952xt1 = new C13952xt1("expoModulesCoreVersion");
            C7483je[] c7483jeArr = new C7483je[0];
            LinkedHashMap linkedHashMap3 = AbstractC13533vI1.f58957a;
            JF1 jf1 = IF1.f6249a;
            C13370uI1 c13370uI1 = (C13370uI1) linkedHashMap3.get(jf1.mo3768b(Map.class));
            if (c13370uI1 == null) {
                c13370uI1 = new C13370uI1(jf1.mo3768b(Map.class));
                linkedHashMap3.put(jf1.mo3768b(Map.class), c13370uI1);
            }
            c13952xt1.f60726b = new C12845r42("get", c7483jeArr, c13370uI1, new OF1(28));
            linkedHashMap2.put("expoModulesCoreVersion", c13952xt1);
            C13952xt1 c13952xt12 = new C13952xt1("cacheDir");
            C7483je[] c7483jeArr2 = new C7483je[0];
            C13370uI1 c13370uI12 = (C13370uI1) linkedHashMap3.get(jf1.mo3768b(String.class));
            if (c13370uI12 == null) {
                c13370uI12 = new C13370uI1(jf1.mo3768b(String.class));
                linkedHashMap3.put(jf1.mo3768b(String.class), c13370uI12);
            }
            c13952xt12.f60726b = new C12845r42("get", c7483jeArr2, c13370uI12, new C1280TF(this, 2));
            linkedHashMap2.put("cacheDir", c13952xt12);
            C13952xt1 c13952xt13 = new C13952xt1("documentsDir");
            C7483je[] c7483jeArr3 = new C7483je[0];
            C13370uI1 c13370uI13 = (C13370uI1) linkedHashMap3.get(jf1.mo3768b(String.class));
            if (c13370uI13 == null) {
                c13370uI13 = new C13370uI1(jf1.mo3768b(String.class));
                linkedHashMap3.put(jf1.mo3768b(String.class), c13370uI13);
            }
            c13952xt13.f60726b = new C12845r42("get", c7483jeArr3, c13370uI13, new C1280TF(this, 3));
            linkedHashMap2.put("documentsDir", c13952xt13);
            C7483je[] c7483jeArr4 = new C7483je[0];
            C13370uI1 c13370uI14 = (C13370uI1) linkedHashMap3.get(jf1.mo3768b(Object.class));
            if (c13370uI14 == null) {
                c13370uI14 = new C13370uI1(jf1.mo3768b(Object.class));
                linkedHashMap3.put(jf1.mo3768b(Object.class), c13370uI14);
            }
            linkedHashMap.put("uuidv4", new C12845r42("uuidv4", c7483jeArr4, c13370uI14, new OF1(27)));
            GV0 gv0 = AbstractC7688me.f52619a;
            XD0 mo3768b = jf1.mo3768b(String.class);
            Boolean bool = Boolean.FALSE;
            Pair pair = new Pair(mo3768b, bool);
            GV0 gv02 = AbstractC7688me.f52619a;
            C7483je c7483je = (C7483je) gv02.get(pair);
            if (c7483je == null) {
                c7483je = new C7483je(new C12723qL0(jf1.mo3768b(String.class), false, C6710hh.f46491r), null);
            }
            C7483je c7483je2 = (C7483je) gv02.get(new Pair(jf1.mo3768b(String.class), bool));
            if (c7483je2 == null) {
                c7483je2 = new C7483je(new C12723qL0(jf1.mo3768b(String.class), false, C6710hh.f46492s), null);
            }
            C7483je[] c7483jeArr5 = {c7483je, c7483je2};
            C13370uI1 c13370uI15 = (C13370uI1) linkedHashMap3.get(jf1.mo3768b(String.class));
            if (c13370uI15 == null) {
                c13370uI15 = new C13370uI1(jf1.mo3768b(String.class));
                linkedHashMap3.put(jf1.mo3768b(String.class), c13370uI15);
            }
            linkedHashMap.put("uuidv5", new C12845r42("uuidv5", c7483jeArr5, c13370uI15, new OF1(26)));
            C7483je c7483je3 = (C7483je) gv02.get(new Pair(jf1.mo3768b(String.class), bool));
            if (c7483je3 == null) {
                c7483je3 = new C7483je(new C12723qL0(jf1.mo3768b(String.class), false, C6710hh.f46493t), null);
            }
            C7483je c7483je4 = (C7483je) gv02.get(new Pair(jf1.mo3768b(String.class), Boolean.TRUE));
            int i = 1;
            if (c7483je4 == null) {
                c7483je4 = new C7483je(new C12723qL0(jf1.mo3768b(String.class), true, C6710hh.f46494u), null);
            }
            C7483je[] c7483jeArr6 = {c7483je3, c7483je4};
            C13370uI1 c13370uI16 = (C13370uI1) linkedHashMap3.get(jf1.mo3768b(Map.class));
            if (c13370uI16 == null) {
                c13370uI16 = new C13370uI1(jf1.mo3768b(Map.class));
                linkedHashMap3.put(jf1.mo3768b(Map.class), c13370uI16);
            }
            linkedHashMap.put("getViewConfig", new C12845r42("getViewConfig", c7483jeArr6, c13370uI16, new C1280TF(this, i)));
            String str2 = "reloadAppAsync";
            if (String.class.equals(InterfaceC11830kt1.class)) {
                c0574Ii = new C0574Ii("reloadAppAsync", new C7483je[0], new C6645gh(this, 2));
            } else {
                C7483je c7483je5 = (C7483je) gv02.get(new Pair(jf1.mo3768b(String.class), bool));
                if (c7483je5 == null) {
                    c7483je5 = new C7483je(new C12723qL0(jf1.mo3768b(String.class), false, C6710hh.f46490q), null);
                }
                C7483je[] c7483jeArr7 = {c7483je5};
                C1280TF c1280tf = new C1280TF(this, 0);
                if (Ti2.class.equals(Integer.TYPE)) {
                    str = "reloadAppAsync";
                    c7699mp = new C7699mp(str, c7483jeArr7, c1280tf, false, 3);
                } else {
                    str = "reloadAppAsync";
                    if (Ti2.class.equals(Boolean.TYPE)) {
                        c7699mp = new C7699mp(str, c7483jeArr7, c1280tf, false, 0);
                    } else if (Ti2.class.equals(Double.TYPE)) {
                        c7699mp = new C7699mp(str, c7483jeArr7, c1280tf, false, 1);
                    } else if (Ti2.class.equals(Float.TYPE)) {
                        c7699mp = new C7699mp(str, c7483jeArr7, c1280tf, false, 2);
                    } else if (Ti2.class.equals(String.class)) {
                        str2 = str;
                        c0574Ii = new C7699mp(str, c7483jeArr7, c1280tf, false, 4);
                    } else {
                        str2 = str;
                        c0574Ii = new C0574Ii(str2, c7483jeArr7, c1280tf);
                    }
                }
                c0574Ii = c7699mp;
                str2 = str;
            }
            c1585Xw.f18120f.put(str2, c0574Ii);
            C12672q11 m8308d = c1585Xw.m8308d();
            Trace.endSection();
            return m8308d;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
