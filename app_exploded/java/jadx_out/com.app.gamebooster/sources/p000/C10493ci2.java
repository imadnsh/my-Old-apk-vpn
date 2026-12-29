package p000;

/* renamed from: ci2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10493ci2 extends AbstractC10657di2 {

    /* renamed from: b */
    public final /* synthetic */ int f22731b;

    /* renamed from: c */
    public final /* synthetic */ C10820ei2 f22732c;

    /* renamed from: d */
    public final Object f22733d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10493ci2(C10820ei2 c10820ei2, int i, Object obj, int i2) {
        super(i);
        this.f22731b = i2;
        this.f22732c = c10820ei2;
        this.f22733d = obj;
    }

    @Override // p000.InterfaceC10167ai2
    public final void execute() {
        switch (this.f22731b) {
            case 0:
                this.f22732c.f44313b.updateProperties(this.f43547a, (C11398iC1) this.f22733d);
                break;
            default:
                this.f22732c.f44313b.updateViewExtraData(this.f43547a, (FC1) this.f22733d);
                break;
        }
    }
}
