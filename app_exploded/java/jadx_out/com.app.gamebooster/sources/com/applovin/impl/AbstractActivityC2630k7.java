package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannedString;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.k7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractActivityC2630k7 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2782l f24647a;

    /* renamed from: b */
    private List f24648b;

    /* renamed from: c */
    private AbstractViewOnClickListenerC2841w2 f24649c;

    /* renamed from: d */
    private List f24650d;

    /* renamed from: e */
    private ListView f24651e;

    /* renamed from: com.applovin.impl.k7$a */
    public class a extends AbstractViewOnClickListenerC2841w2 {

        /* renamed from: e */
        final /* synthetic */ List f24652e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List list) {
            super(context);
            this.f24652e = list;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: a */
        public C2832v2 mo12745a() {
            return new C2832v2.b(C2832v2.c.SECTION_CENTERED).m15454d("Select a network to load test ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").m15446a();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: b */
        public int mo12001b() {
            return 1;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: c */
        public List mo12002c(int i) {
            return AbstractActivityC2630k7.this.f24650d;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: d */
        public int mo12003d(int i) {
            return this.f24652e.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: e */
        public C2832v2 mo12004e(int i) {
            return new C2502a5("TEST MODE NETWORKS");
        }
    }

    /* renamed from: com.applovin.impl.k7$b */
    public class b implements AbstractViewOnClickListenerC2841w2.a {

        /* renamed from: a */
        final /* synthetic */ List f24654a;

        /* renamed from: b */
        final /* synthetic */ C2782l f24655b;

        public b(List list, C2782l c2782l) {
            this.f24654a = list;
            this.f24655b = c2782l;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
        /* renamed from: a */
        public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
            List m12604u = ((C2606i3) this.f24654a.get(c2692n2.m13506a())).m12604u();
            if (m12604u.equals(this.f24655b.m14710u0().m12940b())) {
                this.f24655b.m14710u0().m12938a((List) null);
            } else {
                this.f24655b.m14710u0().m12938a(m12604u);
            }
            AbstractActivityC2630k7.this.f24649c.notifyDataSetChanged();
        }
    }

    /* renamed from: com.applovin.impl.k7$c */
    public class c extends C2567e4 {

        /* renamed from: p */
        final /* synthetic */ C2606i3 f24657p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2606i3 c2606i3, Context context, C2606i3 c2606i32) {
            super(c2606i3, context);
            this.f24657p = c2606i32;
        }

        @Override // com.applovin.impl.C2567e4, com.applovin.impl.C2832v2
        /* renamed from: d */
        public int mo12147d() {
            if (this.f24657p.m12604u().equals(AbstractActivityC2630k7.this.f24647a.m14710u0().m12940b())) {
                return C2912R.drawable.applovin_ic_check_mark_borderless;
            }
            return 0;
        }

        @Override // com.applovin.impl.C2567e4, com.applovin.impl.C2832v2
        /* renamed from: e */
        public int mo12148e() {
            if (this.f24657p.m12604u().equals(AbstractActivityC2630k7.this.f24647a.m14710u0().m12940b())) {
                return -16776961;
            }
            return super.mo12148e();
        }

        @Override // com.applovin.impl.C2832v2
        /* renamed from: k */
        public SpannedString mo12746k() {
            return StringUtils.createSpannedString(this.f24657p.m12590g(), mo12150o() ? -16777216 : -7829368, 18, 1);
        }
    }

    public AbstractActivityC2630k7() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f24647a;
    }

    public void initialize(List<C2606i3> list, C2782l c2782l) {
        this.f24647a = c2782l;
        this.f24648b = list;
        this.f24650d = m12857a(list);
        a aVar = new a(this, list);
        this.f24649c = aVar;
        aVar.m15490a(new b(list, c2782l));
        this.f24649c.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Test Mode Network");
        setContentView(C2912R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C2912R.id.listView);
        this.f24651e = listView;
        listView.setAdapter((ListAdapter) this.f24649c);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.f24650d = m12857a(this.f24648b);
        this.f24649c.notifyDataSetChanged();
    }

    /* renamed from: a */
    private List m12857a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2606i3 c2606i3 = (C2606i3) it.next();
            arrayList.add(new c(c2606i3, this, c2606i3));
        }
        return arrayList;
    }
}
