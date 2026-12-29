package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Trace;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.securestore.AuthenticationException;
import io.sentry.C6854S0;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: iV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11437iV1 implements InterfaceC13369uI0, InterfaceC8722Bh0 {

    /* renamed from: e */
    public static volatile C11437iV1 f47145e;

    /* renamed from: a */
    public final /* synthetic */ int f47146a;

    /* renamed from: b */
    public boolean f47147b;

    /* renamed from: c */
    public Object f47148c;

    /* renamed from: d */
    public Object f47149d;

    public /* synthetic */ C11437iV1(int i) {
        this.f47146a = i;
    }

    /* renamed from: e */
    public static String m30292e(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("r8-abstract-class");
    }

    /* renamed from: i */
    public static C11437iV1 m30293i(Context context) {
        if (f47145e == null) {
            synchronized (C11437iV1.class) {
                try {
                    if (f47145e == null) {
                        f47145e = new C11437iV1(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f47145e;
    }

    /* renamed from: p */
    public static void m30294p(BufferedInputStream bufferedInputStream, long j) {
        while (j > 0) {
            long skip = bufferedInputStream.skip(j);
            if (skip != 0) {
                j -= skip;
            } else {
                if (bufferedInputStream.read() == -1) {
                    throw new EOFException("Unexpected end of stream while skipping bytes");
                }
                j--;
            }
        }
    }

    @Override // p000.InterfaceC13369uI0
    /* renamed from: a */
    public boolean mo30295a(InterfaceC11466ig2 interfaceC11466ig2, InterfaceC11466ig2 interfaceC11466ig22) {
        boolean z = this.f47147b;
        InterfaceC7564kt interfaceC7564kt = (InterfaceC7564kt) this.f47148c;
        InterfaceC7564kt interfaceC7564kt2 = (InterfaceC7564kt) this.f47149d;
        AbstractC10379bz0.m10865q(interfaceC11466ig2, "c1");
        AbstractC10379bz0.m10865q(interfaceC11466ig22, "c2");
        if (interfaceC11466ig2.equals(interfaceC11466ig22)) {
            return true;
        }
        InterfaceC8602zx mo1043c = interfaceC11466ig2.mo1043c();
        InterfaceC8602zx mo1043c2 = interfaceC11466ig22.mo1043c();
        if ((mo1043c instanceof Eg2) && (mo1043c2 instanceof Eg2)) {
            return Y81.f18279d.m8452k((Eg2) mo1043c, (Eg2) mo1043c2, z, new C0122Bs(1, interfaceC7564kt, interfaceC7564kt2));
        }
        return false;
    }

    /* renamed from: b */
    public boolean m30296b(long j) {
        Object obj;
        List list = (List) ((C9076Hw0) this.f47149d).f6090b;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (Y51.m8438w(((C9873Wp1) obj).f17200a, j)) {
                break;
            }
            i++;
        }
        C9873Wp1 c9873Wp1 = (C9873Wp1) obj;
        if (c9873Wp1 != null) {
            return c9873Wp1.f17207h;
        }
        return false;
    }

    /* renamed from: c */
    public void m30297c() {
        int m3184p = C0495HS.m3151A((ReactApplicationContext) this.f47148c).m3184p(15);
        if (m3184p == -2) {
            throw new AuthenticationException("Biometric authentication is unsupported");
        }
        if (m3184p == -1) {
            throw new AuthenticationException("Biometric authentication status is unknown");
        }
        if (m3184p != 1) {
            if (m3184p == 15) {
                throw new AuthenticationException("An update is required before the biometrics can be used");
            }
            if (m3184p == 11) {
                throw new AuthenticationException("No biometrics are currently enrolled");
            }
            if (m3184p != 12) {
                return;
            }
        }
        throw new AuthenticationException("No hardware available for biometric authentication. Use expo-local-authentication to check if the device supports it");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m30298d(javax.crypto.Cipher r5, boolean r6, java.lang.String r7, p000.AbstractC0017AF r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof p000.C6777ik
            if (r0 == 0) goto L13
            r0 = r8
            ik r0 = (p000.C6777ik) r0
            int r1 = r0.f47286h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47286h = r1
            goto L18
        L13:
            ik r0 = new ik
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f47284f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f47286h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r8)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r8)
            if (r6 == 0) goto L52
            r0.f47286h = r3
            java.lang.Object r8 = r4.m30306n(r5, r7, r0)
            if (r8 != r1) goto L3d
            return r1
        L3d:
            jo r8 = (p000.C7493jo) r8
            Ts r5 = r8.f50365a
            if (r5 == 0) goto L4a
            java.lang.Object r5 = r5.f15039c
            javax.crypto.Cipher r5 = (javax.crypto.Cipher) r5
            if (r5 == 0) goto L4a
            return r5
        L4a:
            expo.modules.securestore.AuthenticationException r5 = new expo.modules.securestore.AuthenticationException
            java.lang.String r6 = "Couldn't get cipher from authentication result"
            r5.<init>(r6)
            throw r5
        L52:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11437iV1.m30298d(javax.crypto.Cipher, boolean, java.lang.String, AF):java.lang.Object");
    }

    /* renamed from: f */
    public boolean m30299f(InterfaceC11572jH1 interfaceC11572jH1) {
        boolean z = true;
        if (interfaceC11572jH1 == null) {
            return true;
        }
        boolean remove = ((Set) this.f47148c).remove(interfaceC11572jH1);
        if (!((HashSet) this.f47149d).remove(interfaceC11572jH1) && !remove) {
            z = false;
        }
        if (z) {
            interfaceC11572jH1.clear();
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x001d A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:7:0x0011, B:8:0x001d, B:10:0x0025, B:18:0x0054, B:36:0x0058, B:37:0x0061, B:38:0x0039, B:41:0x0045, B:23:0x0069, B:26:0x0073), top: B:6:0x0011, outer: #3 }] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.sentry.android.core.C6994j0 m30300g(java.io.BufferedInputStream r11, int r12, java.io.File r13) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f47148c
            io.sentry.android.core.SentryAndroidOptions r0 = (io.sentry.android.core.SentryAndroidOptions) r0
            r1 = 0
            io.sentry.android.core.i0 r2 = new io.sentry.android.core.i0     // Catch: java.lang.Throwable -> L84
            r2.<init>(r11, r12)     // Catch: java.lang.Throwable -> L84
            java.io.InputStreamReader r11 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L86
            java.nio.charset.Charset r12 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L86
            r11.<init>(r2, r12)     // Catch: java.lang.Throwable -> L86
            io.sentry.L0 r12 = new io.sentry.L0     // Catch: java.lang.Throwable -> L43
            r12.<init>(r11)     // Catch: java.lang.Throwable -> L43
            io.sentry.vendor.gson.stream.a r3 = r12.f47471a     // Catch: java.lang.Throwable -> L43
            r12.beginObject()     // Catch: java.lang.Throwable -> L43
            r4 = r1
            r5 = r4
        L1d:
            io.sentry.vendor.gson.stream.b r6 = r3.peek()     // Catch: java.lang.Throwable -> L43
            io.sentry.vendor.gson.stream.b r7 = io.sentry.vendor.gson.stream.EnumC7412b.NAME     // Catch: java.lang.Throwable -> L43
            if (r6 != r7) goto L69
            java.lang.String r6 = r3.nextName()     // Catch: java.lang.Throwable -> L43
            int r7 = r6.hashCode()     // Catch: java.lang.Throwable -> L43
            r8 = 55126294(0x3492916, float:5.9115755E-37)
            r9 = 1
            if (r7 == r8) goto L45
            r8 = 1874684019(0x6fbd6873, float:1.1723788E29)
            if (r7 == r8) goto L39
            goto L4f
        L39:
            java.lang.String r7 = "platform"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L43
            if (r6 == 0) goto L4f
            r6 = 0
            goto L50
        L43:
            r12 = move-exception
            goto L88
        L45:
            java.lang.String r7 = "timestamp"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L43
            if (r6 == 0) goto L4f
            r6 = r9
            goto L50
        L4f:
            r6 = -1
        L50:
            if (r6 == 0) goto L61
            if (r6 == r9) goto L58
            r12.skipValue()     // Catch: java.lang.Throwable -> L43
            goto L65
        L58:
            io.sentry.ILogger r5 = r0.getLogger()     // Catch: java.lang.Throwable -> L43
            java.util.Date r5 = r12.mo30543w(r5)     // Catch: java.lang.Throwable -> L43
            goto L65
        L61:
            java.lang.String r4 = r12.mo30530O()     // Catch: java.lang.Throwable -> L43
        L65:
            if (r4 == 0) goto L1d
            if (r5 == 0) goto L1d
        L69:
            java.lang.String r12 = "native"
            boolean r12 = r12.equals(r4)     // Catch: java.lang.Throwable -> L43
            if (r12 == 0) goto L7d
            if (r5 == 0) goto L7d
            io.sentry.android.core.j0 r12 = new io.sentry.android.core.j0     // Catch: java.lang.Throwable -> L43
            long r3 = r5.getTime()     // Catch: java.lang.Throwable -> L43
            r12.<init>(r13, r3)     // Catch: java.lang.Throwable -> L43
            r1 = r12
        L7d:
            r11.close()     // Catch: java.lang.Throwable -> L86
            r2.close()     // Catch: java.lang.Throwable -> L84
            return r1
        L84:
            r11 = move-exception
            goto L9a
        L86:
            r11 = move-exception
            goto L91
        L88:
            r11.close()     // Catch: java.lang.Throwable -> L8c
            goto L90
        L8c:
            r11 = move-exception
            r12.addSuppressed(r11)     // Catch: java.lang.Throwable -> L86
        L90:
            throw r12     // Catch: java.lang.Throwable -> L86
        L91:
            r2.close()     // Catch: java.lang.Throwable -> L95
            goto L99
        L95:
            r12 = move-exception
            r11.addSuppressed(r12)     // Catch: java.lang.Throwable -> L84
        L99:
            throw r11     // Catch: java.lang.Throwable -> L84
        L9a:
            io.sentry.ILogger r12 = r0.getLogger()
            io.sentry.t2 r0 = io.sentry.EnumC7361t2.DEBUG
            java.lang.String r13 = r13.getName()
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            java.lang.String r2 = "Error parsing event JSON from: %s"
            r12.mo30503d(r0, r11, r2, r13)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11437iV1.m30300g(java.io.BufferedInputStream, int, java.io.File):io.sentry.android.core.j0");
    }

    @Override // p000.InterfaceC8722Bh0, javax.inject.Provider
    public Object get() {
        if (this.f47147b) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
        AbstractC13263th0.m34717h("Glide registry");
        this.f47147b = true;
        try {
            return AbstractC0492HP.m3136t((ComponentCallbacks2C2920a) this.f47148c, (ArrayList) this.f47149d);
        } finally {
            this.f47147b = false;
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.InterfaceC9469Pc1 m30301h(p000.Rg2 r7) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11437iV1.m30301h(Rg2):Pc1");
    }

    /* renamed from: j */
    public EnumC8491yH m30302j() {
        C0997Ow c0997Ow = (C0997Ow) this.f47149d;
        int i = c0997Ow.f11260b;
        int i2 = c0997Ow.f11261c;
        return i < i2 ? EnumC8491yH.f60993b : i > i2 ? EnumC8491yH.f60992a : EnumC8491yH.f60994c;
    }

    /* renamed from: k */
    public Properties m30303k() {
        C6854S0 c6854s0 = (C6854S0) this.f47149d;
        String str = (String) this.f47148c;
        try {
            File file = new File(str.trim());
            if (file.isFile() && file.canRead()) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    bufferedInputStream.close();
                    return properties;
                } finally {
                }
            }
            if (file.isFile()) {
                if (!file.canRead()) {
                    c6854s0.mo30505i(EnumC7361t2.ERROR, "Failed to load Sentry configuration since it is not readable: %s", str);
                }
            } else if (this.f47147b) {
                c6854s0.mo30505i(EnumC7361t2.ERROR, "Failed to load Sentry configuration since it is not a file or does not exist: %s", str);
                return null;
            }
            return null;
        } catch (Throwable th) {
            c6854s0.mo30503d(EnumC7361t2.ERROR, th, "Failed to load Sentry configuration from file: %s", str);
            return null;
        }
    }

    /* renamed from: l */
    public void m30304l() {
        if (this.f47147b || ((HashSet) this.f47149d).isEmpty()) {
            return;
        }
        C12273ne0 c12273ne0 = (C12273ne0) this.f47148c;
        C13642vy2 c13642vy2 = (C13642vy2) c12273ne0.f53352c;
        boolean z = false;
        c12273ne0.f53350a = ((ConnectivityManager) c13642vy2.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) c13642vy2.get()).registerDefaultNetworkCallback((C1465W4) c12273ne0.f53353d);
            z = true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                AbstractC6925S.m30742A("ConnectivityMonitor", "Failed to register callback", e);
            }
        }
        this.f47147b = z;
    }

    /* renamed from: m */
    public void m30305m() {
        if (this.f47147b) {
            C12694q82.m33479b((C12694q82) this.f47149d, (C13512v92) this.f47148c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m30306n(javax.crypto.Cipher r8, java.lang.String r9, p000.AbstractC0017AF r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p000.C7489jk
            if (r0 == 0) goto L13
            r0 = r10
            jk r0 = (p000.C7489jk) r0
            int r1 = r0.f50300h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50300h = r1
            goto L18
        L13:
            jk r0 = new jk
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f50298f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f50300h
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: java.lang.Throwable -> L28
            goto L7f
        L28:
            r8 = move-exception
            goto L8a
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            p000.AbstractC13426uh0.m34954S(r10)
            boolean r10 = r7.f47147b
            if (r10 != 0) goto L8d
            r7.f47147b = r4
            r7.m30297c()     // Catch: java.lang.Throwable -> L28
            java.lang.Object r10 = r7.f47149d     // Catch: java.lang.Throwable -> L28
            E11 r10 = (p000.E11) r10     // Catch: java.lang.Throwable -> L28
            java.lang.Class<Kh2> r2 = p000.Kh2.class
            java.util.HashMap r10 = r10.f3098a     // Catch: java.lang.Throwable -> L28
            java.lang.Object r10 = r10.get(r2)     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = "getModule(...)"
            p000.AbstractC10379bz0.m10864p(r10, r2)     // Catch: java.lang.Throwable -> L28
            Kh2 r10 = (p000.Kh2) r10     // Catch: java.lang.Throwable -> L28
            com.facebook.react.bridge.ReactContext r10 = r10.f8119a     // Catch: java.lang.Throwable -> L28
            android.app.Activity r10 = r10.getCurrentActivity()     // Catch: java.lang.Throwable -> L28
            boolean r2 = r10 instanceof androidx.fragment.app.FragmentActivity     // Catch: java.lang.Throwable -> L28
            r5 = 0
            if (r2 == 0) goto L5f
            androidx.fragment.app.FragmentActivity r10 = (androidx.fragment.app.FragmentActivity) r10     // Catch: java.lang.Throwable -> L28
            goto L60
        L5f:
            r10 = r5
        L60:
            if (r10 == 0) goto L82
            HS r2 = new HS     // Catch: java.lang.Throwable -> L28
            java.lang.Object r6 = r7.f47148c     // Catch: java.lang.Throwable -> L28
            com.facebook.react.bridge.ReactApplicationContext r6 = (com.facebook.react.bridge.ReactApplicationContext) r6     // Catch: java.lang.Throwable -> L28
            r2.<init>(r10, r6, r9)     // Catch: java.lang.Throwable -> L28
            AP r9 = p000.AbstractC0624JU.f7176a     // Catch: java.lang.Throwable -> L28
            qj0 r9 = p000.AbstractC11925lV0.f51611a     // Catch: java.lang.Throwable -> L28
            qj0 r9 = r9.f55730e     // Catch: java.lang.Throwable -> L28
            kk r10 = new kk     // Catch: java.lang.Throwable -> L28
            r10.<init>(r2, r8, r5)     // Catch: java.lang.Throwable -> L28
            r0.f50300h = r4     // Catch: java.lang.Throwable -> L28
            java.lang.Object r10 = p000.AbstractC13263th0.m34711c0(r9, r10, r0)     // Catch: java.lang.Throwable -> L28
            if (r10 != r1) goto L7f
            return r1
        L7f:
            r7.f47147b = r3
            return r10
        L82:
            expo.modules.securestore.AuthenticationException r8 = new expo.modules.securestore.AuthenticationException     // Catch: java.lang.Throwable -> L28
            java.lang.String r9 = "Cannot display biometric prompt when the app is not in the foreground"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L28
            throw r8     // Catch: java.lang.Throwable -> L28
        L8a:
            r7.f47147b = r3
            throw r8
        L8d:
            expo.modules.securestore.AuthenticationException r8 = new expo.modules.securestore.AuthenticationException
            java.lang.String r9 = "Authentication is already in progress"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11437iV1.m30306n(javax.crypto.Cipher, java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x001f A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:5:0x0012, B:6:0x001f, B:8:0x0027, B:16:0x0056, B:32:0x005a, B:33:0x005f, B:34:0x003b, B:37:0x0047, B:22:0x0069), top: B:4:0x0012, outer: #0 }] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.C0383Fr m30307o(java.lang.String r12) {
        /*
            r11 = this;
            r0 = 0
            r1 = 0
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L72
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L72
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L72
            byte[] r12 = r12.getBytes(r4)     // Catch: java.lang.Throwable -> L72
            r3.<init>(r12)     // Catch: java.lang.Throwable -> L72
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L72
            io.sentry.L0 r12 = new io.sentry.L0     // Catch: java.lang.Throwable -> L45
            r12.<init>(r2)     // Catch: java.lang.Throwable -> L45
            io.sentry.vendor.gson.stream.a r3 = r12.f47471a     // Catch: java.lang.Throwable -> L45
            r12.beginObject()     // Catch: java.lang.Throwable -> L45
            r4 = -1
            r5 = r1
            r6 = r4
        L1f:
            io.sentry.vendor.gson.stream.b r7 = r3.peek()     // Catch: java.lang.Throwable -> L45
            io.sentry.vendor.gson.stream.b r8 = io.sentry.vendor.gson.stream.EnumC7412b.NAME     // Catch: java.lang.Throwable -> L45
            if (r7 != r8) goto L67
            java.lang.String r7 = r3.nextName()     // Catch: java.lang.Throwable -> L45
            int r8 = r7.hashCode()     // Catch: java.lang.Throwable -> L45
            r9 = -1106363674(0xffffffffbe0e3ae6, float:-0.13889655)
            r10 = 1
            if (r8 == r9) goto L47
            r9 = 3575610(0x368f3a, float:5.010497E-39)
            if (r8 == r9) goto L3b
            goto L51
        L3b:
            java.lang.String r8 = "type"
            boolean r7 = r7.equals(r8)     // Catch: java.lang.Throwable -> L45
            if (r7 == 0) goto L51
            r7 = r0
            goto L52
        L45:
            r12 = move-exception
            goto L78
        L47:
            java.lang.String r8 = "length"
            boolean r7 = r7.equals(r8)     // Catch: java.lang.Throwable -> L45
            if (r7 == 0) goto L51
            r7 = r10
            goto L52
        L51:
            r7 = r4
        L52:
            if (r7 == 0) goto L5f
            if (r7 == r10) goto L5a
            r12.skipValue()     // Catch: java.lang.Throwable -> L45
            goto L63
        L5a:
            int r6 = r12.nextInt()     // Catch: java.lang.Throwable -> L45
            goto L63
        L5f:
            java.lang.String r5 = r12.mo30530O()     // Catch: java.lang.Throwable -> L45
        L63:
            if (r5 == 0) goto L1f
            if (r6 < 0) goto L1f
        L67:
            if (r6 < 0) goto L74
            Fr r12 = new Fr     // Catch: java.lang.Throwable -> L45
            r12.<init>(r5, r6)     // Catch: java.lang.Throwable -> L45
            r2.close()     // Catch: java.lang.Throwable -> L72
            return r12
        L72:
            r12 = move-exception
            goto L81
        L74:
            r2.close()     // Catch: java.lang.Throwable -> L72
            return r1
        L78:
            r2.close()     // Catch: java.lang.Throwable -> L7c
            goto L80
        L7c:
            r2 = move-exception
            r12.addSuppressed(r2)     // Catch: java.lang.Throwable -> L72
        L80:
            throw r12     // Catch: java.lang.Throwable -> L72
        L81:
            java.lang.Object r2 = r11.f47148c
            io.sentry.android.core.SentryAndroidOptions r2 = (io.sentry.android.core.SentryAndroidOptions) r2
            io.sentry.ILogger r2 = r2.getLogger()
            io.sentry.t2 r3 = io.sentry.EnumC7361t2.DEBUG
            java.lang.String r4 = "Error parsing item header"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.mo30503d(r3, r12, r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11437iV1.m30307o(java.lang.String):Fr");
    }

    /* renamed from: q */
    public long m30308q(B82 b82, long j, boolean z, C12732qP1 c12732qP1) {
        C12694q82 c12694q82 = (C12694q82) this.f47149d;
        long m33480c = C12694q82.m33480c(c12694q82, b82, j, z, false, c12732qP1, false);
        if (!C13512v92.m35086a(m33480c, (C13512v92) this.f47148c)) {
            this.f47147b = false;
        }
        c12694q82.m33494q(C13512v92.m35088c(m33480c) ? EnumC12453oj0.f54238c : EnumC12453oj0.f54237b);
        return m33480c;
    }

    public String toString() {
        switch (this.f47146a) {
            case 2:
                return ((Map) this.f47148c).toString();
            case 7:
                return "JavaTypeEnhancementState(jsr305=" + ((IC0) this.f47148c) + ", getReportLevelForAnnotation=" + ((C0463H) this.f47149d) + ')';
            case 9:
                return super.toString() + "{numRequests=" + ((Set) this.f47148c).size() + ", isPaused=" + this.f47147b + "}";
            case 10:
                return "SingleSelectionLayout(isStartHandle=" + this.f47147b + ", crossed=" + m30302j() + ", info=\n\t" + ((C0997Ow) this.f47149d) + ')';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C11437iV1(boolean z, Object obj, Object obj2, int i) {
        this.f47146a = i;
        this.f47147b = z;
        this.f47148c = obj;
        this.f47149d = obj2;
    }

    public C11437iV1(IC0 ic0, C0463H c0463h) {
        this.f47146a = 7;
        this.f47148c = ic0;
        this.f47149d = c0463h;
        this.f47147b = ic0.f6235d || c0463h.invoke(AbstractC12535pA0.f54624a) == EnumC11409iH1.f47025b;
    }

    public C11437iV1(ReactApplicationContext reactApplicationContext, E11 e11) {
        this.f47146a = 1;
        AbstractC10379bz0.m10865q(e11, "moduleRegistry");
        this.f47148c = reactApplicationContext;
        this.f47149d = e11;
    }

    public C11437iV1() {
        this.f47146a = 9;
        this.f47148c = Collections.newSetFromMap(new WeakHashMap());
        this.f47149d = new HashSet();
    }

    public C11437iV1(ST0 st0, C9076Hw0 c9076Hw0) {
        this.f47146a = 6;
        this.f47148c = st0;
        this.f47149d = c9076Hw0;
    }

    public C11437iV1(String str, C6854S0 c6854s0, boolean z) {
        this.f47146a = 13;
        this.f47148c = str;
        this.f47149d = c6854s0;
        this.f47147b = z;
    }

    public C11437iV1(SentryAndroidOptions sentryAndroidOptions) {
        this.f47146a = 12;
        this.f47149d = new ArrayList();
        this.f47147b = false;
        this.f47148c = sentryAndroidOptions;
    }

    public C11437iV1(Map map, boolean z, List list) {
        this.f47146a = 2;
        this.f47148c = map;
        this.f47147b = z;
        this.f47149d = list;
    }

    public C11437iV1(Context context) {
        this.f47146a = 0;
        this.f47149d = new HashSet();
        C13642vy2 c13642vy2 = new C13642vy2(new C12825qy0(context));
        C11274hV1 c11274hV1 = new C11274hV1(this);
        C12273ne0 c12273ne0 = new C12273ne0();
        c12273ne0.f53353d = new C1465W4(c12273ne0, 2);
        c12273ne0.f53352c = c13642vy2;
        c12273ne0.f53351b = c11274hV1;
        this.f47148c = c12273ne0;
    }

    public C11437iV1(ComponentCallbacks2C2920a componentCallbacks2C2920a, ArrayList arrayList, AbstractC13100sh0 abstractC13100sh0) {
        this.f47146a = 8;
        this.f47148c = componentCallbacks2C2920a;
        this.f47149d = arrayList;
    }

    public C11437iV1(C12694q82 c12694q82) {
        this.f47146a = 11;
        this.f47149d = c12694q82;
        this.f47147b = true;
    }
}
