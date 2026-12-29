package p000;

import android.os.Bundle;

/* renamed from: Jg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9152Jg0 extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public final /* synthetic */ int f7327f;

    /* renamed from: g */
    public int f7328g;

    /* renamed from: h */
    public /* synthetic */ Object f7329h;

    /* renamed from: i */
    public /* synthetic */ Object f7330i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9152Jg0(int i, InterfaceC8489yF interfaceC8489yF) {
        super(i, interfaceC8489yF);
        this.f7327f = 3;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f7327f) {
            case 0:
                C9152Jg0 c9152Jg0 = new C9152Jg0((Bundle) this.f7330i, (InterfaceC8489yF) obj3, 0);
                c9152Jg0.f7329h = (C1437Vg) obj2;
                return c9152Jg0.invokeSuspend(Ti2.f14964a);
            case 1:
                C9152Jg0 c9152Jg02 = new C9152Jg0((String) this.f7330i, (InterfaceC8489yF) obj3, 1);
                c9152Jg02.f7329h = (C1437Vg) obj2;
                return c9152Jg02.invokeSuspend(Ti2.f14964a);
            case 2:
                long j = ((C13089sd1) obj2).f57104a;
                C9152Jg0 c9152Jg03 = new C9152Jg0((V31) this.f7330i, (InterfaceC8489yF) obj3, 2);
                c9152Jg03.f7329h = (C8851Dr1) obj;
                return c9152Jg03.invokeSuspend(Ti2.f14964a);
            default:
                C9152Jg0 c9152Jg04 = new C9152Jg0(3, (InterfaceC8489yF) obj3);
                c9152Jg04.f7329h = (A90) obj;
                c9152Jg04.f7330i = (Object[]) obj2;
                return c9152Jg04.invokeSuspend(Ti2.f14964a);
        }
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AbstractC8355wE abstractC8355wE;
        AbstractC8355wE abstractC8355wE2;
        switch (this.f7327f) {
            case 0:
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                int i = this.f7328g;
                Ti2 ti2 = Ti2.f14964a;
                if (i == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    C1437Vg c1437Vg = (C1437Vg) this.f7329h;
                    Bundle bundle = (Bundle) this.f7330i;
                    this.f7328g = 1;
                    c1437Vg.getClass();
                    Object m7724e = c1437Vg.m7724e(new C0914Ng(bundle), this);
                    if (m7724e != enumC1281TG) {
                        m7724e = ti2;
                    }
                    if (m7724e == enumC1281TG) {
                        return enumC1281TG;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                }
                return ti2;
            case 1:
                EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
                int i2 = this.f7328g;
                Ti2 ti22 = Ti2.f14964a;
                if (i2 == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    C1437Vg c1437Vg2 = (C1437Vg) this.f7329h;
                    String str = (String) this.f7330i;
                    this.f7328g = 1;
                    c1437Vg2.getClass();
                    Object m7724e2 = c1437Vg2.m7724e(new C0849Mg(str), this);
                    if (m7724e2 != enumC1281TG2) {
                        m7724e2 = ti22;
                    }
                    if (m7724e2 == enumC1281TG2) {
                        return enumC1281TG2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                }
                return ti22;
            case 2:
                V31 v31 = (V31) this.f7330i;
                C8851Dr1 c8851Dr1 = (C8851Dr1) this.f7329h;
                EnumC1281TG enumC1281TG3 = EnumC1281TG.f14601a;
                int i3 = this.f7328g;
                if (i3 == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    v31.setValue(Boolean.TRUE);
                    this.f7329h = null;
                    this.f7328g = 1;
                    if (c8851Dr1.m1659j(this) == enumC1281TG3) {
                        return enumC1281TG3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                }
                v31.setValue(Boolean.FALSE);
                return Ti2.f14964a;
            default:
                EnumC1281TG enumC1281TG4 = EnumC1281TG.f14601a;
                int i4 = this.f7328g;
                if (i4 == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    A90 a90 = (A90) this.f7329h;
                    AbstractC8355wE[] abstractC8355wEArr = (AbstractC8355wE[]) ((Object[]) this.f7330i);
                    int length = abstractC8355wEArr.length;
                    int i5 = 0;
                    while (true) {
                        abstractC8355wE = C8223uE.f58303a;
                        if (i5 < length) {
                            abstractC8355wE2 = abstractC8355wEArr[i5];
                            if (AbstractC10379bz0.m10859k(abstractC8355wE2, abstractC8355wE)) {
                                i5++;
                            }
                        } else {
                            abstractC8355wE2 = null;
                        }
                    }
                    if (abstractC8355wE2 != null) {
                        abstractC8355wE = abstractC8355wE2;
                    }
                    this.f7328g = 1;
                    if (a90.emit(abstractC8355wE, this) == enumC1281TG4) {
                        return enumC1281TG4;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                }
                return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9152Jg0(Object obj, InterfaceC8489yF interfaceC8489yF, int i) {
        super(3, interfaceC8489yF);
        this.f7327f = i;
        this.f7330i = obj;
    }
}
