package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannedString;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import io.sentry.android.core.C6954g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.j7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractActivityC2620j7 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2782l f24556a;

    /* renamed from: b */
    private List f24557b;

    /* renamed from: c */
    private List f24558c;

    /* renamed from: d */
    private AbstractViewOnClickListenerC2841w2 f24559d;

    /* renamed from: e */
    private List f24560e;

    /* renamed from: f */
    private List f24561f;

    /* renamed from: g */
    private ListView f24562g;

    /* renamed from: com.applovin.impl.j7$a */
    public class a extends AbstractViewOnClickListenerC2841w2 {
        public a(Context context) {
            super(context);
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: a */
        public C2832v2 mo12745a() {
            return new C2832v2.b(C2832v2.c.SECTION_CENTERED).m15454d("Select a network to load ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").m15446a();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: b */
        public int mo12001b() {
            return c.COUNT.ordinal();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: c */
        public List mo12002c(int i) {
            return i == c.BIDDERS.ordinal() ? AbstractActivityC2620j7.this.f24560e : AbstractActivityC2620j7.this.f24561f;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: d */
        public int mo12003d(int i) {
            return i == c.BIDDERS.ordinal() ? AbstractActivityC2620j7.this.f24560e.size() : AbstractActivityC2620j7.this.f24561f.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: e */
        public C2832v2 mo12004e(int i) {
            return i == c.BIDDERS.ordinal() ? new C2502a5("BIDDERS") : new C2502a5("WATERFALL");
        }
    }

    /* renamed from: com.applovin.impl.j7$b */
    public class b extends C2567e4 {

        /* renamed from: p */
        final /* synthetic */ C2859y2 f24564p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2606i3 c2606i3, Context context, C2859y2 c2859y2) {
            super(c2606i3, context);
            this.f24564p = c2859y2;
        }

        @Override // com.applovin.impl.C2567e4, com.applovin.impl.C2832v2
        /* renamed from: d */
        public int mo12147d() {
            if (AbstractActivityC2620j7.this.f24556a.m14710u0().m12940b() == null || !AbstractActivityC2620j7.this.f24556a.m14710u0().m12940b().equals(this.f24564p.m15773b())) {
                return 0;
            }
            return C2912R.drawable.applovin_ic_check_mark_borderless;
        }

        @Override // com.applovin.impl.C2567e4, com.applovin.impl.C2832v2
        /* renamed from: e */
        public int mo12148e() {
            if (AbstractActivityC2620j7.this.f24556a.m14710u0().m12940b() == null || !AbstractActivityC2620j7.this.f24556a.m14710u0().m12940b().equals(this.f24564p.m15773b())) {
                return super.mo12148e();
            }
            return -16776961;
        }

        @Override // com.applovin.impl.C2832v2
        /* renamed from: k */
        public SpannedString mo12746k() {
            return StringUtils.createSpannedString(this.f24564p.m15772a(), mo12150o() ? -16777216 : -7829368, 18, 1);
        }
    }

    /* renamed from: com.applovin.impl.j7$c */
    public enum c {
        BIDDERS,
        WATERFALL,
        COUNT
    }

    public AbstractActivityC2620j7() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f24556a;
    }

    public void initialize(List<C2859y2> list, List<C2859y2> list2, C2782l c2782l) {
        this.f24556a = c2782l;
        this.f24557b = list;
        this.f24558c = list2;
        this.f24560e = m12740a(list);
        this.f24561f = m12740a(list2);
        a aVar = new a(this);
        this.f24559d = aVar;
        aVar.m15490a(new C6954g(11, this, c2782l));
        this.f24559d.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Live Network");
        setContentView(C2912R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C2912R.id.listView);
        this.f24562g = listView;
        listView.setAdapter((ListAdapter) this.f24559d);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.f24560e = m12740a(this.f24557b);
        this.f24561f = m12740a(this.f24558c);
        this.f24559d.m15492c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12742a(C2782l c2782l, C2692n2 c2692n2, C2832v2 c2832v2) {
        List m15773b = m12738a(c2692n2).m15773b();
        if (m15773b.equals(c2782l.m14710u0().m12940b())) {
            c2782l.m14710u0().m12938a((List) null);
        } else {
            c2782l.m14710u0().m12938a(m15773b);
        }
        this.f24559d.notifyDataSetChanged();
    }

    /* renamed from: a */
    private List m12740a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2859y2 c2859y2 = (C2859y2) it.next();
            arrayList.add(new b(c2859y2.m15775d(), this, c2859y2));
        }
        return arrayList;
    }

    /* renamed from: a */
    private C2859y2 m12738a(C2692n2 c2692n2) {
        if (c2692n2.m13507b() == c.BIDDERS.ordinal()) {
            return (C2859y2) this.f24557b.get(c2692n2.m13506a());
        }
        return (C2859y2) this.f24558c.get(c2692n2.m13506a());
    }
}
