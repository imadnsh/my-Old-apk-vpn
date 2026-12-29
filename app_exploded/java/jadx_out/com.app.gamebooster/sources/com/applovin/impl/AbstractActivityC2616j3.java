package com.applovin.impl;

import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.AbstractC2552d;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2606i3;
import com.applovin.impl.C2626k3;
import com.applovin.impl.sdk.C2782l;
import com.applovin.mediation.MaxDebuggerMultiAdActivity;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* renamed from: com.applovin.impl.j3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractActivityC2616j3 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2626k3 f24539a;

    /* renamed from: b */
    private ListView f24540b;

    /* renamed from: com.applovin.impl.j3$a */
    public class a implements AbstractViewOnClickListenerC2841w2.a {

        /* renamed from: a */
        final /* synthetic */ C2606i3 f24541a;

        /* renamed from: com.applovin.impl.j3$a$a, reason: collision with other inner class name */
        public class C8612a implements AbstractC2552d.b {
            public C8612a() {
            }

            @Override // com.applovin.impl.AbstractC2552d.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo1803a(MaxDebuggerMultiAdActivity maxDebuggerMultiAdActivity) {
                maxDebuggerMultiAdActivity.initialize(a.this.f24541a);
            }
        }

        public a(C2606i3 c2606i3) {
            this.f24541a = c2606i3;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
        /* renamed from: a */
        public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
            if (c2692n2.m13507b() != C2626k3.a.TEST_ADS.ordinal()) {
                AbstractC2817t7.m15178a(c2832v2.m15434c(), c2832v2.m15433b(), AbstractActivityC2616j3.this);
                return;
            }
            C2782l m12598o = this.f24541a.m12598o();
            C2606i3.b m12608y = this.f24541a.m12608y();
            if (!AbstractActivityC2616j3.this.f24539a.m12793a(c2692n2)) {
                AbstractC2817t7.m15178a(c2832v2.m15434c(), c2832v2.m15433b(), AbstractActivityC2616j3.this);
                return;
            }
            if (C2606i3.b.READY == m12608y) {
                AbstractC2552d.m12027a(AbstractActivityC2616j3.this, MaxDebuggerMultiAdActivity.class, m12598o.m14679e(), new C8612a());
            } else if (C2606i3.b.DISABLED != m12608y) {
                AbstractC2817t7.m15178a(c2832v2.m15434c(), c2832v2.m15433b(), AbstractActivityC2616j3.this);
            } else {
                m12598o.m14710u0().m12936a();
                AbstractC2817t7.m15178a(c2832v2.m15434c(), c2832v2.m15433b(), AbstractActivityC2616j3.this);
            }
        }
    }

    public AbstractActivityC2616j3() {
        this.communicatorTopics.add("adapter_initialization_status");
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        C2626k3 c2626k3 = this.f24539a;
        if (c2626k3 != null) {
            return c2626k3.m12794h().m12598o();
        }
        return null;
    }

    public void initialize(C2606i3 c2606i3) {
        setTitle(c2606i3.m12590g());
        C2626k3 c2626k3 = new C2626k3(c2606i3, this);
        this.f24539a = c2626k3;
        c2626k3.m15490a(new a(c2606i3));
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2912R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C2912R.id.listView);
        this.f24540b = listView;
        listView.setAdapter((ListAdapter) this.f24539a);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if (this.f24539a.m12794h().m12585b().equals(appLovinCommunicatorMessage.getMessageData().getString("adapter_class", ""))) {
            this.f24539a.m12795k();
            this.f24539a.m15492c();
        }
    }
}
