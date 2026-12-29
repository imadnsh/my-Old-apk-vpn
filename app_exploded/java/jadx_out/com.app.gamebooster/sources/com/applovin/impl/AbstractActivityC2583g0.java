package com.applovin.impl;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import p000.C8585zg;

/* renamed from: com.applovin.impl.g0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractActivityC2583g0 extends AbstractActivityC2740r3 {

    /* renamed from: a */
    private C2782l f24144a;

    /* renamed from: b */
    private AbstractViewOnClickListenerC2841w2 f24145b;

    /* renamed from: c */
    private List f24146c;

    /* renamed from: d */
    private final Set f24147d = new HashSet();

    /* renamed from: e */
    private TextView f24148e;

    /* renamed from: f */
    private ListView f24149f;

    /* renamed from: com.applovin.impl.g0$a */
    public class a extends AbstractViewOnClickListenerC2841w2 {
        public a(Context context) {
            super(context);
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: b */
        public int mo12001b() {
            return 1;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: c */
        public List mo12002c(int i) {
            return AbstractActivityC2583g0.this.f24146c;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: d */
        public int mo12003d(int i) {
            return AbstractActivityC2583g0.this.f24146c.size();
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
        /* renamed from: e */
        public C2832v2 mo12004e(int i) {
            return new C2502a5("");
        }
    }

    /* renamed from: b */
    private int m12311b(boolean z) {
        return getColor(z ? C2912R.color.applovin_sdk_xmarkColor : C2912R.color.applovin_sdk_checkmarkColor);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3
    public C2782l getSdk() {
        return this.f24144a;
    }

    public void initialize(List<C2573f0> list, C2782l c2782l) {
        this.f24144a = c2782l;
        this.f24146c = m12307a(list);
        a aVar = new a(this);
        this.f24145b = aVar;
        aVar.m15490a(new C8585zg(26, this, list));
        this.f24145b.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.AbstractActivityC2740r3, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Axon Events");
        setContentView(C2912R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C2912R.id.listView);
        this.f24149f = listView;
        listView.setAdapter((ListAdapter) this.f24145b);
        TextView textView = new TextView(this);
        this.f24148e = textView;
        textView.setGravity(17);
        this.f24148e.setTextSize(18.0f);
        this.f24148e.setText(C2912R.string.applovin_mediation_debugger_no_axon_events_text);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C2912R.dimen.default_margin);
        this.f24148e.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        ((FrameLayout) findViewById(R.id.content)).addView(this.f24148e, new FrameLayout.LayoutParams(-1, -1, 17));
        m12308a();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C2912R.menu.axon_events_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != C2912R.id.action_clear) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.f24144a.m14621G().clearTrackedAxonEvents();
        this.f24146c.clear();
        this.f24145b.notifyDataSetChanged();
        m12308a();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12310a(List list, C2692n2 c2692n2, C2832v2 c2832v2) {
        int m13506a = c2692n2.m13506a();
        if (this.f24147d.contains(Integer.valueOf(m13506a))) {
            this.f24147d.remove(Integer.valueOf(m13506a));
        } else {
            this.f24147d.add(Integer.valueOf(m13506a));
        }
        this.f24146c = m12307a(list);
        this.f24145b.notifyDataSetChanged();
    }

    /* renamed from: a */
    private List m12307a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            C2573f0 c2573f0 = (C2573f0) list.get(i);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String m12185a = c2573f0.m12185a();
            boolean isValidString = StringUtils.isValidString(m12185a);
            if (this.f24147d.contains(Integer.valueOf(i))) {
                Map m12189d = c2573f0.m12189d();
                Map m12188c = c2573f0.m12188c();
                spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("PARAMETERS: ", -7829368));
                spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(!m12189d.isEmpty() ? JsonUtils.maybeConvertToIndentedString(new JSONObject(m12189d)) : "None", -16777216));
                spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("\nOPTIONS: ", -7829368));
                spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(m12188c.isEmpty() ? "None" : JsonUtils.maybeConvertToIndentedString(new JSONObject(m12188c)), -16777216));
                if (isValidString) {
                    spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSubSpannedString("\nERROR: ", -65536));
                    spannableStringBuilder.append((CharSequence) StringUtils.createListItemDetailSpannedString(m12185a, -65536));
                }
            }
            arrayList.add(C2832v2.m15431a(C2832v2.c.DETAIL).m15448b(StringUtils.createSpannedString(c2573f0.m12187b(), -16777216, 18, 1)).m15443a(new SpannedString(spannableStringBuilder)).m15441a(m12305a(isValidString)).m15447b(m12311b(isValidString)).m15445a(true).m15446a());
        }
        return arrayList;
    }

    /* renamed from: a */
    private int m12305a(boolean z) {
        return z ? C2912R.drawable.applovin_ic_x_mark : C2912R.drawable.applovin_ic_check_mark_bordered;
    }

    /* renamed from: a */
    private void m12308a() {
        if (this.f24146c.isEmpty()) {
            this.f24148e.setVisibility(0);
            this.f24149f.setVisibility(8);
        } else {
            this.f24148e.setVisibility(8);
            this.f24149f.setVisibility(0);
        }
    }
}
