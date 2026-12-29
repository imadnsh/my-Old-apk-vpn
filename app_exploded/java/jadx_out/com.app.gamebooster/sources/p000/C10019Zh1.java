package p000;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* renamed from: Zh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C10019Zh1 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f19505a;

    /* renamed from: b */
    public final /* synthetic */ Object f19506b;

    /* renamed from: c */
    public final /* synthetic */ Object f19507c;

    /* renamed from: d */
    public final /* synthetic */ Object f19508d;

    /* renamed from: e */
    public final /* synthetic */ Object f19509e;

    /* renamed from: f */
    public final /* synthetic */ Object f19510f;

    /* renamed from: g */
    public final /* synthetic */ Object f19511g;

    public /* synthetic */ C10019Zh1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.f19505a = i;
        this.f19506b = obj;
        this.f19507c = obj2;
        this.f19508d = obj3;
        this.f19509e = obj4;
        this.f19510f = obj5;
        this.f19511g = obj6;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        boolean z;
        switch (this.f19505a) {
            case 0:
                Function2 function2 = (Function2) this.f19506b;
                C11197gz2 c11197gz2 = (C11197gz2) this.f19507c;
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) this.f19508d;
                V31 v31 = (V31) this.f19509e;
                V31 v312 = (V31) this.f19510f;
                V31 v313 = (V31) this.f19511g;
                EnumC10884f40 enumC10884f40 = (EnumC10884f40) v31.getValue();
                int i = enumC10884f40 == null ? -1 : AbstractC11145gi1.f45775a[enumC10884f40.ordinal()];
                if (i != -1) {
                    if (i == 1) {
                        AbstractC13019s81.m34092e(v312, true);
                        v313.setValue(null);
                        function2.invoke(new C9965Yh1(v312, v31, v313, 1), new C11047g40(v312, v313, 1));
                    } else {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c11197gz2.m29964m(new C9049Hi1(false));
                        c11197gz2.m29964m(C14081yi1.f61344a);
                        c11197gz2.m29964m(new C9373Ni1(EnumC9766Uq0.f15764b));
                        v31.setValue(null);
                        AbstractC13019s81.m34092e(v312, false);
                        v313.setValue(null);
                        interfaceC13254te0.invoke();
                    }
                }
                return Ti2.f14964a;
            default:
                C12561pL1 c12561pL1 = (C12561pL1) this.f19506b;
                KL1 kl1 = (KL1) this.f19507c;
                InterfaceC13213tL1 interfaceC13213tL1 = (InterfaceC13213tL1) this.f19508d;
                String str = (String) this.f19509e;
                Object[] objArr = (Object[]) this.f19511g;
                boolean z2 = true;
                if (c12561pL1.f54739b != interfaceC13213tL1) {
                    c12561pL1.f54739b = interfaceC13213tL1;
                    z = true;
                } else {
                    z = false;
                }
                if (AbstractC10379bz0.m10859k(c12561pL1.f54740c, str)) {
                    z2 = z;
                } else {
                    c12561pL1.f54740c = str;
                }
                c12561pL1.f54738a = kl1;
                c12561pL1.f54741d = this.f19510f;
                c12561pL1.f54742e = objArr;
                InterfaceC13050sL1 interfaceC13050sL1 = c12561pL1.f54743f;
                if (interfaceC13050sL1 != null && z2) {
                    ((C12555pI1) interfaceC13050sL1).m33206r();
                    c12561pL1.f54743f = null;
                    c12561pL1.m33214a();
                }
                return Ti2.f14964a;
        }
    }
}
