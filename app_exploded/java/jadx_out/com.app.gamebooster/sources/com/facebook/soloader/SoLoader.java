package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.Trace;
import android.text.TextUtils;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p000.AbstractC0804Lz;
import p000.AbstractC10075a61;
import p000.AbstractC12108md1;
import p000.AbstractC12586pY0;
import p000.AbstractC13237tX1;
import p000.AbstractC8323vk;
import p000.C10987fk0;
import p000.C12911rX1;
import p000.C13074sX1;
import p000.C2019cU;
import p000.C6454dm;
import p000.C6505eZ;
import p000.C8384wh;
import p000.C8435xP;
import p000.C9523Qc1;
import p000.InterfaceC10914fE1;
import p000.InterfaceC11782kd1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class SoLoader {

    /* renamed from: b */
    public static C6505eZ f26863b;

    /* renamed from: m */
    public static int f26874m;

    /* renamed from: c */
    public static final ReentrantReadWriteLock f26864c = new ReentrantReadWriteLock();

    /* renamed from: d */
    public static Context f26865d = null;

    /* renamed from: e */
    public static volatile AbstractC13237tX1[] f26866e = null;

    /* renamed from: f */
    public static final AtomicInteger f26867f = new AtomicInteger(0);

    /* renamed from: g */
    public static C8435xP f26868g = null;

    /* renamed from: h */
    public static final Set f26869h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: i */
    public static final HashMap f26870i = new HashMap();

    /* renamed from: j */
    public static final Set f26871j = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: k */
    public static final HashMap f26872k = new HashMap();

    /* renamed from: l */
    public static boolean f26873l = true;

    /* renamed from: n */
    public static int f26875n = 0;

    /* renamed from: o */
    public static OpenSourceMergedSoMapping f26876o = null;

    /* renamed from: a */
    public static final boolean f26862a = true;

    /* renamed from: com.facebook.soloader.SoLoader$a */
    public static final class C2945a extends UnsatisfiedLinkError {
    }

    /* renamed from: a */
    public static void m16264a(int i, ArrayList arrayList) {
        C8384wh c8384wh = new C8384wh(f26865d, i);
        AbstractC12586pY0.m33284l("Adding application source: " + c8384wh.toString());
        arrayList.add(0, c8384wh);
    }

    /* renamed from: b */
    public static void m16265b(ArrayList arrayList) {
        String str = SysUtil$MarshmallowSysdeps.is64Bit() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str2 = System.getenv("LD_LIBRARY_PATH");
        if (str2 != null && !str2.equals("")) {
            str = AbstractC8323vk.m35212w(str2, ":", str);
        }
        Iterator it = new HashSet(Arrays.asList(str.split(":"))).iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            AbstractC12586pY0.m33284l("adding system library source: " + str3);
            arrayList.add(new C2019cU(new File(str3), 2));
        }
    }

    /* renamed from: c */
    public static void m16266c(String str, String str2, int i, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        ReentrantReadWriteLock reentrantReadWriteLock = f26864c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (f26866e == null) {
                AbstractC6925S.m30751h("SoLoader", "Could not load: " + str + " because SoLoader is not initialized");
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z = true;
            } else {
                z = false;
            }
            if (f26862a) {
                if (str2 != null) {
                    Api18TraceUtils.m16263a("SoLoader.loadLibrary[", str2, C5126m4.j.f36039e);
                }
                Api18TraceUtils.m16263a("SoLoader.loadLibrary[", str, C5126m4.j.f36039e);
            }
            try {
                reentrantReadWriteLock.readLock().lock();
                try {
                    try {
                        for (AbstractC13237tX1 abstractC13237tX1 : f26866e) {
                            if (m16280q(abstractC13237tX1, str, i, threadPolicy)) {
                                if (z) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                        throw C12911rX1.m33835a(str, f26865d, f26866e);
                    } catch (IOException e) {
                        C13074sX1 c13074sX1 = new C13074sX1(str, e.toString());
                        c13074sX1.initCause(e);
                        throw c13074sX1;
                    }
                } finally {
                }
            } finally {
                if (f26862a) {
                    if (str2 != null) {
                        Trace.endSection();
                    }
                    Trace.endSection();
                }
                if (z) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            }
        } finally {
        }
    }

    /* renamed from: d */
    public static int m16267d(Context context) {
        int i = f26875n;
        if (i != 0) {
            return i;
        }
        if (context == null) {
            AbstractC12586pY0.m33284l("context is null, fallback to THIRD_PARTY_APP appType");
            return 1;
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i2 = applicationInfo.flags;
        int i3 = (i2 & 1) != 0 ? (i2 & 128) != 0 ? 3 : 2 : 1;
        AbstractC12586pY0.m33284l("ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i3);
        return i3;
    }

    /* renamed from: e */
    public static synchronized C6454dm m16268e() {
        C6454dm m35749a;
        synchronized (SoLoader.class) {
            C8435xP c8435xP = f26868g;
            m35749a = c8435xP == null ? null : c8435xP.m35749a();
        }
        return m35749a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d A[Catch: all -> 0x0065, TryCatch #0 {all -> 0x0065, blocks: (B:8:0x0025, B:10:0x002d, B:17:0x004d, B:19:0x003d, B:22:0x004f, B:23:0x0077, B:27:0x0067), top: B:7:0x0025 }] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m16269f(int r5, android.content.Context r6) {
        /*
            java.lang.String r0 = "SoLoader initialized: "
            boolean r1 = m16274k()
            java.lang.String r2 = "SoLoader"
            if (r1 == 0) goto L10
            java.lang.String r5 = "SoLoader already initialized"
            io.sentry.android.core.AbstractC6925S.m30769z(r2, r5)
            return
        L10:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Initializing SoLoader: "
            r1.<init>(r3)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            io.sentry.android.core.AbstractC6925S.m30769z(r2, r1)
            android.os.StrictMode$ThreadPolicy r1 = android.os.StrictMode.allowThreadDiskWrites()
            boolean r3 = m16271h(r6)     // Catch: java.lang.Throwable -> L65
            com.facebook.soloader.SoLoader.f26873l = r3     // Catch: java.lang.Throwable -> L65
            if (r3 == 0) goto L67
            int r3 = m16267d(r6)     // Catch: java.lang.Throwable -> L65
            com.facebook.soloader.SoLoader.f26875n = r3     // Catch: java.lang.Throwable -> L65
            r4 = r5 & 128(0x80, float:1.794E-43)
            if (r4 != 0) goto L4f
            r4 = 2
            if (r3 != r4) goto L3b
            goto L48
        L3b:
            if (r6 == 0) goto L4a
            android.content.pm.ApplicationInfo r3 = r6.getApplicationInfo()     // Catch: java.lang.Throwable -> L65
            int r3 = r3.flags     // Catch: java.lang.Throwable -> L65
            r4 = 268435456(0x10000000, float:2.5243549E-29)
            r3 = r3 & r4
            if (r3 != 0) goto L4a
        L48:
            r3 = 1
            goto L4b
        L4a:
            r3 = 0
        L4b:
            if (r3 == 0) goto L4f
            r5 = r5 | 8
        L4f:
            m16272i(r5, r6)     // Catch: java.lang.Throwable -> L65
            m16273j(r5, r6)     // Catch: java.lang.Throwable -> L65
            java.lang.String r6 = "Init SoLoader delegate"
            p000.AbstractC12586pY0.m33271N(r2, r6)     // Catch: java.lang.Throwable -> L65
            U81 r6 = new U81     // Catch: java.lang.Throwable -> L65
            r3 = 29
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L65
            p000.AbstractC10075a61.m9157U(r6)     // Catch: java.lang.Throwable -> L65
            goto L77
        L65:
            r5 = move-exception
            goto L8a
        L67:
            m16270g()     // Catch: java.lang.Throwable -> L65
            java.lang.String r6 = "Init System Loader delegate"
            p000.AbstractC12586pY0.m33271N(r2, r6)     // Catch: java.lang.Throwable -> L65
            wg1 r6 = new wg1     // Catch: java.lang.Throwable -> L65
            r6.<init>()     // Catch: java.lang.Throwable -> L65
            p000.AbstractC10075a61.m9157U(r6)     // Catch: java.lang.Throwable -> L65
        L77:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L65
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L65
            r6.append(r5)     // Catch: java.lang.Throwable -> L65
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L65
            io.sentry.android.core.AbstractC6925S.m30769z(r2, r5)     // Catch: java.lang.Throwable -> L65
            android.os.StrictMode.setThreadPolicy(r1)
            return
        L8a:
            android.os.StrictMode.setThreadPolicy(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.m16269f(int, android.content.Context):void");
    }

    /* renamed from: g */
    public static void m16270g() {
        if (f26866e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f26864c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f26866e == null) {
                f26866e = new AbstractC13237tX1[0];
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            f26864c.writeLock().unlock();
            throw th;
        }
    }

    /* renamed from: h */
    public static boolean m16271h(Context context) {
        String str;
        if (f26876o != null) {
            return true;
        }
        Bundle bundle = null;
        try {
            str = context.getPackageName();
        } catch (Exception e) {
            e = e;
            str = null;
        }
        try {
            bundle = context.getPackageManager().getApplicationInfo(str, 128).metaData;
        } catch (Exception e2) {
            e = e2;
            AbstractC6925S.m30742A("SoLoader", "Unexpected issue with package manager (" + str + ")", e);
            return bundle == null ? true : true;
        }
        if (bundle == null && !bundle.getBoolean("com.facebook.soloader.enabled", true)) {
            return false;
        }
    }

    /* renamed from: i */
    public static synchronized void m16272i(int i, Context context) {
        synchronized (SoLoader.class) {
            if (context != null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        AbstractC6925S.m30769z("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + context.getApplicationInfo().nativeLibraryDir);
                    } else {
                        context = applicationContext;
                    }
                    f26865d = context;
                    f26868g = new C8435xP(context, (i & 2048) != 0 ? 1 : 0);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (f26863b != null) {
                return;
            }
            f26863b = new C6505eZ(new C9523Qc1(5));
        }
    }

    public static void init(Context context, int i) throws IOException {
        m16269f(i, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00aa A[Catch: all -> 0x01a6, TryCatch #0 {all -> 0x01a6, blocks: (B:7:0x000e, B:12:0x001a, B:15:0x002a, B:19:0x0033, B:20:0x00fb, B:32:0x0122, B:35:0x0131, B:37:0x014a, B:38:0x014d, B:40:0x0151, B:41:0x0160, B:43:0x0167, B:48:0x016c, B:50:0x0192, B:54:0x019e, B:55:0x01a5, B:57:0x0050, B:58:0x0062, B:62:0x0071, B:67:0x007a, B:68:0x007f, B:70:0x0083, B:72:0x0095, B:77:0x00aa, B:79:0x00cc, B:80:0x00cf, B:85:0x00d8, B:86:0x00dd, B:88:0x00e1, B:91:0x00eb, B:94:0x00f2, B:97:0x009a, B:22:0x010e), top: B:6:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f2 A[Catch: all -> 0x01a6, TryCatch #0 {all -> 0x01a6, blocks: (B:7:0x000e, B:12:0x001a, B:15:0x002a, B:19:0x0033, B:20:0x00fb, B:32:0x0122, B:35:0x0131, B:37:0x014a, B:38:0x014d, B:40:0x0151, B:41:0x0160, B:43:0x0167, B:48:0x016c, B:50:0x0192, B:54:0x019e, B:55:0x01a5, B:57:0x0050, B:58:0x0062, B:62:0x0071, B:67:0x007a, B:68:0x007f, B:70:0x0083, B:72:0x0095, B:77:0x00aa, B:79:0x00cc, B:80:0x00cf, B:85:0x00d8, B:86:0x00dd, B:88:0x00e1, B:91:0x00eb, B:94:0x00f2, B:97:0x009a, B:22:0x010e), top: B:6:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00e0  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m16273j(int r11, android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.m16273j(int, android.content.Context):void");
    }

    /* renamed from: k */
    public static boolean m16274k() {
        if (f26866e != null) {
            return true;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f26864c;
        reentrantReadWriteLock.readLock().lock();
        try {
            boolean z = f26866e != null;
            reentrantReadWriteLock.readLock().unlock();
            return z;
        } catch (Throwable th) {
            f26864c.readLock().unlock();
            throw th;
        }
    }

    /* renamed from: l */
    public static void m16275l(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        AtomicReference atomicReference = AbstractC12108md1.f52614a;
        InterfaceC11782kd1[] interfaceC11782kd1Arr = (InterfaceC11782kd1[]) atomicReference.get();
        if (interfaceC11782kd1Arr != null && interfaceC11782kd1Arr.length > 0) {
            InterfaceC11782kd1 interfaceC11782kd1 = interfaceC11782kd1Arr[0];
            throw null;
        }
        try {
            m16279p(str, null, null, i | 1, threadPolicy);
            InterfaceC11782kd1[] interfaceC11782kd1Arr2 = (InterfaceC11782kd1[]) atomicReference.get();
            if (interfaceC11782kd1Arr2 == null || interfaceC11782kd1Arr2.length <= 0) {
                return;
            }
            InterfaceC11782kd1 interfaceC11782kd12 = interfaceC11782kd1Arr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                InterfaceC11782kd1[] interfaceC11782kd1Arr3 = (InterfaceC11782kd1[]) AbstractC12108md1.f52614a.get();
                if (interfaceC11782kd1Arr3 == null || interfaceC11782kd1Arr3.length <= 0) {
                    throw th2;
                }
                InterfaceC11782kd1 interfaceC11782kd13 = interfaceC11782kd1Arr3[0];
                throw null;
            }
        }
    }

    /* renamed from: m */
    public static void m16276m(String str) {
        if (f26873l) {
            m16277n(0, str);
        } else {
            AbstractC10075a61.m9192o0(str);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0116, code lost:
    
        if (r8.equals("rninstance") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x011f, code lost:
    
        if (r8.equals("mapbufferjni") != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008e, code lost:
    
        if (r8.equals("fabricjni") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0121, code lost:
    
        r0 = "reactnative";
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0098, code lost:
    
        if (r8.equals("jsinspector") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00a2, code lost:
    
        if (r8.equals("uimanagerjni") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00ac, code lost:
    
        if (r8.equals("react_devsupportjni") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00b6, code lost:
    
        if (r8.equals("hermes_executor") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00cd, code lost:
    
        r0 = "hermestooling";
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00c0, code lost:
    
        if (r8.equals("jsijniprofiler") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00ca, code lost:
    
        if (r8.equals("hermesinstancejni") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00d7, code lost:
    
        if (r8.equals("yoga") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00e0, code lost:
    
        if (r8.equals("turbomodulejsijni") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00e9, code lost:
    
        if (r8.equals("react_newarchdefaults") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00f2, code lost:
    
        if (r8.equals("reactnativejni_common") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00fb, code lost:
    
        if (r8.equals("react_featureflagsjni") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0104, code lost:
    
        if (r8.equals("reactnativeblob") == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x010d, code lost:
    
        if (r8.equals("reactnativejni") == false) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m16277n(int r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.m16277n(int, java.lang.String):boolean");
    }

    /* renamed from: o */
    public static boolean m16278o(int i, String str, String str2, String str3) {
        C6454dm c6454dm = null;
        while (true) {
            try {
                return m16279p(str, str2, str3, i, null);
            } catch (UnsatisfiedLinkError e) {
                StringBuilder m4597n = AbstractC0804Lz.m4597n("Running a recovery step for ", str, " due to ");
                m4597n.append(e.toString());
                AbstractC6925S.m30769z("SoLoader", m4597n.toString());
                ReentrantReadWriteLock reentrantReadWriteLock = f26864c;
                reentrantReadWriteLock.writeLock().lock();
                if (c6454dm == null) {
                    try {
                        try {
                            c6454dm = m16268e();
                            if (c6454dm == null) {
                                AbstractC6925S.m30769z("SoLoader", "No recovery strategy");
                                throw e;
                            }
                        } catch (Throwable th) {
                            reentrantReadWriteLock.writeLock().unlock();
                            throw th;
                        }
                    } catch (NoBaseApkException e2) {
                        AbstractC6925S.m30752i("SoLoader", "Base APK not found during recovery", e2);
                        throw e2;
                    } catch (Exception e3) {
                        AbstractC6925S.m30752i("SoLoader", "Got an exception during recovery, will throw the initial error instead", e3);
                        throw e;
                    }
                }
                if (!m16281r(e, c6454dm)) {
                    reentrantReadWriteLock.writeLock().unlock();
                    AbstractC6925S.m30769z("SoLoader", "Failed to recover");
                    throw e;
                }
                f26867f.getAndIncrement();
                reentrantReadWriteLock.writeLock().unlock();
            }
        }
    }

    /* renamed from: p */
    public static boolean m16279p(String str, String str2, String str3, int i, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        Object obj;
        Object obj2;
        if (TextUtils.isEmpty(str2) || !f26871j.contains(str2)) {
            Set set = f26869h;
            if (!set.contains(str) || str3 != null) {
                synchronized (SoLoader.class) {
                    try {
                        if (!set.contains(str)) {
                            z = false;
                        } else {
                            if (str3 == null) {
                                return false;
                            }
                            z = true;
                        }
                        HashMap hashMap = f26870i;
                        if (hashMap.containsKey(str)) {
                            obj = hashMap.get(str);
                        } else {
                            Object obj3 = new Object();
                            hashMap.put(str, obj3);
                            obj = obj3;
                        }
                        HashMap hashMap2 = f26872k;
                        if (hashMap2.containsKey(str2)) {
                            obj2 = hashMap2.get(str2);
                        } else {
                            Object obj4 = new Object();
                            hashMap2.put(str2, obj4);
                            obj2 = obj4;
                        }
                        ReentrantReadWriteLock reentrantReadWriteLock = f26864c;
                        reentrantReadWriteLock.readLock().lock();
                        try {
                            synchronized (obj) {
                                if (!z) {
                                    if (set.contains(str)) {
                                        if (str3 == null) {
                                            reentrantReadWriteLock.readLock().unlock();
                                            return false;
                                        }
                                        z = true;
                                    }
                                    if (!z) {
                                        try {
                                            AbstractC12586pY0.m33284l("About to load: " + str);
                                            m16266c(str, str2, i, threadPolicy);
                                            AbstractC12586pY0.m33284l("Loaded: " + str);
                                            set.add(str);
                                        } catch (UnsatisfiedLinkError e) {
                                            String message = e.getMessage();
                                            if (message == null) {
                                                throw e;
                                            }
                                            if (!message.contains("unexpected e_machine:")) {
                                                throw e;
                                            }
                                            C2945a c2945a = new C2945a("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil$MarshmallowSysdeps.getSupportedAbis()) + " error: " + message.substring(message.lastIndexOf("unexpected e_machine:")));
                                            c2945a.initCause(e);
                                            throw c2945a;
                                        }
                                    }
                                }
                                synchronized (obj2) {
                                    if ((i & 16) == 0 && str3 != null) {
                                        try {
                                            if (TextUtils.isEmpty(str2) || !f26871j.contains(str2)) {
                                                boolean z2 = f26862a;
                                                if (z2 && f26876o == null) {
                                                    Api18TraceUtils.m16263a("MergedSoMapping.invokeJniOnload[", str2, C5126m4.j.f36039e);
                                                }
                                                try {
                                                    try {
                                                        AbstractC12586pY0.m33284l("About to invoke JNI_OnLoad for merged library " + str2 + ", which was merged into " + str);
                                                        OpenSourceMergedSoMapping openSourceMergedSoMapping = f26876o;
                                                        if (openSourceMergedSoMapping == null) {
                                                            C10987fk0.m29546T(str2);
                                                            throw null;
                                                        }
                                                        openSourceMergedSoMapping.m16242a(str2);
                                                        f26871j.add(str2);
                                                        if (z2 && f26876o == null) {
                                                            Trace.endSection();
                                                        }
                                                    } catch (UnsatisfiedLinkError e2) {
                                                        throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e2);
                                                    }
                                                } finally {
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                reentrantReadWriteLock.readLock().unlock();
                                return !z;
                            }
                        } catch (Throwable th) {
                            f26864c.readLock().unlock();
                            throw th;
                        }
                    } finally {
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: q */
    public static boolean m16280q(AbstractC13237tX1 abstractC13237tX1, String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        AtomicReference atomicReference = AbstractC12108md1.f52614a;
        InterfaceC11782kd1[] interfaceC11782kd1Arr = (InterfaceC11782kd1[]) atomicReference.get();
        if (interfaceC11782kd1Arr != null && interfaceC11782kd1Arr.length > 0) {
            InterfaceC11782kd1 interfaceC11782kd1 = interfaceC11782kd1Arr[0];
            throw null;
        }
        try {
            boolean z = abstractC13237tX1.mo4175c(str, i, threadPolicy) != 0;
            InterfaceC11782kd1[] interfaceC11782kd1Arr2 = (InterfaceC11782kd1[]) atomicReference.get();
            if (interfaceC11782kd1Arr2 == null || interfaceC11782kd1Arr2.length <= 0) {
                return z;
            }
            InterfaceC11782kd1 interfaceC11782kd12 = interfaceC11782kd1Arr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                InterfaceC11782kd1[] interfaceC11782kd1Arr3 = (InterfaceC11782kd1[]) AbstractC12108md1.f52614a.get();
                if (interfaceC11782kd1Arr3 == null || interfaceC11782kd1Arr3.length <= 0) {
                    throw th2;
                }
                InterfaceC11782kd1 interfaceC11782kd13 = interfaceC11782kd1Arr3[0];
                throw null;
            }
        }
    }

    /* renamed from: r */
    public static boolean m16281r(UnsatisfiedLinkError unsatisfiedLinkError, InterfaceC10914fE1 interfaceC10914fE1) {
        AtomicReference atomicReference = AbstractC12108md1.f52614a;
        InterfaceC11782kd1[] interfaceC11782kd1Arr = (InterfaceC11782kd1[]) atomicReference.get();
        if (interfaceC11782kd1Arr != null && interfaceC11782kd1Arr.length > 0) {
            InterfaceC11782kd1 interfaceC11782kd1 = interfaceC11782kd1Arr[0];
            throw null;
        }
        try {
            boolean mo3364o = interfaceC10914fE1.mo3364o(unsatisfiedLinkError, f26866e);
            InterfaceC11782kd1[] interfaceC11782kd1Arr2 = (InterfaceC11782kd1[]) atomicReference.get();
            if (interfaceC11782kd1Arr2 == null || interfaceC11782kd1Arr2.length <= 0) {
                return mo3364o;
            }
            InterfaceC11782kd1 interfaceC11782kd12 = interfaceC11782kd1Arr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                InterfaceC11782kd1[] interfaceC11782kd1Arr3 = (InterfaceC11782kd1[]) AbstractC12108md1.f52614a.get();
                if (interfaceC11782kd1Arr3 == null || interfaceC11782kd1Arr3.length <= 0) {
                    throw th2;
                }
                InterfaceC11782kd1 interfaceC11782kd13 = interfaceC11782kd1Arr3[0];
                throw null;
            }
        }
    }
}
