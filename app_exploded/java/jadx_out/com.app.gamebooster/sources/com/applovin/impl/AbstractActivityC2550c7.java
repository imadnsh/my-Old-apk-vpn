package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.C2590g7;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.impl.c7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractActivityC2550c7 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2782l f23863a;

    /* renamed from: b */
    private AbstractViewOnClickListenerC2841w2 f23864b;

    /* renamed from: com.applovin.impl.c7$a */
    public class a extends AbstractViewOnClickListenerC2841w2 {

        /* renamed from: e */
        final /* synthetic */ ArrayList f23865e;

        /* renamed from: f */
        final /* synthetic */ ArrayList f23866f;

        /* renamed from: g */
        final /* synthetic */ boolean f23867g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, ArrayList arrayList, ArrayList arrayList2, boolean z) {
            super(context);
            this.f23865e = arrayList;
            this.f23866f = arrayList2;
            this.f23867g = z;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: b */
        public int mo12001b() {
            return b.values().length;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: c */
        public List mo12002c(int i) {
            return i == b.TC_NETWORKS.ordinal() ? this.f23865e : this.f23866f;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: d */
        public int mo12003d(int i) {
            return i == b.TC_NETWORKS.ordinal() ? this.f23865e.size() : this.f23866f.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: e */
        public C2832v2 mo12004e(int i) {
            if (i == b.TC_NETWORKS.ordinal()) {
                return new C2502a5("TCF VENDORS (TC STRING)");
            }
            return new C2502a5(this.f23867g ? "ATP NETWORKS (AC STRING)" : "APPLOVIN PRIVACY SETTING");
        }
    }

    /* renamed from: com.applovin.impl.c7$b */
    public enum b {
        TC_NETWORKS,
        AC_NETWORKS
    }

    /* renamed from: a */
    private C2832v2 m12000a(String str, String str2) {
        return C2832v2.m15430a().m15454d(str).m15452c(str2).m15446a();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f23863a;
    }

    public void initialize(List<C2590g7> list, C2782l c2782l) {
        this.f23863a = c2782l;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String m13774a = AbstractC2727q0.m13769b().m13774a(this);
        boolean m12292b = c2782l.m14708t0().m12292b();
        if (!m12292b) {
            arrayList2.add(m12000a("Has User Consent", m13774a));
        }
        for (C2590g7 c2590g7 : list) {
            Boolean m12429a = c2590g7.m12429a();
            if (m12429a != null) {
                if (c2590g7.m12435f() == C2590g7.a.TCF_VENDOR) {
                    arrayList.add(m12000a(c2590g7.m12431b(), String.valueOf(m12429a)));
                } else if (c2590g7.m12435f() == C2590g7.a.ATP_NETWORK) {
                    arrayList2.add(m12000a(c2590g7.m12431b(), String.valueOf(m12429a)));
                }
            } else if (m12292b && c2590g7.m12435f() == C2590g7.a.ATP_NETWORK) {
                arrayList2.add(m12000a(c2590g7.m12431b(), m13774a));
            }
        }
        a aVar = new a(this, arrayList, arrayList2, m12292b);
        this.f23864b = aVar;
        aVar.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2912R.layout.mediation_debugger_list_view);
        setTitle("Network Consent Statuses");
        ((ListView) findViewById(C2912R.id.listView)).setAdapter((ListAdapter) this.f23864b);
    }
}
