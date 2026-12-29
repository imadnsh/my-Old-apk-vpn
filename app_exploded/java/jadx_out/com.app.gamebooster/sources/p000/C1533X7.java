package p000;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* renamed from: X7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1533X7 {

    /* renamed from: a */
    public final C12104mc0 f17414a;

    /* renamed from: b */
    public final C12432oc0 f17415b;

    /* renamed from: c */
    public boolean f17416c;

    /* renamed from: d */
    public Typeface f17417d = m8132a(null);

    /* renamed from: e */
    public final AssetManager f17418e;

    /* renamed from: f */
    public final String f17419f;

    public C1533X7(AssetManager assetManager, String str, C12432oc0 c12432oc0, C12104mc0 c12104mc0) {
        this.f17414a = c12104mc0;
        this.f17415b = c12432oc0;
        this.f17418e = assetManager;
        this.f17419f = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Typeface m8132a(android.content.Context r12) {
        /*
            r11 = this;
            mc0 r0 = r11.f17414a
            java.util.ArrayList r0 = r0.f52605a
            if (r12 != 0) goto L8
            r12 = 0
            return r12
        L8:
            android.graphics.Typeface$Builder r1 = new android.graphics.Typeface$Builder
            android.content.res.AssetManager r2 = r11.f17418e
            java.lang.String r3 = r11.f17419f
            r1.<init>(r2, r3)
            p000.AbstractC12586pY0.m33273a(r12)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            r4 = 0
            if (r2 < r3) goto L3a
            android.content.res.Resources r2 = r12.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            int r2 = p000.AbstractC6740i8.m30226a(r2)
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r3) goto L2d
            goto L3a
        L2d:
            android.content.res.Resources r12 = r12.getResources()
            android.content.res.Configuration r12 = r12.getConfiguration()
            int r12 = p000.AbstractC6740i8.m30226a(r12)
            goto L3b
        L3a:
            r12 = r4
        L3b:
            if (r12 != 0) goto L63
            int r12 = r0.size()
            android.graphics.fonts.FontVariationAxis[] r2 = new android.graphics.fonts.FontVariationAxis[r12]
        L43:
            if (r4 >= r12) goto Leb
            android.graphics.fonts.FontVariationAxis r3 = new android.graphics.fonts.FontVariationAxis
            java.lang.Object r5 = r0.get(r4)
            jc0 r5 = (p000.InterfaceC11615jc0) r5
            java.lang.String r5 = r5.mo31636b()
            java.lang.Object r6 = r0.get(r4)
            jc0 r6 = (p000.InterfaceC11615jc0) r6
            float r6 = r6.mo31635a()
            r3.<init>(r5, r6)
            r2[r4] = r3
            int r4 = r4 + 1
            goto L43
        L63:
            int r2 = r0.size()
            r3 = r4
        L68:
            java.lang.String r5 = "wght"
            if (r3 >= r2) goto L84
            java.lang.Object r6 = r0.get(r3)
            jc0 r6 = (p000.InterfaceC11615jc0) r6
            java.lang.String r6 = r6.mo31636b()
            boolean r6 = p000.AbstractC10379bz0.m10859k(r6, r5)
            if (r6 == 0) goto L81
            int r2 = r0.size()
            goto L8a
        L81:
            int r3 = r3 + 1
            goto L68
        L84:
            int r2 = r0.size()
            int r2 = r2 + 1
        L8a:
            android.graphics.fonts.FontVariationAxis[] r3 = new android.graphics.fonts.FontVariationAxis[r2]
        L8c:
            if (r4 >= r2) goto Lea
            int r6 = r0.size()
            r7 = 1148846080(0x447a0000, float:1000.0)
            r8 = 1065353216(0x3f800000, float:1.0)
            if (r4 != r6) goto La6
            android.graphics.fonts.FontVariationAxis r6 = new android.graphics.fonts.FontVariationAxis
            r9 = 1137180672(0x43c80000, float:400.0)
            float r10 = (float) r12
            float r10 = r10 + r9
            float r7 = p000.C10987fk0.m29585q(r10, r8, r7)
            r6.<init>(r5, r7)
            goto Le5
        La6:
            java.lang.Object r6 = r0.get(r4)
            jc0 r6 = (p000.InterfaceC11615jc0) r6
            java.lang.String r6 = r6.mo31636b()
            boolean r6 = p000.AbstractC10379bz0.m10859k(r6, r5)
            if (r6 == 0) goto Lcc
            android.graphics.fonts.FontVariationAxis r6 = new android.graphics.fonts.FontVariationAxis
            java.lang.Object r9 = r0.get(r4)
            jc0 r9 = (p000.InterfaceC11615jc0) r9
            float r9 = r9.mo31635a()
            float r10 = (float) r12
            float r9 = r9 + r10
            float r7 = p000.C10987fk0.m29585q(r9, r8, r7)
            r6.<init>(r5, r7)
            goto Le5
        Lcc:
            android.graphics.fonts.FontVariationAxis r6 = new android.graphics.fonts.FontVariationAxis
            java.lang.Object r7 = r0.get(r4)
            jc0 r7 = (p000.InterfaceC11615jc0) r7
            java.lang.String r7 = r7.mo31636b()
            java.lang.Object r8 = r0.get(r4)
            jc0 r8 = (p000.InterfaceC11615jc0) r8
            float r8 = r8.mo31635a()
            r6.<init>(r7, r8)
        Le5:
            r3[r4] = r6
            int r4 = r4 + 1
            goto L8c
        Lea:
            r2 = r3
        Leb:
            android.graphics.Typeface$Builder r12 = r1.setFontVariationSettings(r2)
            android.graphics.Typeface r12 = r12.build()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1533X7.m8132a(android.content.Context):android.graphics.Typeface");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1533X7)) {
            return false;
        }
        C1533X7 c1533x7 = (C1533X7) obj;
        return AbstractC10379bz0.m10859k(this.f17419f, c1533x7.f17419f) && AbstractC10379bz0.m10859k(this.f17414a, c1533x7.f17414a);
    }

    public final int hashCode() {
        return this.f17414a.f52605a.hashCode() + (this.f17419f.hashCode() * 31);
    }

    public final String toString() {
        return "Font(assetManager, path=" + this.f17419f + ", weight=" + this.f17415b + ", style=" + ((Object) ReactProgressBarViewManager.DEFAULT_STYLE) + ')';
    }
}
