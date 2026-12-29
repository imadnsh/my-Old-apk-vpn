package p000;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import p000.C9799Vf1;

/* renamed from: cg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10486cg1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f22706f;

    /* renamed from: g */
    public final /* synthetic */ C9799Vf1 f22707g;

    /* renamed from: h */
    public final /* synthetic */ boolean f22708h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10486cg1(C9799Vf1 c9799Vf1, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f22707g = c9799Vf1;
        this.f22708h = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10486cg1(this.f22707g, this.f22708h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C10486cg1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f22706f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C9799Vf1 c9799Vf1 = this.f22707g;
            this.f22706f = 1;
            Object m32633s = c9799Vf1.f16405l.m32633s(this);
            if (m32633s != enumC1281TG) {
                m32633s = Ti2.f14964a;
            }
            if (m32633s == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        if (this.f22708h) {
            C9799Vf1 c9799Vf12 = this.f22707g;
            synchronized (c9799Vf12.f16401h) {
                try {
                    ArrayList arrayList2 = c9799Vf12.f16401h;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((C9799Vf1.C1435b) next).f16409a.getExternalId() == null) {
                            arrayList3.add(next);
                        }
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        Uq2 uq2 = ((C9799Vf1.C1435b) it2.next()).f16410b;
                        if (uq2 != null) {
                            uq2.m7429a(Boolean.FALSE);
                        }
                    }
                    c9799Vf12.f16401h.removeAll(arrayList3);
                    Iterator it3 = c9799Vf12.f16401h.iterator();
                    while (it3.hasNext()) {
                        AbstractC9637Sf1 abstractC9637Sf1 = ((C9799Vf1.C1435b) it3.next()).f16409a;
                        if ((abstractC9637Sf1 instanceof C12412oT0) && ((C12412oT0) abstractC9637Sf1).getExistingOnesignalId() != null) {
                            PS0.m5634a("OperationRepo: cleared existingOnesignalId on LoginUserOperation (was " + ((C12412oT0) abstractC9637Sf1).getExistingOnesignalId() + ')', null);
                            C12412oT0 c12412oT0 = (C12412oT0) abstractC9637Sf1;
                            c12412oT0.getClass();
                            Q01.m5819I(c12412oT0, "existingOnesignalId", null, null, 12);
                        }
                    }
                    PS0.m5634a("OperationRepo: removeOperationsWithoutExternalId removed " + arrayList3.size() + " of " + (arrayList3.size() + c9799Vf12.f16401h.size()) + " operations", null);
                    arrayList = new ArrayList(AbstractC8272uz.m35021t0(arrayList3, 10));
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((C9799Vf1.C1435b) it4.next()).f16409a.getId());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                c9799Vf12.f16394a.m10934k((String) it5.next(), "NORMAL");
            }
        }
        this.f22707g.m7715g();
        return Ti2.f14964a;
    }
}
