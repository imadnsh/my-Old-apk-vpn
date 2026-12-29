package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import android.text.TextUtils;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p000.AbstractC12586pY0;
import p000.AbstractC13237tX1;
import p000.AbstractC9327Mm1;
import p000.C8180tZ;
import p000.InterfaceC10751eE1;

/* renamed from: com.facebook.soloader.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C2946a extends AbstractC13237tX1 implements InterfaceC10751eE1 {

    /* renamed from: a */
    public final HashMap f26877a = new HashMap();

    /* renamed from: b */
    public final HashMap f26878b = new HashMap();

    /* renamed from: c */
    public final HashSet f26879c;

    public C2946a(Context context) {
        HashSet hashSet = new HashSet();
        String m16282h = m16282h(context.getApplicationInfo().sourceDir);
        if (m16282h != null) {
            hashSet.add(m16282h);
        }
        if (context.getApplicationInfo().splitSourceDirs != null) {
            for (String str : context.getApplicationInfo().splitSourceDirs) {
                String m16282h2 = m16282h(str);
                if (m16282h2 != null) {
                    hashSet.add(m16282h2);
                }
            }
        }
        this.f26879c = hashSet;
    }

    /* renamed from: h */
    public static String m16282h(String str) {
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        if (str == null || str.isEmpty()) {
            AbstractC6925S.m30769z("SoLoader", "Cannot compute fallback path, apk path is ".concat(str == null ? "null" : "empty"));
            return null;
        }
        if (supportedAbis == null || supportedAbis.length == 0) {
            AbstractC6925S.m30769z("SoLoader", "Cannot compute fallback path, supportedAbis is ".concat(supportedAbis == null ? "null" : "empty"));
            return null;
        }
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, "!/lib/");
        m4816w.append(supportedAbis[0]);
        return m4816w.toString();
    }

    @Override // p000.InterfaceC10751eE1
    /* renamed from: a */
    public final AbstractC13237tX1 mo4173a(Context context) {
        C2946a c2946a = new C2946a(context);
        try {
            c2946a.m16286i();
            return c2946a;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: b */
    public final String mo4174b() {
        return "DirectApkSoSource";
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: c */
    public final int mo4175c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        if (SoLoader.f26863b == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        Iterator it = this.f26879c.iterator();
        while (true) {
            if (!it.hasNext()) {
                return 0;
            }
            String str2 = (String) it.next();
            Set set = (Set) this.f26877a.get(str2);
            if (TextUtils.isEmpty(str2) || set == null || !set.contains(str)) {
                AbstractC12586pY0.m33271N("SoLoader", str + " not found on " + str2);
            } else {
                Set m16285g = m16285g(str2, str);
                if (m16285g == null) {
                    String substring = str2.substring(0, str2.indexOf(33));
                    ZipFile zipFile = new ZipFile(substring);
                    try {
                        String str3 = str2.substring(str2.indexOf(33) + 2) + File.separator + str;
                        ZipEntry entry = zipFile.getEntry(str3);
                        if (entry == null) {
                            AbstractC6925S.m30751h("SoLoader", str3 + " not found in " + substring);
                        } else {
                            C8180tZ c8180tZ = new C8180tZ(zipFile, entry);
                            try {
                                for (String str4 : AbstractC2949d.m16288a(str, c8180tZ)) {
                                    if (!str4.startsWith("/")) {
                                        m16283e(str2, str, str4);
                                    }
                                }
                                c8180tZ.close();
                            } finally {
                            }
                        }
                        zipFile.close();
                        m16285g = m16285g(str2, str);
                    } catch (Throwable th) {
                        try {
                            zipFile.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (m16285g != null) {
                    Iterator it2 = m16285g.iterator();
                    while (it2.hasNext()) {
                        SoLoader.m16275l((String) it2.next(), i, threadPolicy);
                    }
                }
                try {
                    i |= 4;
                    SoLoader.f26863b.m29152v(i, str2 + File.separator + str);
                    AbstractC12586pY0.m33284l(str + " found on " + str2);
                    return 1;
                } catch (UnsatisfiedLinkError e) {
                    AbstractC6925S.m30742A("SoLoader", str + " not found on " + str2 + " flag: " + i, e);
                }
            }
        }
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: d */
    public final void mo3307d(int i) {
        m16286i();
    }

    /* renamed from: e */
    public final void m16283e(String str, String str2, String str3) {
        synchronized (this.f26878b) {
            try {
                String str4 = str + str2;
                if (!this.f26878b.containsKey(str4)) {
                    this.f26878b.put(str4, new HashSet());
                }
                ((Set) this.f26878b.get(str4)).add(str3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public final void m16284f(String str, String str2) {
        synchronized (this.f26877a) {
            try {
                if (!this.f26877a.containsKey(str)) {
                    this.f26877a.put(str, new HashSet());
                }
                ((Set) this.f26877a.get(str)).add(str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public final Set m16285g(String str, String str2) {
        Set set;
        synchronized (this.f26878b) {
            set = (Set) this.f26878b.get(str + str2);
        }
        return set;
    }

    /* renamed from: i */
    public final void m16286i() {
        int indexOf;
        int i;
        Iterator it = this.f26879c.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String substring = (TextUtils.isEmpty(str) || (indexOf = str.indexOf(33)) < 0 || (i = indexOf + 2) >= str.length()) ? null : str.substring(i);
            if (!TextUtils.isEmpty(substring)) {
                ZipFile zipFile = new ZipFile(str.substring(0, str.indexOf(33)));
                try {
                    Enumeration<? extends ZipEntry> entries = zipFile.entries();
                    while (entries.hasMoreElements()) {
                        ZipEntry nextElement = entries.nextElement();
                        if (nextElement != null && nextElement.getMethod() == 0 && nextElement.getName().startsWith(substring) && nextElement.getName().endsWith(".so")) {
                            m16284f(str, nextElement.getName().substring(substring.length() + 1));
                        }
                    }
                    zipFile.close();
                } catch (Throwable th) {
                    try {
                        zipFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
    }

    @Override // p000.AbstractC13237tX1
    public final String toString() {
        return "DirectApkSoSource[root = " + this.f26879c.toString() + ']';
    }
}
