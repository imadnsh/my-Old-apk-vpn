package p000;

import com.google.gson.JsonSyntaxException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Uf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        try {
            return new AtomicInteger(c12541pC0.nextInt());
        } catch (NumberFormatException e) {
            throw new JsonSyntaxException(e);
        }
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        hc0.mo1830H(((AtomicInteger) obj).get());
    }
}
