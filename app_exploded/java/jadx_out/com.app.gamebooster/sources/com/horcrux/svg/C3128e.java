package com.horcrux.svg;

import java.util.HashMap;
import p000.AbstractC0028AQ;
import p000.P70;
import p000.S92;

/* renamed from: com.horcrux.svg.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3128e extends AbstractC0028AQ {

    /* renamed from: a */
    public final HashMap f27511a;

    /* renamed from: b */
    public P70 f27512b;

    /* renamed from: c */
    public P70 f27513c;

    /* renamed from: d */
    public final FilterRegion f27514d;

    public C3128e(S92 s92) {
        super(s92);
        this.f27511a = new HashMap();
        this.f27514d = new FilterRegion();
    }

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        SvgView svgView;
        if (this.mName == null || (svgView = getSvgView()) == null) {
            return;
        }
        svgView.defineFilter(this, this.mName);
    }
}
