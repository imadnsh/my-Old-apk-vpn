package com.google.protobuf;

import p000.AbstractC7505jz;
import p000.AbstractC8264us;
import p000.C10071a50;
import p000.C1114Qh;
import p000.GD0;
import p000.InterfaceC12399oM1;
import p000.Q71;
import p000.W40;
import p000.ZZ0;

/* renamed from: com.google.protobuf.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3089h implements InterfaceC12399oM1 {

    /* renamed from: a */
    public final ZZ0 f27443a;

    /* renamed from: b */
    public final AbstractC3092k f27444b;

    /* renamed from: c */
    public final C10071a50 f27445c;

    public C3089h(AbstractC3092k abstractC3092k, C10071a50 c10071a50, ZZ0 zz0) {
        this.f27444b = abstractC3092k;
        c10071a50.getClass();
        this.f27445c = c10071a50;
        this.f27443a = zz0;
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: a */
    public final Object mo16758a() {
        ZZ0 zz0 = this.f27443a;
        return zz0 instanceof AbstractC3086e ? ((AbstractC3086e) zz0).newMutableInstance() : zz0.newBuilderForType().buildPartial();
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: b */
    public final void mo16759b(Object obj, Object obj2) {
        AbstractC3090i.m16791k(this.f27444b, obj, obj2);
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: c */
    public final void mo16760c(Object obj) {
        ((C3094m) this.f27444b).getClass();
        C3093l c3093l = ((AbstractC3086e) obj).unknownFields;
        if (c3093l.f27454e) {
            c3093l.f27454e = false;
        }
        this.f27445c.getClass();
        GD0.m2537s(obj);
        throw null;
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: d */
    public final boolean mo16761d(Object obj) {
        this.f27445c.getClass();
        GD0.m2537s(obj);
        throw null;
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: e */
    public final void mo16762e(Object obj, Q71 q71) {
        this.f27445c.getClass();
        GD0.m2537s(obj);
        throw null;
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: f */
    public final void mo16763f(Object obj, C3085d c3085d, W40 w40) {
        this.f27444b.mo16813a(obj);
        this.f27445c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: g */
    public final int mo16764g(AbstractC3086e abstractC3086e) {
        ((C3094m) this.f27444b).getClass();
        return abstractC3086e.unknownFields.hashCode();
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: h */
    public final int mo16765h(AbstractC3086e abstractC3086e) {
        ((C3094m) this.f27444b).getClass();
        C3093l c3093l = abstractC3086e.unknownFields;
        int i = c3093l.f27453d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < c3093l.f27450a; i3++) {
            int i4 = c3093l.f27451b[i3] >>> 3;
            i2 += AbstractC7505jz.m31823M0(3, (AbstractC8264us) c3093l.f27452c[i3]) + AbstractC7505jz.m31828R0(i4) + AbstractC7505jz.m31827Q0(2) + (AbstractC7505jz.m31827Q0(1) * 2);
        }
        c3093l.f27453d = i2;
        return i2;
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: i */
    public final boolean mo16766i(AbstractC3086e abstractC3086e, AbstractC3086e abstractC3086e2) {
        C3094m c3094m = (C3094m) this.f27444b;
        c3094m.getClass();
        C3093l c3093l = abstractC3086e.unknownFields;
        c3094m.getClass();
        return c3093l.equals(abstractC3086e2.unknownFields);
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: j */
    public final void mo16767j(Object obj, byte[] bArr, int i, int i2, C1114Qh c1114Qh) {
        AbstractC3086e abstractC3086e = (AbstractC3086e) obj;
        if (abstractC3086e.unknownFields == C3093l.f27449f) {
            abstractC3086e.unknownFields = new C3093l();
        }
        obj.getClass();
        throw new ClassCastException();
    }
}
