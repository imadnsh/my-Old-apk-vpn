package p000;

/* renamed from: cT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10454cT1 implements InterfaceC1604YE {

    /* renamed from: a */
    public final int f22530a;

    /* renamed from: b */
    public final C0974Ob f22531b;

    /* renamed from: c */
    public final C0974Ob f22532c;

    /* renamed from: d */
    public final C0974Ob f22533d;

    /* renamed from: e */
    public final boolean f22534e;

    public C10454cT1(String str, int i, C0974Ob c0974Ob, C0974Ob c0974Ob2, C0974Ob c0974Ob3, boolean z) {
        this.f22530a = i;
        this.f22531b = c0974Ob;
        this.f22532c = c0974Ob2;
        this.f22533d = c0974Ob3;
        this.f22534e = z;
    }

    @Override // p000.InterfaceC1604YE
    /* renamed from: a */
    public final InterfaceC0278EE mo4126a(IU0 iu0, C13393uU0 c13393uU0, AbstractC8526ym abstractC8526ym) {
        return new Se2(abstractC8526ym, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.f22531b + ", end: " + this.f22532c + ", offset: " + this.f22533d + "}";
    }
}
