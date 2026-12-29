package com.adjust.sdk.sig;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.adjust.sdk.sig.m2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2427m2 implements InterfaceC2422l2, InterfaceC2399h {

    /* renamed from: a */
    public final InterfaceC2422l2 f23019a;

    /* renamed from: b */
    public final String f23020b;

    /* renamed from: c */
    public final Set f23021c;

    public C2427m2(InterfaceC2422l2 interfaceC2422l2) {
        Set set;
        this.f23019a = interfaceC2422l2;
        this.f23020b = interfaceC2422l2.mo11392b() + '?';
        if (interfaceC2422l2 instanceof InterfaceC2399h) {
            set = ((InterfaceC2399h) interfaceC2422l2).mo11393c();
        } else {
            HashSet hashSet = new HashSet(interfaceC2422l2.mo11395e());
            int mo11395e = interfaceC2422l2.mo11395e();
            for (int i = 0; i < mo11395e; i++) {
                hashSet.add(interfaceC2422l2.mo11390a(i));
            }
            set = hashSet;
        }
        this.f23021c = set;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: a */
    public final String mo11390a(int i) {
        return this.f23019a.mo11390a(i);
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: b */
    public final InterfaceC2422l2 mo11391b(int i) {
        return this.f23019a.mo11391b(i);
    }

    @Override // com.adjust.sdk.sig.InterfaceC2399h
    /* renamed from: c */
    public final Set mo11393c() {
        return this.f23021c;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: d */
    public final AbstractC2442p2 mo11394d() {
        return this.f23019a.mo11394d();
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: e */
    public final int mo11395e() {
        return this.f23019a.mo11395e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2427m2) && AbstractC2396g1.m11406a(this.f23019a, ((C2427m2) obj).f23019a);
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    public final List getAnnotations() {
        return this.f23019a.getAnnotations();
    }

    public final int hashCode() {
        return this.f23019a.hashCode() * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f23019a);
        sb.append('?');
        return sb.toString();
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: a */
    public final boolean mo11409a() {
        return this.f23019a.mo11409a();
    }

    @Override // com.adjust.sdk.sig.InterfaceC2422l2
    /* renamed from: b */
    public final String mo11392b() {
        return this.f23020b;
    }
}
