package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.AbstractC2552d;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerAdUnitWaterfallsListActivity;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.p027io.IOUtils;
import p000.C1531X5;

/* renamed from: com.applovin.impl.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractActivityC2726q extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2782l f25272a;

    /* renamed from: b */
    private AbstractViewOnClickListenerC2841w2 f25273b;

    /* renamed from: c */
    private List f25274c;

    /* renamed from: d */
    private boolean f25275d;

    /* renamed from: e */
    private ListView f25276e;

    /* renamed from: com.applovin.impl.q$a */
    public class a extends AbstractViewOnClickListenerC2841w2 {

        /* renamed from: e */
        final /* synthetic */ List f25277e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List list) {
            super(context);
            this.f25277e = list;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: b */
        public int mo12001b() {
            return 1;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: c */
        public List mo12002c(int i) {
            return AbstractActivityC2726q.this.f25274c;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: d */
        public int mo12003d(int i) {
            return this.f25277e.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: e */
        public C2832v2 mo12004e(int i) {
            return new C2502a5("");
        }
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f25272a;
    }

    public void initialize(List<C2689n> list, boolean z, C2782l c2782l) {
        this.f25275d = z;
        this.f25272a = c2782l;
        this.f25274c = m13757a(list);
        a aVar = new a(this, list);
        this.f25273b = aVar;
        aVar.m15490a(new C1531X5(this, list, c2782l, 24));
        this.f25273b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle((this.f25275d ? "Selective Init " : "").concat("Ad Units"));
        setContentView(C2912R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C2912R.id.listView);
        this.f25276e = listView;
        listView.setAdapter((ListAdapter) this.f25273b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13761a(List list, final C2782l c2782l, C2692n2 c2692n2, C2832v2 c2832v2) {
        final C2689n c2689n = (C2689n) list.get(c2692n2.m13506a());
        if (c2689n.m13500g().size() == 1) {
            final int i = 0;
            AbstractC2552d.m12027a(this, MaxDebuggerAdUnitDetailActivity.class, c2782l.m14679e(), new AbstractC2552d.b() { // from class: GA2
                @Override // com.applovin.impl.AbstractC2552d.b
                /* renamed from: a */
                public final void mo1803a(Activity activity) {
                    switch (i) {
                        case 0:
                            ((MaxDebuggerAdUnitDetailActivity) activity).initialize(c2689n, null, null, c2782l);
                            break;
                        default:
                            ((MaxDebuggerAdUnitWaterfallsListActivity) activity).initialize(c2689n, c2782l);
                            break;
                    }
                }
            });
        } else {
            final int i2 = 1;
            AbstractC2552d.m12027a(this, MaxDebuggerAdUnitWaterfallsListActivity.class, c2782l.m14679e(), new AbstractC2552d.b() { // from class: GA2
                @Override // com.applovin.impl.AbstractC2552d.b
                /* renamed from: a */
                public final void mo1803a(Activity activity) {
                    switch (i2) {
                        case 0:
                            ((MaxDebuggerAdUnitDetailActivity) activity).initialize(c2689n, null, null, c2782l);
                            break;
                        default:
                            ((MaxDebuggerAdUnitWaterfallsListActivity) activity).initialize(c2689n, c2782l);
                            break;
                    }
                }
            });
        }
    }

    /* renamed from: a */
    private List m13757a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2689n c2689n = (C2689n) it.next();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("ID\t\t\t\t\t\t", -7829368));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(c2689n.m13496c(), -16777216));
            spannableStringBuilder.append((CharSequence) new SpannedString(IOUtils.LINE_SEPARATOR_UNIX));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("FORMAT  ", -7829368));
            spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(c2689n.m13495b(), -16777216));
            arrayList.add(C2832v2.m15431a(C2832v2.c.DETAIL).m15448b(StringUtils.createSpannedString(c2689n.m13497d(), -16777216, 18, 1)).m15443a(new SpannedString(spannableStringBuilder)).m15442a(this).m15445a(true).m15446a());
        }
        return arrayList;
    }
}
