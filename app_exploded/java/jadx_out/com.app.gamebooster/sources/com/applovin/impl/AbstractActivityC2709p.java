package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.AbstractActivityC2709p;
import com.applovin.impl.AbstractC2552d;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerWaterfallSegmentsActivity;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.List;
import p000.C1531X5;

/* renamed from: com.applovin.impl.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractActivityC2709p extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2689n f25199a;

    /* renamed from: b */
    private C2782l f25200b;

    /* renamed from: c */
    private AbstractViewOnClickListenerC2841w2 f25201c;

    /* renamed from: com.applovin.impl.p$a */
    public class a extends AbstractViewOnClickListenerC2841w2 {

        /* renamed from: e */
        final /* synthetic */ C2689n f25202e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, C2689n c2689n) {
            super(context);
            this.f25202e = c2689n;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: b */
        public int mo12001b() {
            return this.f25202e.m13500g().size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: c */
        public List mo12002c(int i) {
            ArrayList arrayList = new ArrayList();
            C2699o c2699o = (C2699o) this.f25202e.m13500g().get(i);
            arrayList.add(AbstractActivityC2709p.this.m13640c(c2699o.m13538c()));
            if (c2699o.m13537b() != null) {
                arrayList.add(AbstractActivityC2709p.this.m13630a("AB Test Experiment Name", c2699o.m13537b()));
            }
            C2718p8 m13539d = c2699o.m13539d();
            AbstractActivityC2709p abstractActivityC2709p = AbstractActivityC2709p.this;
            arrayList.add(abstractActivityC2709p.m13630a("Device ID Targeting", abstractActivityC2709p.m13632a(m13539d.m13715a())));
            AbstractActivityC2709p abstractActivityC2709p2 = AbstractActivityC2709p.this;
            arrayList.add(abstractActivityC2709p2.m13630a("Device Type Targeting", abstractActivityC2709p2.m13638b(m13539d.m13716b())));
            if (m13539d.m13717c() != null) {
                arrayList.add(AbstractActivityC2709p.this.m13631a(m13539d.m13717c()));
            }
            return arrayList;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: d */
        public int mo12003d(int i) {
            C2699o c2699o = (C2699o) this.f25202e.m13500g().get(i);
            return (c2699o.m13537b() != null ? 1 : 0) + 3 + (c2699o.m13539d().m13717c() != null ? 1 : 0);
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: e */
        public C2832v2 mo12004e(int i) {
            return i == b.TARGETED_WATERFALL.ordinal() ? new C2502a5("TARGETED WATERFALL FOR CURRENT DEVICE") : i == b.OTHER_WATERFALLS.ordinal() ? new C2502a5("OTHER WATERFALLS") : new C2502a5("");
        }
    }

    /* renamed from: com.applovin.impl.p$b */
    public enum b {
        TARGETED_WATERFALL,
        OTHER_WATERFALLS
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f25200b;
    }

    public void initialize(C2689n c2689n, C2782l c2782l) {
        this.f25199a = c2689n;
        this.f25200b = c2782l;
        a aVar = new a(this, c2689n);
        this.f25201c = aVar;
        aVar.m15490a(new C1531X5(this, c2782l, c2689n, 23));
        this.f25201c.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2912R.layout.mediation_debugger_list_view);
        setTitle(this.f25199a.m13497d());
        ListView listView = (ListView) findViewById(C2912R.id.listView);
        listView.setAdapter((ListAdapter) this.f25201c);
        listView.setDividerHeight(0);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractViewOnClickListenerC2841w2 abstractViewOnClickListenerC2841w2 = this.f25201c;
        if (abstractViewOnClickListenerC2841w2 != null) {
            abstractViewOnClickListenerC2841w2.m15490a((AbstractViewOnClickListenerC2841w2.a) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m13638b(String str) {
        if (str.equals("phone")) {
            return "Phones";
        }
        if (str.equals("tablet")) {
            return "Tablets";
        }
        return "All";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public C2832v2 m13640c(String str) {
        return C2832v2.m15431a(C2832v2.c.RIGHT_DETAIL).m15448b(StringUtils.createSpannedString(str, -16777216, 18, 1)).m15442a(this).m15445a(true).m15446a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13636a(final C2782l c2782l, final C2689n c2689n, final C2692n2 c2692n2, C2832v2 c2832v2) {
        if (c2692n2.m13506a() == 0) {
            final int i = 0;
            AbstractC2552d.m12027a(this, MaxDebuggerAdUnitDetailActivity.class, c2782l.m14679e(), new AbstractC2552d.b() { // from class: EA2
                @Override // com.applovin.impl.AbstractC2552d.b
                /* renamed from: a */
                public final void mo1803a(Activity activity) {
                    switch (i) {
                        case 0:
                            AbstractActivityC2709p.m13633a(c2689n, c2692n2, c2782l, (MaxDebuggerAdUnitDetailActivity) activity);
                            break;
                        default:
                            AbstractActivityC2709p.m13634a(c2689n, c2692n2, c2782l, (MaxDebuggerWaterfallSegmentsActivity) activity);
                            break;
                    }
                }
            });
        } else {
            final int i2 = 1;
            AbstractC2552d.m12027a(this, MaxDebuggerWaterfallSegmentsActivity.class, c2782l.m14679e(), new AbstractC2552d.b() { // from class: EA2
                @Override // com.applovin.impl.AbstractC2552d.b
                /* renamed from: a */
                public final void mo1803a(Activity activity) {
                    switch (i2) {
                        case 0:
                            AbstractActivityC2709p.m13633a(c2689n, c2692n2, c2782l, (MaxDebuggerAdUnitDetailActivity) activity);
                            break;
                        default:
                            AbstractActivityC2709p.m13634a(c2689n, c2692n2, c2782l, (MaxDebuggerWaterfallSegmentsActivity) activity);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m13633a(C2689n c2689n, C2692n2 c2692n2, C2782l c2782l, MaxDebuggerAdUnitDetailActivity maxDebuggerAdUnitDetailActivity) {
        maxDebuggerAdUnitDetailActivity.initialize(c2689n, (C2699o) c2689n.m13500g().get(c2692n2.m13507b()), null, c2782l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m13634a(C2689n c2689n, C2692n2 c2692n2, C2782l c2782l, MaxDebuggerWaterfallSegmentsActivity maxDebuggerWaterfallSegmentsActivity) {
        C2699o c2699o = (C2699o) c2689n.m13500g().get(c2692n2.m13507b());
        maxDebuggerWaterfallSegmentsActivity.initialize(c2699o.m13538c(), c2699o.m13539d().m13717c(), c2782l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C2832v2 m13630a(String str, String str2) {
        return C2832v2.m15431a(C2832v2.c.RIGHT_DETAIL).m15454d(str).m15452c(str2).m15446a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public C2832v2 m13631a(List list) {
        return C2832v2.m15431a(C2832v2.c.DETAIL).m15454d("Segment Targeting").m15443a(StringUtils.createSpannedString(list.size() + " segment group(s)", -7829368, 14)).m15442a(this).m15445a(true).m15446a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m13632a(String str) {
        if (str.equals("idfa")) {
            return "IDFA Only";
        }
        if (str.equals("dnt")) {
            return "No IDFA Only";
        }
        return "All";
    }
}
