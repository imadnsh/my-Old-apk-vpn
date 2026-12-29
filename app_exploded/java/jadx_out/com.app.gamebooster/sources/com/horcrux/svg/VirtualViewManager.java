package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.TransformHelper;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.horcrux.svg.VirtualView;
import com.unity3d.services.UnityAdsConstants;
import java.util.Locale;
import p000.AbstractC0492HP;
import p000.AbstractC12602pe0;
import p000.AbstractC13263th0;
import p000.AbstractC1676ZI;
import p000.C0094BQ;
import p000.C12534p92;
import p000.C12963rp2;
import p000.C9381Nm1;
import p000.CK1;
import p000.EnumC9441Op1;
import p000.InterfaceC13680wB1;
import p000.S50;
import p000.S92;
import p000.T50;
import p000.U50;
import p000.Un2;
import p000.V50;
import p000.V81;
import p000.W50;
import p000.WW0;
import p000.X50;
import p000.YJ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
class VirtualViewManager<V extends VirtualView> extends ViewGroupManager<VirtualView> {
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = 5.0f;
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    protected final String mClassName;
    protected Un2 mDelegate;
    protected final SVGClass svgClass;
    private static final WW0 sMatrixDecompositionContext = new WW0();
    private static final double[] sTransformDecompositionArray = new double[16];
    private static final SparseArray<RenderableView> mTagToRenderableView = new SparseArray<>();
    private static final SparseArray<Runnable> mTagToRunnable = new SparseArray<>();

    public enum SVGClass {
        RNSVGGroup,
        RNSVGPath,
        RNSVGText,
        RNSVGTSpan,
        RNSVGTextPath,
        RNSVGImage,
        RNSVGCircle,
        RNSVGEllipse,
        RNSVGLine,
        RNSVGRect,
        RNSVGClipPath,
        RNSVGDefs,
        RNSVGUse,
        RNSVGSymbol,
        RNSVGLinearGradient,
        RNSVGRadialGradient,
        RNSVGPattern,
        RNSVGMask,
        RNSVGFilter,
        RNSVGFeBlend,
        RNSVGFeColorMatrix,
        RNSVGFeComposite,
        RNSVGFeFlood,
        RNSVGFeGaussianBlur,
        RNSVGFeMerge,
        RNSVGFeOffset,
        RNSVGMarker,
        RNSVGForeignObject
    }

    public VirtualViewManager(SVGClass sVGClass) {
        this.svgClass = sVGClass;
        this.mClassName = sVGClass.toString();
    }

    public static RenderableView getRenderableViewByTag(int i) {
        return mTagToRenderableView.get(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invalidateSvgView(V v) {
        SvgView svgView = v.getSvgView();
        if (svgView != null) {
            svgView.invalidate();
        }
        if (v instanceof C3120Z) {
            C3120Z c3120z = (C3120Z) v;
            ViewParent parent = c3120z.getParent();
            while (parent instanceof C3120Z) {
                c3120z = (C3120Z) parent;
                parent = c3120z.getParent();
            }
            c3120z.clearChildCache();
        }
    }

    public static void runWhenViewIsAvailable(int i, Runnable runnable) {
        mTagToRunnable.put(i, runnable);
    }

    private static float sanitizeFloatPropertyValue(float f) {
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            return f;
        }
        if (f < -3.4028235E38f || f == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f > Float.MAX_VALUE || f == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f)) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        throw new IllegalStateException("Invalid float property value: " + f);
    }

    public static void setRenderableView(int i, RenderableView renderableView) {
        mTagToRenderableView.put(i, renderableView);
        SparseArray<Runnable> sparseArray = mTagToRunnable;
        Runnable runnable = sparseArray.get(i);
        if (runnable != null) {
            runnable.run();
            sparseArray.delete(i);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return this.mClassName;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<? extends YJ0> getShadowNodeClass() {
        return C12963rp2.class;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @InterfaceC13680wB1(name = "clipPath")
    public void setClipPath(V v, String str) {
        v.setClipPath(str);
    }

    @InterfaceC13680wB1(name = "clipRule")
    public void setClipRule(V v, int i) {
        v.setClipRule(i);
    }

    @InterfaceC13680wB1(name = "display")
    public void setDisplay(V v, String str) {
        v.setDisplay(str);
    }

    @InterfaceC13680wB1(name = "markerEnd")
    public void setMarkerEnd(V v, String str) {
        v.setMarkerEnd(str);
    }

    @InterfaceC13680wB1(name = "markerMid")
    public void setMarkerMid(V v, String str) {
        v.setMarkerMid(str);
    }

    @InterfaceC13680wB1(name = "markerStart")
    public void setMarkerStart(V v, String str) {
        v.setMarkerStart(str);
    }

    @InterfaceC13680wB1(name = "mask")
    public void setMask(V v, String str) {
        v.setMask(str);
    }

    @InterfaceC13680wB1(name = "matrix")
    public void setMatrix(V v, Dynamic dynamic) {
        v.setMatrix(dynamic);
    }

    @InterfaceC13680wB1(name = "name")
    public void setName(V v, String str) {
        v.setName(str);
    }

    @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(V v, float f) {
        v.setOpacity(f);
    }

    @InterfaceC13680wB1(name = "pointerEvents")
    public void setPointerEvents(V v, String str) {
        if (str == null) {
            v.setPointerEvents(EnumC9441Op1.f11162e);
        } else {
            v.setPointerEvents(EnumC9441Op1.valueOf(str.toUpperCase(Locale.US).replace("-", "_")));
        }
    }

    @InterfaceC13680wB1(name = "responsible")
    public void setResponsible(V v, boolean z) {
        v.setResponsible(z);
    }

    public void setTransformProperty(VirtualView virtualView, ReadableArray readableArray) {
        if (readableArray == null) {
            virtualView.setTranslationX(AbstractC13263th0.m34703X(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
            virtualView.setTranslationY(AbstractC13263th0.m34703X(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
            virtualView.setRotation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            virtualView.setRotationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            virtualView.setRotationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            virtualView.setScaleX(1.0f);
            virtualView.setScaleY(1.0f);
            virtualView.setCameraDistance(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            return;
        }
        WW0 ww0 = sMatrixDecompositionContext;
        V81.m7573a(ww0.f16996a);
        V81.m7573a(ww0.f16997b);
        V81.m7573a(ww0.f16998c);
        V81.m7573a(ww0.f16999d);
        V81.m7573a(ww0.f17000e);
        double[] dArr = sTransformDecompositionArray;
        TransformHelper.m16245c(readableArray, dArr, virtualView.getWidth(), virtualView.getHeight(), null, false);
        AbstractC12602pe0.m33380s(dArr, ww0);
        virtualView.setTranslationX(AbstractC13263th0.m34703X(sanitizeFloatPropertyValue((float) ww0.f16999d[0])));
        virtualView.setTranslationY(AbstractC13263th0.m34703X(sanitizeFloatPropertyValue((float) ww0.f16999d[1])));
        virtualView.setRotation(sanitizeFloatPropertyValue((float) ww0.f17000e[2]));
        virtualView.setRotationX(sanitizeFloatPropertyValue((float) ww0.f17000e[0]));
        virtualView.setRotationY(sanitizeFloatPropertyValue((float) ww0.f17000e[1]));
        virtualView.setScaleX(sanitizeFloatPropertyValue((float) ww0.f16997b[0]));
        virtualView.setScaleY(sanitizeFloatPropertyValue((float) ww0.f16997b[1]));
        double[] dArr2 = ww0.f16996a;
        if (dArr2.length > 2) {
            float f = (float) dArr2[2];
            if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f = 7.8125E-4f;
            }
            float f2 = (-1.0f) / f;
            float f3 = AbstractC1676ZI.m8947z().density;
            virtualView.setCameraDistance(f3 * f3 * f2 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(S92 s92, VirtualView virtualView) {
        super.addEventEmitters(s92, (S92) virtualView);
        virtualView.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC3124b0(this));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public YJ0 createShadowNodeInstance() {
        return new C12963rp2();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public VirtualView createViewInstance(S92 s92) {
        switch (AbstractC3126c0.f27507a[this.svgClass.ordinal()]) {
            case 1:
                return new C3130g(s92);
            case 2:
                C9381Nm1 c9381Nm1 = new C9381Nm1(s92);
                AbstractC0492HP.f5754n = c9381Nm1.mScale;
                c9381Nm1.f10423a = new Path();
                return c9381Nm1;
            case 3:
                return new C3121a(s92);
            case 4:
                return new C3125c(s92);
            case 5:
                return new C3133j(s92);
            case 6:
                return new C3139p(s92);
            case 7:
                return new C3120Z(s92);
            case 8:
                return new C3119Y(s92);
            case 9:
                return new C12534p92(s92);
            case 10:
                return new C3132i(s92);
            case 11:
                return new C3123b(s92);
            case 12:
                return new C0094BQ(s92);
            case 13:
                return new C3122a0(s92);
            case 14:
                return new C3118X(s92);
            case 15:
                C3134k c3134k = new C3134k(s92);
                c3134k.f27548f = 1;
                c3134k.f27549g = null;
                return c3134k;
            case 16:
                C3138o c3138o = new C3138o(s92);
                c3138o.f27592i = null;
                return c3138o;
            case 17:
                C3137n c3137n = new C3137n(s92);
                c3137n.f27582r = null;
                return c3137n;
            case 18:
                C3136m c3136m = new C3136m(s92);
                c3136m.f27567j = 1;
                c3136m.f27568k = 1;
                return c3136m;
            case 19:
                return new C3128e(s92);
            case 20:
                S50 s50 = new S50(s92);
                CK1 ck1 = new CK1(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                FilterRegion filterRegion = s50.f7666b;
                filterRegion.f27457mX = ck1;
                filterRegion.f27458mY = new CK1(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                filterRegion.f27456mW = new CK1("100%");
                filterRegion.f27455mH = new CK1("100%");
                return s50;
            case 21:
                return new T50(s92);
            case 22:
                return new U50(s92);
            case 23:
                C3127d c3127d = new C3127d(s92);
                c3127d.f27510d = 1.0f;
                return c3127d;
            case 24:
                return new V50(s92);
            case 25:
                return new W50(s92);
            case 26:
                return new X50(s92);
            case 27:
                C3135l c3135l = new C3135l(s92);
                c3135l.f27562r = new Matrix();
                return c3135l;
            case 28:
                C3129f c3129f = new C3129f(s92);
                c3129f.f27521j = new Canvas(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888));
                return c3129f;
            default:
                throw new IllegalStateException("Unexpected type " + this.svgClass.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(VirtualView virtualView) {
        super.onAfterUpdateTransaction((VirtualViewManager<V>) virtualView);
        invalidateSvgView(virtualView);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(VirtualView virtualView) {
        super.onDropViewInstance((VirtualViewManager<V>) virtualView);
        mTagToRenderableView.remove(virtualView.getId());
    }

    public void setMatrix(V v, ReadableArray readableArray) {
        v.setMatrix(readableArray);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTransform(VirtualView virtualView, ReadableArray readableArray) {
        setTransformProperty(virtualView, readableArray);
        Matrix matrix = virtualView.getMatrix();
        virtualView.mMatrix = matrix;
        virtualView.mInvertible = matrix.invert(virtualView.mInvMatrix);
    }

    @InterfaceC13680wB1(name = "transform")
    public void setTransform(V v, Dynamic dynamic) {
        if (dynamic.getType() != ReadableType.Array) {
            return;
        }
        setTransform((VirtualView) v, dynamic.asArray());
    }
}
