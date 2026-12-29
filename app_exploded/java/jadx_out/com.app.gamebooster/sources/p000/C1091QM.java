package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* renamed from: QM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1091QM {

    /* renamed from: a */
    public final boolean f12419a;

    /* renamed from: b */
    public final int f12420b;

    /* renamed from: c */
    public int f12421c;

    /* renamed from: d */
    public int f12422d;

    /* renamed from: e */
    public int f12423e;

    /* renamed from: f */
    public C8417x7[] f12424f;

    public C1091QM() {
        Assertions.checkArgument(true);
        Assertions.checkArgument(true);
        this.f12419a = true;
        this.f12420b = C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        this.f12423e = 0;
        this.f12424f = new C8417x7[100];
    }

    /* renamed from: a */
    public final synchronized void m6006a(int i) {
        boolean z = i < this.f12421c;
        this.f12421c = i;
        if (z) {
            m6007b();
        }
    }

    /* renamed from: b */
    public final synchronized void m6007b() {
        int max = Math.max(0, Util.ceilDivide(this.f12421c, this.f12420b) - this.f12422d);
        int i = this.f12423e;
        if (max >= i) {
            return;
        }
        Arrays.fill(this.f12424f, max, i, (Object) null);
        this.f12423e = max;
    }
}
