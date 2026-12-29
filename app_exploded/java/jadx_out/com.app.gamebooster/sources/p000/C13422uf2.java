package p000;

/* renamed from: uf2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C13422uf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() != EnumC13193tC0.f57615i) {
            return Double.valueOf(c12541pC0.nextDouble());
        }
        c12541pC0.nextNull();
        return null;
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        Number number = (Number) obj;
        if (number == null) {
            hc0.mo1836i();
        } else {
            hc0.mo1829G(number.doubleValue());
        }
    }
}
