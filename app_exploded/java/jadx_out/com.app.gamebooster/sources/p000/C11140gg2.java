package p000;

import java.util.ArrayDeque;

/* renamed from: gg2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C11140gg2 {

    /* renamed from: a */
    public final boolean f45754a;

    /* renamed from: b */
    public final boolean f45755b;

    /* renamed from: c */
    public final InterfaceC8537yx f45756c;

    /* renamed from: d */
    public final C14020yI0 f45757d;

    /* renamed from: e */
    public final C14182zI0 f45758e;

    /* renamed from: f */
    public int f45759f;

    /* renamed from: g */
    public ArrayDeque f45760g;

    /* renamed from: h */
    public C14049yW1 f45761h;

    public C11140gg2(boolean z, boolean z2, InterfaceC8537yx interfaceC8537yx, C14020yI0 c14020yI0, C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(interfaceC8537yx, "typeSystemContext");
        AbstractC10379bz0.m10865q(c14020yI0, "kotlinTypePreparator");
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        this.f45754a = z;
        this.f45755b = z2;
        this.f45756c = interfaceC8537yx;
        this.f45757d = c14020yI0;
        this.f45758e = c14182zI0;
    }

    /* renamed from: a */
    public final void m29806a() {
        ArrayDeque arrayDeque = this.f45760g;
        AbstractC10379bz0.m10862n(arrayDeque);
        arrayDeque.clear();
        C14049yW1 c14049yW1 = this.f45761h;
        AbstractC10379bz0.m10862n(c14049yW1);
        c14049yW1.clear();
    }

    /* renamed from: b */
    public boolean m29807b(InterfaceC13858xI0 interfaceC13858xI0, InterfaceC13858xI0 interfaceC13858xI02) {
        return true;
    }

    /* renamed from: c */
    public final void m29808c() {
        if (this.f45760g == null) {
            this.f45760g = new ArrayDeque(4);
        }
        if (this.f45761h == null) {
            int i = C14049yW1.f61227c;
            this.f45761h = AbstractC1676ZI.m8935n();
        }
    }

    /* renamed from: d */
    public final AbstractC11967lk2 m29809d(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "type");
        return this.f45757d.m36054a(interfaceC13858xI0);
    }

    /* renamed from: e */
    public final AbstractC13206tI0 m29810e(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "type");
        this.f45758e.getClass();
        return (AbstractC13206tI0) interfaceC13858xI0;
    }
}
