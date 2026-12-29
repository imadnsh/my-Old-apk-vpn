package p000;

import java.util.Map;

/* renamed from: sr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8128sr implements InterfaceC0569Id {

    /* renamed from: a */
    public final AbstractC11247hI0 f57271a;

    /* renamed from: b */
    public final C9576Rc0 f57272b;

    /* renamed from: c */
    public final Map f57273c;

    /* renamed from: d */
    public final Object f57274d;

    public C8128sr(AbstractC11247hI0 abstractC11247hI0, C9576Rc0 c9576Rc0, Map map) {
        AbstractC10379bz0.m10865q(abstractC11247hI0, "builtIns");
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        this.f57271a = abstractC11247hI0;
        this.f57272b = c9576Rc0;
        this.f57273c = map;
        this.f57274d = AbstractC13019s81.m34079V(OM0.f10862b, new C6733i2(this, 4));
    }

    @Override // p000.InterfaceC0569Id
    /* renamed from: a */
    public final Map mo2125a() {
        return this.f57273c;
    }

    @Override // p000.InterfaceC0569Id
    /* renamed from: b */
    public final C9576Rc0 mo3619b() {
        return this.f57272b;
    }

    @Override // p000.InterfaceC0569Id
    public final IX1 getSource() {
        return IX1.f6443j9;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC0569Id
    public final AbstractC13206tI0 getType() {
        Object value = this.f57274d.getValue();
        AbstractC10379bz0.m10864p(value, "getValue(...)");
        return (AbstractC13206tI0) value;
    }
}
