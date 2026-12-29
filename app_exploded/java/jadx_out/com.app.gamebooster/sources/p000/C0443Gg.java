package p000;

import com.app.gamebooster.features.overlay.OverlayService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Gg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0443Gg extends C10319bf0 implements Function2 {

    /* renamed from: b */
    public final /* synthetic */ int f5170b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0443Gg(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.f5170b = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean m29161a;
        boolean m29161a2;
        switch (this.f5170b) {
            case 0:
                String str = (String) obj;
                AbstractC10379bz0.m10865q(str, "p0");
                ((Q61) this.receiver).getClass();
                Q61.m5876a(str, (C11356hy1) obj2);
                return Ti2.f14964a;
            case 1:
                InterfaceC10634db0 interfaceC10634db0 = (InterfaceC10634db0) obj;
                InterfaceC10634db0 interfaceC10634db02 = (InterfaceC10634db0) obj2;
                C11286hb0 c11286hb0 = (C11286hb0) this.receiver;
                if (c11286hb0.isAttached() && (m29161a = ((EnumC10797eb0) interfaceC10634db02).m29161a()) != ((EnumC10797eb0) interfaceC10634db0).m29161a()) {
                    OL0 ol0 = null;
                    if (m29161a) {
                        YE1 ye1 = new YE1();
                        AbstractC12602pe0.m33334I(c11286hb0, new C6539f3(7, ye1, c11286hb0));
                        OL0 ol02 = (OL0) ye1.f18428a;
                        if (ol02 != null) {
                            ol02.m5195a();
                            ol0 = ol02;
                        }
                        c11286hb0.f46389d = ol0;
                    } else {
                        OL0 ol03 = c11286hb0.f46389d;
                        if (ol03 != null) {
                            ol03.m5196b();
                        }
                        c11286hb0.f46389d = null;
                    }
                }
                return Ti2.f14964a;
            case 2:
                InterfaceC10634db0 interfaceC10634db03 = (InterfaceC10634db0) obj;
                InterfaceC10634db0 interfaceC10634db04 = (InterfaceC10634db0) obj2;
                C12756qb0 c12756qb0 = (C12756qb0) this.receiver;
                if (c12756qb0.isAttached() && (m29161a2 = ((EnumC10797eb0) interfaceC10634db04).m29161a()) != ((EnumC10797eb0) interfaceC10634db03).m29161a()) {
                    Function1 function1 = c12756qb0.f55680d;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(m29161a2));
                    }
                    if (m29161a2) {
                        AbstractC13263th0.m34687G(c12756qb0.getCoroutineScope(), null, null, new C12593pb0(c12756qb0, null), 3);
                        YE1 ye12 = new YE1();
                        AbstractC12602pe0.m33334I(c12756qb0, new C1401V9(12, ye12, c12756qb0));
                        OL0 ol04 = (OL0) ye12.f18428a;
                        if (ol04 != null) {
                            ol04.m5195a();
                        } else {
                            ol04 = null;
                        }
                        c12756qb0.f55682f = ol04;
                        AbstractC11715k91 abstractC11715k91 = c12756qb0.f55683g;
                        if (abstractC11715k91 != null && abstractC11715k91.mo8553k()) {
                            c12756qb0.m33553v0();
                        }
                    } else {
                        OL0 ol05 = c12756qb0.f55682f;
                        if (ol05 != null) {
                            ol05.m5196b();
                        }
                        c12756qb0.f55682f = null;
                        c12756qb0.m33553v0();
                    }
                    IK1.m3494s0(c12756qb0).m9467H();
                    InterfaceC13004s31 interfaceC13004s31 = c12756qb0.f55679c;
                    if (interfaceC13004s31 != null) {
                        if (m29161a2) {
                            C9300Ma0 c9300Ma0 = c12756qb0.f55681e;
                            if (c9300Ma0 != null) {
                                c12756qb0.m33552u0(interfaceC13004s31, new C9354Na0(c9300Ma0));
                                c12756qb0.f55681e = null;
                            }
                            C9300Ma0 c9300Ma02 = new C9300Ma0();
                            c12756qb0.m33552u0(interfaceC13004s31, c9300Ma02);
                            c12756qb0.f55681e = c9300Ma02;
                        } else {
                            C9300Ma0 c9300Ma03 = c12756qb0.f55681e;
                            if (c9300Ma03 != null) {
                                c12756qb0.m33552u0(interfaceC13004s31, new C9354Na0(c9300Ma03));
                                c12756qb0.f55681e = null;
                            }
                        }
                    }
                }
                return Ti2.f14964a;
            case 3:
                AQ1 aq1 = (AQ1) obj;
                int intValue = ((Number) obj2).intValue();
                AbstractC10379bz0.m10865q(aq1, "p0");
                RB0 rb0 = (RB0) this.receiver;
                rb0.getClass();
                boolean z = !aq1.mo114j(intValue) && aq1.mo112h(intValue).mo107c();
                rb0.f12939b = z;
                return Boolean.valueOf(z);
            case 4:
                float floatValue = ((Number) obj).floatValue();
                float floatValue2 = ((Number) obj2).floatValue();
                OverlayService overlayService = (OverlayService) this.receiver;
                if (!overlayService.f26631n) {
                    overlayService.f26630m.m29964m(new C13756wi1(C10987fk0.m29576l0(floatValue), C10987fk0.m29576l0(floatValue2)));
                    overlayService.m16026a();
                    overlayService.m16034i();
                }
                return Ti2.f14964a;
            case 5:
                AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) obj;
                AbstractC13206tI0 abstractC13206tI02 = (AbstractC13206tI0) obj2;
                AbstractC10379bz0.m10865q(abstractC13206tI0, "p0");
                AbstractC10379bz0.m10865q(abstractC13206tI02, "p1");
                ((Bg2) this.receiver).getClass();
                K81.f7695b.getClass();
                L81 l81 = J81.f6851b;
                return Boolean.valueOf(l81.m4284b(abstractC13206tI0, abstractC13206tI02) && !l81.m4284b(abstractC13206tI02, abstractC13206tI0));
            default:
                AbstractC13206tI0 abstractC13206tI03 = (AbstractC13206tI0) obj;
                AbstractC13206tI0 abstractC13206tI04 = (AbstractC13206tI0) obj2;
                AbstractC10379bz0.m10865q(abstractC13206tI03, "p0");
                AbstractC10379bz0.m10865q(abstractC13206tI04, "p1");
                return Boolean.valueOf(((L81) this.receiver).m4283a(abstractC13206tI03, abstractC13206tI04));
        }
    }
}
