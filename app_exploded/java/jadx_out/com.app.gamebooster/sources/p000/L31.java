package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class L31 extends M31 implements IE0 {
    public L31(Class cls, String str, String str2, int i) {
        super(AbstractC7854ot.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // p000.AbstractC7854ot
    public final SD0 computeReflected() {
        return IF1.f6249a.mo3772f(this);
    }

    /* renamed from: e */
    public void mo1513e(Object obj, Object obj2) {
        ((WD0) getSetter()).call(obj, obj2);
    }

    public Object get(Object obj) {
        return ((WD0) getGetter()).call(obj);
    }

    @Override // p000.InterfaceC11241hF0
    public final Object getDelegate(Object obj) {
        return ((IE0) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    @Override // p000.InterfaceC12711qF0
    public final InterfaceC11078gF0 getGetter() {
        return ((IE0) getReflected()).getGetter();
    }

    @Override // p000.NE0
    public final HE0 getSetter() {
        return ((IE0) getReflected()).getSetter();
    }
}
