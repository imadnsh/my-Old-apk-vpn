package p000;

import java.lang.reflect.Field;

/* renamed from: Ht */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0522Ht extends AbstractC0731Kt implements InterfaceC1380Up {

    /* renamed from: f */
    public final Object f6051f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0522Ht(Field field, boolean z, Object obj) {
        super(field, z, false);
        AbstractC10379bz0.m10865q(field, "field");
        this.f6051f = obj;
    }

    @Override // p000.AbstractC0731Kt, p000.InterfaceC0059At
    public final Object call(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "args");
        mo2436d(objArr);
        ((Field) this.f13420a).set(this.f6051f, AbstractC7626li.m32303v0(objArr));
        return Ti2.f14964a;
    }
}
