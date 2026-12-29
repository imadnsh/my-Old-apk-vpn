package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.horcrux.svg.events.SvgOnLayoutEvent;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000.AbstractC13498v50;
import p000.C1127Qq;
import p000.CK1;
import p000.Cg2;
import p000.EnumC9441Op1;
import p000.GD0;
import p000.K70;
import p000.P70;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class RenderableView extends VirtualView {
    private static final int CAP_BUTT = 0;
    static final int CAP_ROUND = 1;
    private static final int CAP_SQUARE = 2;
    private static final int FILL_RULE_EVENODD = 0;
    static final int FILL_RULE_NONZERO = 1;
    private static final int JOIN_BEVEL = 2;
    private static final int JOIN_MITER = 0;
    static final int JOIN_ROUND = 1;
    private static final int VECTOR_EFFECT_DEFAULT = 0;
    private static final int VECTOR_EFFECT_NON_SCALING_STROKE = 1;
    static RenderableView contextElement;
    private static final Pattern regex = Pattern.compile("[0-9.-]+");
    public ReadableArray fill;
    public float fillOpacity;
    public Path.FillType fillRule;
    private ArrayList<String> mAttributeList;
    private RenderableView mCaller;
    private int mCurrentColor;
    String mFilter;
    private ArrayList<String> mLastMergedList;
    private ArrayList<Object> mOriginProperties;
    private ArrayList<String> mPropList;
    public ReadableArray stroke;
    public CK1[] strokeDasharray;
    public float strokeDashoffset;
    public Paint.Cap strokeLinecap;
    public Paint.Join strokeLinejoin;
    public float strokeMiterlimit;
    public float strokeOpacity;
    public CK1 strokeWidth;
    public int vectorEffect;

    public RenderableView(ReactContext reactContext) {
        super(reactContext);
        this.vectorEffect = 0;
        this.strokeWidth = new CK1(1.0d);
        this.strokeOpacity = 1.0f;
        this.strokeMiterlimit = 4.0f;
        this.strokeDashoffset = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.strokeLinecap = Paint.Cap.BUTT;
        this.strokeLinejoin = Paint.Join.MITER;
        this.mCurrentColor = 0;
        this.fillOpacity = 1.0f;
        this.fillRule = Path.FillType.WINDING;
        setPivotX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        setPivotY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    private ArrayList<String> getAttributeList() {
        return this.mAttributeList;
    }

    private boolean hasOwnProperty(String str) {
        ArrayList<String> arrayList = this.mAttributeList;
        return arrayList != null && arrayList.contains(str);
    }

    private void setupPaint(Paint paint, float f, ReadableArray readableArray) {
        float f2;
        float f3;
        int[] iArr;
        float[] fArr;
        float[] fArr2;
        int[] iArr2;
        double d;
        ReadableArray readableArray2;
        RenderableView renderableView;
        ReadableArray readableArray3;
        int i = readableArray.getInt(0);
        char c = 4;
        int i2 = 1;
        if (i == 0) {
            if (readableArray.size() != 2) {
                paint.setARGB((int) (readableArray.size() > 4 ? readableArray.getDouble(4) * f * 255.0d : 255.0f * f), (int) (readableArray.getDouble(1) * 255.0d), (int) (readableArray.getDouble(2) * 255.0d), (int) (readableArray.getDouble(3) * 255.0d));
                return;
            } else {
                paint.setColor(((readableArray.getType(1) == ReadableType.Map ? ColorPropConverter.getColor(readableArray.getMap(1), getContext()).intValue() : readableArray.getInt(1)) & 16777215) | (Math.round((r1 >>> 24) * f) << 24));
                return;
            }
        }
        if (i != 1) {
            if (i == 2) {
                paint.setColor((Math.round((r3 >>> 24) * f) << 24) | (getCurrentColor() & 16777215));
                return;
            }
            if (i != 3) {
                if (i != 4 || (renderableView = contextElement) == null || (readableArray3 = renderableView.stroke) == null) {
                    return;
                }
                setupPaint(paint, f, readableArray3);
                return;
            }
            RenderableView renderableView2 = contextElement;
            if (renderableView2 == null || (readableArray2 = renderableView2.fill) == null) {
                return;
            }
            setupPaint(paint, f, readableArray2);
            return;
        }
        C1127Qq definedBrush = getSvgView().getDefinedBrush(readableArray.getString(1));
        if (definedBrush != null) {
            RectF rectF = this.mBox;
            float f4 = this.mScale;
            int i3 = definedBrush.f12701a;
            CK1[] ck1Arr = definedBrush.f12702b;
            boolean z = definedBrush.f12704d;
            if (!z) {
                rectF = new RectF(definedBrush.f12707g);
            }
            float width = rectF.width();
            float height = rectF.height();
            if (z) {
                f3 = rectF.left;
                f2 = rectF.top;
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            RectF rectF2 = new RectF(f3, f2, width + f3, f2 + height);
            float width2 = rectF2.width();
            float height2 = rectF2.height();
            float f5 = rectF2.left;
            float f6 = rectF2.top;
            float textSize = paint.getTextSize();
            if (i3 == 3) {
                double d2 = width2;
                double m6101a = definedBrush.m6101a(ck1Arr[0], d2, f4, textSize);
                double d3 = height2;
                double m6101a2 = definedBrush.m6101a(ck1Arr[1], d3, f4, textSize);
                double m6101a3 = definedBrush.m6101a(ck1Arr[2], d2, f4, textSize);
                double m6101a4 = definedBrush.m6101a(ck1Arr[3], d3, f4, textSize);
                if (m6101a3 <= 1.0d || m6101a4 <= 1.0d) {
                    return;
                }
                Bitmap createBitmap = Bitmap.createBitmap((int) m6101a3, (int) m6101a4, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                C3137n c3137n = definedBrush.f12708h;
                c3137n.getClass();
                float f7 = c3137n.f27576l;
                float f8 = c3137n.mScale;
                float f9 = c3137n.f27577m;
                RectF rectF3 = new RectF(f7 * f8, f9 * f8, (f7 + c3137n.f27578n) * f8, (f9 + c3137n.f27579o) * f8);
                if (rectF3.width() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && rectF3.height() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    RectF rectF4 = new RectF((float) m6101a, (float) m6101a2, (float) m6101a3, (float) m6101a4);
                    C3137n c3137n2 = definedBrush.f12708h;
                    canvas.concat(Cg2.m1306V(rectF3, rectF4, c3137n2.f27580p, c3137n2.f27581q));
                }
                if (definedBrush.f12705e) {
                    canvas.scale(width2 / f4, height2 / f4);
                }
                definedBrush.f12708h.draw(canvas, new Paint(), f);
                Matrix matrix = new Matrix();
                Matrix matrix2 = definedBrush.f12706f;
                if (matrix2 != null) {
                    matrix.preConcat(matrix2);
                }
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
                bitmapShader.setLocalMatrix(matrix);
                paint.setShader(bitmapShader);
                return;
            }
            int size = definedBrush.f12703c.size();
            if (size == 0) {
                AbstractC13498v50.m35073s("ReactNative", "Gradient contains no stops");
                return;
            }
            int i4 = size / 2;
            int[] iArr3 = new int[i4];
            float[] fArr3 = new float[i4];
            ReadableArray readableArray4 = definedBrush.f12703c;
            int i5 = 0;
            while (i5 < i4) {
                char c2 = c;
                int i6 = i5 * 2;
                fArr3[i5] = (float) readableArray4.getDouble(i6);
                iArr3[i5] = (readableArray4.getInt(i6 + 1) & 16777215) | (Math.round((r8 >>> 24) * f) << 24);
                i5++;
                c = c2;
                i2 = i2;
            }
            char c3 = c;
            int i7 = i2;
            if (i4 == i7) {
                int[] iArr4 = new int[2];
                iArr4[0] = iArr3[0];
                iArr4[i7] = iArr3[0];
                float[] fArr4 = new float[2];
                fArr4[0] = fArr3[0];
                fArr4[i7] = fArr3[0];
                AbstractC13498v50.m35073s("ReactNative", "Gradient contains only one stop");
                iArr = iArr4;
                fArr = fArr4;
            } else {
                iArr = iArr3;
                fArr = fArr3;
            }
            if (i3 == i7) {
                double d4 = width2;
                double d5 = f5;
                double m6101a5 = definedBrush.m6101a(ck1Arr[0], d4, f4, textSize) + d5;
                double d6 = height2;
                double d7 = f6;
                LinearGradient linearGradient = new LinearGradient((float) m6101a5, (float) (definedBrush.m6101a(ck1Arr[i7], d6, f4, textSize) + d7), (float) (definedBrush.m6101a(ck1Arr[2], d4, f4, textSize) + d5), (float) (definedBrush.m6101a(ck1Arr[3], d6, f4, textSize) + d7), iArr, fArr, Shader.TileMode.CLAMP);
                if (definedBrush.f12706f != null) {
                    Matrix matrix3 = new Matrix();
                    matrix3.preConcat(definedBrush.f12706f);
                    linearGradient.setLocalMatrix(matrix3);
                }
                paint.setShader(linearGradient);
                return;
            }
            int[] iArr5 = iArr;
            float[] fArr5 = fArr;
            if (i3 == 2) {
                double d8 = width2;
                double m6101a6 = definedBrush.m6101a(ck1Arr[2], d8, f4, textSize);
                double d9 = height2;
                double m6101a7 = definedBrush.m6101a(ck1Arr[3], d9, f4, textSize);
                if (m6101a6 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || m6101a7 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    fArr2 = new float[]{fArr5[0], fArr5[fArr5.length - 1]};
                    iArr2 = new int[]{iArr5[iArr5.length - 1], iArr5[iArr5.length - 1]};
                    m6101a6 = d8;
                    d = d9;
                } else {
                    fArr2 = fArr5;
                    iArr2 = iArr5;
                    d = m6101a7;
                }
                double d10 = d / m6101a6;
                RadialGradient radialGradient = new RadialGradient((float) (f5 + definedBrush.m6101a(ck1Arr[c3], d8, f4, textSize)), (float) ((f6 / d10) + definedBrush.m6101a(ck1Arr[5], d9 / d10, f4, textSize)), (float) m6101a6, iArr2, fArr2, Shader.TileMode.CLAMP);
                Matrix matrix4 = new Matrix();
                matrix4.preScale(1.0f, (float) d10);
                Matrix matrix5 = definedBrush.f12706f;
                if (matrix5 != null) {
                    matrix4.preConcat(matrix5);
                }
                radialGradient.setLocalMatrix(matrix4);
                paint.setShader(radialGradient);
            }
        }
    }

    @Override // com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float f) {
        float f2 = f * this.mOpacity;
        boolean z = this.mPath == null;
        if (z) {
            Path path = getPath(canvas, paint);
            this.mPath = path;
            path.setFillType(this.fillRule);
        }
        boolean z2 = this.vectorEffect == 1;
        Path path2 = this.mPath;
        if (z2) {
            path2 = new Path();
            this.mPath.transform(this.mCTM, path2);
            canvas.setMatrix(null);
        }
        if (z || path2 != this.mPath) {
            RectF rectF = new RectF();
            this.mBox = rectF;
            path2.computeBounds(rectF, true);
        }
        RectF rectF2 = new RectF(this.mBox);
        this.mCTM.mapRect(rectF2);
        setClientRect(rectF2);
        clip(canvas, paint);
        if (setupFillPaint(paint, this.fillOpacity * f2)) {
            if (z) {
                Path path3 = new Path();
                this.mFillPath = path3;
                paint.getFillPath(path2, path3);
            }
            canvas.drawPath(path2, paint);
        }
        if (setupStrokePaint(paint, this.strokeOpacity * f2)) {
            if (z) {
                Path path4 = new Path();
                this.mStrokePath = path4;
                paint.getFillPath(path2, path4);
            }
            canvas.drawPath(path2, paint);
        }
        renderMarkers(canvas, paint, f2);
    }

    public int getCurrentColor() {
        int i = this.mCurrentColor;
        if (i != 0) {
            return i;
        }
        RenderableView renderableView = this.mCaller;
        if (renderableView != null) {
            return renderableView.getCurrentColor();
        }
        ViewParent parent = getParent();
        if (parent instanceof VirtualView) {
            return ((RenderableView) parent).getCurrentColor();
        }
        if (parent instanceof SvgView) {
            return ((SvgView) parent).mCurrentColor;
        }
        return 0;
    }

    @Override // p000.TC1, p000.InterfaceC14294zz1
    public Rect getHitSlopRect() {
        if (this.mPointerEvents == EnumC9441Op1.f11160c) {
            return new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
        return null;
    }

    @Override // com.horcrux.svg.VirtualView
    public abstract Path getPath(Canvas canvas, Paint paint);

    public Region getRegion(Path path, RectF rectF) {
        Region region = new Region();
        region.setPath(path, new Region((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom)));
        return region;
    }

    @Override // com.horcrux.svg.VirtualView
    public int hitTest(float[] fArr) {
        Region region;
        Region region2;
        if (this.mPath == null || !this.mInvertible || this.mPointerEvents == EnumC9441Op1.f11159b) {
            return -1;
        }
        float[] fArr2 = new float[2];
        this.mInvMatrix.mapPoints(fArr2, fArr);
        int round = Math.round(fArr2[0]);
        int round2 = Math.round(fArr2[1]);
        initBounds();
        Region region3 = this.mRegion;
        if ((region3 != null && region3.contains(round, round2)) || ((region = this.mStrokeRegion) != null && (region.contains(round, round2) || ((region2 = this.mMarkerRegion) != null && region2.contains(round, round2))))) {
            if (getClipPath() == null || this.mClipRegion.contains(round, round2)) {
                return getId();
            }
            return -1;
        }
        return -1;
    }

    public void initBounds() {
        if (this.mRegion == null && this.mFillPath != null) {
            RectF rectF = new RectF();
            this.mFillBounds = rectF;
            this.mFillPath.computeBounds(rectF, true);
            this.mRegion = getRegion(this.mFillPath, this.mFillBounds);
        }
        if (this.mRegion == null && this.mPath != null) {
            RectF rectF2 = new RectF();
            this.mFillBounds = rectF2;
            this.mPath.computeBounds(rectF2, true);
            this.mRegion = getRegion(this.mPath, this.mFillBounds);
        }
        if (this.mStrokeRegion == null && this.mStrokePath != null) {
            RectF rectF3 = new RectF();
            this.mStrokeBounds = rectF3;
            this.mStrokePath.computeBounds(rectF3, true);
            this.mStrokeRegion = getRegion(this.mStrokePath, this.mStrokeBounds);
        }
        if (this.mMarkerRegion == null && this.mMarkerPath != null) {
            RectF rectF4 = new RectF();
            this.mMarkerBounds = rectF4;
            this.mMarkerPath.computeBounds(rectF4, true);
            this.mMarkerRegion = getRegion(this.mMarkerPath, this.mMarkerBounds);
        }
        Path clipPath = getClipPath();
        if (clipPath == null || this.mClipRegionPath == clipPath) {
            return;
        }
        this.mClipRegionPath = clipPath;
        RectF rectF5 = new RectF();
        this.mClipBounds = rectF5;
        clipPath.computeBounds(rectF5, true);
        this.mClipRegion = getRegion(clipPath, this.mClipBounds);
    }

    public void mergeProperties(RenderableView renderableView) {
        this.mCaller = renderableView;
        ArrayList<String> attributeList = renderableView.getAttributeList();
        if (attributeList == null || attributeList.size() == 0) {
            return;
        }
        this.mOriginProperties = new ArrayList<>();
        this.mAttributeList = this.mPropList == null ? new ArrayList<>() : new ArrayList<>(this.mPropList);
        int size = attributeList.size();
        for (int i = 0; i < size; i++) {
            try {
                String str = attributeList.get(i);
                Field field = getClass().getField(str);
                Object obj = field.get(renderableView);
                this.mOriginProperties.add(field.get(this));
                if (!hasOwnProperty(str)) {
                    this.mAttributeList.add(str);
                    field.set(this, obj);
                }
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
        this.mLastMergedList = attributeList;
    }

    public void onReceiveNativeEvent() {
        ((RCTEventEmitter) ((ReactContext) getContext()).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), SvgOnLayoutEvent.EVENT_NAME, Arguments.createMap());
    }

    @Override // com.horcrux.svg.VirtualView
    public void render(Canvas canvas, Paint paint, float f) {
        RectF rectF;
        C3128e c3128e;
        RectF rectF2 = null;
        C3136m c3136m = this.mMask != null ? (C3136m) getSvgView().getDefinedMask(this.mMask) : null;
        C3128e c3128e2 = this.mFilter != null ? (C3128e) getSvgView().getDefinedFilter(this.mFilter) : null;
        if (c3136m == null && c3128e2 == null) {
            draw(canvas, paint, f);
            return;
        }
        if (c3128e2 != null) {
            Paint paint2 = new Paint(2);
            canvas.saveLayer(null, paint2);
            Bitmap currentBitmap = getSvgView().getCurrentBitmap();
            Bitmap createBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            canvas2.setMatrix(canvas.getMatrix());
            draw(canvas2, paint, f);
            initBounds();
            RectF clientRect = getClientRect();
            if ((this instanceof C3132i) && clientRect == null) {
                return;
            }
            HashMap hashMap = c3128e2.f27511a;
            hashMap.clear();
            hashMap.put("SourceGraphic", createBitmap);
            hashMap.put("SourceAlpha", FilterUtils.applySourceAlphaFilter(createBitmap));
            hashMap.put("BackgroundImage", currentBitmap);
            hashMap.put("BackgroundAlpha", FilterUtils.applySourceAlphaFilter(currentBitmap));
            Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap.getWidth(), createBitmap.getHeight(), createBitmap.getConfig());
            Canvas canvas3 = new Canvas(createBitmap2);
            Rect cropRect = c3128e2.f27514d.getCropRect(c3128e2, c3128e2.f27512b, clientRect);
            int i = 0;
            int i2 = 0;
            while (i2 < c3128e2.getChildCount()) {
                View childAt = c3128e2.getChildAt(i2);
                if (childAt instanceof K70) {
                    K70 k70 = (K70) childAt;
                    createBitmap2.eraseColor(i);
                    FilterRegion filterRegion = k70.f7666b;
                    P70 p70 = c3128e2.f27513c;
                    c3128e = c3128e2;
                    Rect cropRect2 = filterRegion.getCropRect(k70, p70, p70 == P70.USER_SPACE_ON_USE ? new RectF(cropRect) : clientRect);
                    canvas3.drawBitmap(k70.mo3976i(hashMap, createBitmap), cropRect2, cropRect2, (Paint) null);
                    Bitmap copy = createBitmap2.copy(Bitmap.Config.ARGB_8888, true);
                    String str = k70.f7665a;
                    if (str != null) {
                        hashMap.put(str, copy);
                    }
                    createBitmap = copy;
                } else {
                    c3128e = c3128e2;
                    AbstractC6925S.m30751h("RNSVG", "Invalid `Filter` child: Filter children can only be `Fe...` components");
                }
                i2++;
                c3128e2 = c3128e;
                i = 0;
            }
            createBitmap2.eraseColor(i);
            rectF2 = null;
            canvas3.drawBitmap(createBitmap, cropRect, cropRect, (Paint) null);
            int save = canvas.save();
            canvas.setMatrix(null);
            canvas.drawBitmap(createBitmap2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint2);
            canvas.restoreToCount(save);
        } else {
            canvas.saveLayer(null, new Paint());
            draw(canvas, paint, f);
        }
        if (c3136m != null) {
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.saveLayer(rectF2, paint3);
            if (c3136m.f27568k == 1) {
                Paint paint4 = new Paint();
                paint4.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.2125f, 0.7154f, 0.0721f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT})));
                canvas.saveLayer(null, paint4);
            } else {
                canvas.saveLayer(null, paint);
            }
            if (c3136m.f27567j == 2) {
                float relativeOnWidth = (float) relativeOnWidth(c3136m.f27563f);
                float relativeOnHeight = (float) relativeOnHeight(c3136m.f27564g);
                rectF = new RectF(relativeOnWidth, relativeOnHeight, ((float) relativeOnWidth(c3136m.f27565h)) + relativeOnWidth, ((float) relativeOnHeight(c3136m.f27566i)) + relativeOnHeight);
            } else {
                RectF clientRect2 = getClientRect();
                if ((this instanceof C3132i) && clientRect2 == null) {
                    return;
                }
                this.mInvCTM.mapRect(clientRect2);
                float relativeOnFraction = (float) relativeOnFraction(c3136m.f27563f, clientRect2.width());
                float relativeOnFraction2 = (float) relativeOnFraction(c3136m.f27564g, clientRect2.height());
                float relativeOnFraction3 = (float) relativeOnFraction(c3136m.f27565h, clientRect2.width());
                float relativeOnFraction4 = (float) relativeOnFraction(c3136m.f27566i, clientRect2.height());
                float f2 = clientRect2.left + relativeOnFraction;
                float f3 = clientRect2.top + relativeOnFraction2;
                rectF = new RectF(f2, f3, relativeOnFraction3 + f2, relativeOnFraction4 + f3);
            }
            canvas.clipRect(rectF);
            c3136m.draw(canvas, paint, 1.0f);
            canvas.restore();
            canvas.saveLayer(null, paint3);
            canvas.clipRect(rectF);
            c3136m.draw(canvas, paint, 1.0f);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fa, code lost:
    
        if (p000.C8701Ax1.m397b(r7) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fc, code lost:
    
        r7 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0123, code lost:
    
        if (p000.C8701Ax1.m397b(r7) != false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void renderMarkers(android.graphics.Canvas r26, android.graphics.Paint r27, float r28) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.horcrux.svg.RenderableView.renderMarkers(android.graphics.Canvas, android.graphics.Paint, float):void");
    }

    public void resetProperties() {
        ArrayList<String> arrayList = this.mLastMergedList;
        if (arrayList == null || this.mOriginProperties == null) {
            return;
        }
        try {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                getClass().getField(this.mLastMergedList.get(size)).set(this, this.mOriginProperties.get(size));
            }
            this.mLastMergedList = null;
            this.mOriginProperties = null;
            this.mAttributeList = this.mPropList;
            this.mCaller = null;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public void setCurrentColor(Integer num) {
        this.mCurrentColor = num != null ? num.intValue() : 0;
        invalidate();
        clearChildCache();
    }

    public void setFill(Dynamic dynamic) {
        if (dynamic == null || dynamic.isNull()) {
            this.fill = null;
            invalidate();
            return;
        }
        ReadableType type = dynamic.getType();
        if (type.equals(ReadableType.Map)) {
            setFill(dynamic.asMap());
            return;
        }
        int i = 0;
        if (type.equals(ReadableType.Number)) {
            this.fill = JavaOnlyArray.m16149of(0, Integer.valueOf(dynamic.asInt()));
        } else if (type.equals(ReadableType.Array)) {
            this.fill = dynamic.asArray();
        } else {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            javaOnlyArray.pushInt(0);
            Matcher matcher = regex.matcher(dynamic.asString());
            while (matcher.find()) {
                double parseDouble = Double.parseDouble(matcher.group());
                int i2 = i + 1;
                if (i < 3) {
                    parseDouble /= 255.0d;
                }
                javaOnlyArray.pushDouble(parseDouble);
                i = i2;
            }
            this.fill = javaOnlyArray;
        }
        invalidate();
    }

    public void setFillOpacity(float f) {
        this.fillOpacity = f;
        invalidate();
    }

    public void setFillRule(int i) {
        if (i == 0) {
            this.fillRule = Path.FillType.EVEN_ODD;
        } else if (i != 1) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "fillRule ", " unrecognized"));
        }
        invalidate();
    }

    public void setFilter(String str) {
        this.mFilter = str;
        invalidate();
    }

    @Override // android.view.View
    public void setId(int i) {
        super.setId(i);
        VirtualViewManager.setRenderableView(i, this);
    }

    public void setPropList(ReadableArray readableArray) {
        if (readableArray != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.mAttributeList = arrayList;
            this.mPropList = arrayList;
            for (int i = 0; i < readableArray.size(); i++) {
                this.mPropList.add(readableArray.getString(i));
            }
        }
        invalidate();
    }

    public void setStroke(Dynamic dynamic) {
        if (dynamic == null || dynamic.isNull()) {
            this.stroke = null;
            invalidate();
            return;
        }
        if (dynamic.getType().equals(ReadableType.Map)) {
            setStroke(dynamic.asMap());
            return;
        }
        ReadableType type = dynamic.getType();
        int i = 0;
        if (type.equals(ReadableType.Number)) {
            this.stroke = JavaOnlyArray.m16149of(0, Integer.valueOf(dynamic.asInt()));
        } else if (type.equals(ReadableType.Array)) {
            this.stroke = dynamic.asArray();
        } else {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            javaOnlyArray.pushInt(0);
            Matcher matcher = regex.matcher(dynamic.asString());
            while (matcher.find()) {
                double parseDouble = Double.parseDouble(matcher.group());
                int i2 = i + 1;
                if (i < 3) {
                    parseDouble /= 255.0d;
                }
                javaOnlyArray.pushDouble(parseDouble);
                i = i2;
            }
            this.stroke = javaOnlyArray;
        }
        invalidate();
    }

    public void setStrokeDasharray(Dynamic dynamic) {
        ArrayList m1159a = CK1.m1159a(dynamic);
        if (m1159a != null) {
            if (m1159a.size() % 2 == 1) {
                m1159a.addAll(m1159a);
            }
            this.strokeDasharray = (CK1[]) m1159a.toArray(new CK1[0]);
        } else {
            this.strokeDasharray = null;
        }
        invalidate();
    }

    public void setStrokeDashoffset(float f) {
        this.strokeDashoffset = f * this.mScale;
        invalidate();
    }

    public void setStrokeLinecap(int i) {
        if (i == 0) {
            this.strokeLinecap = Paint.Cap.BUTT;
        } else if (i == 1) {
            this.strokeLinecap = Paint.Cap.ROUND;
        } else {
            if (i != 2) {
                throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "strokeLinecap ", " unrecognized"));
            }
            this.strokeLinecap = Paint.Cap.SQUARE;
        }
        invalidate();
    }

    public void setStrokeLinejoin(int i) {
        if (i == 0) {
            this.strokeLinejoin = Paint.Join.MITER;
        } else if (i == 1) {
            this.strokeLinejoin = Paint.Join.ROUND;
        } else {
            if (i != 2) {
                throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "strokeLinejoin ", " unrecognized"));
            }
            this.strokeLinejoin = Paint.Join.BEVEL;
        }
        invalidate();
    }

    public void setStrokeMiterlimit(float f) {
        this.strokeMiterlimit = f;
        invalidate();
    }

    public void setStrokeOpacity(float f) {
        this.strokeOpacity = f;
        invalidate();
    }

    public void setStrokeWidth(Dynamic dynamic) {
        this.strokeWidth = dynamic.isNull() ? new CK1(1.0d) : CK1.m1160b(dynamic);
        invalidate();
    }

    public void setVectorEffect(int i) {
        this.vectorEffect = i;
        invalidate();
    }

    public boolean setupFillPaint(Paint paint, float f) {
        ReadableArray readableArray = this.fill;
        if (readableArray == null || readableArray.size() <= 0) {
            return false;
        }
        paint.reset();
        paint.setFlags(385);
        paint.setStyle(Paint.Style.FILL);
        setupPaint(paint, f, this.fill);
        return true;
    }

    public boolean setupStrokePaint(Paint paint, float f) {
        ReadableArray readableArray;
        paint.reset();
        double relativeOnOther = relativeOnOther(this.strokeWidth);
        if (relativeOnOther == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || (readableArray = this.stroke) == null || readableArray.size() == 0) {
            return false;
        }
        paint.setFlags(385);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(this.strokeLinecap);
        paint.setStrokeJoin(this.strokeLinejoin);
        paint.setStrokeMiter(this.strokeMiterlimit * this.mScale);
        paint.setStrokeWidth((float) relativeOnOther);
        setupPaint(paint, f, this.stroke);
        CK1[] ck1Arr = this.strokeDasharray;
        if (ck1Arr == null) {
            return true;
        }
        int length = ck1Arr.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = (float) relativeOnOther(this.strokeDasharray[i]);
        }
        paint.setPathEffect(new DashPathEffect(fArr, this.strokeDashoffset));
        return true;
    }

    public void setFill(ReadableMap readableMap) {
        if (readableMap == null) {
            this.fill = null;
            invalidate();
            return;
        }
        int i = readableMap.getInt("type");
        if (i == 0) {
            ReadableType type = readableMap.getType(HandleInvocationsFromAdViewer.KEY_PAYLOAD);
            if (type.equals(ReadableType.Number)) {
                this.fill = JavaOnlyArray.m16149of(0, Integer.valueOf(readableMap.getInt(HandleInvocationsFromAdViewer.KEY_PAYLOAD)));
            } else if (type.equals(ReadableType.Map)) {
                this.fill = JavaOnlyArray.m16149of(0, readableMap.getMap(HandleInvocationsFromAdViewer.KEY_PAYLOAD));
            }
        } else if (i == 1) {
            this.fill = JavaOnlyArray.m16149of(1, readableMap.getString("brushRef"));
        } else {
            this.fill = JavaOnlyArray.m16149of(Integer.valueOf(i));
        }
        invalidate();
    }

    public void setStroke(ReadableMap readableMap) {
        if (readableMap == null) {
            this.stroke = null;
            invalidate();
            return;
        }
        int i = readableMap.getInt("type");
        if (i == 0) {
            ReadableType type = readableMap.getType(HandleInvocationsFromAdViewer.KEY_PAYLOAD);
            if (type.equals(ReadableType.Number)) {
                this.stroke = JavaOnlyArray.m16149of(0, Integer.valueOf(readableMap.getInt(HandleInvocationsFromAdViewer.KEY_PAYLOAD)));
            } else if (type.equals(ReadableType.Map)) {
                this.stroke = JavaOnlyArray.m16149of(0, readableMap.getMap(HandleInvocationsFromAdViewer.KEY_PAYLOAD));
            }
        } else if (i == 1) {
            this.stroke = JavaOnlyArray.m16149of(1, readableMap.getString("brushRef"));
        } else {
            this.stroke = JavaOnlyArray.m16149of(Integer.valueOf(i));
        }
        invalidate();
    }
}
