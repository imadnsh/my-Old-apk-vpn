package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SL0 {

    /* renamed from: a */
    public final Function1 f13821a;

    /* renamed from: c */
    public C12273ne0 f13823c;

    /* renamed from: f */
    public int f13826f;

    /* renamed from: b */
    public final C7473jU f13822b = new C7473jU(28);

    /* renamed from: d */
    public int f13824d = -1;

    /* renamed from: e */
    public int f13825e = -1;

    public SL0(Function1 function1) {
        this.f13821a = function1;
    }

    /* renamed from: a */
    public final RL0 m6678a(int i, long j, boolean z, Function1 function1) {
        C12273ne0 c12273ne0 = this.f13823c;
        if (c12273ne0 == null) {
            return C1559XX.f17714a;
        }
        InterfaceC12968rr1 interfaceC12968rr1 = (InterfaceC12968rr1) c12273ne0.f53353d;
        boolean z2 = interfaceC12968rr1 instanceof ViewOnAttachStateChangeListenerC0038Aa;
        C12805qr1 c12805qr1 = new C12805qr1(c12273ne0, i, this.f13822b, function1);
        c12805qr1.f55808d = new C7945qE(j);
        if (!z2) {
            interfaceC12968rr1.mo221a(c12805qr1);
        } else if (z) {
            ViewOnAttachStateChangeListenerC0038Aa viewOnAttachStateChangeListenerC0038Aa = (ViewOnAttachStateChangeListenerC0038Aa) interfaceC12968rr1;
            viewOnAttachStateChangeListenerC0038Aa.f292b.add(new C10849es1(1, c12805qr1));
            if (!viewOnAttachStateChangeListenerC0038Aa.f293c) {
                viewOnAttachStateChangeListenerC0038Aa.f293c = true;
                viewOnAttachStateChangeListenerC0038Aa.f291a.post(viewOnAttachStateChangeListenerC0038Aa);
            }
        } else {
            ViewOnAttachStateChangeListenerC0038Aa viewOnAttachStateChangeListenerC0038Aa2 = (ViewOnAttachStateChangeListenerC0038Aa) interfaceC12968rr1;
            viewOnAttachStateChangeListenerC0038Aa2.f292b.add(new C10849es1(0, c12805qr1));
            if (!viewOnAttachStateChangeListenerC0038Aa2.f293c) {
                viewOnAttachStateChangeListenerC0038Aa2.f293c = true;
                viewOnAttachStateChangeListenerC0038Aa2.f291a.post(viewOnAttachStateChangeListenerC0038Aa2);
            }
        }
        AbstractC11188gw2.m29897d0("compose:lazy:schedule_prefetch:index", i);
        return c12805qr1;
    }
}
