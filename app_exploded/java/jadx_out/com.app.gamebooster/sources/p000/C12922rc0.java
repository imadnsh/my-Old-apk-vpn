package p000;

import android.net.Uri;

/* renamed from: rc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12922rc0 {

    /* renamed from: a */
    public final Uri f56248a;

    /* renamed from: b */
    public final int f56249b;

    /* renamed from: c */
    public final int f56250c;

    /* renamed from: d */
    public final boolean f56251d;

    /* renamed from: e */
    public final String f56252e;

    /* renamed from: f */
    public final int f56253f;

    public C12922rc0(Uri uri, int i, int i2, boolean z, int i3) {
        uri.getClass();
        this.f56248a = uri;
        this.f56249b = i;
        this.f56250c = i2;
        this.f56251d = z;
        this.f56252e = null;
        this.f56253f = i3;
    }

    public C12922rc0(String str, String str2) {
        this.f56248a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f56249b = 0;
        this.f56250c = 400;
        this.f56251d = false;
        this.f56252e = str2;
        this.f56253f = 0;
    }
}
