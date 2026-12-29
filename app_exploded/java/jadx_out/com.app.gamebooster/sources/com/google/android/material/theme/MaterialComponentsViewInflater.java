package com.google.android.material.theme;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButton;
import p000.AbstractC0677K8;
import p000.AbstractC13426uh0;
import p000.AbstractC1609YI;
import p000.AbstractC6490eM;
import p000.AbstractC9615Rv1;
import p000.C1242Se;
import p000.C13397uW0;
import p000.C1369Ue;
import p000.C1502We;
import p000.C1634Yf;
import p000.C6579fg;
import p000.C8519yf;
import p000.KW0;
import p000.OW0;
import p000.TW0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MaterialComponentsViewInflater extends C6579fg {
    @Override // p000.C6579fg
    /* renamed from: a */
    public final C1242Se mo16479a(Context context, AttributeSet attributeSet) {
        return new C13397uW0(context, attributeSet);
    }

    @Override // p000.C6579fg
    /* renamed from: b */
    public final C1369Ue mo16480b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // p000.C6579fg
    /* renamed from: c */
    public final C1502We mo16481c(Context context, AttributeSet attributeSet) {
        return new KW0(context, attributeSet);
    }

    @Override // p000.C6579fg
    /* renamed from: d */
    public final C8519yf mo16482d(Context context, AttributeSet attributeSet) {
        OW0 ow0 = new OW0(AbstractC13426uh0.m34959X(context, attributeSet, 2130969738, 2132018640), attributeSet);
        Context context2 = ow0.getContext();
        TypedArray m29064g0 = AbstractC6490eM.m29064g0(context2, attributeSet, AbstractC9615Rv1.f13501v, 2130969738, 2132018640, new int[0]);
        if (m29064g0.hasValue(0)) {
            ow0.setButtonTintList(AbstractC1609YI.m8529k(context2, m29064g0, 0));
        }
        ow0.f10924f = m29064g0.getBoolean(1, false);
        m29064g0.recycle();
        return ow0;
    }

    @Override // p000.C6579fg
    /* renamed from: e */
    public final C1634Yf mo16483e(Context context, AttributeSet attributeSet) {
        TW0 tw0 = new TW0(AbstractC13426uh0.m34959X(context, attributeSet, R.attr.textViewStyle, 0), attributeSet, R.attr.textViewStyle);
        Context context2 = tw0.getContext();
        if (AbstractC0677K8.m4029h0(context2, 2130970019, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = AbstractC9615Rv1.f13505z;
            TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
            int m7008g = TW0.m7008g(context2, obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (m7008g == -1) {
                TypedArray obtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
                int resourceId = obtainStyledAttributes2.getResourceId(0, -1);
                obtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray obtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, AbstractC9615Rv1.f13504y);
                    int m7008g2 = TW0.m7008g(tw0.getContext(), obtainStyledAttributes3, 2, 4);
                    obtainStyledAttributes3.recycle();
                    if (m7008g2 >= 0) {
                        tw0.setLineHeight(m7008g2);
                    }
                }
            }
        }
        return tw0;
    }
}
