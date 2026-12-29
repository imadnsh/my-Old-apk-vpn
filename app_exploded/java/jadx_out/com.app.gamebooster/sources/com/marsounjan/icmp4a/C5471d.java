package com.marsounjan.icmp4a;

import com.ironsource.C5115lf;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC10516cq0;
import p000.AbstractC12309nq0;
import p000.AbstractC12776qh2;
import p000.C10842eq0;
import p000.C11168gq0;
import p000.C11331hq0;
import p000.C11494iq0;
import p000.C11820kq0;
import p000.C12146mq0;
import p000.C12638pq0;
import p000.C13939xp0;
import p000.C8738Bp0;
import p000.Cg2;
import p000.EnumC11005fq0;
import p000.EnumC11657jq0;
import p000.EnumC11983lq0;
import p000.InterfaceC13776wp0;

/* renamed from: com.marsounjan.icmp4a.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5471d extends AbstractC10516cq0 {

    /* renamed from: e */
    public final int f38446e = 56;

    /* renamed from: f */
    public final byte[] f38447f = new byte[Math.max(576, 56) + 8];

    /* renamed from: g */
    public final C12638pq0 f38448g = new C12638pq0();

    @Override // p000.AbstractC10516cq0
    /* renamed from: a */
    public final byte[] mo24973a() {
        return this.f38447f;
    }

    @Override // p000.AbstractC10516cq0
    /* renamed from: b */
    public final int mo24974b() {
        return this.f38446e;
    }

    @Override // p000.AbstractC10516cq0
    /* renamed from: c */
    public final Object mo24975c(short s, short s2) {
        return new C10842eq0(s, s2);
    }

    @Override // p000.AbstractC10516cq0
    /* renamed from: d */
    public final AbstractC12776qh2 mo24976d() {
        return this.f38448g;
    }

    @Override // p000.AbstractC10516cq0
    /* renamed from: e */
    public final boolean mo24977e(Object obj) {
        AbstractC12309nq0 abstractC12309nq0 = (AbstractC12309nq0) obj;
        AbstractC10379bz0.m10865q(abstractC12309nq0, C5115lf.f35640n);
        if (!(abstractC12309nq0 instanceof C11331hq0)) {
            if (!(abstractC12309nq0 instanceof C11168gq0 ? true : abstractC12309nq0 instanceof C12146mq0 ? true : abstractC12309nq0 instanceof C11820kq0 ? true : abstractC12309nq0 instanceof C11494iq0)) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (((C11331hq0) abstractC12309nq0).f46620g != this.f42834c) {
            return false;
        }
        return true;
    }

    @Override // p000.AbstractC10516cq0
    /* renamed from: g */
    public final Cg2 mo24978g(int i, long j, Object obj) {
        Object obj2 = (AbstractC12309nq0) obj;
        if (obj2 instanceof C11331hq0) {
            return new C8738Bp0(((C11331hq0) obj2).f46620g & 65535, i, j);
        }
        if (obj2 instanceof C11168gq0) {
            EnumC11005fq0 enumC11005fq0 = ((C11168gq0) obj2).f45866g;
            return new C13939xp0(enumC11005fq0 != null ? enumC11005fq0.f45228b : "Destination Unreachable", (InterfaceC13776wp0) obj2);
        }
        if (obj2 instanceof C11494iq0) {
            return new C13939xp0("Packet too big. MTU: " + ((Object) String.valueOf(4294967295L & ((C11494iq0) obj2).f49575g)), (InterfaceC13776wp0) obj2);
        }
        if (obj2 instanceof C12146mq0) {
            EnumC11983lq0 enumC11983lq0 = ((C12146mq0) obj2).f52760g;
            return new C13939xp0(enumC11983lq0 != null ? enumC11983lq0.f51868b : "Time exceeded", (InterfaceC13776wp0) obj2);
        }
        if (!(obj2 instanceof C11820kq0)) {
            throw new NoWhenBranchMatchedException();
        }
        StringBuilder sb = new StringBuilder();
        EnumC11657jq0 enumC11657jq0 = ((C11820kq0) obj2).f51179g;
        sb.append(enumC11657jq0 != null ? enumC11657jq0.f50391b : "Parameter Problem");
        sb.append(" at ");
        sb.append((Object) String.valueOf(4294967295L & r1.f51180h));
        return new C13939xp0(sb.toString(), (InterfaceC13776wp0) obj2);
    }
}
