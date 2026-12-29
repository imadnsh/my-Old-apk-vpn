package p000;

import java.net.InetAddress;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class Ff2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() != EnumC13193tC0.f57615i) {
            return InetAddress.getByName(c12541pC0.nextString());
        }
        c12541pC0.nextNull();
        return null;
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        InetAddress inetAddress = (InetAddress) obj;
        hc0.mo1833Q(inetAddress == null ? null : inetAddress.getHostAddress());
    }
}
