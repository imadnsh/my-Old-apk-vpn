package p000;

import com.google.gson.JsonSyntaxException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Sf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
            c12541pC0.nextNull();
            return null;
        }
        try {
            int nextInt = c12541pC0.nextInt();
            if (nextInt <= 65535 && nextInt >= -32768) {
                return Short.valueOf((short) nextInt);
            }
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(nextInt, "Lossy conversion from ", " to short; at path ");
            m4814u.append(c12541pC0.getPreviousPath());
            throw new JsonSyntaxException(m4814u.toString());
        } catch (NumberFormatException e) {
            throw new JsonSyntaxException(e);
        }
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        if (((Number) obj) == null) {
            hc0.mo1836i();
        } else {
            hc0.mo1830H(r4.shortValue());
        }
    }
}
