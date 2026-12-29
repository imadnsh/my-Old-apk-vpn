package com.marsounjan.icmp4a;

import com.ironsource.C5115lf;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10189aq0;
import p000.AbstractC10379bz0;
import p000.AbstractC10516cq0;
import p000.AbstractC12776qh2;
import p000.C10034Zp0;
import p000.C10679dq0;
import p000.C13939xp0;
import p000.C8738Bp0;
import p000.C9656Sp0;
import p000.C9764Up0;
import p000.C9818Vp0;
import p000.C9872Wp0;
import p000.C9926Xp0;
import p000.C9980Yp0;
import p000.Cg2;
import p000.EnumC9710Tp0;
import p000.InterfaceC13776wp0;

/* renamed from: com.marsounjan.icmp4a.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5470c extends AbstractC10516cq0 {

    /* renamed from: e */
    public final int f38443e = 56;

    /* renamed from: f */
    public final byte[] f38444f = new byte[Math.max(576, 56) + 8];

    /* renamed from: g */
    public final C10679dq0 f38445g = new C10679dq0();

    @Override // p000.AbstractC10516cq0
    /* renamed from: a */
    public final byte[] mo24973a() {
        return this.f38444f;
    }

    @Override // p000.AbstractC10516cq0
    /* renamed from: b */
    public final int mo24974b() {
        return this.f38443e;
    }

    @Override // p000.AbstractC10516cq0
    /* renamed from: c */
    public final Object mo24975c(short s, short s2) {
        return new C9656Sp0(s, s2);
    }

    @Override // p000.AbstractC10516cq0
    /* renamed from: d */
    public final AbstractC12776qh2 mo24976d() {
        return this.f38445g;
    }

    @Override // p000.AbstractC10516cq0
    /* renamed from: e */
    public final boolean mo24977e(Object obj) {
        AbstractC10189aq0 abstractC10189aq0 = (AbstractC10189aq0) obj;
        AbstractC10379bz0.m10865q(abstractC10189aq0, C5115lf.f35640n);
        if (!(abstractC10189aq0 instanceof C9818Vp0)) {
            if (!(abstractC10189aq0 instanceof C9764Up0 ? true : abstractC10189aq0 instanceof C9980Yp0 ? true : abstractC10189aq0 instanceof C10034Zp0 ? true : abstractC10189aq0 instanceof C9872Wp0)) {
                if (abstractC10189aq0 instanceof C9926Xp0) {
                    return false;
                }
                throw new NoWhenBranchMatchedException();
            }
        } else if (((C9818Vp0) abstractC10189aq0).f16493k != this.f42834c) {
            return false;
        }
        return true;
    }

    @Override // p000.AbstractC10516cq0
    /* renamed from: g */
    public final Cg2 mo24978g(int i, long j, Object obj) {
        Object obj2 = (AbstractC10189aq0) obj;
        if (obj2 instanceof C9818Vp0) {
            return new C8738Bp0(((C9818Vp0) obj2).f16493k & 65535, i, j);
        }
        if (obj2 instanceof C9764Up0) {
            EnumC9710Tp0 enumC9710Tp0 = ((C9764Up0) obj2).f15743k;
            return new C13939xp0(enumC9710Tp0 != null ? enumC9710Tp0.f15002b : "Destination Unreachable", (InterfaceC13776wp0) obj2);
        }
        if (obj2 instanceof C9980Yp0) {
            return new C13939xp0("Source Quench", (InterfaceC13776wp0) obj2);
        }
        if (obj2 instanceof C10034Zp0) {
            return new C13939xp0("Transport Time Exceeded", (InterfaceC13776wp0) obj2);
        }
        if (obj2 instanceof C9872Wp0) {
            return new C13939xp0("Parameter Problem at index " + ((int) ((C9872Wp0) obj2).f17199k), (InterfaceC13776wp0) obj2);
        }
        if (!(obj2 instanceof C9926Xp0)) {
            throw new NoWhenBranchMatchedException();
        }
        return new C13939xp0("Redirected to " + ((C9926Xp0) obj2).f18005k.getHostAddress(), (InterfaceC13776wp0) obj2);
    }
}
