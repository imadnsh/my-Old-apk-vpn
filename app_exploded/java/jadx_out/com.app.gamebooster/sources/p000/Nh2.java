package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Nh2 extends AbstractC10657di2 {

    /* renamed from: b */
    public final int f10386b;

    /* renamed from: c */
    public final boolean f10387c;

    /* renamed from: d */
    public final boolean f10388d;

    /* renamed from: e */
    public final /* synthetic */ C10820ei2 f10389e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Nh2(C10820ei2 c10820ei2, int i, int i2, boolean z, boolean z2) {
        super(i);
        this.f10389e = c10820ei2;
        this.f10386b = i2;
        this.f10388d = z;
        this.f10387c = z2;
    }

    @Override // p000.InterfaceC10167ai2
    public final void execute() {
        boolean z = this.f10388d;
        C10820ei2 c10820ei2 = this.f10389e;
        if (z) {
            c10820ei2.f44313b.clearJSResponder();
            return;
        }
        c10820ei2.f44313b.setJSResponder(this.f43547a, this.f10386b, this.f10387c);
    }
}
