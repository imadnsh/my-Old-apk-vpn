package p000;

/* renamed from: ts0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13296ts0 implements InterfaceC9345Mv1 {

    /* renamed from: d */
    public static final C13296ts0 f58034d;

    /* renamed from: a */
    public int f58035a;

    /* renamed from: b */
    public boolean f58036b;

    /* renamed from: c */
    public boolean f58037c;

    static {
        C13296ts0 c13296ts0 = new C13296ts0();
        c13296ts0.f58035a = Integer.MAX_VALUE;
        c13296ts0.f58036b = true;
        c13296ts0.f58037c = true;
        f58034d = c13296ts0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C13296ts0)) {
            return false;
        }
        C13296ts0 c13296ts0 = (C13296ts0) obj;
        return this.f58035a == c13296ts0.f58035a && this.f58036b == c13296ts0.f58036b && this.f58037c == c13296ts0.f58037c;
    }

    public final int hashCode() {
        return (this.f58035a ^ (this.f58036b ? 4194304 : 0)) ^ (this.f58037c ? 8388608 : 0);
    }
}
