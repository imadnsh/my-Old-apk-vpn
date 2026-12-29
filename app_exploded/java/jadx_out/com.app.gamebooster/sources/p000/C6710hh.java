package p000;

import com.facebook.react.bridge.ReadableArray;
import expo.modules.clipboard.GetImageOptions;
import expo.modules.clipboard.GetStringOptions;
import expo.modules.clipboard.SetStringOptions;
import expo.modules.crypto.DigestAlgorithm;
import expo.modules.crypto.DigestOptions;
import java.util.ServiceLoader;

/* renamed from: hh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6710hh implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f46500a;

    /* renamed from: b */
    public static final C6710hh f46475b = new C6710hh(0);

    /* renamed from: c */
    public static final C6710hh f46476c = new C6710hh(1);

    /* renamed from: d */
    public static final C6710hh f46477d = new C6710hh(2);

    /* renamed from: e */
    public static final C6710hh f46478e = new C6710hh(3);

    /* renamed from: f */
    public static final C6710hh f46479f = new C6710hh(4);

    /* renamed from: g */
    public static final C6710hh f46480g = new C6710hh(5);

    /* renamed from: h */
    public static final C6710hh f46481h = new C6710hh(6);

    /* renamed from: i */
    public static final C6710hh f46482i = new C6710hh(7);

    /* renamed from: j */
    public static final C6710hh f46483j = new C6710hh(8);

    /* renamed from: k */
    public static final C6710hh f46484k = new C6710hh(9);

    /* renamed from: l */
    public static final C6710hh f46485l = new C6710hh(10);

    /* renamed from: m */
    public static final C6710hh f46486m = new C6710hh(11);

    /* renamed from: n */
    public static final C6710hh f46487n = new C6710hh(12);

    /* renamed from: o */
    public static final C6710hh f46488o = new C6710hh(13);

    /* renamed from: p */
    public static final C6710hh f46489p = new C6710hh(14);

    /* renamed from: q */
    public static final C6710hh f46490q = new C6710hh(15);

    /* renamed from: r */
    public static final C6710hh f46491r = new C6710hh(16);

    /* renamed from: s */
    public static final C6710hh f46492s = new C6710hh(17);

    /* renamed from: t */
    public static final C6710hh f46493t = new C6710hh(18);

    /* renamed from: u */
    public static final C6710hh f46494u = new C6710hh(19);

    /* renamed from: v */
    public static final C6710hh f46495v = new C6710hh(20);

    /* renamed from: w */
    public static final C6710hh f46496w = new C6710hh(21);

    /* renamed from: x */
    public static final C6710hh f46497x = new C6710hh(22);

    /* renamed from: y */
    public static final C6710hh f46498y = new C6710hh(23);

    /* renamed from: z */
    public static final C6710hh f46499z = new C6710hh(24);

    /* renamed from: A */
    public static final C6710hh f46470A = new C6710hh(25);

    /* renamed from: B */
    public static final C6710hh f46471B = new C6710hh(26);

    /* renamed from: C */
    public static final C6710hh f46472C = new C6710hh(27);

    /* renamed from: D */
    public static final C6710hh f46473D = new C6710hh(28);

    /* renamed from: E */
    public static final C6710hh f46474E = new C6710hh(29);

    public /* synthetic */ C6710hh(int i) {
        this.f46500a = i;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int i = this.f46500a;
        Class cls = Integer.TYPE;
        switch (i) {
            case 0:
                return IF1.m3439d(InterfaceC11830kt1.class);
            case 1:
                return new C8604zz(AbstractC14007yB2.m36028e(1308617531));
            case 2:
                C8394wr c8394wr = C8394wr.f59992a;
                ServiceLoader load = ServiceLoader.load(InterfaceC8463xr.class, InterfaceC8463xr.class.getClassLoader());
                AbstractC10379bz0.m10862n(load);
                InterfaceC8463xr interfaceC8463xr = (InterfaceC8463xr) AbstractC8207tz.m34796R0(load);
                if (interfaceC8463xr != null) {
                    return interfaceC8463xr;
                }
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            case 3:
                return IF1.m3437b(Integer.class);
            case 4:
                return IF1.m3437b(Integer.class);
            case 5:
                return IF1.m3437b(Float.class);
            case 6:
                return IF1.m3437b(String.class);
            case 7:
                return IF1.m3437b(Float.class);
            case 8:
                return IF1.m3437b(ReadableArray.class);
            case 9:
                return IF1.m3439d(String.class);
            case 10:
                return IF1.m3439d(GetStringOptions.class);
            case 11:
                return IF1.m3439d(String.class);
            case 12:
                return IF1.m3439d(SetStringOptions.class);
            case 13:
                return IF1.m3439d(GetImageOptions.class);
            case 14:
                return IF1.m3439d(String.class);
            case 15:
                return IF1.m3439d(String.class);
            case 16:
                return IF1.m3439d(String.class);
            case 17:
                return IF1.m3439d(String.class);
            case 18:
                return IF1.m3439d(String.class);
            case 19:
                return IF1.m3437b(String.class);
            case 20:
                return IF1.m3439d(DigestAlgorithm.class);
            case 21:
                return IF1.m3439d(String.class);
            case 22:
                return IF1.m3439d(DigestOptions.class);
            case 23:
                return IF1.m3439d(cls);
            case 24:
                return IF1.m3439d(Yg2.class);
            case 25:
                return IF1.m3439d(Yg2.class);
            case 26:
                return IF1.m3439d(DigestAlgorithm.class);
            case 27:
                return IF1.m3439d(String.class);
            case 28:
                return IF1.m3439d(DigestOptions.class);
            default:
                return IF1.m3439d(cls);
        }
    }
}
