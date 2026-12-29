package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XK1 extends AbstractC0017AF implements A90 {

    /* renamed from: f */
    public final A90 f17607f;

    /* renamed from: g */
    public final InterfaceC0481HG f17608g;

    /* renamed from: h */
    public final int f17609h;

    /* renamed from: i */
    public InterfaceC0481HG f17610i;

    /* renamed from: j */
    public InterfaceC8489yF f17611j;

    public XK1(A90 a90, InterfaceC0481HG interfaceC0481HG) {
        super(C1275TA.f14513c, C12505p00.f54523a);
        this.f17607f = a90;
        this.f17608g = interfaceC0481HG;
        this.f17609h = ((Number) interfaceC0481HG.fold(0, new C0546IG(19, (byte) 0))).intValue();
    }

    /* renamed from: d */
    public final Object m8193d(InterfaceC8489yF interfaceC8489yF, Object obj) {
        InterfaceC0481HG context = interfaceC8489yF.getContext();
        AbstractC13426uh0.m34977v(context);
        InterfaceC0481HG interfaceC0481HG = this.f17610i;
        if (interfaceC0481HG != context) {
            if (interfaceC0481HG instanceof C0361FV) {
                throw new IllegalStateException(AbstractC13977y12.m35973e0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((C0361FV) interfaceC0481HG).f4280b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new C2025ca(this, 10))).intValue() != this.f17609h) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f17608g + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f17610i = context;
        }
        this.f17611j = interfaceC8489yF;
        InterfaceC9040He0 interfaceC9040He0 = ZK1.f19194a;
        A90 a90 = this.f17607f;
        AbstractC10379bz0.m10863o(a90, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object invoke = interfaceC9040He0.invoke(a90, obj, this);
        if (!AbstractC10379bz0.m10859k(invoke, EnumC1281TG.f14601a)) {
            this.f17611j = null;
        }
        return invoke;
    }

    @Override // p000.A90
    public final Object emit(Object obj, InterfaceC8489yF interfaceC8489yF) {
        try {
            Object m8193d = m8193d(interfaceC8489yF, obj);
            return m8193d == EnumC1281TG.f14601a ? m8193d : Ti2.f14964a;
        } catch (Throwable th) {
            this.f17610i = new C0361FV(interfaceC8489yF.getContext(), th);
            throw th;
        }
    }

    @Override // p000.AbstractC7556km, p000.InterfaceC1345UG
    public final InterfaceC1345UG getCallerFrame() {
        InterfaceC8489yF interfaceC8489yF = this.f17611j;
        if (interfaceC8489yF instanceof InterfaceC1345UG) {
            return (InterfaceC1345UG) interfaceC8489yF;
        }
        return null;
    }

    @Override // p000.AbstractC0017AF, p000.InterfaceC8489yF
    public final InterfaceC0481HG getContext() {
        InterfaceC0481HG interfaceC0481HG = this.f17610i;
        return interfaceC0481HG == null ? C12505p00.f54523a : interfaceC0481HG;
    }

    @Override // p000.AbstractC7556km
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Throwable m31478a = C11574jI1.m31478a(obj);
        if (m31478a != null) {
            this.f17610i = new C0361FV(getContext(), m31478a);
        }
        InterfaceC8489yF interfaceC8489yF = this.f17611j;
        if (interfaceC8489yF != null) {
            interfaceC8489yF.resumeWith(obj);
        }
        return EnumC1281TG.f14601a;
    }
}
