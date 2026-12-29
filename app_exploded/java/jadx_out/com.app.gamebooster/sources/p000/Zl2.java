package p000;

import android.graphics.Paint;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Zl2 extends AbstractC10505cm2 {

    /* renamed from: d */
    public C0473H9 f19564d;

    /* renamed from: e */
    public float f19565e;

    /* renamed from: f */
    public C0473H9 f19566f;

    /* renamed from: g */
    public float f19567g;

    /* renamed from: h */
    public float f19568h;

    /* renamed from: i */
    public float f19569i;

    /* renamed from: j */
    public float f19570j;

    /* renamed from: k */
    public float f19571k;

    /* renamed from: l */
    public Paint.Cap f19572l;

    /* renamed from: m */
    public Paint.Join f19573m;

    /* renamed from: n */
    public float f19574n;

    @Override // p000.AbstractC10342bm2
    /* renamed from: a */
    public final boolean mo9048a() {
        return this.f19566f.m2999r() || this.f19564d.m2999r();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // p000.AbstractC10342bm2
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo9049b(int[] r7) {
        /*
            r6 = this;
            H9 r0 = r6.f19566f
            boolean r1 = r0.m2999r()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.f5505d
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            int r4 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r7, r4)
            int r4 = r0.f5503b
            if (r1 == r4) goto L1e
            r0.f5503b = r1
            r0 = r2
            goto L1f
        L1e:
            r0 = r3
        L1f:
            H9 r1 = r6.f19564d
            boolean r4 = r1.m2999r()
            if (r4 == 0) goto L3a
            java.lang.Object r4 = r1.f5505d
            android.content.res.ColorStateList r4 = (android.content.res.ColorStateList) r4
            int r5 = r4.getDefaultColor()
            int r7 = r4.getColorForState(r7, r5)
            int r4 = r1.f5503b
            if (r7 == r4) goto L3a
            r1.f5503b = r7
            goto L3b
        L3a:
            r2 = r3
        L3b:
            r7 = r0 | r2
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Zl2.mo9049b(int[]):boolean");
    }

    public float getFillAlpha() {
        return this.f19568h;
    }

    public int getFillColor() {
        return this.f19566f.f5503b;
    }

    public float getStrokeAlpha() {
        return this.f19567g;
    }

    public int getStrokeColor() {
        return this.f19564d.f5503b;
    }

    public float getStrokeWidth() {
        return this.f19565e;
    }

    public float getTrimPathEnd() {
        return this.f19570j;
    }

    public float getTrimPathOffset() {
        return this.f19571k;
    }

    public float getTrimPathStart() {
        return this.f19569i;
    }

    public void setFillAlpha(float f) {
        this.f19568h = f;
    }

    public void setFillColor(int i) {
        this.f19566f.f5503b = i;
    }

    public void setStrokeAlpha(float f) {
        this.f19567g = f;
    }

    public void setStrokeColor(int i) {
        this.f19564d.f5503b = i;
    }

    public void setStrokeWidth(float f) {
        this.f19565e = f;
    }

    public void setTrimPathEnd(float f) {
        this.f19570j = f;
    }

    public void setTrimPathOffset(float f) {
        this.f19571k = f;
    }

    public void setTrimPathStart(float f) {
        this.f19569i = f;
    }
}
