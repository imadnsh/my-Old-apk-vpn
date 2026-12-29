package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p000.AbstractC0822MF;

@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class ExpandableBehavior extends AbstractC0822MF {
    public ExpandableBehavior() {
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: b */
    public abstract boolean mo4685b(View view, View view2);

    @Override // p000.AbstractC0822MF
    /* renamed from: d */
    public final boolean mo4687d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        view2.getClass();
        throw new ClassCastException();
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: h */
    public final boolean mo4691h(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (!view.isLaidOut()) {
            List m9563j = coordinatorLayout.m9563j(view);
            int size = m9563j.size();
            for (int i2 = 0; i2 < size; i2++) {
                mo4685b(view, (View) m9563j.get(i2));
            }
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
