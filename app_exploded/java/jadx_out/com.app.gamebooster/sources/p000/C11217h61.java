package p000;

import android.os.Build;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.securestore.SecureStoreOptions;
import expo.modules.splashscreen.SplashScreenOptions;
import expo.modules.webbrowser.OpenBrowserOptions;

/* renamed from: h61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11217h61 implements InterfaceC13254te0 {

    /* renamed from: b */
    public static final C11217h61 f46042b = new C11217h61(0);

    /* renamed from: c */
    public static final C11217h61 f46043c = new C11217h61(1);

    /* renamed from: d */
    public static final C11217h61 f46044d = new C11217h61(2);

    /* renamed from: e */
    public static final C11217h61 f46045e = new C11217h61(3);

    /* renamed from: f */
    public static final C11217h61 f46046f = new C11217h61(4);

    /* renamed from: g */
    public static final C11217h61 f46047g = new C11217h61(5);

    /* renamed from: h */
    public static final C11217h61 f46048h = new C11217h61(6);

    /* renamed from: i */
    public static final C11217h61 f46049i = new C11217h61(7);

    /* renamed from: j */
    public static final C11217h61 f46050j = new C11217h61(8);

    /* renamed from: k */
    public static final C11217h61 f46051k = new C11217h61(9);

    /* renamed from: l */
    public static final C11217h61 f46052l = new C11217h61(10);

    /* renamed from: m */
    public static final C11217h61 f46053m = new C11217h61(11);

    /* renamed from: n */
    public static final C11217h61 f46054n = new C11217h61(12);

    /* renamed from: o */
    public static final C11217h61 f46055o = new C11217h61(13);

    /* renamed from: p */
    public static final C11217h61 f46056p = new C11217h61(14);

    /* renamed from: q */
    public static final C11217h61 f46057q = new C11217h61(15);

    /* renamed from: r */
    public static final C11217h61 f46058r = new C11217h61(16);

    /* renamed from: s */
    public static final C11217h61 f46059s = new C11217h61(17);

    /* renamed from: t */
    public static final C11217h61 f46060t = new C11217h61(18);

    /* renamed from: u */
    public static final C11217h61 f46061u = new C11217h61(19);

    /* renamed from: v */
    public static final C11217h61 f46062v = new C11217h61(20);

    /* renamed from: w */
    public static final C11217h61 f46063w = new C11217h61(21);

    /* renamed from: x */
    public static final C11217h61 f46064x = new C11217h61(22);

    /* renamed from: y */
    public static final C11217h61 f46065y = new C11217h61(23);

    /* renamed from: a */
    public final /* synthetic */ int f46066a;

    public /* synthetic */ C11217h61(int i) {
        this.f46066a = i;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f46066a) {
            case 0:
                return IF1.m3439d(String.class);
            case 1:
                return IF1.m3439d(String.class);
            case 2:
                return IF1.m3439d(ReadableArray.class);
            case 3:
                return IF1.m3439d(String.class);
            case 4:
                return IF1.m3439d(String.class);
            case 5:
                return IF1.m3439d(SecureStoreOptions.class);
            case 6:
                return IF1.m3437b(String.class);
            case 7:
                return IF1.m3437b(String.class);
            case 8:
                return IF1.m3439d(SecureStoreOptions.class);
            case 9:
                return IF1.m3439d(String.class);
            case 10:
                return IF1.m3439d(SecureStoreOptions.class);
            case 11:
                return IF1.m3437b(String.class);
            case 12:
                return IF1.m3437b(String.class);
            case 13:
                return IF1.m3439d(SecureStoreOptions.class);
            case 14:
                return IF1.m3439d(String.class);
            case 15:
                return IF1.m3439d(SecureStoreOptions.class);
            case 16:
                return IF1.m3439d(SplashScreenOptions.class);
            case 17:
                return IF1.m3439d(InterfaceC11830kt1.class);
            case 18:
                return IF1.m3439d(String.class);
            case 19:
                return IF1.m3439d(OpenBrowserOptions.class);
            case 20:
                return IF1.m3437b(String.class);
            case 21:
                return IF1.m3437b(String.class);
            case 22:
                return IF1.m3439d(String.class);
            case 23:
                return IF1.m3437b(String.class);
            case 24:
                String[] strArr = Build.SUPPORTED_ABIS;
                if (strArr != null) {
                    if (!(strArr.length == 0)) {
                        return strArr;
                    }
                }
                return null;
            case 25:
                return Build.VERSION.RELEASE;
            case 26:
                return Build.DISPLAY;
            case 27:
                return Build.ID;
            case 28:
                return Build.FINGERPRINT;
            default:
                return Integer.valueOf(Build.VERSION.SDK_INT);
        }
    }
}
