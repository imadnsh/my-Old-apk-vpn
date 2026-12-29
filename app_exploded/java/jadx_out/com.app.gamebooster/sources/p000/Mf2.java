package p000;

import com.google.gson.JsonSyntaxException;
import java.util.BitSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Mf2 extends AbstractC12607pf2 {
    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        boolean z;
        BitSet bitSet = new BitSet();
        c12541pC0.beginArray();
        EnumC13193tC0 peek = c12541pC0.peek();
        int i = 0;
        while (peek != EnumC13193tC0.f57608b) {
            int ordinal = peek.ordinal();
            if (ordinal == 5 || ordinal == 6) {
                int nextInt = c12541pC0.nextInt();
                if (nextInt == 0) {
                    z = false;
                } else {
                    if (nextInt != 1) {
                        StringBuilder m4814u = AbstractC9327Mm1.m4814u(nextInt, "Invalid bitset value ", ", expected 0 or 1; at path ");
                        m4814u.append(c12541pC0.getPreviousPath());
                        throw new JsonSyntaxException(m4814u.toString());
                    }
                    z = true;
                }
            } else {
                if (ordinal != 7) {
                    throw new JsonSyntaxException("Invalid bitset value type: " + peek + "; at path " + c12541pC0.getPath());
                }
                z = c12541pC0.nextBoolean();
            }
            if (z) {
                bitSet.set(i);
            }
            i++;
            peek = c12541pC0.peek();
        }
        c12541pC0.endArray();
        return bitSet;
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        BitSet bitSet = (BitSet) obj;
        hc0.beginArray();
        int length = bitSet.length();
        for (int i = 0; i < length; i++) {
            hc0.mo1830H(bitSet.get(i) ? 1L : 0L);
        }
        hc0.endArray();
    }
}
