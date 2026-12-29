package com.applovin.impl;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

/* renamed from: com.applovin.impl.u2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2822u2 {

    /* renamed from: a */
    public TextView f26022a;

    /* renamed from: b */
    public TextView f26023b;

    /* renamed from: c */
    public ImageView f26024c;

    /* renamed from: d */
    public ImageView f26025d;

    /* renamed from: e */
    private C2832v2 f26026e;

    /* renamed from: f */
    private int f26027f;

    /* renamed from: a */
    public void m15279a(int i) {
        this.f26027f = i;
    }

    /* renamed from: b */
    public C2832v2 m15281b() {
        return this.f26026e;
    }

    /* renamed from: a */
    public int m15278a() {
        return this.f26027f;
    }

    /* renamed from: a */
    public void m15280a(C2832v2 c2832v2) {
        this.f26026e = c2832v2;
        this.f26022a.setText(c2832v2.mo12746k());
        this.f26022a.setTextColor(c2832v2.m15438l());
        if (this.f26023b != null) {
            if (!TextUtils.isEmpty(c2832v2.mo15435f())) {
                this.f26023b.setTypeface(null, 0);
                this.f26023b.setVisibility(0);
                this.f26023b.setText(c2832v2.mo15435f());
                this.f26023b.setTextColor(c2832v2.mo12966g());
                if (c2832v2.mo15440p()) {
                    this.f26023b.setTypeface(null, 1);
                }
            } else {
                this.f26023b.setVisibility(8);
            }
        }
        if (this.f26024c != null) {
            if (c2832v2.mo12149h() > 0) {
                this.f26024c.setImageResource(c2832v2.mo12149h());
                this.f26024c.setColorFilter(c2832v2.m15436i());
                this.f26024c.setVisibility(0);
            } else {
                this.f26024c.setVisibility(8);
            }
        }
        if (this.f26025d != null) {
            if (c2832v2.mo12147d() > 0) {
                this.f26025d.setImageResource(c2832v2.mo12147d());
                this.f26025d.setColorFilter(c2832v2.mo12148e());
                this.f26025d.setVisibility(0);
                return;
            }
            this.f26025d.setVisibility(8);
        }
    }
}
