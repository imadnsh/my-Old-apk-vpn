package p000;

import com.ironsource.C5126m4;
import java.util.Arrays;

/* renamed from: v31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13493v31 {

    /* renamed from: a */
    public long[] f58826a;

    /* renamed from: b */
    public int f58827b;

    public C13493v31(int i) {
        this.f58826a = i == 0 ? RT0.f13136a : new long[i];
    }

    /* renamed from: a */
    public final void m35047a(long j) {
        int i = this.f58827b + 1;
        long[] jArr = this.f58826a;
        if (jArr.length < i) {
            long[] copyOf = Arrays.copyOf(jArr, Math.max(i, (jArr.length * 3) / 2));
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f58826a = copyOf;
        }
        long[] jArr2 = this.f58826a;
        int i2 = this.f58827b;
        jArr2[i2] = j;
        this.f58827b = i2 + 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C13493v31) {
            C13493v31 c13493v31 = (C13493v31) obj;
            int i = c13493v31.f58827b;
            int i2 = this.f58827b;
            if (i == i2) {
                long[] jArr = this.f58826a;
                long[] jArr2 = c13493v31.f58826a;
                C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, i2);
                int i3 = m29598w0.f62137a;
                int i4 = m29598w0.f62138b;
                if (i3 > i4) {
                    return true;
                }
                while (jArr[i3] == jArr2[i3]) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        long[] jArr = this.f58826a;
        int i = this.f58827b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += Long.hashCode(jArr[i3]) * 31;
        }
        return i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) C5126m4.j.f36037d);
        long[] jArr = this.f58826a;
        int i = this.f58827b;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sb.append((CharSequence) C5126m4.j.f36039e);
                break;
            }
            long j = jArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(j);
            i2++;
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}
