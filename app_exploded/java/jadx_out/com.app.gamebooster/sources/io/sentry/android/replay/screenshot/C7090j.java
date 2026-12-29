package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Mesh;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import android.os.Build;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;
import kotlin.Pair;
import p000.AbstractC10379bz0;

/* renamed from: io.sentry.android.replay.screenshot.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7090j extends Canvas {

    /* renamed from: a */
    public Canvas f48502a;

    /* renamed from: b */
    public final Paint f48503b = new Paint();

    /* renamed from: c */
    public final Paint f48504c = new Paint();

    /* renamed from: d */
    public final Rect f48505d = new Rect();

    /* renamed from: e */
    public final Bitmap f48506e;

    /* renamed from: f */
    public final Canvas f48507f;

    /* renamed from: g */
    public final Rect f48508g;

    /* renamed from: h */
    public final WeakHashMap f48509h;

    public C7090j() {
        Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        AbstractC10379bz0.m10864p(createBitmap, "createBitmap(...)");
        this.f48506e = createBitmap;
        this.f48507f = new Canvas(createBitmap);
        this.f48508g = new Rect(0, 0, 1, 1);
        this.f48509h = new WeakHashMap();
    }

    /* renamed from: c */
    public static BitmapShader m30943c(Paint paint) {
        if (paint != null) {
            Shader shader = paint.getShader();
            if (shader instanceof BitmapShader) {
                paint.setShader(null);
                return (BitmapShader) shader;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m30944a(float f, float f2, Paint paint) {
        ColorFilter colorFilter = paint.getColorFilter();
        Paint paint2 = this.f48504c;
        paint2.setColorFilter(colorFilter);
        int color = paint.getColor();
        paint2.setColor(Color.argb(100, Color.red(color), Color.green(color), Color.blue(color)));
        Rect rect = this.f48505d;
        drawRoundRect(rect.left + f, rect.top + f2, rect.right + f, rect.bottom + f2, 10.0f, 10.0f, paint2);
    }

    /* renamed from: b */
    public final Canvas m30945b() {
        Canvas canvas = this.f48502a;
        if (canvas != null) {
            return canvas;
        }
        AbstractC10379bz0.m10851d0("delegate");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(Path path) {
        AbstractC10379bz0.m10865q(path, "path");
        return m30945b().clipOutPath(path);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(RectF rectF) {
        AbstractC10379bz0.m10865q(rectF, "rect");
        return m30945b().clipOutRect(rectF);
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path, Region.Op op) {
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(op, "op");
        return m30945b().clipPath(path, op);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF, Region.Op op) {
        AbstractC10379bz0.m10865q(rectF, "rect");
        AbstractC10379bz0.m10865q(op, "op");
        return m30945b().clipRect(rectF, op);
    }

    @Override // android.graphics.Canvas
    public final void concat(Matrix matrix) {
        m30945b().concat(matrix);
    }

    /* renamed from: d */
    public final int m30946d(Bitmap bitmap, Paint paint, Rect rect) {
        Bitmap asShared;
        int i = -16777216;
        if (bitmap.isRecycled()) {
            return -16777216;
        }
        WeakHashMap weakHashMap = this.f48509h;
        Pair pair = (Pair) weakHashMap.get(bitmap);
        if (pair != null && ((Number) pair.f51157a).intValue() == bitmap.getGenerationId()) {
            return ((Number) pair.f51158b).intValue();
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        Bitmap bitmap2 = this.f48506e;
        Rect rect2 = this.f48508g;
        Canvas canvas = this.f48507f;
        if (config == config2 && Build.VERSION.SDK_INT >= 31) {
            BitmapShader m30943c = m30943c(paint);
            asShared = bitmap.asShared();
            canvas.drawBitmap(asShared, rect, rect2, paint);
            if (m30943c != null && paint != null) {
                paint.setShader(m30943c);
            }
            i = bitmap2.getPixel(0, 0);
        } else if (bitmap.getConfig() != config2) {
            BitmapShader m30943c2 = m30943c(paint);
            canvas.drawBitmap(bitmap, rect, rect2, paint);
            if (m30943c2 != null && paint != null) {
                paint.setShader(m30943c2);
            }
            i = bitmap2.getPixel(0, 0);
        }
        weakHashMap.put(bitmap, new Pair(Integer.valueOf(bitmap.getGenerationId()), Integer.valueOf(i)));
        return i;
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
        m30945b().disableZ();
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int i, int i2, int i3, int i4) {
        m30945b().drawARGB(i, i2, i3, i4);
    }

    @Override // android.graphics.Canvas
    public final void drawArc(RectF rectF, float f, float f2, boolean z, Paint paint) {
        AbstractC10379bz0.m10865q(rectF, "oval");
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawArc(rectF, f, f2, z, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i, int i2, float f, float f2, int i3, int i4, boolean z, Paint paint) {
        AbstractC10379bz0.m10865q(iArr, "colors");
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(Bitmap bitmap, int i, int i2, float[] fArr, int i3, int[] iArr, int i4, Paint paint) {
        AbstractC10379bz0.m10865q(bitmap, "bitmap");
        AbstractC10379bz0.m10865q(fArr, "verts");
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float f, float f2, float f3, Paint paint) {
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawCircle(f, f2, f3, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i) {
        m30945b().drawColor(i);
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float f, float f2, RectF rectF2, float f3, float f4, Paint paint) {
        AbstractC10379bz0.m10865q(rectF, "outer");
        AbstractC10379bz0.m10865q(rectF2, "inner");
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawDoubleRoundRect(rectF, f, f2, rectF2, f3, f4, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] iArr, int i, float[] fArr, int i2, int i3, Font font, Paint paint) {
        AbstractC10379bz0.m10865q(iArr, "glyphIds");
        AbstractC10379bz0.m10865q(fArr, "positions");
        AbstractC10379bz0.m10865q(font, "font");
        AbstractC10379bz0.m10865q(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float f, float f2, float f3, float f4, Paint paint) {
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawLine(f, f2, f3, f4, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, int i, int i2, Paint paint) {
        AbstractC10379bz0.m10865q(fArr, "pts");
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawLines(fArr, i, i2, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawMesh(Mesh mesh, BlendMode blendMode, Paint paint) {
        AbstractC10379bz0.m10865q(mesh, "mesh");
        AbstractC10379bz0.m10865q(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public final void drawOval(RectF rectF, Paint paint) {
        AbstractC10379bz0.m10865q(rectF, "oval");
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawOval(rectF, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(Paint paint) {
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawPaint(paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        AbstractC10379bz0.m10865q(ninePatch, "patch");
        AbstractC10379bz0.m10865q(rect, "dst");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawPatch(ninePatch, rect, paint);
        if (paint == null) {
            return;
        }
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawPath(Path path, Paint paint) {
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawPath(path, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture) {
        AbstractC10379bz0.m10865q(picture, "picture");
        Paint paint = this.f48503b;
        paint.setColorFilter(null);
        paint.setColor(-16777216);
        m30945b().drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, picture.getWidth(), picture.getHeight(), paint);
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float f, float f2, Paint paint) {
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawPoint(f, f2, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, int i, int i2, Paint paint) {
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawPoints(fArr, i, i2, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(String str, float[] fArr, Paint paint) {
        AbstractC10379bz0.m10865q(str, "text");
        AbstractC10379bz0.m10865q(fArr, "pos");
        AbstractC10379bz0.m10865q(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int i, int i2, int i3) {
        m30945b().drawRGB(i, i2, i3);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(RectF rectF, Paint paint) {
        AbstractC10379bz0.m10865q(rectF, "rect");
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawRect(rectF, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(RenderNode renderNode) {
        AbstractC10379bz0.m10865q(renderNode, "renderNode");
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(RectF rectF, float f, float f2, Paint paint) {
        AbstractC10379bz0.m10865q(rectF, "rect");
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawRoundRect(rectF, f, f2, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] cArr, int i, int i2, float f, float f2, Paint paint) {
        AbstractC10379bz0.m10865q(cArr, "text");
        AbstractC10379bz0.m10865q(paint, "paint");
        paint.getTextBounds(cArr, i, i2, this.f48505d);
        m30944a(f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(String str, Path path, float f, float f2, Paint paint) {
        AbstractC10379bz0.m10865q(str, "text");
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] cArr, int i, int i2, int i3, int i4, float f, float f2, boolean z, Paint paint) {
        AbstractC10379bz0.m10865q(cArr, "text");
        AbstractC10379bz0.m10865q(paint, "paint");
        paint.getTextBounds(cArr, 0, i + i2, this.f48505d);
        m30944a(f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(Canvas.VertexMode vertexMode, int i, float[] fArr, int i2, float[] fArr2, int i3, int[] iArr, int i4, short[] sArr, int i5, int i6, Paint paint) {
        AbstractC10379bz0.m10865q(vertexMode, C5126m4.a.f35779t);
        AbstractC10379bz0.m10865q(fArr, "verts");
        AbstractC10379bz0.m10865q(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
        m30945b().enableZ();
    }

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(Rect rect) {
        AbstractC10379bz0.m10865q(rect, "bounds");
        return m30945b().getClipBounds(rect);
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
        return m30945b().getDensity();
    }

    @Override // android.graphics.Canvas
    public final DrawFilter getDrawFilter() {
        return m30945b().getDrawFilter();
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
        return m30945b().getHeight();
    }

    @Override // android.graphics.Canvas
    public final void getMatrix(Matrix matrix) {
        AbstractC10379bz0.m10865q(matrix, "ctm");
        m30945b().getMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
        return m30945b().getMaximumBitmapHeight();
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
        return m30945b().getMaximumBitmapWidth();
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
        return m30945b().getSaveCount();
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
        return m30945b().getWidth();
    }

    @Override // android.graphics.Canvas
    public final boolean isHardwareAccelerated() {
        return false;
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
        return m30945b().isOpaque();
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF, Canvas.EdgeType edgeType) {
        AbstractC10379bz0.m10865q(rectF, "rect");
        AbstractC10379bz0.m10865q(edgeType, "type");
        return m30945b().quickReject(rectF, edgeType);
    }

    @Override // android.graphics.Canvas
    public final void restore() {
        m30945b().restore();
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int i) {
        m30945b().restoreToCount(i);
    }

    @Override // android.graphics.Canvas
    public final void rotate(float f) {
        m30945b().rotate(f);
    }

    @Override // android.graphics.Canvas
    public final int save() {
        return m30945b().save();
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint, int i) {
        BitmapShader m30943c = m30943c(paint);
        int saveLayer = m30945b().saveLayer(rectF, paint, i);
        if (paint == null) {
            return saveLayer;
        }
        paint.setShader(m30943c);
        return saveLayer;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i, int i2) {
        return m30945b().saveLayerAlpha(rectF, i, i2);
    }

    @Override // android.graphics.Canvas
    public final void scale(float f, float f2) {
        m30945b().scale(f, f2);
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(Bitmap bitmap) {
        m30945b().setBitmap(bitmap);
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int i) {
        m30945b().setDensity(i);
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(DrawFilter drawFilter) {
        m30945b().setDrawFilter(drawFilter);
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(Matrix matrix) {
        m30945b().setMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public final void skew(float f, float f2) {
        m30945b().skew(f, f2);
    }

    @Override // android.graphics.Canvas
    public final void translate(float f, float f2) {
        m30945b().translate(f, f2);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(Rect rect) {
        AbstractC10379bz0.m10865q(rect, "rect");
        return m30945b().clipOutRect(rect);
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path) {
        AbstractC10379bz0.m10865q(path, "path");
        return m30945b().clipPath(path);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect, Region.Op op) {
        AbstractC10379bz0.m10865q(rect, "rect");
        AbstractC10379bz0.m10865q(op, "op");
        return m30945b().clipRect(rect, op);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z, Paint paint) {
        AbstractC10379bz0.m10865q(iArr, "colors");
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j) {
        m30945b().drawColor(j);
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(char[] cArr, int i, int i2, float[] fArr, Paint paint) {
        AbstractC10379bz0.m10865q(cArr, "text");
        AbstractC10379bz0.m10865q(fArr, "pos");
        AbstractC10379bz0.m10865q(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] cArr, int i, int i2, Path path, float f, float f2, Paint paint) {
        AbstractC10379bz0.m10865q(cArr, "text");
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(paint, "paint");
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF) {
        boolean quickReject;
        AbstractC10379bz0.m10865q(rectF, "rect");
        quickReject = m30945b().quickReject(rectF);
        return quickReject;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i) {
        return m30945b().saveLayerAlpha(rectF, i);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float f, float f2, float f3, float f4) {
        return m30945b().clipOutRect(f, f2, f3, f4);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF) {
        AbstractC10379bz0.m10865q(rectF, "rect");
        return m30945b().clipRect(rectF);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, float f, float f2, Paint paint) {
        AbstractC10379bz0.m10865q(bitmap, "bitmap");
        int m30946d = m30946d(bitmap, paint, null);
        Paint paint2 = this.f48503b;
        paint2.setColor(m30946d);
        paint2.setColorFilter(null);
        m30945b().drawRect(f, f2, f + bitmap.getWidth(), f2 + bitmap.getHeight(), paint2);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i, PorterDuff.Mode mode) {
        AbstractC10379bz0.m10865q(mode, C5126m4.a.f35779t);
        m30945b().drawColor(i, mode);
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, float f, float f2, Paint paint) {
        AbstractC10379bz0.m10865q(str, "text");
        AbstractC10379bz0.m10865q(paint, "paint");
        paint.getTextBounds(str, 0, str.length(), this.f48505d);
        m30944a(f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(CharSequence charSequence, int i, int i2, int i3, int i4, float f, float f2, boolean z, Paint paint) {
        AbstractC10379bz0.m10865q(charSequence, "text");
        AbstractC10379bz0.m10865q(paint, "paint");
        paint.getTextBounds(charSequence.toString(), i, i2, this.f48505d);
        m30944a(f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path, Canvas.EdgeType edgeType) {
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(edgeType, "type");
        return m30945b().quickReject(path, edgeType);
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f, float f2, float f3, float f4, int i, int i2) {
        return m30945b().saveLayerAlpha(f, f2, f3, f4, i, i2);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int i, int i2, int i3, int i4) {
        return m30945b().clipOutRect(i, i2, i3, i4);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect) {
        AbstractC10379bz0.m10865q(rect, "rect");
        return m30945b().clipRect(rect);
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float f, float f2, float f3, float f4, float f5, float f6, boolean z, Paint paint) {
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawArc(f, f2, f3, f4, f5, f6, z, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i, BlendMode blendMode) {
        AbstractC10379bz0.m10865q(blendMode, C5126m4.a.f35779t);
        m30945b().drawColor(i, blendMode);
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        AbstractC10379bz0.m10865q(rectF, "outer");
        AbstractC10379bz0.m10865q(fArr, "outerRadii");
        AbstractC10379bz0.m10865q(rectF2, "inner");
        AbstractC10379bz0.m10865q(fArr2, "innerRadii");
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, Paint paint) {
        AbstractC10379bz0.m10865q(fArr, "pts");
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawLines(fArr, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float f, float f2, float f3, float f4, Paint paint) {
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawOval(f, f2, f3, f4, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        AbstractC10379bz0.m10865q(ninePatch, "patch");
        AbstractC10379bz0.m10865q(rectF, "dst");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawPatch(ninePatch, rectF, paint);
        if (paint == null) {
            return;
        }
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, RectF rectF) {
        AbstractC10379bz0.m10865q(picture, "picture");
        AbstractC10379bz0.m10865q(rectF, "dst");
        Paint paint = this.f48503b;
        paint.setColorFilter(null);
        paint.setColor(-16777216);
        m30945b().drawRect(rectF, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, Paint paint) {
        AbstractC10379bz0.m10865q(fArr, "pts");
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawPoints(fArr, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(Rect rect, Paint paint) {
        AbstractC10379bz0.m10865q(rect, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawRect(rect, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float f, float f2, float f3, float f4, float f5, float f6, Paint paint) {
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawRoundRect(f, f2, f3, f4, f5, f6, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path) {
        boolean quickReject;
        AbstractC10379bz0.m10865q(path, "path");
        quickReject = m30945b().quickReject(path);
        return quickReject;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint) {
        BitmapShader m30943c = m30943c(paint);
        int saveLayer = m30945b().saveLayer(rectF, paint);
        if (paint == null) {
            return saveLayer;
        }
        paint.setShader(m30943c);
        return saveLayer;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f, float f2, float f3, float f4, int i) {
        return m30945b().saveLayerAlpha(f, f2, f3, f4, i);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f, float f2, float f3, float f4, Region.Op op) {
        AbstractC10379bz0.m10865q(op, "op");
        return m30945b().clipRect(f, f2, f3, f4, op);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j, BlendMode blendMode) {
        AbstractC10379bz0.m10865q(blendMode, C5126m4.a.f35779t);
        m30945b().drawColor(j, blendMode);
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, int i, int i2, float f, float f2, Paint paint) {
        AbstractC10379bz0.m10865q(str, "text");
        AbstractC10379bz0.m10865q(paint, "paint");
        paint.getTextBounds(str, i, i2, this.f48505d);
        m30944a(f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(MeasuredText measuredText, int i, int i2, int i3, int i4, float f, float f2, boolean z, Paint paint) {
        String measuredText2;
        AbstractC10379bz0.m10865q(measuredText, "text");
        AbstractC10379bz0.m10865q(paint, "paint");
        measuredText2 = measuredText.toString();
        paint.getTextBounds(measuredText2, i, i2, this.f48505d);
        m30944a(f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f, float f2, float f3, float f4, Canvas.EdgeType edgeType) {
        AbstractC10379bz0.m10865q(edgeType, "type");
        return m30945b().quickReject(f, f2, f3, f4, edgeType);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f, float f2, float f3, float f4) {
        return m30945b().clipRect(f, f2, f3, f4);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f, float f2, float f3, float f4) {
        boolean quickReject;
        quickReject = m30945b().quickReject(f, f2, f3, f4);
        return quickReject;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int i, int i2, int i3, int i4) {
        return m30945b().clipRect(i, i2, i3, i4);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        AbstractC10379bz0.m10865q(bitmap, "bitmap");
        AbstractC10379bz0.m10865q(rectF, "dst");
        int m30946d = m30946d(bitmap, paint, rect);
        Paint paint2 = this.f48503b;
        paint2.setColor(m30946d);
        paint2.setColorFilter(null);
        m30945b().drawRect(rectF, paint2);
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, Rect rect) {
        AbstractC10379bz0.m10865q(picture, "picture");
        AbstractC10379bz0.m10865q(rect, "dst");
        Paint paint = this.f48503b;
        paint.setColorFilter(null);
        paint.setColor(-16777216);
        m30945b().drawRect(rect, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float f, float f2, float f3, float f4, Paint paint) {
        AbstractC10379bz0.m10865q(paint, "paint");
        BitmapShader m30943c = m30943c(paint);
        m30945b().drawRect(f, f2, f3, f4, paint);
        paint.setShader(m30943c);
    }

    @Override // android.graphics.Canvas
    public final void drawText(CharSequence charSequence, int i, int i2, float f, float f2, Paint paint) {
        AbstractC10379bz0.m10865q(charSequence, "text");
        AbstractC10379bz0.m10865q(paint, "paint");
        paint.getTextBounds(charSequence.toString(), 0, charSequence.length(), this.f48505d);
        m30944a(f, f2, paint);
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f, float f2, float f3, float f4, Paint paint, int i) {
        BitmapShader m30943c = m30943c(paint);
        int saveLayer = m30945b().saveLayer(f, f2, f3, f4, paint, i);
        if (paint == null) {
            return saveLayer;
        }
        paint.setShader(m30943c);
        return saveLayer;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f, float f2, float f3, float f4, Paint paint) {
        BitmapShader m30943c = m30943c(paint);
        int saveLayer = m30945b().saveLayer(f, f2, f3, f4, paint);
        if (paint == null) {
            return saveLayer;
        }
        paint.setShader(m30943c);
        return saveLayer;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        AbstractC10379bz0.m10865q(bitmap, "bitmap");
        AbstractC10379bz0.m10865q(rect2, "dst");
        int m30946d = m30946d(bitmap, paint, rect);
        Paint paint2 = this.f48503b;
        paint2.setColor(m30946d);
        paint2.setColorFilter(null);
        m30945b().drawRect(rect2, paint2);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        AbstractC10379bz0.m10865q(bitmap, "bitmap");
        AbstractC10379bz0.m10865q(matrix, "matrix");
        int m30946d = m30946d(bitmap, paint, null);
        Paint paint2 = this.f48503b;
        paint2.setColor(m30946d);
        paint2.setColorFilter(null);
        int save = m30945b().save();
        m30945b().setMatrix(matrix);
        m30945b().drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, bitmap.getWidth(), bitmap.getHeight(), paint2);
        m30945b().restoreToCount(save);
    }
}
