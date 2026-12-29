package p000;

import java.util.Iterator;

/* renamed from: Pr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC9499Pr1 extends AbstractC7995qz {

    /* renamed from: b */
    public final C9445Or1 f11934b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC9499Pr1(InterfaceC14014yF0 interfaceC14014yF0) {
        super(interfaceC14014yF0);
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "primitiveSerializer");
        this.f11934b = new C9445Or1(interfaceC14014yF0.getDescriptor());
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: a */
    public final Object mo760a() {
        return (AbstractC9391Nr1) mo765g(mo5208j());
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: b */
    public final int mo761b(Object obj) {
        AbstractC9391Nr1 abstractC9391Nr1 = (AbstractC9391Nr1) obj;
        AbstractC10379bz0.m10865q(abstractC9391Nr1, "<this>");
        return abstractC9391Nr1.mo4985d();
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: c */
    public final Iterator mo762c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // p000.AbstractC7648m0, p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return m32346e(interfaceC0415GM);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return this.f11934b;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: h */
    public final Object mo766h(Object obj) {
        AbstractC9391Nr1 abstractC9391Nr1 = (AbstractC9391Nr1) obj;
        AbstractC10379bz0.m10865q(abstractC9391Nr1, "<this>");
        return abstractC9391Nr1.mo4983a();
    }

    @Override // p000.AbstractC7995qz
    /* renamed from: i */
    public final void mo5716i(int i, Object obj, Object obj2) {
        AbstractC10379bz0.m10865q((AbstractC9391Nr1) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    /* renamed from: j */
    public abstract Object mo5208j();

    /* renamed from: k */
    public abstract void mo5209k(InterfaceC7592lC interfaceC7592lC, Object obj, int i);

    @Override // p000.AbstractC7995qz, p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        int mo763d = mo763d(obj);
        C9445Or1 c9445Or1 = this.f11934b;
        InterfaceC7592lC mo3403t = i00.mo3403t(c9445Or1, mo763d);
        mo5209k(mo3403t, obj, mo763d);
        mo3403t.mo3508b(c9445Or1);
    }
}
