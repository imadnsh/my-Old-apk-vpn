package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p000.AbstractC0822MF;
import p000.AbstractC9615Rv1;
import p000.C1017PF;

/* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2992xe6e79f6<T> extends AbstractC0822MF {
    public C2992xe6e79f6() {
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: a */
    public final /* synthetic */ boolean mo4684a(View view) {
        throw new ClassCastException();
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: c */
    public final void mo4686c(C1017PF c1017pf) {
        if (c1017pf.f11438h == 0) {
            c1017pf.f11438h = 80;
        }
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: d */
    public final boolean mo4687d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        throw new ClassCastException();
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: h */
    public final boolean mo4691h(CoordinatorLayout coordinatorLayout, View view, int i) {
        throw new ClassCastException();
    }

    public C2992xe6e79f6(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13489j);
        obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.getBoolean(1, true);
        obtainStyledAttributes.recycle();
    }
}
