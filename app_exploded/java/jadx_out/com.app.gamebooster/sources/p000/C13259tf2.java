package p000;

/* renamed from: tf2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C13259tf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() != EnumC13193tC0.f57615i) {
            return Float.valueOf((float) c12541pC0.nextDouble());
        }
        c12541pC0.nextNull();
        return null;
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        Number number = (Number) obj;
        if (number == null) {
            hc0.mo1836i();
            return;
        }
        if (!(number instanceof Float)) {
            number = Float.valueOf(number.floatValue());
        }
        hc0.mo1832M(number);
    }
}
