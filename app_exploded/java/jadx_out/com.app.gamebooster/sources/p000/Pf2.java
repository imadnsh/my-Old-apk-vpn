package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Pf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        EnumC13193tC0 peek = c12541pC0.peek();
        if (peek != EnumC13193tC0.f57615i) {
            return peek == EnumC13193tC0.f57612f ? Boolean.valueOf(Boolean.parseBoolean(c12541pC0.nextString())) : Boolean.valueOf(c12541pC0.nextBoolean());
        }
        c12541pC0.nextNull();
        return null;
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        hc0.mo1831I((Boolean) obj);
    }
}
