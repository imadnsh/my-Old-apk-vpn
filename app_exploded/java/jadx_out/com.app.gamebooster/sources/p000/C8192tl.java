package p000;

import android.window.BackEvent;

/* renamed from: tl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8192tl {

    /* renamed from: a */
    public final float f57968a;

    /* renamed from: b */
    public final float f57969b;

    /* renamed from: c */
    public final float f57970c;

    /* renamed from: d */
    public final int f57971d;

    public C8192tl(BackEvent backEvent) {
        C8583ze c8583ze = C8583ze.f61919a;
        float m36338d = c8583ze.m36338d(backEvent);
        float m36339e = c8583ze.m36339e(backEvent);
        float m36336b = c8583ze.m36336b(backEvent);
        int m36337c = c8583ze.m36337c(backEvent);
        this.f57968a = m36338d;
        this.f57969b = m36339e;
        this.f57970c = m36336b;
        this.f57971d = m36337c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.f57968a);
        sb.append(", touchY=");
        sb.append(this.f57969b);
        sb.append(", progress=");
        sb.append(this.f57970c);
        sb.append(", swipeEdge=");
        return AbstractC8323vk.m35204o(sb, this.f57971d, '}');
    }
}
