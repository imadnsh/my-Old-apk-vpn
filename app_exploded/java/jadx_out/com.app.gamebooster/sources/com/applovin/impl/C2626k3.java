package com.applovin.impl;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.applovin.impl.C2606i3;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.C2912R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.k3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2626k3 extends AbstractViewOnClickListenerC2841w2 {

    /* renamed from: e */
    private final C2606i3 f24607e;

    /* renamed from: f */
    private List f24608f;

    /* renamed from: g */
    private final List f24609g;

    /* renamed from: h */
    private final List f24610h;

    /* renamed from: i */
    private final List f24611i;

    /* renamed from: j */
    private final List f24612j;

    /* renamed from: k */
    private SpannedString f24613k;

    /* renamed from: com.applovin.impl.k3$a */
    public enum a {
        INTEGRATIONS,
        PERMISSIONS,
        CONFIGURATION,
        DEPENDENCIES,
        TEST_ADS,
        COUNT
    }

    public C2626k3(C2606i3 c2606i3, Context context) {
        super(context);
        this.f24607e = c2606i3;
        if (c2606i3.m12600q() == C2606i3.a.INVALID_INTEGRATION) {
            SpannableString spannableString = new SpannableString("Tap for more information");
            spannableString.setSpan(new AbsoluteSizeSpan(12, true), 0, spannableString.length(), 33);
            this.f24613k = new SpannedString(spannableString);
        } else {
            this.f24613k = new SpannedString("");
        }
        this.f24608f = m12790g();
        this.f24609g = m12782b(c2606i3.m12597n());
        this.f24610h = m12787e();
        this.f24611i = m12780a(c2606i3.m12589f());
        this.f24612j = m12792j();
        notifyDataSetChanged();
    }

    /* renamed from: f */
    private C2832v2 m12788f() {
        if (this.f24607e.m12581H()) {
            return null;
        }
        return C2832v2.m15430a().m15454d("Initialization Status").m15452c(m12789f(this.f24607e.m12592i())).m15445a(false).m15446a();
    }

    /* renamed from: g */
    private List m12790g() {
        ArrayList arrayList = new ArrayList(3);
        CollectionUtils.addObjectIfExists(m12791i(), arrayList);
        CollectionUtils.addObjectIfExists(m12786d(), arrayList);
        CollectionUtils.addObjectIfExists(m12788f(), arrayList);
        return arrayList;
    }

    /* renamed from: i */
    private C2832v2 m12791i() {
        C2832v2.b m15452c = C2832v2.m15430a().m15454d("SDK").m15452c(this.f24607e.m12599p());
        if (TextUtils.isEmpty(this.f24607e.m12599p())) {
            m15452c.m15441a(m12777a(this.f24607e.m12579F())).m15447b(m12781b(this.f24607e.m12579F()));
        }
        return m15452c.m15446a();
    }

    /* renamed from: j */
    private List m12792j() {
        ArrayList arrayList = new ArrayList(3);
        if (StringUtils.isValidString(this.f24607e.m12605v())) {
            arrayList.add(C2832v2.m15431a(C2832v2.c.DETAIL).m15454d(this.f24607e.m12605v()).m15446a());
        }
        if (this.f24607e.m12608y() == C2606i3.b.NOT_SUPPORTED) {
            return arrayList;
        }
        if (this.f24607e.m12602s() != null) {
            arrayList.add(m12784c(this.f24607e.m12602s()));
        }
        arrayList.add(m12778a(this.f24607e.m12608y()));
        return arrayList;
    }

    /* renamed from: a */
    public boolean m12793a(C2692n2 c2692n2) {
        return c2692n2.m13507b() == a.TEST_ADS.ordinal() && c2692n2.m13506a() == this.f24612j.size() - 1;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: b */
    public int mo12001b() {
        return a.COUNT.ordinal();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: c */
    public List mo12002c(int i) {
        return i == a.INTEGRATIONS.ordinal() ? this.f24608f : i == a.PERMISSIONS.ordinal() ? this.f24609g : i == a.CONFIGURATION.ordinal() ? this.f24610h : i == a.DEPENDENCIES.ordinal() ? this.f24611i : this.f24612j;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: d */
    public int mo12003d(int i) {
        return i == a.INTEGRATIONS.ordinal() ? this.f24608f.size() : i == a.PERMISSIONS.ordinal() ? this.f24609g.size() : i == a.CONFIGURATION.ordinal() ? this.f24610h.size() : i == a.DEPENDENCIES.ordinal() ? this.f24611i.size() : this.f24612j.size();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: e */
    public C2832v2 mo12004e(int i) {
        return i == a.INTEGRATIONS.ordinal() ? new C2502a5("INTEGRATIONS") : i == a.PERMISSIONS.ordinal() ? new C2502a5("PERMISSIONS") : i == a.CONFIGURATION.ordinal() ? new C2502a5("CONFIGURATION") : i == a.DEPENDENCIES.ordinal() ? new C2502a5("DEPENDENCIES") : new C2502a5("TEST ADS");
    }

    /* renamed from: h */
    public C2606i3 m12794h() {
        return this.f24607e;
    }

    /* renamed from: k */
    public void m12795k() {
        this.f24608f = m12790g();
    }

    public String toString() {
        return "MediatedNetworkListAdapter{}";
    }

    /* renamed from: a */
    private List m12780a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2634l1 c2634l1 = (C2634l1) it.next();
                arrayList.add(m12779a(c2634l1.m12879b(), c2634l1.m12878a(), c2634l1.m12880c(), true));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    private List m12782b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        if (list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2824u4 c2824u4 = (C2824u4) it.next();
                arrayList.add(m12779a(c2824u4.m15284b(), c2824u4.m15283a(), c2824u4.m15285c(), true));
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    private String m12789f(int i) {
        if (MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.getCode() != i && MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.getCode() != i && MaxAdapter.InitializationStatus.DOES_NOT_APPLY.getCode() != i) {
            if (MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() == i) {
                return "Failure";
            }
            if (MaxAdapter.InitializationStatus.INITIALIZING.getCode() == i) {
                return "Initializing...";
            }
            return "Not Initialized";
        }
        return "Initialized";
    }

    /* renamed from: a */
    private C2832v2 m12778a(C2606i3.b bVar) {
        C2832v2.b m15430a = C2832v2.m15430a();
        if (bVar == C2606i3.b.READY) {
            m15430a.m15442a(this.f26248a);
        }
        return m15430a.m15454d("Test Mode").m15452c(bVar.m12615c()).m15451c(bVar.m12616d()).m15449b("Restart Required").m15444a(bVar.m12614b()).m15445a(true).m15446a();
    }

    /* renamed from: b */
    private int m12781b(boolean z) {
        Context context;
        int i;
        if (z) {
            context = this.f26248a;
            i = C2912R.color.applovin_sdk_checkmarkColor;
        } else {
            context = this.f26248a;
            i = C2912R.color.applovin_sdk_xmarkColor;
        }
        return context.getColor(i);
    }

    /* renamed from: c */
    private C2832v2 m12784c(List list) {
        return C2832v2.m15430a().m15454d("Region/VPN Required").m15452c(CollectionUtils.implode(list, ", ", list.size())).m15446a();
    }

    /* renamed from: d */
    private C2832v2 m12786d() {
        C2832v2.b m15452c = C2832v2.m15430a().m15454d("Adapter").m15452c(this.f24607e.m12586c());
        if (TextUtils.isEmpty(this.f24607e.m12586c())) {
            m15452c.m15441a(m12777a(this.f24607e.m12609z())).m15447b(m12781b(this.f24607e.m12609z()));
        }
        return m15452c.m15446a();
    }

    /* renamed from: e */
    private List m12787e() {
        ArrayList arrayList = new ArrayList(1);
        if (this.f24607e.m12577D()) {
            arrayList.add(m12779a("Java 8", "For optimal performance, please enable Java 8 support. See: https://support.axon.ai/en/max/android/overview/integration", C2782l.m14561H0(), true));
        }
        return arrayList;
    }

    /* renamed from: c */
    private int m12783c(boolean z) {
        return z ? C2912R.drawable.applovin_ic_x_mark : C2912R.drawable.applovin_ic_warning;
    }

    /* renamed from: d */
    private int m12785d(boolean z) {
        Context context;
        int i;
        if (z) {
            context = this.f26248a;
            i = C2912R.color.applovin_sdk_xmarkColor;
        } else {
            context = this.f26248a;
            i = C2912R.color.applovin_sdk_warningColor;
        }
        return context.getColor(i);
    }

    /* renamed from: a */
    private C2832v2 m12779a(String str, String str2, boolean z, boolean z2) {
        return C2832v2.m15431a(z ? C2832v2.c.RIGHT_DETAIL : C2832v2.c.DETAIL).m15454d(str).m15443a(z ? null : this.f24613k).m15449b("Instructions").m15444a(str2).m15441a(z ? C2912R.drawable.applovin_ic_check_mark_bordered : m12783c(z2)).m15447b(z ? this.f26248a.getColor(C2912R.color.applovin_sdk_checkmarkColor) : m12785d(z2)).m15445a(!z).m15446a();
    }

    /* renamed from: a */
    private int m12777a(boolean z) {
        return z ? C2912R.drawable.applovin_ic_check_mark_bordered : C2912R.drawable.applovin_ic_x_mark;
    }
}
