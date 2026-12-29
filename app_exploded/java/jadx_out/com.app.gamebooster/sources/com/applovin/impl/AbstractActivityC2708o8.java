package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.o8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractActivityC2708o8 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private String f25194a;

    /* renamed from: b */
    private C2782l f25195b;

    /* renamed from: c */
    private AbstractViewOnClickListenerC2841w2 f25196c;

    /* renamed from: com.applovin.impl.o8$a */
    public class a extends AbstractViewOnClickListenerC2841w2 {

        /* renamed from: e */
        final /* synthetic */ List f25197e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, List list) {
            super(context);
            this.f25197e = list;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: a */
        public C2832v2 mo12745a() {
            return new C2832v2.b(C2832v2.c.SECTION_CENTERED).m15454d("A plus in front of each segment indicates inclusion and a minus indicates exclusion. The comma in comma-separated values functions as an ∨ (or) operator, and a new row functions as an ∧ (and) operator.").m15446a();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: b */
        public int mo12001b() {
            return 1;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: c */
        public List mo12002c(int i) {
            return this.f25197e;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: d */
        public int mo12003d(int i) {
            return this.f25197e.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: e */
        public C2832v2 mo12004e(int i) {
            return new C2502a5("SEGMENT TARGETING");
        }
    }

    /* renamed from: a */
    private List m13626a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C2832v2.m15431a(C2832v2.c.DETAIL).m15454d((String) it.next()).m15446a());
        }
        return arrayList;
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f25195b;
    }

    public void initialize(String str, List<String> list, C2782l c2782l) {
        this.f25194a = str;
        this.f25195b = c2782l;
        a aVar = new a(this, m13626a(list));
        this.f25196c = aVar;
        aVar.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C2912R.layout.mediation_debugger_list_view);
        setTitle(this.f25194a);
        ((ListView) findViewById(C2912R.id.listView)).setAdapter((ListAdapter) this.f25196c);
    }
}
