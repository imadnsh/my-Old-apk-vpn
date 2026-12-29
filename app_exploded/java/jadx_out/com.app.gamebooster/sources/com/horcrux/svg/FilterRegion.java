package com.horcrux.svg;

import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.react.bridge.Dynamic;
import p000.CK1;
import p000.P70;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class FilterRegion {

    /* renamed from: mH */
    CK1 f27455mH;

    /* renamed from: mW */
    CK1 f27456mW;

    /* renamed from: mX */
    CK1 f27457mX;

    /* renamed from: mY */
    CK1 f27458mY;

    private double getRelativeOrDefault(VirtualView virtualView, CK1 ck1, float f, double d) {
        return (ck1 == null || ck1.f1795b == SVGLength$UnitType.UNKNOWN) ? d : virtualView.relativeOn(ck1, f);
    }

    public Rect getCropRect(VirtualView virtualView, P70 p70, RectF rectF) {
        double d;
        double relativeOrDefault;
        double d2;
        double d3;
        if (rectF == null) {
            return new Rect(0, 0, 0, 0);
        }
        if (p70 == P70.OBJECT_BOUNDING_BOX) {
            d = virtualView.relativeOnFraction(this.f27457mX, rectF.width()) + rectF.left;
            d3 = virtualView.relativeOnFraction(this.f27458mY, rectF.height()) + rectF.top;
            d2 = virtualView.relativeOnFraction(this.f27456mW, rectF.width());
            relativeOrDefault = virtualView.relativeOnFraction(this.f27455mH, rectF.height());
        } else {
            float canvasWidth = virtualView.getSvgView().getCanvasWidth();
            float canvasHeight = virtualView.getSvgView().getCanvasHeight();
            double relativeOrDefault2 = getRelativeOrDefault(virtualView, this.f27457mX, canvasWidth, rectF.left);
            double relativeOrDefault3 = getRelativeOrDefault(virtualView, this.f27458mY, canvasHeight, rectF.top);
            double relativeOrDefault4 = getRelativeOrDefault(virtualView, this.f27456mW, canvasWidth, rectF.width());
            d = relativeOrDefault2;
            relativeOrDefault = getRelativeOrDefault(virtualView, this.f27455mH, canvasHeight, rectF.height());
            d2 = relativeOrDefault4;
            d3 = relativeOrDefault3;
        }
        return new Rect((int) d, (int) d3, (int) (d + d2), (int) (d3 + relativeOrDefault));
    }

    public void setHeight(Dynamic dynamic) {
        this.f27455mH = CK1.m1160b(dynamic);
    }

    public void setWidth(Dynamic dynamic) {
        this.f27456mW = CK1.m1160b(dynamic);
    }

    public void setX(Dynamic dynamic) {
        this.f27457mX = CK1.m1160b(dynamic);
    }

    public void setY(Dynamic dynamic) {
        this.f27458mY = CK1.m1160b(dynamic);
    }
}
