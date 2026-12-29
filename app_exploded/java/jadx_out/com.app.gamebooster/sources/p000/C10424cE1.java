package p000;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import p000.C9799Vf1;

/* renamed from: cE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10424cE1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f22343f;

    /* renamed from: g */
    public final /* synthetic */ C10588dE1 f22344g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10424cE1(C10588dE1 c10588dE1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f22344g = c10588dE1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10424cE1(this.f22344g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C10424cE1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f22343f;
        boolean z = true;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC9976Yn0 interfaceC9976Yn0 = this.f22344g.f43250a;
            this.f22343f = 1;
            Object m32633s = ((C9799Vf1) interfaceC9976Yn0).f16405l.m32633s(this);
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
        C10588dE1 c10588dE1 = this.f22344g;
        String externalId = ((C9226Kq0) c10588dE1.f43251b.m32482a()).getExternalId();
        String onesignalId = ((C9226Kq0) c10588dE1.f43251b.m32482a()).getOnesignalId();
        if (externalId != null) {
            C11645jm0.f50358a.getClass();
            if (C11645jm0.m31772b(onesignalId)) {
                InterfaceC9976Yn0 interfaceC9976Yn02 = c10588dE1.f43250a;
                XD0 mo3768b = IF1.f6249a.mo3768b(C12412oT0.class);
                C9799Vf1 c9799Vf1 = (C9799Vf1) interfaceC9976Yn02;
                synchronized (c9799Vf1.f16401h) {
                    try {
                        ArrayList arrayList = c9799Vf1.f16401h;
                        if (arrayList == null || !arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (mo3768b.mo8166g(((C9799Vf1.C1435b) it.next()).f16409a)) {
                                    break;
                                }
                            }
                        }
                        z = false;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z) {
                    PS0.m5640g("User with externalId:" + ((C9226Kq0) this.f22344g.f43251b.m32482a()).getExternalId() + " was in a bad state, causing it to not update on OneSignal's backend! We are recovering and replaying all unsent operations now.", null);
                    C10588dE1 c10588dE12 = this.f22344g;
                    InterfaceC9976Yn0 interfaceC9976Yn03 = c10588dE12.f43250a;
                    String appId = ((C7791oD) c10588dE12.f43252c.m32482a()).getAppId();
                    C9280Lq0 c9280Lq0 = c10588dE12.f43251b;
                    H02.m2946u(interfaceC9976Yn03, new C12412oT0(appId, ((C9226Kq0) c9280Lq0.m32482a()).getOnesignalId(), ((C9226Kq0) c9280Lq0.m32482a()).getExternalId(), null));
                }
            }
        }
        return Ti2.f14964a;
    }
}
