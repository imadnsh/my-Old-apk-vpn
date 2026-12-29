package com.applovin.impl;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C2912R;
import io.sentry.android.core.RunnableC7022t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.impl.w2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractViewOnClickListenerC2841w2 extends BaseAdapter implements View.OnClickListener {

    /* renamed from: a */
    protected Context f26248a;

    /* renamed from: b */
    private List f26249b = new ArrayList();

    /* renamed from: c */
    private Map f26250c = new HashMap();

    /* renamed from: d */
    private a f26251d;

    /* renamed from: com.applovin.impl.w2$a */
    public interface a {
        /* renamed from: a */
        void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2);
    }

    public AbstractViewOnClickListenerC2841w2(Context context) {
        this.f26248a = context.getApplicationContext();
    }

    /* renamed from: a */
    public C2832v2 mo12745a() {
        return null;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    /* renamed from: b */
    public abstract int mo12001b();

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2832v2 getItem(int i) {
        return (C2832v2) this.f26249b.get(i);
    }

    /* renamed from: c */
    public abstract List mo12002c(int i);

    /* renamed from: c */
    public void m15492c() {
        AppLovinSdkUtils.runOnUiThread(new RunnableC7022t(this, 29));
    }

    /* renamed from: d */
    public abstract int mo12003d(int i);

    /* renamed from: e */
    public abstract C2832v2 mo12004e(int i);

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f26249b.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return getItem(i).m15439m();
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C2822u2 c2822u2;
        C2832v2 item = getItem(i);
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(item.m15437j(), viewGroup, false);
            c2822u2 = new C2822u2();
            c2822u2.f26022a = (TextView) view.findViewById(R.id.text1);
            c2822u2.f26023b = (TextView) view.findViewById(R.id.text2);
            c2822u2.f26024c = (ImageView) view.findViewById(C2912R.id.imageView);
            c2822u2.f26025d = (ImageView) view.findViewById(C2912R.id.detailImageView);
            view.setTag(c2822u2);
            view.setOnClickListener(this);
            view.setBackground(m15488a(view));
        } else {
            c2822u2 = (C2822u2) view.getTag();
        }
        c2822u2.m15279a(i);
        c2822u2.m15280a(item);
        view.setEnabled(item.mo12150o());
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return C2832v2.m15432n();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return getItem(i).mo12150o();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        int i;
        this.f26249b = new ArrayList();
        int mo12001b = mo12001b();
        this.f26250c = new HashMap(mo12001b);
        C2832v2 mo12745a = mo12745a();
        if (mo12745a != null) {
            this.f26249b.add(mo12745a);
            i = 1;
        } else {
            i = 0;
        }
        for (int i2 = 0; i2 < mo12001b; i2++) {
            int mo12003d = mo12003d(i2);
            if (mo12003d != 0) {
                this.f26249b.add(mo12004e(i2));
                this.f26249b.addAll(mo12002c(i2));
                this.f26250c.put(Integer.valueOf(i2), Integer.valueOf(i));
                i = mo12003d + 1 + i;
            }
        }
        this.f26249b.add(new C2502a5(""));
        super.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C2822u2 c2822u2 = (C2822u2) view.getTag();
        C2832v2 m15281b = c2822u2.m15281b();
        C2692n2 m15489a = m15489a(c2822u2.m15278a());
        a aVar = this.f26251d;
        if (aVar == null || m15489a == null) {
            return;
        }
        aVar.mo1846a(m15489a, m15281b);
    }

    /* renamed from: a */
    public void m15490a(a aVar) {
        this.f26251d = aVar;
    }

    /* renamed from: a */
    private C2692n2 m15489a(int i) {
        for (int i2 = 0; i2 < mo12001b(); i2++) {
            Integer num = (Integer) this.f26250c.get(Integer.valueOf(i2));
            if (num != null) {
                if (i <= num.intValue() + mo12003d(i2)) {
                    return new C2692n2(i2, i - (num.intValue() + 1));
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    private Drawable m15488a(View view) {
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.f26248a.getColor(C2912R.color.applovin_sdk_highlightListItemColor));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], background);
        return stateListDrawable;
    }
}
