package p000;

/* renamed from: wf2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C13748wf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        EnumC13193tC0 peek = c12541pC0.peek();
        if (peek != EnumC13193tC0.f57615i) {
            return peek == EnumC13193tC0.f57614h ? Boolean.toString(c12541pC0.nextBoolean()) : c12541pC0.nextString();
        }
        c12541pC0.nextNull();
        return null;
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        hc0.mo1833Q((String) obj);
    }
}
