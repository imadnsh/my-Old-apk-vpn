package p000;

import com.google.gson.JsonSyntaxException;

/* renamed from: vf2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C13585vf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
            c12541pC0.nextNull();
            return null;
        }
        String nextString = c12541pC0.nextString();
        if (nextString.length() == 1) {
            return Character.valueOf(nextString.charAt(0));
        }
        StringBuilder m4597n = AbstractC0804Lz.m4597n("Expecting character, got: ", nextString, "; at ");
        m4597n.append(c12541pC0.getPreviousPath());
        throw new JsonSyntaxException(m4597n.toString());
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        Character ch = (Character) obj;
        hc0.mo1833Q(ch == null ? null : String.valueOf(ch));
    }
}
