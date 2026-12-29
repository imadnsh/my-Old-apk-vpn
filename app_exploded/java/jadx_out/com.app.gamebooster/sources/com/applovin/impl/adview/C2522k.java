package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.C2585g2;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* renamed from: com.applovin.impl.adview.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2522k extends View {

    /* renamed from: a */
    private final C2585g2 f23313a;

    /* renamed from: b */
    private boolean f23314b;

    /* renamed from: com.applovin.impl.adview.k$a */
    public interface a {
        /* renamed from: a */
        void mo11710a();

        /* renamed from: b */
        void mo11711b();
    }

    public C2522k(C2585g2 c2585g2, Context context) {
        super(context);
        this.f23313a = c2585g2;
        setClickable(false);
        setFocusable(false);
    }

    /* renamed from: a */
    public boolean m11778a() {
        return this.f23314b;
    }

    /* renamed from: b */
    public void m11779b() {
        m11777a(null);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public String getIdentifier() {
        return this.f23313a.m12340b();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* renamed from: a */
    public void m11777a(a aVar) {
        if (this.f23314b) {
            if (aVar != null) {
                aVar.mo11710a();
                return;
            }
            return;
        }
        Drawable m12339a = this.f23313a.m12339a();
        if (m12339a == null) {
            if (aVar != null) {
                aVar.mo11711b();
            }
        } else {
            setBackground(m12339a);
            this.f23314b = true;
            if (aVar != null) {
                aVar.mo11710a();
            }
        }
    }
}
