package p000;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import java.util.Map;
import p000.C11827ks1;

/* renamed from: Ig */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0572Ig {
    /* renamed from: A */
    public static void m3621A(int i, String str) {
        Trace.setCounter(str, i);
    }

    /* renamed from: B */
    public static void m3622B(ViewGroup viewGroup, boolean z) {
        viewGroup.suppressLayout(z);
    }

    /* renamed from: a */
    public static void m3623a(String str, int i) {
        Trace.beginAsyncSection(str, i);
    }

    /* renamed from: b */
    public static RenderEffect m3624b(ColorMatrix colorMatrix, RenderEffect renderEffect) {
        RenderEffect createColorFilterEffect;
        RenderEffect createColorFilterEffect2;
        if (renderEffect == null) {
            createColorFilterEffect2 = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix));
            AbstractC10379bz0.m10862n(createColorFilterEffect2);
            return createColorFilterEffect2;
        }
        createColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix), renderEffect);
        AbstractC10379bz0.m10862n(createColorFilterEffect);
        return createColorFilterEffect;
    }

    /* renamed from: c */
    public static ColorMatrix m3625c(float f) {
        float f2 = ((-(f / 2.0f)) + 0.5f) * 255;
        return new ColorMatrix(new float[]{f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
    }

    /* renamed from: d */
    public static ColorMatrix m3626d(float f) {
        float f2 = 1 - f;
        float f3 = 0.7152f - (f2 * 0.7152f);
        float f4 = 0.0722f - (f2 * 0.0722f);
        float f5 = 0.2126f - (f2 * 0.2126f);
        return new ColorMatrix(new float[]{(0.7874f * f2) + 0.2126f, f3, f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5, (0.2848f * f2) + 0.7152f, f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5, f3, (f2 * 0.9278f) + 0.0722f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
    }

    /* renamed from: e */
    public static ColorMatrix m3627e(float f) {
        double radians = Math.toRadians(f);
        float cos = (float) Math.cos(radians);
        float sin = (float) Math.sin(radians);
        float f2 = 0.715f - (cos * 0.715f);
        float f3 = sin * 0.715f;
        float f4 = 0.072f - (cos * 0.072f);
        float f5 = 0.213f - (cos * 0.213f);
        return new ColorMatrix(new float[]{((cos * 0.787f) + 0.213f) - (sin * 0.213f), f2 - f3, (sin * 0.928f) + f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (0.143f * sin) + f5, (0.14f * sin) + (0.285f * cos) + 0.715f, f4 - (0.283f * sin), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5 - (0.787f * sin), f2 + f3, (sin * 0.072f) + (cos * 0.928f) + 0.072f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
    }

    /* renamed from: f */
    public static ColorMatrix m3628f(float f) {
        float f2 = 1 - (2 * f);
        float f3 = f * 255;
        return new ColorMatrix(new float[]{f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
    }

    /* renamed from: g */
    public static ColorMatrix m3629g(float f) {
        float f2 = 1 - f;
        return new ColorMatrix(new float[]{(0.607f * f2) + 0.393f, 0.769f - (f2 * 0.769f), 0.189f - (f2 * 0.189f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.349f - (f2 * 0.349f), (0.314f * f2) + 0.686f, 0.168f - (f2 * 0.168f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.272f - (f2 * 0.272f), 0.534f - (f2 * 0.534f), (f2 * 0.869f) + 0.131f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
    }

    /* renamed from: h */
    public static void m3630h(String str, int i) {
        Trace.endAsyncSection(str, i);
    }

    /* renamed from: i */
    public static ContentCaptureSession m3631i(View view) {
        return view.getContentCaptureSession();
    }

    /* renamed from: j */
    public static String m3632j(Context context) {
        return context.getOpPackageName();
    }

    /* renamed from: k */
    public static boolean m3633k() {
        return Trace.isEnabled();
    }

    /* renamed from: l */
    public static AutofillId m3634l(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
        return contentCaptureSession.newAutofillId(autofillId, j);
    }

    /* renamed from: m */
    public static ViewStructure m3635m(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
        return contentCaptureSession.newVirtualViewStructure(autofillId, j);
    }

    /* renamed from: n */
    public static void m3636n(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
        contentCaptureSession.notifyViewAppeared(viewStructure);
    }

    /* renamed from: o */
    public static void m3637o(ContentCaptureSession contentCaptureSession, AutofillId autofillId) {
        contentCaptureSession.notifyViewDisappeared(autofillId);
    }

    /* renamed from: p */
    public static void m3638p(ContentCaptureSession contentCaptureSession, AutofillId autofillId, String str) {
        contentCaptureSession.notifyViewTextChanged(autofillId, str);
    }

    /* renamed from: q */
    public static void m3639q(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
        contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
    }

    /* renamed from: r */
    public static Object m3640r(int i) {
        switch (AbstractC0804Lz.m4582A(i)) {
            case 0:
                return BlendMode.CLEAR;
            case 1:
                return BlendMode.SRC;
            case 2:
                return BlendMode.DST;
            case 3:
                return BlendMode.SRC_OVER;
            case 4:
                return BlendMode.DST_OVER;
            case 5:
                return BlendMode.SRC_IN;
            case 6:
                return BlendMode.DST_IN;
            case 7:
                return BlendMode.SRC_OUT;
            case 8:
                return BlendMode.DST_OUT;
            case 9:
                return BlendMode.SRC_ATOP;
            case 10:
                return BlendMode.DST_ATOP;
            case 11:
                return BlendMode.XOR;
            case 12:
                return BlendMode.PLUS;
            case 13:
                return BlendMode.MODULATE;
            case 14:
                return BlendMode.SCREEN;
            case 15:
                return BlendMode.OVERLAY;
            case 16:
                return BlendMode.DARKEN;
            case 17:
                return BlendMode.LIGHTEN;
            case 18:
                return BlendMode.COLOR_DODGE;
            case 19:
                return BlendMode.COLOR_BURN;
            case 20:
                return BlendMode.HARD_LIGHT;
            case 21:
                return BlendMode.SOFT_LIGHT;
            case 22:
                return BlendMode.DIFFERENCE;
            case 23:
                return BlendMode.EXCLUSION;
            case 24:
                return BlendMode.MULTIPLY;
            case 25:
                return BlendMode.HUE;
            case 26:
                return BlendMode.SATURATION;
            case 27:
                return BlendMode.COLOR;
            case 28:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }

    /* renamed from: s */
    public static Insets m3641s(int i, int i2, int i3, int i4) {
        return Insets.of(i, i2, i3, i4);
    }

    /* renamed from: t */
    public static final RenderEffect m3642t(ReadableArray readableArray) {
        RenderEffect createOffsetEffect;
        RenderEffect createOffsetEffect2;
        RenderEffect renderEffect;
        RenderEffect createColorFilterEffect;
        RenderEffect createBlurEffect;
        Shader.TileMode unused;
        Shader.TileMode unused2;
        Shader.TileMode unused3;
        if (readableArray == null) {
            return null;
        }
        int size = readableArray.size();
        RenderEffect renderEffect2 = null;
        for (int i = 0; i < size; i++) {
            ReadableMap map = readableArray.getMap(i);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Map.Entry<String, Object> next = map.getEntryIterator().next();
            String key = next.getKey();
            int hashCode = key.hashCode();
            float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            switch (hashCode) {
                case -2114203985:
                    if (!key.equals("saturate")) {
                        throw new IllegalArgumentException("Invalid filter name: ".concat(key));
                    }
                    Object value = next.getValue();
                    AbstractC10379bz0.m10863o(value, "null cannot be cast to non-null type kotlin.Double");
                    float doubleValue = (float) ((Double) value).doubleValue();
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(doubleValue);
                    renderEffect2 = m3624b(colorMatrix, renderEffect2);
                case -1267206133:
                    if (!key.equals("opacity")) {
                        throw new IllegalArgumentException("Invalid filter name: ".concat(key));
                    }
                    Object value2 = next.getValue();
                    AbstractC10379bz0.m10863o(value2, "null cannot be cast to non-null type kotlin.Double");
                    float doubleValue2 = (float) ((Double) value2).doubleValue();
                    ColorMatrix colorMatrix2 = new ColorMatrix();
                    colorMatrix2.setScale(1.0f, 1.0f, 1.0f, doubleValue2);
                    renderEffect2 = m3624b(colorMatrix2, renderEffect2);
                case -1183703082:
                    if (!key.equals("invert")) {
                        throw new IllegalArgumentException("Invalid filter name: ".concat(key));
                    }
                    Object value3 = next.getValue();
                    AbstractC10379bz0.m10863o(value3, "null cannot be cast to non-null type kotlin.Double");
                    renderEffect2 = m3624b(m3628f((float) ((Double) value3).doubleValue()), renderEffect2);
                case -905411385:
                    if (!key.equals("grayscale")) {
                        throw new IllegalArgumentException("Invalid filter name: ".concat(key));
                    }
                    Object value4 = next.getValue();
                    AbstractC10379bz0.m10863o(value4, "null cannot be cast to non-null type kotlin.Double");
                    renderEffect2 = m3624b(m3626d((float) ((Double) value4).doubleValue()), renderEffect2);
                case -566947070:
                    if (!key.equals("contrast")) {
                        throw new IllegalArgumentException("Invalid filter name: ".concat(key));
                    }
                    Object value5 = next.getValue();
                    AbstractC10379bz0.m10863o(value5, "null cannot be cast to non-null type kotlin.Double");
                    renderEffect2 = m3624b(m3625c((float) ((Double) value5).doubleValue()), renderEffect2);
                case 3027047:
                    if (!key.equals("blur")) {
                        throw new IllegalArgumentException("Invalid filter name: ".concat(key));
                    }
                    Object value6 = next.getValue();
                    AbstractC10379bz0.m10863o(value6, "null cannot be cast to non-null type kotlin.Double");
                    float doubleValue3 = (float) ((Double) value6).doubleValue();
                    if (doubleValue3 <= 0.5d) {
                        renderEffect2 = null;
                    } else {
                        float m34703X = AbstractC13263th0.m34703X(doubleValue3);
                        if (m34703X > 0.5f) {
                            f = (m34703X - 0.5f) / 0.57735f;
                        }
                        if (renderEffect2 == null) {
                            unused2 = Shader.TileMode.DECAL;
                            renderEffect2 = RenderEffect.createBlurEffect(f, f, Shader.TileMode.DECAL);
                        } else {
                            unused3 = Shader.TileMode.DECAL;
                            renderEffect2 = RenderEffect.createBlurEffect(f, f, renderEffect2, Shader.TileMode.DECAL);
                        }
                    }
                case 109324790:
                    if (!key.equals("sepia")) {
                        throw new IllegalArgumentException("Invalid filter name: ".concat(key));
                    }
                    Object value7 = next.getValue();
                    AbstractC10379bz0.m10863o(value7, "null cannot be cast to non-null type kotlin.Double");
                    renderEffect2 = m3624b(m3629g((float) ((Double) value7).doubleValue()), renderEffect2);
                case 648162385:
                    if (!key.equals("brightness")) {
                        throw new IllegalArgumentException("Invalid filter name: ".concat(key));
                    }
                    Object value8 = next.getValue();
                    AbstractC10379bz0.m10863o(value8, "null cannot be cast to non-null type kotlin.Double");
                    float doubleValue4 = (float) ((Double) value8).doubleValue();
                    ColorMatrix colorMatrix3 = new ColorMatrix();
                    colorMatrix3.setScale(doubleValue4, doubleValue4, doubleValue4, 1.0f);
                    renderEffect2 = m3624b(colorMatrix3, renderEffect2);
                case 650888307:
                    if (!key.equals("hueRotate")) {
                        throw new IllegalArgumentException("Invalid filter name: ".concat(key));
                    }
                    Object value9 = next.getValue();
                    AbstractC10379bz0.m10863o(value9, "null cannot be cast to non-null type kotlin.Double");
                    renderEffect2 = m3624b(m3627e((float) ((Double) value9).doubleValue()), renderEffect2);
                case 906978543:
                    if (!key.equals("dropShadow")) {
                        throw new IllegalArgumentException("Invalid filter name: ".concat(key));
                    }
                    Object value10 = next.getValue();
                    AbstractC10379bz0.m10863o(value10, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
                    ReadableMap readableMap = (ReadableMap) value10;
                    float m34703X2 = AbstractC13263th0.m34703X((float) readableMap.getDouble("offsetX"));
                    float m34703X3 = AbstractC13263th0.m34703X((float) readableMap.getDouble("offsetY"));
                    int i2 = readableMap.hasKey(C5126m4.i.f35949V) ? readableMap.getInt(C5126m4.i.f35949V) : -16777216;
                    if (readableMap.hasKey("standardDeviation")) {
                        float m34703X4 = AbstractC13263th0.m34703X((float) readableMap.getDouble("standardDeviation"));
                        if (m34703X4 > 0.5f) {
                            f = (m34703X4 - 0.5f) / 0.57735f;
                        }
                    }
                    if (renderEffect2 == null) {
                        renderEffect = RenderEffect.createOffsetEffect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        AbstractC10379bz0.m10864p(renderEffect, "createOffsetEffect(...)");
                        createOffsetEffect2 = RenderEffect.createOffsetEffect(m34703X2, m34703X3);
                        AbstractC10379bz0.m10864p(createOffsetEffect2, "createOffsetEffect(...)");
                    } else {
                        createOffsetEffect = RenderEffect.createOffsetEffect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, renderEffect2);
                        AbstractC10379bz0.m10864p(createOffsetEffect, "createOffsetEffect(...)");
                        createOffsetEffect2 = RenderEffect.createOffsetEffect(m34703X2, m34703X3, renderEffect2);
                        AbstractC10379bz0.m10864p(createOffsetEffect2, "createOffsetEffect(...)");
                        renderEffect = createOffsetEffect;
                    }
                    createColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i2, BlendMode.SRC_IN), createOffsetEffect2);
                    AbstractC10379bz0.m10864p(createColorFilterEffect, "createColorFilterEffect(...)");
                    unused = Shader.TileMode.DECAL;
                    createBlurEffect = RenderEffect.createBlurEffect(f, f, createColorFilterEffect, Shader.TileMode.DECAL);
                    AbstractC10379bz0.m10864p(createBlurEffect, "createBlurEffect(...)");
                    BlendMode blendMode = BlendMode.SRC_OVER;
                    renderEffect2 = RenderEffect.createBlendModeEffect(createBlurEffect, renderEffect, BlendMode.SRC_OVER);
                    AbstractC10379bz0.m10864p(renderEffect2, "createBlendModeEffect(...)");
                default:
                    throw new IllegalArgumentException("Invalid filter name: ".concat(key));
            }
        }
        return renderEffect2;
    }

    /* renamed from: u */
    public static void m3643u(Resources.Theme theme) {
        theme.rebase();
    }

    /* renamed from: v */
    public static final void m3644v(Activity activity, C11827ks1.C7563a c7563a) {
        activity.registerActivityLifecycleCallbacks(c7563a);
    }

    /* renamed from: w */
    public static void m3645w(Notification.Builder builder, boolean z) {
        builder.setAllowSystemGeneratedContextualActions(z);
    }

    /* renamed from: x */
    public static void m3646x(Paint paint, Object obj) {
        paint.setBlendMode((BlendMode) obj);
    }

    /* renamed from: y */
    public static void m3647y(Notification.Builder builder) {
        builder.setBubbleMetadata(null);
    }

    /* renamed from: z */
    public static void m3648z(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }
}
