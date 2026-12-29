package p000;

import android.net.Uri;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;

/* renamed from: ke0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11784ke0 extends AbstractC13520vC1 {

    /* renamed from: A */
    public final Object f51038A;

    /* renamed from: B */
    public Uri f51039B;

    /* renamed from: C */
    public ReadableMap f51040C;

    /* renamed from: E */
    public String f51042E;

    /* renamed from: G */
    public int f51044G;

    /* renamed from: z */
    public final AbstractC8541z0 f51045z;

    /* renamed from: D */
    public float f51041D = Float.NaN;

    /* renamed from: F */
    public float f51043F = Float.NaN;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public C11784ke0(AbstractC8541z0 abstractC8541z0, Object obj) {
        this.f51045z = abstractC8541z0;
        this.f51038A = obj;
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: e */
    public final boolean mo7869e() {
        return true;
    }

    @InterfaceC13680wB1(name = "headers")
    public final void setHeaders(ReadableMap readableMap) {
        this.f51040C = readableMap;
    }

    @Override // p000.YJ0
    public final void setHeight(Dynamic dynamic) {
        AbstractC10379bz0.m10865q(dynamic, "newHeight");
        if (dynamic.getType() == ReadableType.Number) {
            this.f51043F = (float) dynamic.asDouble();
        } else {
            AbstractC13498v50.m35073s("ReactNative", "Inline images must not have percentage based height");
            this.f51043F = Float.NaN;
        }
    }

    @InterfaceC13680wB1(name = "resizeMode")
    public final void setResizeMode(String str) {
        this.f51042E = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
    
        if (r1.getScheme() == null) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    @p000.InterfaceC13680wB1(name = "src")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setSource(com.facebook.react.bridge.ReadableArray r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L28
            int r1 = r5.size()
            if (r1 == 0) goto L28
            r1 = 0
            com.facebook.react.bridge.ReadableType r2 = r5.getType(r1)
            com.facebook.react.bridge.ReadableType r3 = com.facebook.react.bridge.ReadableType.Map
            if (r2 == r3) goto L13
            goto L28
        L13:
            com.facebook.react.bridge.ReadableMap r5 = r5.getMap(r1)
            if (r5 == 0) goto L20
            java.lang.String r1 = "uri"
            java.lang.String r5 = r5.getString(r1)
            goto L29
        L20:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            r5.<init>(r0)
            throw r5
        L28:
            r5 = r0
        L29:
            if (r5 == 0) goto L85
            android.net.Uri r1 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L35
            java.lang.String r2 = r1.getScheme()     // Catch: java.lang.Exception -> L36
            if (r2 != 0) goto L36
        L35:
            r1 = r0
        L36:
            if (r1 != 0) goto L84
            S92 r1 = r4.f44796d
            p000.R81.m6236m(r1)
            int r2 = r5.length()
            if (r2 != 0) goto L44
            goto L85
        L44:
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r2 = "getDefault(...)"
            p000.AbstractC10379bz0.m10864p(r0, r2)
            java.lang.String r5 = r5.toLowerCase(r0)
            java.lang.String r0 = "toLowerCase(...)"
            p000.AbstractC10379bz0.m10864p(r5, r0)
            java.lang.String r0 = "-"
            java.lang.String r2 = "_"
            java.lang.String r5 = p000.E12.m1732s0(r5, r0, r2)
            android.content.res.Resources r0 = r1.getResources()
            java.lang.String r2 = "drawable"
            java.lang.String r1 = r1.getPackageName()
            int r5 = r0.getIdentifier(r5, r2, r1)
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            java.lang.String r1 = "res"
            android.net.Uri$Builder r0 = r0.scheme(r1)
            java.lang.String r5 = java.lang.String.valueOf(r5)
            android.net.Uri$Builder r5 = r0.path(r5)
            android.net.Uri r0 = r5.build()
            goto L85
        L84:
            r0 = r1
        L85:
            android.net.Uri r5 = r4.f51039B
            boolean r5 = p000.AbstractC10379bz0.m10859k(r0, r5)
            if (r5 != 0) goto L90
            r4.mo1843t()
        L90:
            r4.f51039B = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11784ke0.setSource(com.facebook.react.bridge.ReadableArray):void");
    }

    @InterfaceC13680wB1(customType = "Color", name = "tintColor")
    public final void setTintColor(int i) {
        this.f51044G = i;
    }

    @Override // p000.YJ0
    public final void setWidth(Dynamic dynamic) {
        AbstractC10379bz0.m10865q(dynamic, "newWidth");
        if (dynamic.getType() == ReadableType.Number) {
            this.f51041D = (float) dynamic.asDouble();
        } else {
            AbstractC13498v50.m35073s("ReactNative", "Inline images must not have percentage based width");
            this.f51041D = Float.NaN;
        }
    }
}
