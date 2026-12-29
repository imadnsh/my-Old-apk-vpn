package p000;

/* renamed from: jd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7482jd implements InterfaceC10548d02 {

    /* renamed from: a */
    public final InterfaceC12115mf2 f50149a;

    /* renamed from: b */
    public final C9433Ol1 f50150b;

    /* renamed from: c */
    public AbstractC7902pd f50151c;

    /* renamed from: d */
    public long f50152d;

    /* renamed from: e */
    public long f50153e;

    /* renamed from: f */
    public boolean f50154f;

    public /* synthetic */ C7482jd(InterfaceC12115mf2 interfaceC12115mf2, Object obj, AbstractC7902pd abstractC7902pd, int i) {
        this(interfaceC12115mf2, obj, (i & 4) != 0 ? null : abstractC7902pd, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* renamed from: b */
    public final Object m31637b() {
        return ((C12278nf2) this.f50149a).f53375b.invoke(this.f50151c);
    }

    @Override // p000.InterfaceC10548d02
    public final Object getValue() {
        return this.f50150b.getValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationState(value=");
        sb.append(this.f50150b.getValue());
        sb.append(", velocity=");
        sb.append(m31637b());
        sb.append(", isRunning=");
        sb.append(this.f50154f);
        sb.append(", lastFrameTimeNanos=");
        sb.append(this.f50152d);
        sb.append(", finishedTimeNanos=");
        return AbstractC8432xM.m35721g(sb, this.f50153e, ')');
    }

    public C7482jd(InterfaceC12115mf2 interfaceC12115mf2, Object obj, AbstractC7902pd abstractC7902pd, long j, long j2, boolean z) {
        AbstractC7902pd abstractC7902pd2;
        this.f50149a = interfaceC12115mf2;
        this.f50150b = AbstractC11621je0.m31648I(obj);
        if (abstractC7902pd != null) {
            abstractC7902pd2 = AbstractC1609YI.m8524f(abstractC7902pd);
        } else {
            abstractC7902pd2 = (AbstractC7902pd) ((C12278nf2) interfaceC12115mf2).f53374a.invoke(obj);
            abstractC7902pd2.mo32241d();
        }
        this.f50151c = abstractC7902pd2;
        this.f50152d = j;
        this.f50153e = j2;
        this.f50154f = z;
    }
}
