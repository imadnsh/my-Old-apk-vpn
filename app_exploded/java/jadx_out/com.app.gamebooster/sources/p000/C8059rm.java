package p000;

import com.ironsource.C3597R5;
import java.util.Objects;

/* renamed from: rm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C8059rm extends AbstractC8122sm {

    /* renamed from: b */
    public final C7836om f56443b;

    /* renamed from: c */
    public final Character f56444c;

    public C8059rm(C7836om c7836om, Character ch) {
        boolean z;
        this.f56443b = c7836om;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = c7836om.f54265g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                Cg2.m1350v(z, "Padding character %s was already in alphabet", ch);
                this.f56444c = ch;
            }
        }
        z = true;
        Cg2.m1350v(z, "Padding character %s was already in alphabet", ch);
        this.f56444c = ch;
    }

    @Override // p000.AbstractC8122sm
    /* renamed from: b */
    public void mo33410b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        Cg2.m1290C(0, i, bArr.length);
        while (i2 < i) {
            C7836om c7836om = this.f56443b;
            m33957c(sb, bArr, i2, Math.min(c7836om.f54264f, i - i2));
            i2 += c7836om.f54264f;
        }
    }

    /* renamed from: c */
    public final void m33957c(StringBuilder sb, byte[] bArr, int i, int i2) {
        Cg2.m1290C(i, i + i2, bArr.length);
        C7836om c7836om = this.f56443b;
        int i3 = c7836om.f54264f;
        int i4 = c7836om.f54262d;
        int i5 = 0;
        Cg2.m1348t(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) * 8) - i4;
        while (i5 < i2 * 8) {
            sb.append(c7836om.f54260b[((int) (j >>> (i7 - i5))) & c7836om.f54261c]);
            i5 += i4;
        }
        Character ch = this.f56444c;
        if (ch != null) {
            while (i5 < c7836om.f54264f * 8) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8059rm) {
            C8059rm c8059rm = (C8059rm) obj;
            if (this.f56443b.equals(c8059rm.f56443b) && Objects.equals(this.f56444c, c8059rm.f56444c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f56443b.hashCode() ^ Objects.hashCode(this.f56444c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        C7836om c7836om = this.f56443b;
        sb.append(c7836om);
        if (8 % c7836om.f54262d != 0) {
            Character ch = this.f56444c;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public C8059rm(String str, String str2) {
        this(new C7836om(str, str2.toCharArray()), Character.valueOf(C3597R5.f29677U));
    }
}
