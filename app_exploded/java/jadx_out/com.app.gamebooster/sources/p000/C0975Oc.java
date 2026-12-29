package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Oc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0975Oc extends EI0 implements InterfaceC9040He0 {

    /* renamed from: i */
    public final /* synthetic */ Function1 f10992i;

    /* renamed from: j */
    public final /* synthetic */ C10645de2 f10993j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0975Oc(Function1 function1, C10645de2 c10645de2) {
        super(3);
        this.f10992i = function1;
        this.f10993j = c10645de2;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j;
        InterfaceC12584pX0 interfaceC12584pX0 = (InterfaceC12584pX0) obj;
        AbstractC10837eo1 mo936P = ((InterfaceC11440iX0) obj2).mo936P(((C7945qE) obj3).f55405a);
        if (interfaceC12584pX0.mo1144z()) {
            if (!((Boolean) this.f10992i.invoke(this.f10993j.f43504d.getValue())).booleanValue()) {
                j = 0;
                return interfaceC12584pX0.mo3059R((int) (j >> 32), (int) (4294967295L & j), C13157t00.f57499a, new C7515k8(mo936P, 2));
            }
        }
        j = (mo936P.f44409a << 32) | (mo936P.f44410b & 4294967295L);
        return interfaceC12584pX0.mo3059R((int) (j >> 32), (int) (4294967295L & j), C13157t00.f57499a, new C7515k8(mo936P, 2));
    }
}
