package com.ironsource;

import com.ironsource.InterfaceC3363E4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.r1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5265r1 implements InterfaceC5450z1 {

    /* renamed from: a */
    private final InterfaceC5357u1 f37138a;

    /* renamed from: b */
    private final InterfaceC3599R7 f37139b;

    /* renamed from: c */
    private final InterfaceC4938cc<Integer, Integer> f37140c;

    /* renamed from: d */
    private final InterfaceC3363E4 f37141d;

    /* renamed from: e */
    private List<InterfaceC5395w1> f37142e;

    public C5265r1(InterfaceC5357u1 interfaceC5357u1, InterfaceC3599R7 interfaceC3599R7, InterfaceC4938cc<Integer, Integer> interfaceC4938cc, InterfaceC3363E4 interfaceC3363E4) {
        AbstractC10379bz0.m10865q(interfaceC5357u1, "eventBaseData");
        AbstractC10379bz0.m10865q(interfaceC3599R7, "eventsManager");
        AbstractC10379bz0.m10865q(interfaceC4938cc, "eventsMapper");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        this.f37138a = interfaceC5357u1;
        this.f37139b = interfaceC3599R7;
        this.f37140c = interfaceC4938cc;
        this.f37141d = interfaceC3363E4;
        this.f37142e = new ArrayList();
    }

    /* renamed from: a */
    public final void m23529a(List<InterfaceC5395w1> list) {
        AbstractC10379bz0.m10865q(list, "<set-?>");
        this.f37142e = list;
    }

    /* renamed from: b */
    public final List<InterfaceC5395w1> m23531b() {
        return this.f37142e;
    }

    /* renamed from: b */
    private final JSONObject m23526b(List<? extends InterfaceC5395w1> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends InterfaceC5395w1> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo24440a(linkedHashMap);
        }
        return new JSONObject(linkedHashMap);
    }

    @Override // com.ironsource.InterfaceC5450z1
    /* renamed from: a */
    public void mo23528a(int i, List<InterfaceC5395w1> list) {
        AbstractC10379bz0.m10865q(list, "arrayList");
        try {
            Iterator<T> it = this.f37138a.mo24213a().iterator();
            while (it.hasNext()) {
                list.add((InterfaceC5395w1) it.next());
            }
            Iterator<InterfaceC5395w1> it2 = this.f37142e.iterator();
            while (it2.hasNext()) {
                list.add(it2.next());
            }
            this.f37139b.mo17760a(new C3526N5(this.f37140c.mo17801a(Integer.valueOf(i)).intValue(), this.f37141d.mo18200a(), m23526b(list)));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            System.out.println((Object) AbstractC8323vk.m35202m("LogRemote | Exception: ", e.getMessage()));
        }
    }

    public /* synthetic */ C5265r1(InterfaceC5357u1 interfaceC5357u1, InterfaceC3599R7 interfaceC3599R7, InterfaceC4938cc interfaceC4938cc, InterfaceC3363E4 interfaceC3363E4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC5357u1, interfaceC3599R7, interfaceC4938cc, (i & 8) != 0 ? new InterfaceC3363E4.a() : interfaceC3363E4);
    }

    @Override // com.ironsource.InterfaceC5450z1
    /* renamed from: a */
    public void mo23527a() {
        this.f37142e.clear();
    }

    @Override // com.ironsource.InterfaceC5450z1
    /* renamed from: a */
    public void mo23530a(InterfaceC5395w1... interfaceC5395w1Arr) {
        AbstractC10379bz0.m10865q(interfaceC5395w1Arr, "analyticsEventEntity");
        for (InterfaceC5395w1 interfaceC5395w1 : interfaceC5395w1Arr) {
            this.f37142e.add(interfaceC5395w1);
        }
    }
}
