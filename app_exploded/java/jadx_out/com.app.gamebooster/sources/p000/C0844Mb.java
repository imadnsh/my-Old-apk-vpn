package p000;

/* renamed from: Mb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0844Mb {

    /* renamed from: a */
    public final InterfaceC12115mf2 f9410a;

    /* renamed from: b */
    public final Object f9411b;

    /* renamed from: c */
    public final C7482jd f9412c;

    /* renamed from: d */
    public final C9433Ol1 f9413d;

    /* renamed from: e */
    public final C9433Ol1 f9414e;

    /* renamed from: f */
    public final C11211h41 f9415f;

    /* renamed from: g */
    public final AbstractC7902pd f9416g;

    /* renamed from: h */
    public final AbstractC7902pd f9417h;

    /* renamed from: i */
    public final AbstractC7902pd f9418i;

    /* renamed from: j */
    public final AbstractC7902pd f9419j;

    public C0844Mb(Object obj, InterfaceC12115mf2 interfaceC12115mf2, Object obj2) {
        this.f9410a = interfaceC12115mf2;
        this.f9411b = obj2;
        C7482jd c7482jd = new C7482jd(interfaceC12115mf2, obj, null, 60);
        this.f9412c = c7482jd;
        this.f9413d = AbstractC11621je0.m31648I(Boolean.FALSE);
        this.f9414e = AbstractC11621je0.m31648I(obj);
        this.f9415f = new C11211h41();
        new MY1(obj2, 3);
        AbstractC7902pd abstractC7902pd = c7482jd.f50151c;
        boolean z = abstractC7902pd instanceof C7621ld;
        AbstractC7902pd abstractC7902pd2 = z ? AbstractC12937rh0.f56329e : abstractC7902pd instanceof C7687md ? AbstractC12937rh0.f56330f : abstractC7902pd instanceof C7750nd ? AbstractC12937rh0.f56331g : AbstractC12937rh0.f56332h;
        this.f9416g = abstractC7902pd2;
        AbstractC7902pd abstractC7902pd3 = z ? AbstractC12937rh0.f56325a : abstractC7902pd instanceof C7687md ? AbstractC12937rh0.f56326b : abstractC7902pd instanceof C7750nd ? AbstractC12937rh0.f56327c : AbstractC12937rh0.f56328d;
        this.f9417h = abstractC7902pd3;
        this.f9418i = abstractC7902pd2;
        this.f9419j = abstractC7902pd3;
    }

    /* renamed from: a */
    public static final Object m4751a(C0844Mb c0844Mb, Object obj) {
        InterfaceC12115mf2 interfaceC12115mf2 = c0844Mb.f9410a;
        AbstractC7902pd abstractC7902pd = c0844Mb.f9419j;
        AbstractC7902pd abstractC7902pd2 = c0844Mb.f9418i;
        if (!AbstractC10379bz0.m10859k(abstractC7902pd2, c0844Mb.f9416g) || !AbstractC10379bz0.m10859k(abstractC7902pd, c0844Mb.f9417h)) {
            C12278nf2 c12278nf2 = (C12278nf2) interfaceC12115mf2;
            AbstractC7902pd abstractC7902pd3 = (AbstractC7902pd) c12278nf2.f53374a.invoke(obj);
            int mo32239b = abstractC7902pd3.mo32239b();
            boolean z = false;
            for (int i = 0; i < mo32239b; i++) {
                if (abstractC7902pd3.mo32238a(i) < abstractC7902pd2.mo32238a(i) || abstractC7902pd3.mo32238a(i) > abstractC7902pd.mo32238a(i)) {
                    abstractC7902pd3.mo32242e(C10987fk0.m29585q(abstractC7902pd3.mo32238a(i), abstractC7902pd2.mo32238a(i), abstractC7902pd.mo32238a(i)), i);
                    z = true;
                }
            }
            if (z) {
                return c12278nf2.f53375b.invoke(abstractC7902pd3);
            }
        }
        return obj;
    }

    /* renamed from: b */
    public static final void m4752b(C0844Mb c0844Mb) {
        C7482jd c7482jd = c0844Mb.f9412c;
        c7482jd.f50151c.mo32241d();
        c7482jd.f50152d = Long.MIN_VALUE;
        c0844Mb.f9413d.setValue(Boolean.FALSE);
    }

    /* renamed from: c */
    public static Object m4753c(C0844Mb c0844Mb, Object obj, InterfaceC6771id interfaceC6771id, InterfaceC8489yF interfaceC8489yF) {
        Object invoke = ((C12278nf2) c0844Mb.f9410a).f53375b.invoke(c0844Mb.f9412c.f50151c);
        Object m4754d = c0844Mb.m4754d();
        InterfaceC12115mf2 interfaceC12115mf2 = c0844Mb.f9410a;
        return C11211h41.m29979a(c0844Mb.f9415f, new C0631Jb(c0844Mb, invoke, new C11544j62(interfaceC6771id, interfaceC12115mf2, m4754d, obj, (AbstractC7902pd) ((C12278nf2) interfaceC12115mf2).f53374a.invoke(invoke)), c0844Mb.f9412c.f50152d, null), interfaceC8489yF);
    }

    /* renamed from: d */
    public final Object m4754d() {
        return this.f9412c.f50150b.getValue();
    }

    /* renamed from: e */
    public final Object m4755e(InterfaceC8489yF interfaceC8489yF, Object obj) {
        Object m29979a = C11211h41.m29979a(this.f9415f, new C0713Kb(this, obj, null), interfaceC8489yF);
        return m29979a == EnumC1281TG.f14601a ? m29979a : Ti2.f14964a;
    }

    public /* synthetic */ C0844Mb(Object obj, InterfaceC12115mf2 interfaceC12115mf2, Object obj2, int i) {
        this(obj, interfaceC12115mf2, (i & 4) != 0 ? null : obj2);
    }
}
