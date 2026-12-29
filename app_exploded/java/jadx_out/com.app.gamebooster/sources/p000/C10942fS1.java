package p000;

import android.text.SpannableStringBuilder;

/* renamed from: fS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10942fS1 {

    /* renamed from: a */
    public final int f44978a;

    /* renamed from: b */
    public final int f44979b;

    /* renamed from: c */
    public final InterfaceC11072gC1 f44980c;

    public C10942fS1(int i, int i2, InterfaceC11072gC1 interfaceC11072gC1) {
        this.f44978a = i;
        this.f44979b = i2;
        this.f44980c = interfaceC11072gC1;
    }

    /* renamed from: a */
    public final void m29429a(SpannableStringBuilder spannableStringBuilder, int i) {
        if (i < 0) {
            throw new IllegalStateException("Check failed.");
        }
        int i2 = this.f44978a;
        int i3 = i2 == 0 ? 18 : 34;
        int i4 = 255 - i;
        if (i4 < 0) {
            AbstractC13498v50.m35073s("SetSpanOperation", "Text tree size exceeded the limit, styling may become unpredictable");
        }
        spannableStringBuilder.setSpan(this.f44980c, i2, this.f44979b, ((Math.max(i4, 0) << 16) & 16711680) | (i3 & (-16711681)));
    }
}
