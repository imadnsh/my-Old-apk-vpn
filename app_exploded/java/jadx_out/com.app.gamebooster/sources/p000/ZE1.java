package p000;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ZE1 extends AbstractC7995qz {

    /* renamed from: b */
    public final XD0 f19113b;

    /* renamed from: c */
    public final C1047Ph f19114c;

    public ZE1(XD0 xd0, InterfaceC14014yF0 interfaceC14014yF0) {
        super(interfaceC14014yF0);
        this.f19113b = xd0;
        AQ1 descriptor = interfaceC14014yF0.getDescriptor();
        AbstractC10379bz0.m10865q(descriptor, "elementDesc");
        this.f19114c = new C1047Ph(descriptor, 0);
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: a */
    public final Object mo760a() {
        return new ArrayList();
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: b */
    public final int mo761b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        AbstractC10379bz0.m10865q(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: c */
    public final Iterator mo762c(Object obj) {
        Object[] objArr = (Object[]) obj;
        AbstractC10379bz0.m10865q(objArr, "<this>");
        return AbstractC12586pY0.m33297y(objArr);
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        Object[] objArr = (Object[]) obj;
        AbstractC10379bz0.m10865q(objArr, "<this>");
        return objArr.length;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        AbstractC10379bz0.m10865q(null, "<this>");
        AbstractC7626li.m32282a0(null);
        throw null;
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return this.f19114c;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: h */
    public final Object mo766h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        AbstractC10379bz0.m10865q(arrayList, "<this>");
        XD0 xd0 = this.f19113b;
        AbstractC10379bz0.m10865q(xd0, "eClass");
        Object newInstance = Array.newInstance((Class<?>) AbstractC13019s81.m34065H(xd0), arrayList.size());
        AbstractC10379bz0.m10863o(newInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) newInstance);
        AbstractC10379bz0.m10864p(array, "toArray(...)");
        return array;
    }

    @Override // p000.AbstractC7995qz
    /* renamed from: i */
    public final void mo5716i(int i, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        AbstractC10379bz0.m10865q(arrayList, "<this>");
        arrayList.add(i, obj2);
    }
}
