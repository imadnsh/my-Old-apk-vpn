package p000;

import android.os.Build;
import android.text.TextUtils;

/* renamed from: ko */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7558ko {

    /* renamed from: c */
    public Object f51145c = null;

    /* renamed from: d */
    public Object f51146d = null;

    /* renamed from: e */
    public Object f51147e = null;

    /* renamed from: f */
    public Object f51148f = null;

    /* renamed from: b */
    public boolean f51144b = true;

    /* renamed from: a */
    public int f51143a = 0;

    /* renamed from: a */
    public boolean m32045a(int i, int i2) {
        X31 x31 = (X31) this.f51146d;
        int i3 = this.f51143a;
        InterfaceC10876f11 interfaceC10876f11 = (InterfaceC10876f11) x31.f17378a[i + i3];
        InterfaceC10876f11 interfaceC10876f112 = (InterfaceC10876f11) ((X31) this.f51147e).f17378a[i3 + i2];
        return AbstractC10379bz0.m10859k(interfaceC10876f11, interfaceC10876f112) || interfaceC10876f11.getClass() == interfaceC10876f112.getClass();
    }

    /* renamed from: b */
    public C7632lo m32046b() {
        if (TextUtils.isEmpty((String) this.f51145c)) {
            throw new IllegalArgumentException("Title must be set and non-empty.");
        }
        if (!FB1.m2164n0(this.f51143a)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            int i = this.f51143a;
            sb.append(i != 15 ? i != 255 ? i != 32768 ? i != 32783 ? i != 33023 ? String.valueOf(i) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG");
            throw new IllegalArgumentException(sb.toString());
        }
        int i2 = this.f51143a;
        boolean m2163m0 = i2 != 0 ? FB1.m2163m0(i2) : false;
        if (TextUtils.isEmpty((String) this.f51148f) && !m2163m0) {
            throw new IllegalArgumentException("Negative text must be set and non-empty.");
        }
        if (TextUtils.isEmpty((String) this.f51148f) || !m2163m0) {
            return new C7632lo((String) this.f51145c, (String) this.f51146d, (String) this.f51147e, this.f51143a, this.f51144b, (String) this.f51148f);
        }
        throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
    }
}
