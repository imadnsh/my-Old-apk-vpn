package p000;

import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* renamed from: Jv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9183Jv1 implements V01 {

    /* renamed from: a */
    public final Context f7515a;

    /* renamed from: b */
    public final V01 f7516b;

    /* renamed from: c */
    public final V01 f7517c;

    /* renamed from: d */
    public final Class f7518d;

    public C9183Jv1(Context context, V01 v01, V01 v012, Class cls) {
        this.f7515a = context.getApplicationContext();
        this.f7516b = v01;
        this.f7517c = v012;
        this.f7518d = cls;
    }

    @Override // p000.V01
    /* renamed from: a */
    public final boolean mo296a(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && AbstractC10216az0.m10527w((Uri) obj);
    }

    @Override // p000.V01
    /* renamed from: b */
    public final U01 mo297b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        Uri uri = (Uri) obj;
        return new U01(new C9685Tc1(uri), new C9129Iv1(this.f7515a, this.f7516b, this.f7517c, uri, i, i2, c8721Bg1, this.f7518d));
    }
}
