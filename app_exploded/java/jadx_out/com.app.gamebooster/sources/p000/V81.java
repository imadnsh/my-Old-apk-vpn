package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import androidx.fragment.app.AbstractC1831x;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.Executors;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class V81 implements InterfaceC0409GG, InterfaceC13323u10, Nl2, HZ0, InterfaceC0573Ih, InterfaceC7853os, InterfaceC10914fE1, InterfaceC9469Pc1, Cl2, DD1, C50, InterfaceC13169t40, InterfaceC13694wH1 {

    /* renamed from: b */
    public static V81 f16061b;

    /* renamed from: d */
    public static String f16063d;

    /* renamed from: a */
    public final /* synthetic */ int f16073a;

    /* renamed from: c */
    public static final V81 f16062c = new V81(1);

    /* renamed from: e */
    public static final /* synthetic */ V81 f16064e = new V81(2);

    /* renamed from: f */
    public static final V81 f16065f = new V81(3);

    /* renamed from: g */
    public static final /* synthetic */ V81 f16066g = new V81(4);

    /* renamed from: h */
    public static final /* synthetic */ V81 f16067h = new V81(5);

    /* renamed from: i */
    public static final /* synthetic */ V81 f16068i = new V81(6);

    /* renamed from: j */
    public static final V81 f16069j = new V81(7);

    /* renamed from: k */
    public static final V81 f16070k = new V81(8);

    /* renamed from: l */
    public static final V81 f16071l = new V81(9);

    /* renamed from: m */
    public static final V81 f16072m = new V81(10);

    public /* synthetic */ V81(int i) {
        this.f16073a = i;
    }

    /* renamed from: a */
    public static final void m7573a(double[] dArr) {
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            dArr[i] = 0.0d;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: h */
    public static EnumC7430ip m7574h(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1732436602:
                if (lowerCase.equals("systemchromemateriallight")) {
                    return EnumC7430ip.f49563v;
                }
                break;
            case -1650599871:
                if (lowerCase.equals("systemthickmateriallight")) {
                    return EnumC7430ip.f49560s;
                }
                break;
            case -1510142772:
                if (lowerCase.equals("systemmaterialdark")) {
                    return EnumC7430ip.f49558q;
                }
                break;
            case -1437520615:
                if (lowerCase.equals("systemultrathinmateriallight")) {
                    return EnumC7430ip.f49551j;
                }
                break;
            case -1293010858:
                if (lowerCase.equals("systemmaterial")) {
                    return EnumC7430ip.f49556o;
                }
                break;
            case -804936122:
                if (lowerCase.equals("prominent")) {
                    return EnumC7430ip.f49549h;
                }
                break;
            case -756498530:
                if (lowerCase.equals("xlight")) {
                    return EnumC7430ip.f49544c;
                }
                break;
            case -600806637:
                if (lowerCase.equals("systemultrathinmaterialdark")) {
                    return EnumC7430ip.f49552k;
                }
                break;
            case -527053211:
                if (lowerCase.equals("systemthinmaterialdark")) {
                    return EnumC7430ip.f49555n;
                }
                break;
            case -252839034:
                if (lowerCase.equals("extradark")) {
                    return EnumC7430ip.f49547f;
                }
                break;
            case -192038165:
                if (lowerCase.equals("systemthickmaterialdark")) {
                    return EnumC7430ip.f49561t;
                }
                break;
            case 3075958:
                if (lowerCase.equals("dark")) {
                    return EnumC7430ip.f49546e;
                }
                break;
            case 60936733:
                if (lowerCase.equals("systemultrathinmaterial")) {
                    return EnumC7430ip.f49550i;
                }
                break;
            case 102970646:
                if (lowerCase.equals("light")) {
                    return EnumC7430ip.f49545d;
                }
                break;
            case 382840431:
                if (lowerCase.equals("systemthinmaterial")) {
                    return EnumC7430ip.f49553l;
                }
                break;
            case 437830272:
                if (lowerCase.equals("systemmateriallight")) {
                    return EnumC7430ip.f49557p;
                }
                break;
            case 638635509:
                if (lowerCase.equals("systemthickmaterial")) {
                    return EnumC7430ip.f49559r;
                }
                break;
            case 756191632:
                if (lowerCase.equals("systemchromematerial")) {
                    return EnumC7430ip.f49562u;
                }
                break;
            case 848835591:
                if (lowerCase.equals("systemthinmateriallight")) {
                    return EnumC7430ip.f49554m;
                }
                break;
            case 1086463900:
                if (lowerCase.equals("regular")) {
                    return EnumC7430ip.f49548g;
                }
                break;
            case 1467889926:
                if (lowerCase.equals("systemchromematerialdark")) {
                    return EnumC7430ip.f49564w;
                }
                break;
        }
        return EnumC7430ip.f49544c;
    }

    /* renamed from: j */
    public static final String m7575j(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        int integer = context.getResources().getInteger(2131427405);
        return GD0.m2524f(integer, "adb reverse tcp:", integer, " tcp:");
    }

    /* renamed from: k */
    public static final String m7576k() {
        String str = Build.FINGERPRINT;
        AbstractC10379bz0.m10864p(str, "FINGERPRINT");
        if (AbstractC13814x12.m35631y0(str, "vbox", false)) {
            String str2 = Build.MODEL;
            AbstractC10379bz0.m10862n(str2);
            return str2;
        }
        return Build.MODEL + " - " + Build.VERSION.RELEASE + " - API " + Build.VERSION.SDK_INT;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.Map] */
    /* renamed from: l */
    public static final Map m7577l(Context context) {
        String str;
        String str2;
        String str3;
        if (context != null) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i = applicationInfo.labelRes;
            str = context.getPackageName();
            if (i == 0) {
                str2 = applicationInfo.nonLocalizedLabel.toString();
            } else {
                str2 = context.getString(i);
                AbstractC10379bz0.m10862n(str2);
            }
        } else {
            str = null;
            str2 = null;
        }
        Pair pair = new Pair("appDisplayName", str2);
        Pair pair2 = new Pair("appIdentifier", str);
        Pair pair3 = new Pair("platform", "android");
        Pair pair4 = new Pair("deviceName", Build.MODEL);
        ?? r2 = AbstractC11069gB1.f45425a;
        Object obj = r2.get("major");
        Object obj2 = r2.get("minor");
        Object obj3 = r2.get("patch");
        Object obj4 = r2.get("prerelease");
        if (obj4 == null || (str3 = AbstractC8323vk.m35201l(obj4, "-")) == null) {
            str3 = "";
        }
        return AbstractC10949fW0.m29437j0(pair, pair2, pair3, pair4, new Pair("reactNativeVersion", obj + "." + obj2 + "." + obj3 + str3));
    }

    @Override // p000.InterfaceC7853os
    /* renamed from: b */
    public byte[] mo7578b(int i, byte[] bArr, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // p000.HZ0
    /* renamed from: c */
    public void mo3228c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
    }

    @Override // p000.InterfaceC0573Ih
    /* renamed from: e */
    public void mo3275e(InterfaceC2015cR interfaceC2015cR, int i, int[] iArr, EnumC10270bJ0 enumC10270bJ0, int[] iArr2) {
        if (enumC10270bJ0 == EnumC10270bJ0.f21742a) {
            AbstractC0785Lh.m4467b(iArr, iArr2, false);
        } else {
            AbstractC0785Lh.m4468c(i, iArr, iArr2, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r0 != null) goto L15;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m7579f() {
        /*
            r9 = this;
            java.lang.String r7 = "/system/bin/failsafe/su"
            java.lang.String r8 = "/data/local/su"
            java.lang.String r0 = "/system/app/Superuser.apk"
            java.lang.String r1 = "/sbin/su"
            java.lang.String r2 = "/system/bin/su"
            java.lang.String r3 = "/system/xbin/su"
            java.lang.String r4 = "/data/local/xbin/su"
            java.lang.String r5 = "/data/local/bin/su"
            java.lang.String r6 = "/system/sd/xbin/su"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            r1 = 0
            r2 = r1
        L18:
            r3 = 9
            if (r2 >= r3) goto L2d
            r3 = r0[r2]
            java.io.File r4 = new java.io.File
            r4.<init>(r3)
            boolean r3 = r4.exists()
            if (r3 == 0) goto L2a
            goto L55
        L2a:
            int r2 = r2 + 1
            goto L18
        L2d:
            r0 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L5b
            java.lang.String r3 = "/system/xbin/which"
            java.lang.String r4 = "su"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}     // Catch: java.lang.Throwable -> L5b
            java.lang.Process r0 = r2.exec(r3)     // Catch: java.lang.Throwable -> L5b
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5b
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L5b
            java.io.InputStream r4 = r0.getInputStream()     // Catch: java.lang.Throwable -> L5b
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L5b
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r2 = r2.readLine()     // Catch: java.lang.Throwable -> L5b
            if (r2 == 0) goto L57
            r0.destroy()
        L55:
            r0 = 1
            return r0
        L57:
            r0.destroy()
            goto L5e
        L5b:
            if (r0 == 0) goto L5e
            goto L57
        L5e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.V81.m7579f():boolean");
    }

    @Override // p000.Cl2
    /* renamed from: g */
    public int mo1386g(Object obj) {
        return ((InterfaceC1458Vy) obj).mo522E();
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new ExecutorC7559kp(Executors.newSingleThreadExecutor(), 1);
    }

    @Override // p000.DD1
    public AbstractC13206tI0 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // p000.Nl2
    /* renamed from: i */
    public Object mo3552i(AbstractC12704qC0 abstractC12704qC0, float f) {
        switch (this.f16073a) {
            case 7:
                return GC0.m2509b(abstractC12704qC0, f);
            default:
                boolean z = abstractC12704qC0.mo2240g() == 1;
                if (z) {
                    abstractC12704qC0.beginArray();
                }
                float nextDouble = (float) abstractC12704qC0.nextDouble();
                float nextDouble2 = (float) abstractC12704qC0.nextDouble();
                while (abstractC12704qC0.hasNext()) {
                    abstractC12704qC0.skipValue();
                }
                if (z) {
                    abstractC12704qC0.endArray();
                }
                return new VL1((nextDouble / 100.0f) * f, (nextDouble2 / 100.0f) * f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.lang.String m7580m() {
        /*
            r7 = this;
            monitor-enter(r7)
            java.lang.String r0 = p000.V81.f16063d     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L7
            monitor-exit(r7)
            return r0
        L7:
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L54
            java.lang.String r2 = "/system/bin/getprop"
            java.lang.String r3 = "metro.host"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L54
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L54
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            java.io.InputStream r4 = r1.getInputStream()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            java.lang.String r5 = "UTF-8"
            java.nio.charset.Charset r5 = java.nio.charset.Charset.forName(r5)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4a
            java.lang.String r0 = ""
        L2e:
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            if (r3 == 0) goto L36
            r0 = r3
            goto L2e
        L36:
            p000.V81.f16063d = r0     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L43
            r2.close()     // Catch: java.lang.Throwable -> L3f
        L3b:
            r1.destroy()     // Catch: java.lang.Throwable -> L3f
            goto L6b
        L3f:
            r0 = move-exception
            goto L7e
        L41:
            r0 = move-exception
            goto L73
        L43:
            r0 = move-exception
            goto L58
        L45:
            r2 = move-exception
            r6 = r2
            r2 = r0
            r0 = r6
            goto L73
        L4a:
            r2 = move-exception
            r6 = r2
            r2 = r0
            r0 = r6
            goto L58
        L4f:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
            goto L73
        L54:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
        L58:
            java.lang.String r3 = "V81"
            java.lang.String r4 = "Failed to query for metro.host prop:"
            p000.AbstractC13498v50.m35074t(r3, r4, r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = ""
            p000.V81.f16063d = r0     // Catch: java.lang.Throwable -> L41
            if (r2 == 0) goto L68
            r2.close()     // Catch: java.lang.Throwable -> L3f
        L68:
            if (r1 == 0) goto L6b
            goto L3b
        L6b:
            java.lang.String r0 = p000.V81.f16063d     // Catch: java.lang.Throwable -> L3f
            if (r0 != 0) goto L71
            java.lang.String r0 = ""
        L71:
            monitor-exit(r7)
            return r0
        L73:
            if (r2 == 0) goto L78
            r2.close()     // Catch: java.lang.Throwable -> L3f
        L78:
            if (r1 == 0) goto L7d
            r1.destroy()     // Catch: java.lang.Throwable -> L3f
        L7d:
            throw r0     // Catch: java.lang.Throwable -> L3f
        L7e:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.V81.m7580m():java.lang.String");
    }

    /* renamed from: n */
    public Signature[] mo7581n(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // p000.InterfaceC10914fE1
    /* renamed from: o */
    public boolean mo3364o(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC13237tX1[] abstractC13237tX1Arr) {
        if (!(unsatisfiedLinkError instanceof C13074sX1)) {
            return false;
        }
        AbstractC6925S.m30751h("SoLoader", "Checking /data/data missing libraries.");
        boolean z = false;
        for (AbstractC13237tX1 abstractC13237tX1 : abstractC13237tX1Arr) {
            if ((abstractC13237tX1 instanceof Hj2) && !(abstractC13237tX1 instanceof C0723Kl)) {
                Hj2 hj2 = (Hj2) abstractC13237tX1;
                try {
                    Gj2[] mo3309f = hj2.mo3309f();
                    int length = mo3309f.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            Gj2 gj2 = mo3309f[i];
                            File file = new File(hj2.f22535a, gj2.f5202a);
                            if (!file.exists()) {
                                file = null;
                            }
                            if (file == null) {
                                AbstractC6925S.m30751h("SoLoader", "Missing " + gj2.f5202a + " from " + hj2.mo4174b() + ", will force prepare.");
                                hj2.mo3307d(2);
                                z = true;
                                break;
                            }
                            i++;
                        }
                    }
                } catch (Exception e) {
                    AbstractC6925S.m30752i("SoLoader", "Encountered an exception while recovering from /data/data failure ", e);
                    return false;
                }
            }
        }
        if (z) {
            AbstractC6925S.m30751h("SoLoader", "Successfully recovered from /data/data disk failure.");
            return true;
        }
        AbstractC6925S.m30751h("SoLoader", "No libraries missing from unpacking so paths while recovering /data/data failure");
        return false;
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        File file = (File) obj;
        if (file == null) {
            return null;
        }
        String absolutePath = file.getAbsolutePath();
        AbstractC10379bz0.m10864p(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @Override // p000.InterfaceC13323u10
    /* renamed from: r */
    public Boolean mo7582r() {
        return null;
    }

    public String toString() {
        switch (this.f16073a) {
            case 12:
                return "Arrangement#Start";
            default:
                return super.toString();
        }
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        return new ConcurrentSkipListMap();
    }

    @Override // p000.HZ0
    /* renamed from: x */
    public boolean mo3229x(MenuC12588pZ0 menuC12588pZ0) {
        return false;
    }

    public V81(C9076Hw0 c9076Hw0, AbstractC1831x abstractC1831x) {
        this.f16073a = 27;
    }
}
