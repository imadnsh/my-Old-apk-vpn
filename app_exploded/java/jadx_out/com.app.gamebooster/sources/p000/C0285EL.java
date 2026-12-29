package p000;

import java.io.Serializable;
import kotlin.jvm.functions.Function1;

/* renamed from: EL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0285EL extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f3296i;

    /* renamed from: j */
    public final /* synthetic */ int f3297j;

    /* renamed from: k */
    public final /* synthetic */ Object f3298k;

    /* renamed from: l */
    public final /* synthetic */ Object f3299l;

    /* renamed from: m */
    public final /* synthetic */ Object f3300m;

    /* renamed from: n */
    public final /* synthetic */ Serializable f3301n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0285EL(C11612jb0 c11612jb0, C11612jb0 c11612jb02, Object obj, int i, C1991c3 c1991c3, int i2) {
        super(1);
        this.f3296i = i2;
        this.f3298k = c11612jb0;
        this.f3299l = c11612jb02;
        this.f3300m = obj;
        this.f3297j = i;
        this.f3301n = c1991c3;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object m7484S;
        C13862xK0 c13862xK0;
        int i = this.f3296i;
        Serializable serializable = this.f3301n;
        int i2 = this.f3297j;
        Object obj2 = this.f3300m;
        Object obj3 = this.f3299l;
        Object obj4 = this.f3298k;
        switch (i) {
            case 0:
                YP1 yp1 = (YP1) obj;
                HK0 hk0 = (HK0) obj4;
                if (hk0.f5634d.f61775b.m4510h() == i2 || ((c13862xK0 = (C13862xK0) AbstractC8207tz.m34806b1(hk0.m3057g().f59658m)) != null && c13862xK0.f60279a == i2)) {
                    InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) obj3;
                    float f = AbstractC0892NL.f10069a;
                    m7484S = Uv2.m7484S(new C6619gI((String) obj2, new C0761LL(hk0, interfaceC1218SG, 1)), new C6619gI((String) serializable, new C0761LL(hk0, interfaceC1218SG, 0)));
                } else {
                    m7484S = C12994s00.f56619a;
                }
                InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
                XP1 xp1 = JP1.f7128x;
                InterfaceC12711qF0 interfaceC12711qF0 = WP1.f16935a[29];
                yp1.mo100a(xp1, m7484S);
                return Ti2.f14964a;
            case 1:
                InterfaceC8527yn interfaceC8527yn = (InterfaceC8527yn) obj;
                C11612jb0 c11612jb0 = (C11612jb0) obj3;
                if (((C11612jb0) obj4) != ((C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner()).m7678f()) {
                    return Boolean.TRUE;
                }
                boolean m34701V = AbstractC13263th0.m34701V(c11612jb0, (C11612jb0) obj2, i2, (C1991c3) serializable);
                Boolean valueOf = Boolean.valueOf(m34701V);
                if (m34701V || !interfaceC8527yn.mo34640a()) {
                    return valueOf;
                }
                return null;
            default:
                InterfaceC8527yn interfaceC8527yn2 = (InterfaceC8527yn) obj;
                C11612jb0 c11612jb02 = (C11612jb0) obj3;
                if (((C11612jb0) obj4) != ((C9786Va0) IK1.m3495t0(c11612jb02).getFocusOwner()).m7678f()) {
                    return Boolean.TRUE;
                }
                boolean m8407N = Y51.m8407N(i2, (C1991c3) serializable, c11612jb02, (C11403iE1) obj2);
                Boolean valueOf2 = Boolean.valueOf(m8407N);
                if (m8407N || !interfaceC8527yn2.mo34640a()) {
                    return valueOf2;
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0285EL(HK0 hk0, int i, InterfaceC1218SG interfaceC1218SG, String str, String str2) {
        super(1);
        this.f3296i = 0;
        this.f3298k = hk0;
        this.f3297j = i;
        this.f3299l = interfaceC1218SG;
        this.f3300m = str;
        this.f3301n = str2;
    }
}
