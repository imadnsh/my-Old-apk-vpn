package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2590g7;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC8323vk;

/* renamed from: com.applovin.impl.n0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractActivityC2690n0 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2782l f25114a;

    /* renamed from: b */
    private AbstractViewOnClickListenerC2841w2 f25115b;

    /* renamed from: com.applovin.impl.n0$a */
    public class a extends AbstractViewOnClickListenerC2841w2 {

        /* renamed from: e */
        final /* synthetic */ List f25116e;

        /* renamed from: f */
        final /* synthetic */ List f25117f;

        /* renamed from: g */
        final /* synthetic */ List f25118g;

        /* renamed from: h */
        final /* synthetic */ List f25119h;

        /* renamed from: i */
        final /* synthetic */ List f25120i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List list, List list2, List list3, List list4, List list5) {
            super(context);
            this.f25116e = list;
            this.f25117f = list2;
            this.f25118g = list3;
            this.f25119h = list4;
            this.f25120i = list5;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: b */
        public int mo12001b() {
            return c.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: c */
        public List mo12002c(int i) {
            List list;
            boolean z = true;
            if (i == c.MISSING_TC_NETWORKS.ordinal()) {
                list = this.f25116e;
            } else if (i == c.MISSING_AC_NETWORKS.ordinal()) {
                list = this.f25117f;
            } else {
                z = false;
                list = i == c.LISTED_TC_NETWORKS.ordinal() ? this.f25118g : i == c.LISTED_AC_NETWORKS.ordinal() ? this.f25119h : this.f25120i;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractActivityC2690n0.this.m13501a((C2590g7) it.next(), z));
            }
            return arrayList;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: d */
        public int mo12003d(int i) {
            return i == c.MISSING_TC_NETWORKS.ordinal() ? this.f25116e.size() : i == c.MISSING_AC_NETWORKS.ordinal() ? this.f25117f.size() : i == c.LISTED_TC_NETWORKS.ordinal() ? this.f25118g.size() : i == c.LISTED_AC_NETWORKS.ordinal() ? this.f25119h.size() : this.f25120i.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: e */
        public C2832v2 mo12004e(int i) {
            return i == c.MISSING_TC_NETWORKS.ordinal() ? new C2502a5("MISSING TCF VENDORS (TC STRING)") : i == c.MISSING_AC_NETWORKS.ordinal() ? new C2502a5("MISSING ATP NETWORKS (AC STRING)") : i == c.LISTED_TC_NETWORKS.ordinal() ? new C2502a5("LISTED TCF VENDORS (TC STRING)") : i == c.LISTED_AC_NETWORKS.ordinal() ? new C2502a5("LISTED ATP NETWORKS (AC STRING)") : new C2502a5("NON-CONFIGURABLE NETWORKS");
        }
    }

    /* renamed from: com.applovin.impl.n0$b */
    public class b implements AbstractViewOnClickListenerC2841w2.a {
        public b() {
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
        /* renamed from: a */
        public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
            AbstractC2817t7.m15178a(c2832v2.m15434c(), c2832v2.m15433b(), AbstractActivityC2690n0.this);
        }
    }

    /* renamed from: com.applovin.impl.n0$c */
    public enum c {
        MISSING_TC_NETWORKS,
        MISSING_AC_NETWORKS,
        LISTED_TC_NETWORKS,
        LISTED_AC_NETWORKS,
        OTHER_NETWORKS
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f25114a;
    }

    public void initialize(List<C2590g7> list, List<C2590g7> list2, List<C2590g7> list3, List<C2590g7> list4, List<C2590g7> list5, C2782l c2782l) {
        this.f25114a = c2782l;
        a aVar = new a(this, list, list2, list3, list4, list5);
        this.f25115b = aVar;
        aVar.m15490a(new b());
        this.f25115b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2912R.layout.mediation_debugger_list_view);
        setTitle("Configured CMP Networks");
        ((ListView) findViewById(C2912R.id.listView)).setAdapter((ListAdapter) this.f25115b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C2832v2 m13501a(C2590g7 c2590g7, boolean z) {
        C2832v2.b m15430a = C2832v2.m15430a();
        boolean m12292b = this.f25114a.m14708t0().m12292b();
        C2590g7.a m12435f = c2590g7.m12435f();
        C2590g7.a aVar = C2590g7.a.TCF_VENDOR;
        if (m12435f == aVar || (c2590g7.m12435f() == C2590g7.a.ATP_NETWORK && m12292b)) {
            String m12432c = c2590g7.m12432c();
            String str = c2590g7.m12435f() == aVar ? "IAB Vendor ID: " : "Google ATP ID: ";
            C2832v2.b m15449b = m15430a.m15454d(m12432c).m15453d(z ? -65536 : -16777216).m15449b(m12432c);
            StringBuilder m35205p = AbstractC8323vk.m35205p(str);
            m35205p.append(c2590g7.m12433d());
            m15449b.m15444a(m35205p.toString()).m15445a(true);
        } else {
            m15430a.m15454d(c2590g7.m12431b());
        }
        return m15430a.m15446a();
    }
}
