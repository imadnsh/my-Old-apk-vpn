package p000;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Bk2 implements V01 {

    /* renamed from: b */
    public static final Set f1268b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* renamed from: a */
    public final Object f1269a;

    public Bk2(Ak2 ak2) {
        this.f1269a = ak2;
    }

    @Override // p000.V01
    /* renamed from: a */
    public final boolean mo296a(Object obj) {
        return f1268b.contains(((Uri) obj).getScheme());
    }

    @Override // p000.V01
    /* renamed from: b */
    public final U01 mo297b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        InterfaceC8493yJ c8454xi;
        Uri uri = (Uri) obj;
        C9685Tc1 c9685Tc1 = new C9685Tc1(uri);
        Ak2 ak2 = (Ak2) this.f1269a;
        switch (ak2.f487a) {
            case 0:
                c8454xi = new C8454xi(ak2.f488b, uri, ak2.f489c, 0);
                break;
            case 1:
                c8454xi = new C8454xi(ak2.f488b, uri, ak2.f489c, 1);
                break;
            default:
                c8454xi = new C10551d12(ak2.f488b, uri, ak2.f489c);
                break;
        }
        return new U01(c9685Tc1, c8454xi);
    }
}
