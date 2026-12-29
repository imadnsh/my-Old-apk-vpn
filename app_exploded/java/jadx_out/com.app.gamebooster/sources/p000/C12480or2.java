package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lor2;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "expo-web-browser_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: or2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12480or2 extends AbstractC12180n11 {

    /* renamed from: c */
    public Ow2 f54327c;

    /* renamed from: d */
    public C0612JI f54328d;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x000d A[Catch: PackageManagerNotFoundException -> 0x0023, CurrentActivityNotFoundException -> 0x0029, TRY_LEAVE, TryCatch #2 {CurrentActivityNotFoundException -> 0x0029, PackageManagerNotFoundException -> 0x0023, blocks: (B:21:0x0003, B:5:0x000d), top: B:20:0x0003 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m33092d(p000.C12480or2 r2, java.lang.String r3) {
        /*
            r0 = 0
            if (r3 == 0) goto La
            int r1 = r3.length()     // Catch: expo.modules.webbrowser.PackageManagerNotFoundException -> L23 expo.modules.core.errors.CurrentActivityNotFoundException -> L29
            if (r1 <= 0) goto La
            goto Lb
        La:
            r3 = r0
        Lb:
            if (r3 != 0) goto L2f
            Ow2 r2 = r2.m33094f()     // Catch: expo.modules.webbrowser.PackageManagerNotFoundException -> L23 expo.modules.core.errors.CurrentActivityNotFoundException -> L29
            java.util.ArrayList r3 = r2.m5463n()     // Catch: expo.modules.webbrowser.PackageManagerNotFoundException -> L23 expo.modules.core.errors.CurrentActivityNotFoundException -> L29
            java.lang.Object r2 = r2.f11278a     // Catch: expo.modules.webbrowser.PackageManagerNotFoundException -> L23 expo.modules.core.errors.CurrentActivityNotFoundException -> L29
            hg r2 = (p000.C6709hg) r2     // Catch: expo.modules.webbrowser.PackageManagerNotFoundException -> L23 expo.modules.core.errors.CurrentActivityNotFoundException -> L29
            android.app.Activity r2 = r2.m30096c()     // Catch: expo.modules.webbrowser.PackageManagerNotFoundException -> L23 expo.modules.core.errors.CurrentActivityNotFoundException -> L29
            r1 = 0
            java.lang.String r3 = p000.AbstractC0411GI.m2545b(r2, r3, r1)     // Catch: expo.modules.webbrowser.PackageManagerNotFoundException -> L23 expo.modules.core.errors.CurrentActivityNotFoundException -> L29
            goto L2f
        L23:
            expo.modules.webbrowser.NoPreferredPackageFound r2 = new expo.modules.webbrowser.NoPreferredPackageFound
            r2.<init>()
            throw r2
        L29:
            expo.modules.webbrowser.NoPreferredPackageFound r2 = new expo.modules.webbrowser.NoPreferredPackageFound
            r2.<init>()
            throw r2
        L2f:
            if (r3 == 0) goto L3b
            int r2 = r3.length()
            if (r2 <= 0) goto L38
            r0 = r3
        L38:
            if (r0 == 0) goto L3b
            return r0
        L3b:
            expo.modules.webbrowser.NoPreferredPackageFound r2 = new expo.modules.webbrowser.NoPreferredPackageFound
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12480or2.m33092d(or2, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0341 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x002c, B:6:0x006d, B:7:0x0123, B:9:0x012e, B:10:0x01e3, B:12:0x0201, B:13:0x021d, B:15:0x0230, B:16:0x0248, B:18:0x0258, B:19:0x02b3, B:21:0x02c6, B:23:0x032b, B:25:0x0341, B:26:0x0359, B:28:0x036a, B:29:0x037d, B:31:0x038d, B:33:0x03f4, B:38:0x039f, B:40:0x03a7, B:41:0x03b1, B:43:0x03b7, B:44:0x03c1, B:46:0x03c7, B:47:0x03d1, B:49:0x03d7, B:50:0x03e7, B:52:0x02d8, B:54:0x02e2, B:55:0x02ec, B:57:0x02f2, B:58:0x02fc, B:60:0x0302, B:61:0x030c, B:63:0x0312, B:64:0x0320, B:65:0x0268, B:67:0x0274, B:68:0x027e, B:70:0x0284, B:71:0x028e, B:73:0x0294, B:74:0x029e, B:76:0x02a4, B:77:0x02ae, B:80:0x0143, B:82:0x015c, B:83:0x016e, B:85:0x017e, B:88:0x018e, B:90:0x0198, B:91:0x01a2, B:93:0x01a8, B:94:0x01b2, B:96:0x01b8, B:97:0x01c2, B:99:0x01c8, B:100:0x01d4, B:101:0x0085, B:103:0x009e, B:104:0x00b7, B:106:0x00c7, B:107:0x00d8, B:109:0x00e3, B:110:0x00ed, B:112:0x00f3, B:113:0x00fd, B:115:0x0103, B:116:0x010d, B:118:0x0113, B:119:0x011d), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x036a A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x002c, B:6:0x006d, B:7:0x0123, B:9:0x012e, B:10:0x01e3, B:12:0x0201, B:13:0x021d, B:15:0x0230, B:16:0x0248, B:18:0x0258, B:19:0x02b3, B:21:0x02c6, B:23:0x032b, B:25:0x0341, B:26:0x0359, B:28:0x036a, B:29:0x037d, B:31:0x038d, B:33:0x03f4, B:38:0x039f, B:40:0x03a7, B:41:0x03b1, B:43:0x03b7, B:44:0x03c1, B:46:0x03c7, B:47:0x03d1, B:49:0x03d7, B:50:0x03e7, B:52:0x02d8, B:54:0x02e2, B:55:0x02ec, B:57:0x02f2, B:58:0x02fc, B:60:0x0302, B:61:0x030c, B:63:0x0312, B:64:0x0320, B:65:0x0268, B:67:0x0274, B:68:0x027e, B:70:0x0284, B:71:0x028e, B:73:0x0294, B:74:0x029e, B:76:0x02a4, B:77:0x02ae, B:80:0x0143, B:82:0x015c, B:83:0x016e, B:85:0x017e, B:88:0x018e, B:90:0x0198, B:91:0x01a2, B:93:0x01a8, B:94:0x01b2, B:96:0x01b8, B:97:0x01c2, B:99:0x01c8, B:100:0x01d4, B:101:0x0085, B:103:0x009e, B:104:0x00b7, B:106:0x00c7, B:107:0x00d8, B:109:0x00e3, B:110:0x00ed, B:112:0x00f3, B:113:0x00fd, B:115:0x0103, B:116:0x010d, B:118:0x0113, B:119:0x011d), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x038d A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x002c, B:6:0x006d, B:7:0x0123, B:9:0x012e, B:10:0x01e3, B:12:0x0201, B:13:0x021d, B:15:0x0230, B:16:0x0248, B:18:0x0258, B:19:0x02b3, B:21:0x02c6, B:23:0x032b, B:25:0x0341, B:26:0x0359, B:28:0x036a, B:29:0x037d, B:31:0x038d, B:33:0x03f4, B:38:0x039f, B:40:0x03a7, B:41:0x03b1, B:43:0x03b7, B:44:0x03c1, B:46:0x03c7, B:47:0x03d1, B:49:0x03d7, B:50:0x03e7, B:52:0x02d8, B:54:0x02e2, B:55:0x02ec, B:57:0x02f2, B:58:0x02fc, B:60:0x0302, B:61:0x030c, B:63:0x0312, B:64:0x0320, B:65:0x0268, B:67:0x0274, B:68:0x027e, B:70:0x0284, B:71:0x028e, B:73:0x0294, B:74:0x029e, B:76:0x02a4, B:77:0x02ae, B:80:0x0143, B:82:0x015c, B:83:0x016e, B:85:0x017e, B:88:0x018e, B:90:0x0198, B:91:0x01a2, B:93:0x01a8, B:94:0x01b2, B:96:0x01b8, B:97:0x01c2, B:99:0x01c8, B:100:0x01d4, B:101:0x0085, B:103:0x009e, B:104:0x00b7, B:106:0x00c7, B:107:0x00d8, B:109:0x00e3, B:110:0x00ed, B:112:0x00f3, B:113:0x00fd, B:115:0x0103, B:116:0x010d, B:118:0x0113, B:119:0x011d), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x039f A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x002c, B:6:0x006d, B:7:0x0123, B:9:0x012e, B:10:0x01e3, B:12:0x0201, B:13:0x021d, B:15:0x0230, B:16:0x0248, B:18:0x0258, B:19:0x02b3, B:21:0x02c6, B:23:0x032b, B:25:0x0341, B:26:0x0359, B:28:0x036a, B:29:0x037d, B:31:0x038d, B:33:0x03f4, B:38:0x039f, B:40:0x03a7, B:41:0x03b1, B:43:0x03b7, B:44:0x03c1, B:46:0x03c7, B:47:0x03d1, B:49:0x03d7, B:50:0x03e7, B:52:0x02d8, B:54:0x02e2, B:55:0x02ec, B:57:0x02f2, B:58:0x02fc, B:60:0x0302, B:61:0x030c, B:63:0x0312, B:64:0x0320, B:65:0x0268, B:67:0x0274, B:68:0x027e, B:70:0x0284, B:71:0x028e, B:73:0x0294, B:74:0x029e, B:76:0x02a4, B:77:0x02ae, B:80:0x0143, B:82:0x015c, B:83:0x016e, B:85:0x017e, B:88:0x018e, B:90:0x0198, B:91:0x01a2, B:93:0x01a8, B:94:0x01b2, B:96:0x01b8, B:97:0x01c2, B:99:0x01c8, B:100:0x01d4, B:101:0x0085, B:103:0x009e, B:104:0x00b7, B:106:0x00c7, B:107:0x00d8, B:109:0x00e3, B:110:0x00ed, B:112:0x00f3, B:113:0x00fd, B:115:0x0103, B:116:0x010d, B:118:0x0113, B:119:0x011d), top: B:2:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0357  */
    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C12672q11 mo438a() {
        /*
            Method dump skipped, instructions count: 1027
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12480or2.mo438a():q11");
    }

    /* renamed from: e */
    public final C0612JI m33093e() {
        C0612JI c0612ji = this.f54328d;
        if (c0612ji != null) {
            return c0612ji;
        }
        AbstractC10379bz0.m10851d0("connectionHelper");
        throw null;
    }

    /* renamed from: f */
    public final Ow2 m33094f() {
        Ow2 ow2 = this.f54327c;
        if (ow2 != null) {
            return ow2;
        }
        AbstractC10379bz0.m10851d0("customTabsResolver");
        throw null;
    }
}
