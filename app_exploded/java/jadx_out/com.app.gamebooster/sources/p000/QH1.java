package p000;

import android.content.Context;
import android.net.Uri;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QH1 implements NH1 {

    /* renamed from: b */
    public static final C14075yg1 f12384b = new C14075yg1("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, C14075yg1.f61328e);

    /* renamed from: a */
    public final Context f12385a;

    public QH1(Context context) {
        this.f12385a = context.getApplicationContext();
    }

    @Override // p000.NH1
    /* renamed from: a */
    public final boolean mo225a(Object obj, C8721Bg1 c8721Bg1) {
        String scheme = ((Uri) obj).getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    @Override // p000.NH1
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ JH1 mo226b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        return m5999c((Uri) obj, c8721Bg1);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.JH1 m5999c(android.net.Uri r9, p000.C8721Bg1 r10) {
        /*
            r8 = this;
            java.lang.String r0 = r9.getAuthority()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto Lcd
            android.content.Context r1 = r8.f12385a
            java.lang.String r2 = r1.getPackageName()
            boolean r2 = r0.equals(r2)
            r3 = 0
            if (r2 == 0) goto L19
        L17:
            r2 = r1
            goto L2a
        L19:
            android.content.Context r2 = r1.createPackageContext(r0, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1e
            goto L2a
        L1e:
            r2 = move-exception
            java.lang.String r4 = r1.getPackageName()
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto Lc1
            goto L17
        L2a:
            java.util.List r4 = r9.getPathSegments()
            int r5 = r4.size()
            r6 = 2
            r7 = 1
            if (r5 != r6) goto L6d
            java.util.List r4 = r9.getPathSegments()
            java.lang.String r5 = r9.getAuthority()
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r4.get(r7)
            java.lang.String r4 = (java.lang.String) r4
            android.content.res.Resources r6 = r2.getResources()
            int r5 = r6.getIdentifier(r4, r3, r5)
            if (r5 != 0) goto L5e
            android.content.res.Resources r5 = android.content.res.Resources.getSystem()
            java.lang.String r6 = "android"
            int r5 = r5.getIdentifier(r4, r3, r6)
        L5e:
            if (r5 == 0) goto L61
            goto L83
        L61:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed to find resource id for: "
            java.lang.String r9 = p000.AbstractC9327Mm1.m4807n(r9, r0)
            r10.<init>(r9)
            throw r10
        L6d:
            int r4 = r4.size()
            java.lang.String r5 = "Unrecognized Uri format: "
            if (r4 != r7) goto Lb7
            java.util.List r4 = r9.getPathSegments()
            java.lang.Object r3 = r4.get(r3)     // Catch: java.lang.NumberFormatException -> Lac
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.NumberFormatException -> Lac
            int r5 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> Lac
        L83:
            java.lang.String r9 = r1.getPackageName()
            boolean r9 = r0.equals(r9)
            r0 = 0
            if (r9 == 0) goto L97
            yg1 r9 = p000.QH1.f12384b
            java.lang.Object r9 = r10.m711a(r9)
            android.content.res.Resources$Theme r9 = (android.content.res.Resources.Theme) r9
            goto L98
        L97:
            r9 = r0
        L98:
            if (r9 != 0) goto L9f
            android.graphics.drawable.Drawable r9 = p000.AbstractC9028Gz0.m2855M(r1, r2, r5, r0)
            goto La3
        L9f:
            android.graphics.drawable.Drawable r9 = p000.AbstractC9028Gz0.m2855M(r1, r1, r5, r9)
        La3:
            if (r9 == 0) goto Lab
            ug0 r0 = new ug0
            r10 = 1
            r0.<init>(r10, r9)
        Lab:
            return r0
        Lac:
            r10 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r9 = p000.AbstractC9327Mm1.m4807n(r9, r5)
            r0.<init>(r9, r10)
            throw r0
        Lb7:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = p000.AbstractC9327Mm1.m4807n(r9, r5)
            r10.<init>(r9)
            throw r10
        Lc1:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed to obtain context or unrecognized Uri format for: "
            java.lang.String r9 = p000.AbstractC9327Mm1.m4807n(r9, r0)
            r10.<init>(r9, r2)
            throw r10
        Lcd:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Package name for "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = " is null or empty"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.QH1.m5999c(android.net.Uri, Bg1):JH1");
    }
}
