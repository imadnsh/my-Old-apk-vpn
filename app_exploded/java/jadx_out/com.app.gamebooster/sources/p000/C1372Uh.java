package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: Uh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1372Uh extends AbstractC7995qz {

    /* renamed from: b */
    public final /* synthetic */ int f15645b;

    /* renamed from: c */
    public final AbstractC11424iP0 f15646c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1372Uh(InterfaceC14014yF0 interfaceC14014yF0, int i) {
        super(interfaceC14014yF0);
        this.f15645b = i;
        switch (i) {
            case 1:
                AbstractC10379bz0.m10865q(interfaceC14014yF0, "eSerializer");
                super(interfaceC14014yF0);
                AQ1 descriptor = interfaceC14014yF0.getDescriptor();
                AbstractC10379bz0.m10865q(descriptor, "elementDesc");
                this.f15646c = new C1047Ph(descriptor, 2);
                break;
            case 2:
                AbstractC10379bz0.m10865q(interfaceC14014yF0, "eSerializer");
                super(interfaceC14014yF0);
                AQ1 descriptor2 = interfaceC14014yF0.getDescriptor();
                AbstractC10379bz0.m10865q(descriptor2, "elementDesc");
                this.f15646c = new C1047Ph(descriptor2, 3);
                break;
            default:
                AbstractC10379bz0.m10865q(interfaceC14014yF0, "element");
                AQ1 descriptor3 = interfaceC14014yF0.getDescriptor();
                AbstractC10379bz0.m10865q(descriptor3, "elementDesc");
                this.f15646c = new C1047Ph(descriptor3, 1);
                break;
        }
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: a */
    public final Object mo760a() {
        switch (this.f15645b) {
            case 0:
                return new ArrayList();
            case 1:
                return new HashSet();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: b */
    public final int mo761b(Object obj) {
        switch (this.f15645b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                AbstractC10379bz0.m10865q(arrayList, "<this>");
                return arrayList.size();
            case 1:
                HashSet hashSet = (HashSet) obj;
                AbstractC10379bz0.m10865q(hashSet, "<this>");
                return hashSet.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                AbstractC10379bz0.m10865q(linkedHashSet, "<this>");
                return linkedHashSet.size();
        }
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: c */
    public final Iterator mo762c(Object obj) {
        Collection collection = (Collection) obj;
        AbstractC10379bz0.m10865q(collection, "<this>");
        return collection.iterator();
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: d */
    public final int mo763d(Object obj) {
        Collection collection = (Collection) obj;
        AbstractC10379bz0.m10865q(collection, "<this>");
        return collection.size();
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: g */
    public final Object mo765g(Object obj) {
        switch (this.f15645b) {
            case 0:
                AbstractC10379bz0.m10865q(null, "<this>");
                return new ArrayList((Collection) null);
            case 1:
                AbstractC10379bz0.m10865q(null, "<this>");
                return new HashSet((Collection) null);
            default:
                AbstractC10379bz0.m10865q(null, "<this>");
                return new LinkedHashSet((Collection) null);
        }
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        switch (this.f15645b) {
        }
        return (C1047Ph) this.f15646c;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: h */
    public final Object mo766h(Object obj) {
        switch (this.f15645b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                AbstractC10379bz0.m10865q(arrayList, "<this>");
                return arrayList;
            case 1:
                HashSet hashSet = (HashSet) obj;
                AbstractC10379bz0.m10865q(hashSet, "<this>");
                return hashSet;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                AbstractC10379bz0.m10865q(linkedHashSet, "<this>");
                return linkedHashSet;
        }
    }

    @Override // p000.AbstractC7995qz
    /* renamed from: i */
    public final void mo5716i(int i, Object obj, Object obj2) {
        switch (this.f15645b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                AbstractC10379bz0.m10865q(arrayList, "<this>");
                arrayList.add(i, obj2);
                break;
            case 1:
                HashSet hashSet = (HashSet) obj;
                AbstractC10379bz0.m10865q(hashSet, "<this>");
                hashSet.add(obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                AbstractC10379bz0.m10865q(linkedHashSet, "<this>");
                linkedHashSet.add(obj2);
                break;
        }
    }
}
