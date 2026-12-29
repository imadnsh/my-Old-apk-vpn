package p000;

import java.util.Collection;

/* renamed from: xF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13853xF1 extends AbstractC12875rF1 implements InterfaceC10249bA0 {

    /* renamed from: a */
    public final C9576Rc0 f60246a;

    public C13853xF1(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        this.f60246a = c9576Rc0;
    }

    @Override // p000.InterfaceC10249bA0
    /* renamed from: a */
    public final C10590dF1 mo132a(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C13853xF1) {
            return AbstractC10379bz0.m10859k(this.f60246a, ((C13853xF1) obj).f60246a);
        }
        return false;
    }

    @Override // p000.InterfaceC10249bA0
    public final /* bridge */ /* synthetic */ Collection getAnnotations() {
        return C12994s00.f56619a;
    }

    public final int hashCode() {
        return this.f60246a.hashCode();
    }

    public final String toString() {
        return C13853xF1.class.getName() + ": " + this.f60246a;
    }
}
