package com.applovin.impl.sdk;

import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2548c5;
import com.applovin.impl.sdk.C2773c;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class NativeCrashReporter implements C2773c.a {

    /* renamed from: b */
    private static boolean f25543b;

    /* renamed from: c */
    private static boolean f25544c;

    /* renamed from: d */
    private static final NativeCrashReporter f25545d = new NativeCrashReporter();

    /* renamed from: a */
    private final HashMap f25546a = new HashMap();

    private NativeCrashReporter() {
    }

    /* renamed from: a */
    public static void m14211a(C2782l c2782l) {
        if (c2782l == null) {
            return;
        }
        if (!((Boolean) c2782l.m14652a(C2548c5.f23857z4)).booleanValue() && !AbstractC2817t7.m15239k(C2782l.m14609p())) {
            if (f25544c) {
                try {
                    C2773c m14685h = c2782l.m14685h();
                    NativeCrashReporter nativeCrashReporter = f25545d;
                    m14685h.m14432b((C2773c.a) nativeCrashReporter);
                    nativeCrashReporter.disable();
                    return;
                } catch (Throwable th) {
                    c2782l.m14635Q();
                    if (C2803p.m15039a()) {
                        c2782l.m14635Q().m15051a("NativeCrashReporter", "Failed to disable native crash reporter", th);
                    }
                    c2782l.m14617E().m14049a("NativeCrashReporter", "disableInstance", th);
                    return;
                }
            }
            return;
        }
        if (m14213a()) {
            List m14674c = c2782l.m14674c(C2548c5.f23427A4);
            int[] iArr = new int[m14674c.size()];
            for (int i = 0; i < m14674c.size(); i++) {
                try {
                    iArr[i] = Integer.parseInt((String) m14674c.get(i));
                } catch (NumberFormatException unused) {
                }
            }
            File file = new File(C2782l.m14609p().getCacheDir(), "al-reports");
            if (file.exists()) {
                m14212a(file, c2782l);
            } else if (!file.mkdir()) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15053b("NativeCrashReporter", "Failed to create reports directory");
                    return;
                }
                return;
            }
            try {
                NativeCrashReporter nativeCrashReporter2 = f25545d;
                nativeCrashReporter2.enable(file.getAbsolutePath(), iArr, ((Boolean) c2782l.m14652a(C2548c5.f23435B4)).booleanValue());
                if (((Boolean) c2782l.m14652a(C2548c5.f23443C4)).booleanValue()) {
                    c2782l.m14685h().m14429a((C2773c.a) nativeCrashReporter2);
                }
            } catch (Throwable th2) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("NativeCrashReporter", "Failed to enable native crash reporter", th2);
                }
                c2782l.m14617E().m14049a("NativeCrashReporter", "enableInstance", th2);
            }
        }
    }

    private native void disable();

    private native void enable(String str, int[] iArr, boolean z);

    private native void updateAdInfo(String str);

    /* renamed from: a */
    private static boolean m14213a() {
        if (!f25543b) {
            f25543b = true;
            try {
                System.loadLibrary("applovin-native-crash-reporter");
                f25544c = true;
            } catch (Throwable th) {
                C2803p.m15041b("NativeCrashReporter", "Failed to load native crash reporter library", th);
            }
        }
        return f25544c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:5|(2:7|(8:9|10|11|(1:13)(4:31|(4:34|(2:36|37)(2:39|40)|38|32)|41|42)|14|15|(2:17|(2:19|20)(1:22))(1:23)|21))|49|(1:51)|14|15|(0)(0)|21) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ea, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00eb, code lost:
    
        r17.m14635Q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00f2, code lost:
    
        if (com.applovin.impl.sdk.C2803p.m15039a() != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f4, code lost:
    
        r17.m14635Q().m15051a("NativeCrashReporter", "Failed to delete native crash report: " + r6.getAbsolutePath(), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c6 A[Catch: all -> 0x00ea, TryCatch #0 {all -> 0x00ea, blocks: (B:15:0x00c0, B:17:0x00c6, B:19:0x00cf), top: B:14:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010b A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void m14212a(java.io.File r16, com.applovin.impl.sdk.C2782l r17) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.NativeCrashReporter.m14212a(java.io.File, com.applovin.impl.sdk.l):void");
    }

    @Override // com.applovin.impl.sdk.C2773c.a
    /* renamed from: a */
    public void mo14214a(List list) {
        try {
            updateAdInfo(new JSONArray((Collection) list).toString());
        } catch (Throwable unused) {
        }
    }
}
