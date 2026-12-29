package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: gT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC11107gT1 {

    /* renamed from: a */
    public static final D02 f45614a = new D02(C11972lm1.f51802o);

    /* renamed from: a */
    public static final AS1 m29776a(InterfaceC1537XB interfaceC1537XB, int i) {
        C10944fT1 c10944fT1 = (C10944fT1) ((C6548fC) interfaceC1537XB).m29357j(f45614a);
        switch (AbstractC0804Lz.m4582A(i)) {
            case 0:
                return c10944fT1.f44993e;
            case 1:
                return m29777b(c10944fT1.f44993e);
            case 2:
                return c10944fT1.f44989a;
            case 3:
                return m29777b(c10944fT1.f44989a);
            case 4:
                return TJ1.f14627a;
            case 5:
                return c10944fT1.f44992d;
            case 6:
                SJ1 sj1 = c10944fT1.f44992d;
                float f = (float) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                return SJ1.m6677a(sj1, new C0498HV(f), null, null, new C0498HV(f), 6);
            case 7:
                return m29777b(c10944fT1.f44992d);
            case 8:
                return c10944fT1.f44991c;
            case 9:
                return AbstractC6490eM.f44028d;
            case 10:
                return c10944fT1.f44990b;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: b */
    public static final SJ1 m29777b(SJ1 sj1) {
        float f = (float) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        return SJ1.m6677a(sj1, null, null, new C0498HV(f), new C0498HV(f), 3);
    }
}
