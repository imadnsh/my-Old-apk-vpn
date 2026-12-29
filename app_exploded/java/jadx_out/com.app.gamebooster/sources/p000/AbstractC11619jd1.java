package p000;

/* renamed from: jd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11619jd1 implements InterfaceC11564jD1 {

    /* renamed from: a */
    public Object f50157a;

    public AbstractC11619jd1(Object obj) {
        this.f50157a = obj;
    }

    /* renamed from: a */
    public void mo29488a(InterfaceC12711qF0 interfaceC12711qF0, Object obj, Object obj2) {
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
    }

    /* renamed from: b */
    public void mo31638b(InterfaceC12711qF0 interfaceC12711qF0) {
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
    }

    @Override // p000.InterfaceC11238hD1
    public final Object getValue(Object obj, InterfaceC12711qF0 interfaceC12711qF0) {
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
        return this.f50157a;
    }

    @Override // p000.InterfaceC11564jD1
    public final void setValue(Object obj, InterfaceC12711qF0 interfaceC12711qF0, Object obj2) {
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
        Object obj3 = this.f50157a;
        mo31638b(interfaceC12711qF0);
        this.f50157a = obj2;
        mo29488a(interfaceC12711qF0, obj3, obj2);
    }

    public final String toString() {
        return "ObservableProperty(value=" + this.f50157a + ')';
    }
}
