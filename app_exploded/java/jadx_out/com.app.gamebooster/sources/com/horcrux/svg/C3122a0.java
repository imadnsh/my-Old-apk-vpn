package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import p000.AbstractC13498v50;
import p000.CK1;

/* renamed from: com.horcrux.svg.a0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3122a0 extends RenderableView {

    /* renamed from: a */
    public String f27497a;

    /* renamed from: b */
    public CK1 f27498b;

    /* renamed from: c */
    public CK1 f27499c;

    /* renamed from: d */
    public CK1 f27500d;

    /* renamed from: e */
    public CK1 f27501e;

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f) {
        Canvas canvas2;
        Paint paint2;
        VirtualView definedTemplate = getSvgView().getDefinedTemplate(this.f27497a);
        if (definedTemplate == null) {
            AbstractC13498v50.m35073s("ReactNative", "`Use` element expected a pre-defined svg template as `href` prop, template named: " + this.f27497a + " is not defined.");
            return;
        }
        definedTemplate.clearCache();
        canvas.translate((float) relativeOnWidth(this.f27498b), (float) relativeOnHeight(this.f27499c));
        boolean z = definedTemplate instanceof RenderableView;
        if (z) {
            ((RenderableView) definedTemplate).mergeProperties(this);
        }
        int saveAndSetupCanvas = definedTemplate.saveAndSetupCanvas(canvas, this.mCTM);
        clip(canvas, paint);
        if (definedTemplate instanceof C3118X) {
            canvas2 = canvas;
            paint2 = paint;
            ((C3118X) definedTemplate).m16824q(canvas2, paint2, f, (float) relativeOnWidth(this.f27500d), (float) relativeOnHeight(this.f27501e));
        } else {
            canvas2 = canvas;
            paint2 = paint;
            definedTemplate.draw(canvas2, paint2, f * this.mOpacity);
        }
        RectF rectF = new RectF();
        getPath(canvas2, paint2).computeBounds(rectF, true);
        canvas2.getMatrix().mapRect(rectF);
        setClientRect(rectF);
        definedTemplate.restoreCanvas(canvas2, saveAndSetupCanvas);
        if (z) {
            ((RenderableView) definedTemplate).resetProperties();
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        VirtualView definedTemplate = getSvgView().getDefinedTemplate(this.f27497a);
        if (definedTemplate == null) {
            AbstractC13498v50.m35073s("ReactNative", "`Use` element expected a pre-defined svg template as `href` prop, template named: " + this.f27497a + " is not defined.");
            return null;
        }
        Path path = definedTemplate.getPath(canvas, paint);
        Path path2 = new Path();
        Matrix matrix = new Matrix();
        matrix.setTranslate((float) relativeOnWidth(this.f27498b), (float) relativeOnHeight(this.f27499c));
        path.transform(matrix, path2);
        return path2;
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final int hitTest(float[] fArr) {
        if (this.mInvertible) {
            float[] fArr2 = new float[2];
            this.mInvMatrix.mapPoints(fArr2, fArr);
            VirtualView definedTemplate = getSvgView().getDefinedTemplate(this.f27497a);
            if (definedTemplate == null) {
                AbstractC13498v50.m35073s("ReactNative", "`Use` element expected a pre-defined svg template as `href` prop, template named: " + this.f27497a + " is not defined.");
                return -1;
            }
            int hitTest = definedTemplate.hitTest(fArr2);
            if (hitTest != -1) {
                return (definedTemplate.isResponsible() || hitTest != definedTemplate.getId()) ? hitTest : getId();
            }
        }
        return -1;
    }
}
