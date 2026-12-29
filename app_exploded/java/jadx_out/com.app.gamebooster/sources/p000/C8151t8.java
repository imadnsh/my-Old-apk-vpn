package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: t8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8151t8 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f57572i;

    /* renamed from: j */
    public final /* synthetic */ int f57573j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8151t8(int i, int i2) {
        super(1);
        this.f57572i = i2;
        this.f57573j = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C6551fF c6551fF;
        int i = this.f57572i;
        Ti2 ti2 = Ti2.f14964a;
        int i2 = this.f57573j;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                ((Number) obj).intValue();
                break;
            case 3:
                ((Number) obj).intValue();
                break;
            case 4:
                int i3 = 2;
                if (((C0770LU) ((C7969qc) ((InterfaceC7546kc) obj)).mo8230a()).f8702a == 1) {
                    C7952qL c7952qL = C7952qL.f55466m;
                    C12278nf2 c12278nf2 = AbstractC11527j10.f49708a;
                    long j = 1;
                    C12342o10 m32892a = AbstractC11527j10.m31412h(AbstractC0677K8.m4049x0(400.0f, 1, new C14125yx0((j & 4294967295L) | (j << 32))), c7952qL).m32892a(AbstractC11527j10.m31408d(AbstractC0677K8.m4002A0(100, 100, null, 4), 2));
                    P30 m5518a = AbstractC11527j10.m31409e(AbstractC0677K8.m4002A0(100, 0, null, 6), 2).m5518a(AbstractC11527j10.m31413i(new C8151t8(i2, i3)));
                    int i4 = AbstractC6575fc.f45070b;
                    c6551fF = new C6551fF(m32892a, m5518a);
                } else {
                    C12342o10 m32892a2 = AbstractC11527j10.m31412h(AbstractC0677K8.m4002A0(0, 50, null, 5), new C8151t8(i2, 3)).m32892a(AbstractC11527j10.m31408d(AbstractC0677K8.m4002A0(100, 100, null, 4), 2));
                    P30 m5518a2 = AbstractC11527j10.m31413i(C7952qL.f55467n).m5518a(AbstractC11527j10.m31409e(AbstractC0677K8.m4002A0(100, 0, null, 6), 2));
                    int i5 = AbstractC6575fc.f45070b;
                    c6551fF = new C6551fF(m32892a2, m5518a2);
                }
                c6551fF.f44841d = new BV1(C0039Ab.f318L);
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                float f = i2;
                InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
                XP1 xp1 = UP1.f15428t;
                InterfaceC12711qF0 interfaceC12711qF0 = WP1.f16935a[11];
                ((YP1) obj).mo100a(xp1, Float.valueOf(f));
                break;
            default:
                float f2 = 12 + i2;
                InterfaceC12711qF0[] interfaceC12711qF0Arr2 = WP1.f16935a;
                XP1 xp12 = UP1.f15428t;
                InterfaceC12711qF0 interfaceC12711qF02 = WP1.f16935a[11];
                ((YP1) obj).mo100a(xp12, Float.valueOf(f2));
                break;
        }
        return ti2;
    }
}
