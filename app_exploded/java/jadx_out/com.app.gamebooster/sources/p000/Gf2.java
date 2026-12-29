package p000;

import com.google.gson.JsonSyntaxException;
import java.util.UUID;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Gf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
            c12541pC0.nextNull();
            return null;
        }
        String nextString = c12541pC0.nextString();
        try {
            return UUID.fromString(nextString);
        } catch (IllegalArgumentException e) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Failed parsing '", nextString, "' as UUID; at path ");
            m4597n.append(c12541pC0.getPreviousPath());
            throw new JsonSyntaxException(m4597n.toString(), e);
        }
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        UUID uuid = (UUID) obj;
        hc0.mo1833Q(uuid == null ? null : uuid.toString());
    }
}
