package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: w10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13649w10 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f59467a;

    /* renamed from: b */
    public final /* synthetic */ C13812x10 f59468b;

    public /* synthetic */ C13649w10(C13812x10 c13812x10, int i) {
        this.f59467a = i;
        this.f59468b = c13812x10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f59467a) {
            case 0:
                C12352o41 c12352o41 = (C12352o41) obj;
                if (c12352o41 != null) {
                    C13812x10 c13812x10 = this.f59468b;
                    return c13812x10.m35585j(c12352o41, c13812x10.m35584i().mo1497c(c12352o41, T81.f14496f));
                }
                C13812x10.m35583h(8);
                throw null;
            default:
                C12352o41 c12352o412 = (C12352o41) obj;
                if (c12352o412 != null) {
                    C13812x10 c13812x102 = this.f59468b;
                    return c13812x102.m35585j(c12352o412, c13812x102.m35584i().mo1496b(c12352o412, T81.f14496f));
                }
                C13812x10.m35583h(4);
                throw null;
        }
    }
}
