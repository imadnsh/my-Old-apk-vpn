package p000;

import com.google.gson.JsonSyntaxException;
import java.util.Currency;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Hf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        String nextString = c12541pC0.nextString();
        try {
            return Currency.getInstance(nextString);
        } catch (IllegalArgumentException e) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Failed parsing '", nextString, "' as Currency; at path ");
            m4597n.append(c12541pC0.getPreviousPath());
            throw new JsonSyntaxException(m4597n.toString(), e);
        }
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        hc0.mo1833Q(((Currency) obj).getCurrencyCode());
    }
}
