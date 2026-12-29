package com.ironsource;

import com.ironsource.C3503M0;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.C12994s00;
import p000.T72;

/* renamed from: com.ironsource.Ud */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3659Ud implements InterfaceC3677Vd {

    /* renamed from: a */
    private final C4908b1 f29987a;

    /* renamed from: b */
    private final AbstractC3377F0 f29988b;

    /* renamed from: c */
    private final Function1 f29989c;

    public C3659Ud(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0, Function1 function1) {
        AbstractC10379bz0.m10865q(c4908b1, "adUnitTools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(function1, "createProviderTools");
        this.f29987a = c4908b1;
        this.f29988b = abstractC3377F0;
        this.f29989c = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final C4908b1 m19856a(C4908b1 c4908b1) {
        AbstractC10379bz0.m10865q(c4908b1, "tools");
        return new C4908b1(c4908b1, C3503M0.b.PROVIDER);
    }

    /* renamed from: b */
    private final List<NetworkSettings> m19859b(List<String> list) {
        Set m34829y1 = AbstractC8207tz.m34829y1(list);
        HashMap hashMap = new HashMap(list.size());
        for (NetworkSettings networkSettings : this.f29988b.m18265n()) {
            if (m34829y1.contains(networkSettings.getProviderInstanceName())) {
                hashMap.put(networkSettings.getProviderInstanceName(), networkSettings);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            NetworkSettings networkSettings2 = (NetworkSettings) hashMap.get((String) it.next());
            if (networkSettings2 != null) {
                arrayList.add(networkSettings2);
            }
        }
        return arrayList;
    }

    @Override // com.ironsource.InterfaceC3677Vd
    /* renamed from: a */
    public List<C5419x6> mo19860a(List<String> list) {
        AbstractC10379bz0.m10865q(list, C5142d.f36193k);
        if (list.isEmpty()) {
            return C12994s00.f56619a;
        }
        List<NetworkSettings> m19859b = m19859b(list);
        C3361E2 m19855a = m19855a();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m19859b, 10));
        Iterator<T> it = m19859b.iterator();
        while (it.hasNext()) {
            arrayList.add(m19857a(m19855a, (NetworkSettings) it.next()));
        }
        return arrayList;
    }

    public /* synthetic */ C3659Ud(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4908b1, abstractC3377F0, (i & 4) != 0 ? new T72(9) : function1);
    }

    /* renamed from: a */
    private final C5419x6 m19857a(C3361E2 c3361e2, NetworkSettings networkSettings) {
        C3412H c3412h = new C3412H(this.f29987a, this.f29988b, networkSettings);
        return new C5419x6((C4908b1) this.f29989c.invoke(this.f29987a), new C3304B(this.f29988b, networkSettings, c3361e2, new C5082k1(networkSettings, this.f29988b.mo17625b(networkSettings), this.f29988b.mo17624b().m21756a()), new C3415H2(networkSettings.getProviderInstanceName()), this.f29987a.m24639g(), true), c3412h);
    }

    /* renamed from: a */
    private final C3361E2 m19855a() {
        return new C3361E2("", IronSourceNetworkBridge.jsonObjectInit(), null, 0, "");
    }
}
