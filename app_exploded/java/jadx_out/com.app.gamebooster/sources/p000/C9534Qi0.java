package p000;

/* renamed from: Qi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C9534Qi0 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() != EnumC13193tC0.f57615i) {
            return Long.valueOf(c12541pC0.nextLong());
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
            hc0.mo1833Q(number.toString());
        }
    }
}
