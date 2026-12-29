package p000;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;

/* renamed from: xi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8454xi extends GQ0 {

    /* renamed from: e */
    public final /* synthetic */ int f60521e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8454xi(ContentResolver contentResolver, Uri uri, boolean z, int i) {
        super(contentResolver, uri, z);
        this.f60521e = i;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: a */
    public final Class mo2370a() {
        switch (this.f60521e) {
            case 0:
                return AssetFileDescriptor.class;
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // p000.GQ0
    /* renamed from: c */
    public final void mo2597c(Object obj) {
        switch (this.f60521e) {
            case 0:
                ((AssetFileDescriptor) obj).close();
                break;
            default:
                ((ParcelFileDescriptor) obj).close();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    @Override // p000.GQ0
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo2598f(android.content.ContentResolver r3, android.net.Uri r4) {
        /*
            r2 = this;
            int r3 = r2.f60521e
            switch(r3) {
                case 0: goto L3d;
                default: goto L5;
            }
        L5:
            boolean r3 = r2.f4969a
            android.content.ContentResolver r0 = r2.f4971c
            if (r3 == 0) goto L24
            boolean r3 = p000.AbstractC10216az0.m10527w(r4)
            if (r3 == 0) goto L24
            int r3 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r3 < r1) goto L24
            int r3 = p000.AbstractC1204S2.m6577a()
            r1 = 17
            if (r3 < r1) goto L24
            android.content.res.AssetFileDescriptor r3 = p000.JY0.m3823c(r0, r4)
            goto L2a
        L24:
            java.lang.String r3 = "r"
            android.content.res.AssetFileDescriptor r3 = r0.openAssetFileDescriptor(r4, r3)
        L2a:
            if (r3 == 0) goto L31
            android.os.ParcelFileDescriptor r3 = r3.getParcelFileDescriptor()
            return r3
        L31:
            java.io.FileNotFoundException r3 = new java.io.FileNotFoundException
            java.lang.String r0 = "FileDescriptor is null for: "
            java.lang.String r4 = p000.AbstractC9327Mm1.m4807n(r4, r0)
            r3.<init>(r4)
            throw r3
        L3d:
            boolean r3 = r2.f4969a
            android.content.ContentResolver r0 = r2.f4971c
            if (r3 == 0) goto L5c
            boolean r3 = p000.AbstractC10216az0.m10527w(r4)
            if (r3 == 0) goto L5c
            int r3 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r3 < r1) goto L5c
            int r3 = p000.AbstractC1204S2.m6577a()
            r1 = 17
            if (r3 < r1) goto L5c
            android.content.res.AssetFileDescriptor r3 = p000.JY0.m3823c(r0, r4)
            goto L62
        L5c:
            java.lang.String r3 = "r"
            android.content.res.AssetFileDescriptor r3 = r0.openAssetFileDescriptor(r4, r3)
        L62:
            if (r3 == 0) goto L65
            return r3
        L65:
            java.io.FileNotFoundException r3 = new java.io.FileNotFoundException
            java.lang.String r0 = "FileDescriptor is null for: "
            java.lang.String r4 = p000.AbstractC9327Mm1.m4807n(r4, r0)
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8454xi.mo2598f(android.content.ContentResolver, android.net.Uri):java.lang.Object");
    }
}
