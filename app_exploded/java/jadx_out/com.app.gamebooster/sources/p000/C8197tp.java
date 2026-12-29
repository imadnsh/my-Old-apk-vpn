package p000;

/* renamed from: tp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8197tp extends AbstractC0682KD {

    /* renamed from: b */
    public final /* synthetic */ int f58011b = 1;

    public /* synthetic */ C8197tp(Object obj) {
        super(obj);
    }

    @Override // p000.AbstractC0682KD
    /* renamed from: a */
    public final AbstractC13206tI0 mo269a(InterfaceC12998s11 interfaceC12998s11) {
        switch (this.f58011b) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
                AbstractC11247hI0 mo3720e = interfaceC12998s11.mo3720e();
                mo3720e.getClass();
                return mo3720e.m30021t(EnumC9931Xr1.f18025f);
            case 1:
                AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
                AbstractC11247hI0 mo3720e2 = interfaceC12998s11.mo3720e();
                mo3720e2.getClass();
                return mo3720e2.m30021t(EnumC9931Xr1.f18032m);
            default:
                AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
                AbstractC11247hI0 mo3720e3 = interfaceC12998s11.mo3720e();
                mo3720e3.getClass();
                return mo3720e3.m30021t(EnumC9931Xr1.f18030k);
        }
    }

    @Override // p000.AbstractC0682KD
    public String toString() {
        switch (this.f58011b) {
            case 1:
                return ((Number) this.f7786a).doubleValue() + ".toDouble()";
            case 2:
                return ((Number) this.f7786a).floatValue() + ".toFloat()";
            default:
                return super.toString();
        }
    }

    public C8197tp(double d) {
        super(Double.valueOf(d));
    }

    public C8197tp(float f) {
        super(Float.valueOf(f));
    }
}
