package p000;

/* renamed from: VQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1418VQ implements InterfaceC6572fZ {

    /* renamed from: a */
    public final int f16241a;

    /* renamed from: b */
    public final int f16242b;

    public C1418VQ(int i, int i2) {
        this.f16241a = i;
        this.f16242b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        AbstractC13308tw0.m34767a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // p000.InterfaceC6572fZ
    /* renamed from: a */
    public final void mo458a(C1970bj c1970bj) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 < this.f16241a) {
                int i4 = i3 + 1;
                int i5 = c1970bj.f21963b;
                if (i5 <= i4) {
                    i3 = i5;
                    break;
                } else {
                    i3 = (Character.isHighSurrogate(c1970bj.m10703b((i5 - i4) + (-1))) && Character.isLowSurrogate(c1970bj.m10703b(c1970bj.f21963b - i4))) ? i3 + 2 : i4;
                    i2++;
                }
            } else {
                break;
            }
        }
        int i6 = 0;
        while (true) {
            if (i >= this.f16242b) {
                break;
            }
            int i7 = i6 + 1;
            int i8 = c1970bj.f21964c;
            C1774aj c1774aj = (C1774aj) c1970bj.f21967f;
            if (i8 + i7 >= c1774aj.m9337n()) {
                i6 = c1774aj.m9337n() - c1970bj.f21964c;
                break;
            } else {
                i6 = (Character.isHighSurrogate(c1970bj.m10703b((c1970bj.f21964c + i7) + (-1))) && Character.isLowSurrogate(c1970bj.m10703b(c1970bj.f21964c + i7))) ? i6 + 2 : i7;
                i++;
            }
        }
        int i9 = c1970bj.f21964c;
        c1970bj.m10702a(i9, i6 + i9);
        int i10 = c1970bj.f21963b;
        c1970bj.m10702a(i10 - i3, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1418VQ)) {
            return false;
        }
        C1418VQ c1418vq = (C1418VQ) obj;
        return this.f16241a == c1418vq.f16241a && this.f16242b == c1418vq.f16242b;
    }

    public final int hashCode() {
        return (this.f16241a * 31) + this.f16242b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.f16241a);
        sb.append(", lengthAfterCursor=");
        return AbstractC8323vk.m35204o(sb, this.f16242b, ')');
    }
}
