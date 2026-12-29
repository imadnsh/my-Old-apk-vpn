package p000;

/* renamed from: Q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C1068Q implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f12120a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC7442j0 f12121b;

    public /* synthetic */ C1068Q(AbstractC7442j0 abstractC7442j0, int i) {
        this.f12120a = i;
        this.f12121b = abstractC7442j0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        InterfaceC0620JQ interfaceC0620JQ;
        switch (this.f12120a) {
            case 0:
                C1602YC c1602yc = AbstractC9180Ju0.f7500a;
                AbstractC7442j0 abstractC7442j0 = this.f12121b;
                InterfaceC9072Hu0 interfaceC9072Hu0 = (InterfaceC9072Hu0) AbstractC10379bz0.m10819B(abstractC7442j0, c1602yc);
                if (!(interfaceC9072Hu0 instanceof InterfaceC9396Nu0)) {
                    AbstractC13634vw0.m35244a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + interfaceC9072Hu0);
                }
                InterfaceC9396Nu0 interfaceC9396Nu0 = abstractC7442j0.f49691k;
                InterfaceC9396Nu0 interfaceC9396Nu02 = (InterfaceC9396Nu0) interfaceC9072Hu0;
                abstractC7442j0.f49691k = interfaceC9396Nu02;
                if (interfaceC9396Nu0 != null && !AbstractC10379bz0.m10859k(interfaceC9396Nu02, interfaceC9396Nu0) && ((interfaceC0620JQ = abstractC7442j0.f49693m) != null || !abstractC7442j0.f49700t)) {
                    if (interfaceC0620JQ != null) {
                        abstractC7442j0.m4338s0(interfaceC0620JQ);
                    }
                    abstractC7442j0.f49693m = null;
                    abstractC7442j0.m31397B0();
                }
                return Ti2.f14964a;
            default:
                this.f12121b.f49689i.invoke();
                return Boolean.TRUE;
        }
    }
}
