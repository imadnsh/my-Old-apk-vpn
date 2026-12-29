package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: yb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14061yb2 extends EI0 implements Function2 {

    /* renamed from: j */
    public static final C14061yb2 f61289j;

    /* renamed from: k */
    public static final C14061yb2 f61290k;

    /* renamed from: l */
    public static final C14061yb2 f61291l;

    /* renamed from: m */
    public static final C14061yb2 f61292m;

    /* renamed from: n */
    public static final C14061yb2 f61293n;

    /* renamed from: i */
    public final /* synthetic */ int f61294i;

    static {
        int i = 2;
        f61289j = new C14061yb2(i, 0);
        f61290k = new C14061yb2(i, 1);
        f61291l = new C14061yb2(i, 2);
        f61292m = new C14061yb2(i, 3);
        f61293n = new C14061yb2(i, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14061yb2(int i) {
        super(2);
        this.f61294i = 5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f61294i) {
            case 0:
                C14223zb2 c14223zb2 = (C14223zb2) obj2;
                return Uv2.m7484S(Integer.valueOf(c14223zb2.mo2099h()), Integer.valueOf(c14223zb2.f61898e.m4510h()), Boolean.valueOf(c14223zb2.f61894a));
            case 1:
                InterfaceC10815eh0 interfaceC10815eh0 = (InterfaceC10815eh0) obj2;
                return interfaceC10815eh0 instanceof C1005P3 ? interfaceC10815eh0 : obj;
            case 2:
                return obj;
            case 3:
                InterfaceC10815eh0 interfaceC10815eh02 = (InterfaceC10815eh0) obj2;
                return interfaceC10815eh02 instanceof Xs2 ? interfaceC10815eh02 : obj;
            case 4:
                InterfaceC10815eh0 interfaceC10815eh03 = (InterfaceC10815eh0) obj2;
                return interfaceC10815eh03 instanceof C9752Uj0 ? interfaceC10815eh03 : obj;
            default:
                ((Number) obj2).intValue();
                AbstractC0677K8.m4028h((InterfaceC1537XB) obj, 1);
                return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C14061yb2(int i, int i2) {
        super(i);
        this.f61294i = i2;
    }
}
