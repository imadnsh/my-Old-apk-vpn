package com.ironsource;

import com.ironsource.C3503M0;
import com.ironsource.InterfaceC4935c9;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.UUID;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.b1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4908b1 extends C5413x0 {

    /* renamed from: f */
    private final C5413x0 f34526f;

    /* renamed from: g */
    private final C3718Y0 f34527g;

    /* renamed from: h */
    private InterfaceC3307B2 f34528h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4908b1(C5413x0 c5413x0, AbstractC3377F0 abstractC3377F0, C3503M0.b bVar) {
        super(c5413x0, bVar);
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(bVar, "level");
        this.f34526f = c5413x0;
        C3718Y0 m20362a = C3751Zf.m20362a(abstractC3377F0, abstractC3377F0.m18257e().m18669c());
        AbstractC10379bz0.m10864p(m20362a, "getAdUnitPerformance(...)");
        this.f34527g = m20362a;
    }

    /* renamed from: a */
    public final void m21165a(InterfaceC3307B2 interfaceC3307B2) {
        this.f34528h = interfaceC3307B2;
    }

    /* renamed from: e */
    public final String m21167e(String str) {
        AbstractC10379bz0.m10865q(str, C3415H2.f28558s);
        String m22577c = C5142d.m22568b().m22577c(str);
        AbstractC10379bz0.m10864p(m22577c, "getDynamicDemandSourceIdFromServerData(...)");
        return m22577c;
    }

    /* renamed from: h */
    public final C3718Y0 m21168h() {
        return this.f34527g;
    }

    /* renamed from: i */
    public final InterfaceC3307B2 m21169i() {
        return this.f34528h;
    }

    /* renamed from: j */
    public final String m21170j() {
        return C5176p.m22887g().m22927f();
    }

    /* renamed from: k */
    public final C5366ua m21171k() {
        return C3751Zf.m20363a();
    }

    /* renamed from: l */
    public final InterfaceC4935c9.a m21172l() {
        return C4957dc.f34873x.m21535a().mo20166i();
    }

    /* renamed from: a */
    public final void m21166a(AbstractRunnableC4983a abstractRunnableC4983a) {
        AbstractC10379bz0.m10865q(abstractRunnableC4983a, "task");
        C4904ag.f34521a.m21156b(abstractRunnableC4983a);
    }

    /* renamed from: a */
    public final BaseAdAdapter<?, ?> m21162a(C3304B c3304b) {
        AbstractC10379bz0.m10865q(c3304b, "instanceData");
        return C5141c.m22536c().m22548a(c3304b.m17690v(), c3304b.m17677i(), c3304b.m17678j().mo17624b().m21758b());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4908b1(C4908b1 c4908b1, C3503M0.b bVar) {
        super(c4908b1, bVar);
        AbstractC10379bz0.m10865q(c4908b1, "adUnitTools");
        AbstractC10379bz0.m10865q(bVar, "level");
        this.f34526f = c4908b1.f34526f;
        this.f34527g = c4908b1.f34527g;
        this.f34528h = c4908b1.f34528h;
    }

    /* renamed from: a */
    public final BaseAdAdapter<?, ?> m21163a(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a, UUID uuid) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(uuid, "adId");
        return C5141c.m22536c().m22548a(networkSettings, enumC5137a, uuid);
    }

    /* renamed from: a */
    public final String m21164a(long j, String str) {
        AbstractC10379bz0.m10865q(str, "instanceName");
        String m23024a = IronSourceUtils.m23024a(j, str);
        AbstractC10379bz0.m10864p(m23024a, "getTransId(...)");
        return m23024a;
    }
}
