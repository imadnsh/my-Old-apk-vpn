package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Jl2 extends YY0 {

    /* renamed from: c */
    public final /* synthetic */ int f7401c = 1;

    /* renamed from: d */
    public final int f7402d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Jl2(int r3) {
        /*
            r2 = this;
            r0 = 0
            r2.f7401c = r0
            java.lang.String r0 = "must have at least "
            java.lang.String r1 = " value parameter"
            java.lang.StringBuilder r0 = p000.AbstractC9327Mm1.m4814u(r3, r0, r1)
            r1 = 1
            if (r3 <= r1) goto L11
            java.lang.String r1 = "s"
            goto L13
        L11:
            java.lang.String r1 = ""
        L13:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            r2.<init>(r0, r1)
            r2.f7402d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Jl2.<init>(int):void");
    }

    @Override // p000.InterfaceC6726hw
    /* renamed from: b */
    public final boolean mo3887b(C12369oA0 c12369oA0) {
        switch (this.f7401c) {
            case 0:
                if (c12369oA0.mo1413z().size() >= this.f7402d) {
                }
                break;
            default:
                if (c12369oA0.mo1413z().size() == this.f7402d) {
                }
                break;
        }
        return false;
    }

    public Jl2() {
        super("must have exactly 2 value parameters", 1);
        this.f7402d = 2;
    }
}
