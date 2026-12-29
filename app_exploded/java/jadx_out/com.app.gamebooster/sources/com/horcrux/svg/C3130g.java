package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import p000.C12464om1;
import p000.C8979Gb0;
import p000.C9478Ph0;
import p000.CK1;

/* renamed from: com.horcrux.svg.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3130g extends RenderableView {

    /* renamed from: a */
    public ReadableMap f27522a;

    /* renamed from: b */
    public C9478Ph0 f27523b;

    /* renamed from: c */
    public Bitmap f27524c;

    /* renamed from: d */
    public Canvas f27525d;

    /* renamed from: e */
    public final Paint f27526e;

    public C3130g(ReactContext reactContext) {
        super(reactContext);
        this.f27526e = new Paint(1);
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float f) {
        m16838p(canvas);
        clip(canvas, paint);
        mo16834i(canvas, paint, f);
        renderMarkers(canvas, paint, f);
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        this.mPath = new Path();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (!(childAt instanceof C3136m) && (childAt instanceof VirtualView)) {
                VirtualView virtualView = (VirtualView) childAt;
                Matrix matrix = virtualView.mMatrix;
                Path path2 = virtualView.getPath(canvas, paint);
                if (path2 != null) {
                    this.mPath.addPath(path2, matrix);
                }
            }
        }
        return this.mPath;
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public int hitTest(float[] fArr) {
        int reactTagForTouch;
        VirtualView virtualView;
        int hitTest;
        if (!this.mInvertible) {
            return -1;
        }
        float[] fArr2 = new float[2];
        this.mInvMatrix.mapPoints(fArr2, fArr);
        int round = Math.round(fArr2[0]);
        int round2 = Math.round(fArr2[1]);
        Path clipPath = getClipPath();
        if (clipPath != null) {
            if (this.mClipRegionPath != clipPath) {
                this.mClipRegionPath = clipPath;
                RectF rectF = new RectF();
                this.mClipBounds = rectF;
                clipPath.computeBounds(rectF, true);
                this.mClipRegion = getRegion(clipPath, this.mClipBounds);
            }
            if (!this.mClipRegion.contains(round, round2)) {
                return -1;
            }
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt instanceof VirtualView) {
                if (!(childAt instanceof C3136m) && (hitTest = (virtualView = (VirtualView) childAt).hitTest(fArr2)) != -1) {
                    return (virtualView.isResponsible() || hitTest != childAt.getId()) ? hitTest : getId();
                }
            } else if ((childAt instanceof SvgView) && (reactTagForTouch = ((SvgView) childAt).reactTagForTouch(fArr2[0], fArr2[1])) != childAt.getId()) {
                return reactTagForTouch;
            }
        }
        return -1;
    }

    /* renamed from: i */
    public void mo16834i(Canvas canvas, Paint paint, float f) {
        mo16830o();
        SvgView svgView = getSvgView();
        RectF rectF = new RectF();
        if (this.mOpacity != 1.0f) {
            Bitmap bitmap = this.f27524c;
            if (bitmap == null) {
                this.f27524c = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
                this.f27525d = new Canvas(this.f27524c);
            } else {
                bitmap.recycle();
                Bitmap createBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
                this.f27524c = createBitmap;
                this.f27525d.setBitmap(createBitmap);
            }
            this.f27525d.save();
            this.f27525d.setMatrix(canvas.getMatrix());
        } else {
            this.f27525d = canvas;
        }
        this.elements = new ArrayList<>();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof C3136m) || (childAt instanceof C3123b)) {
                ((RenderableView) childAt).mergeProperties(this);
            } else if (childAt instanceof VirtualView) {
                VirtualView virtualView = (VirtualView) childAt;
                if (!"none".equals(virtualView.mDisplay)) {
                    boolean z = virtualView instanceof RenderableView;
                    if (z) {
                        ((RenderableView) virtualView).mergeProperties(this);
                    }
                    int saveAndSetupCanvas = virtualView.saveAndSetupCanvas(this.f27525d, this.mCTM);
                    virtualView.render(this.f27525d, paint, f);
                    RectF clientRect = virtualView.getClientRect();
                    if (clientRect != null) {
                        rectF.union(clientRect);
                    }
                    virtualView.restoreCanvas(this.f27525d, saveAndSetupCanvas);
                    if (z) {
                        ((RenderableView) virtualView).resetProperties();
                    }
                    if (virtualView.isResponsible()) {
                        svgView.enableTouchEvents();
                    }
                    ArrayList<C12464om1> arrayList = virtualView.elements;
                    if (arrayList != null) {
                        this.elements.addAll(arrayList);
                    }
                }
            } else if (childAt instanceof SvgView) {
                SvgView svgView2 = (SvgView) childAt;
                if (svgView2.getChildCount() > 0) {
                    View childAt2 = svgView2.getChildAt(0);
                    if (childAt2 instanceof C3130g) {
                        ((C3130g) childAt2).mergeProperties(this);
                    }
                }
                svgView2.drawChildren(canvas);
                if (svgView2.isResponsible()) {
                    svgView.enableTouchEvents();
                }
            }
        }
        if (this.mOpacity != 1.0f) {
            this.f27525d.restore();
            int save = canvas.save();
            canvas.setMatrix(null);
            int i2 = (int) (this.mOpacity * 255.0f);
            Paint paint2 = this.f27526e;
            paint2.setAlpha(i2);
            Bitmap bitmap2 = this.f27524c;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint2);
            }
            canvas.restoreToCount(save);
        }
        setClientRect(rectF);
        mo16837n();
    }

    /* renamed from: k */
    public final void m16835k(Canvas canvas, Paint paint, float f) {
        super.draw(canvas, paint, f);
    }

    /* renamed from: l */
    public Path mo16829l(Canvas canvas, Paint paint) {
        Region.Op op = Region.Op.UNION;
        Path path = new Path();
        Path.Op valueOf = Path.Op.valueOf(op.name());
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (!(childAt instanceof C3136m) && (childAt instanceof VirtualView)) {
                VirtualView virtualView = (VirtualView) childAt;
                Matrix matrix = virtualView.mMatrix;
                Path mo16829l = virtualView instanceof C3130g ? ((C3130g) virtualView).mo16829l(canvas, paint) : virtualView.getPath(canvas, paint);
                mo16829l.transform(matrix);
                path.op(mo16829l, valueOf);
            }
        }
        return path;
    }

    /* renamed from: m */
    public final C9478Ph0 m16836m() {
        C3130g textRoot = getTextRoot();
        textRoot.getClass();
        return textRoot.f27523b;
    }

    /* renamed from: n */
    public void mo16837n() {
        C9478Ph0 m16836m = m16836m();
        ArrayList arrayList = m16836m.f11774f;
        ArrayList arrayList2 = m16836m.f11773e;
        ArrayList arrayList3 = m16836m.f11772d;
        ArrayList arrayList4 = m16836m.f11771c;
        ArrayList arrayList5 = m16836m.f11770b;
        ArrayList arrayList6 = m16836m.f11769a;
        arrayList6.remove(m16836m.f11765L);
        ArrayList arrayList7 = m16836m.f11780l;
        arrayList7.remove(m16836m.f11765L);
        ArrayList arrayList8 = m16836m.f11781m;
        arrayList8.remove(m16836m.f11765L);
        ArrayList arrayList9 = m16836m.f11782n;
        arrayList9.remove(m16836m.f11765L);
        ArrayList arrayList10 = m16836m.f11783o;
        arrayList10.remove(m16836m.f11765L);
        ArrayList arrayList11 = m16836m.f11784p;
        arrayList11.remove(m16836m.f11765L);
        int i = m16836m.f11765L - 1;
        m16836m.f11765L = i;
        int i2 = m16836m.f11755B;
        int i3 = m16836m.f11756C;
        int i4 = m16836m.f11757D;
        int i5 = m16836m.f11758E;
        int i6 = m16836m.f11759F;
        m16836m.f11786r = (C8979Gb0) arrayList6.get(i);
        m16836m.f11755B = ((Integer) arrayList7.get(m16836m.f11765L)).intValue();
        m16836m.f11756C = ((Integer) arrayList8.get(m16836m.f11765L)).intValue();
        m16836m.f11757D = ((Integer) arrayList9.get(m16836m.f11765L)).intValue();
        m16836m.f11758E = ((Integer) arrayList10.get(m16836m.f11765L)).intValue();
        m16836m.f11759F = ((Integer) arrayList11.get(m16836m.f11765L)).intValue();
        if (i2 != m16836m.f11755B) {
            arrayList5.remove(i2);
            m16836m.f11791w = (CK1[]) arrayList5.get(m16836m.f11755B);
            m16836m.f11760G = ((Integer) m16836m.f11775g.get(m16836m.f11755B)).intValue();
        }
        if (i3 != m16836m.f11756C) {
            arrayList4.remove(i3);
            m16836m.f11792x = (CK1[]) arrayList4.get(m16836m.f11756C);
            m16836m.f11761H = ((Integer) m16836m.f11776h.get(m16836m.f11756C)).intValue();
        }
        if (i4 != m16836m.f11757D) {
            arrayList3.remove(i4);
            m16836m.f11793y = (CK1[]) arrayList3.get(m16836m.f11757D);
            m16836m.f11762I = ((Integer) m16836m.f11777i.get(m16836m.f11757D)).intValue();
        }
        if (i5 != m16836m.f11758E) {
            arrayList2.remove(i5);
            m16836m.f11794z = (CK1[]) arrayList2.get(m16836m.f11758E);
            m16836m.f11763J = ((Integer) m16836m.f11778j.get(m16836m.f11758E)).intValue();
        }
        if (i6 != m16836m.f11759F) {
            arrayList.remove(i6);
            m16836m.f11754A = (double[]) arrayList.get(m16836m.f11759F);
            m16836m.f11764K = ((Integer) m16836m.f11779k.get(m16836m.f11759F)).intValue();
        }
    }

    /* renamed from: o */
    public void mo16830o() {
        C9478Ph0 m16836m = m16836m();
        m16836m.m5676f(this, this.f27522a);
        m16836m.m5675e();
    }

    /* renamed from: p */
    public final void m16838p(Canvas canvas) {
        RectF rectF = new RectF(canvas.getClipBounds());
        Matrix matrix = this.mMatrix;
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        this.f27523b = new C9478Ph0(this.mScale, rectF.width(), rectF.height());
    }

    @Override // com.horcrux.svg.RenderableView
    public void resetProperties() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof RenderableView) {
                ((RenderableView) childAt).resetProperties();
            }
        }
    }

    @Override // com.horcrux.svg.VirtualView
    public void saveDefinition() {
        if (this.mName != null) {
            getSvgView().defineTemplate(this, this.mName);
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof VirtualView) {
                ((VirtualView) childAt).saveDefinition();
            }
        }
    }
}
