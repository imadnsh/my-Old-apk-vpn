package com.horcrux.svg;

import android.graphics.Matrix;
import android.view.View;
import p000.CK1;

/* renamed from: com.horcrux.svg.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3135l extends C3130g {

    /* renamed from: f */
    public CK1 f27550f;

    /* renamed from: g */
    public CK1 f27551g;

    /* renamed from: h */
    public CK1 f27552h;

    /* renamed from: i */
    public CK1 f27553i;

    /* renamed from: j */
    public String f27554j;

    /* renamed from: k */
    public String f27555k;

    /* renamed from: l */
    public float f27556l;

    /* renamed from: m */
    public float f27557m;

    /* renamed from: n */
    public float f27558n;

    /* renamed from: o */
    public float f27559o;

    /* renamed from: p */
    public String f27560p;

    /* renamed from: q */
    public int f27561q;

    /* renamed from: r */
    public Matrix f27562r;

    @Override // com.horcrux.svg.C3130g, com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            getSvgView().defineMarker(this, this.mName);
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof VirtualView) {
                    ((VirtualView) childAt).saveDefinition();
                }
            }
        }
    }
}
