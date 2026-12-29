package p000;

import com.google.gson.JsonSyntaxException;
import java.math.BigDecimal;

/* renamed from: xf2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C13911xf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
            c12541pC0.nextNull();
            return null;
        }
        String nextString = c12541pC0.nextString();
        try {
            return AbstractC1676ZI.m8911K(nextString);
        } catch (NumberFormatException e) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Failed parsing '", nextString, "' as BigDecimal; at path ");
            m4597n.append(c12541pC0.getPreviousPath());
            throw new JsonSyntaxException(m4597n.toString(), e);
        }
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        hc0.mo1832M((BigDecimal) obj);
    }
}
