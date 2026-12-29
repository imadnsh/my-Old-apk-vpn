package com.applovin.impl;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.sdk.AppLovinMediationProvider;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import org.apache.commons.net.telnet.TelnetCommand;

/* renamed from: com.applovin.impl.k0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2623k0 extends View {

    /* renamed from: w */
    private static final int f24581w = Color.rgb(66, 145, TelnetCommand.NOP);

    /* renamed from: x */
    private static final int f24582x = Color.rgb(66, 145, TelnetCommand.NOP);

    /* renamed from: y */
    private static final int f24583y = Color.rgb(66, 145, TelnetCommand.NOP);

    /* renamed from: a */
    private Paint f24584a;

    /* renamed from: b */
    private Paint f24585b;

    /* renamed from: c */
    protected Paint f24586c;

    /* renamed from: d */
    protected Paint f24587d;

    /* renamed from: e */
    private RectF f24588e;

    /* renamed from: f */
    private float f24589f;

    /* renamed from: g */
    private int f24590g;

    /* renamed from: h */
    private int f24591h;

    /* renamed from: i */
    private int f24592i;

    /* renamed from: j */
    private int f24593j;

    /* renamed from: k */
    private int f24594k;

    /* renamed from: l */
    private float f24595l;

    /* renamed from: m */
    private int f24596m;

    /* renamed from: n */
    private String f24597n;

    /* renamed from: o */
    private String f24598o;

    /* renamed from: p */
    private float f24599p;

    /* renamed from: q */
    private String f24600q;

    /* renamed from: r */
    private float f24601r;

    /* renamed from: s */
    private final float f24602s;

    /* renamed from: t */
    private final float f24603t;

    /* renamed from: u */
    private final float f24604u;

    /* renamed from: v */
    private final int f24605v;

    /* renamed from: com.applovin.impl.k0$a */
    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static float m12774c(Resources resources, float f) {
            return (f * resources.getDisplayMetrics().density) + 0.5f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static float m12775d(Resources resources, float f) {
            return f * resources.getDisplayMetrics().scaledDensity;
        }
    }

    public C2623k0(Context context) {
        this(context, null);
    }

    private float getProgressAngle() {
        return (getProgress() / this.f24593j) * 360.0f;
    }

    /* renamed from: a */
    public void m12770a() {
        this.f24594k = f24581w;
        this.f24590g = f24582x;
        this.f24589f = this.f24603t;
        setMax(100);
        setProgress(0);
        this.f24595l = this.f24602s;
        this.f24596m = 0;
        this.f24599p = this.f24604u;
        this.f24591h = f24583y;
    }

    /* renamed from: b */
    public void m12771b() {
        TextPaint textPaint = new TextPaint();
        this.f24586c = textPaint;
        textPaint.setColor(this.f24590g);
        this.f24586c.setTextSize(this.f24589f);
        this.f24586c.setAntiAlias(true);
        TextPaint textPaint2 = new TextPaint();
        this.f24587d = textPaint2;
        textPaint2.setColor(this.f24591h);
        this.f24587d.setTextSize(this.f24599p);
        this.f24587d.setAntiAlias(true);
        Paint paint = new Paint();
        this.f24584a = paint;
        paint.setColor(this.f24594k);
        this.f24584a.setStyle(Paint.Style.STROKE);
        this.f24584a.setAntiAlias(true);
        this.f24584a.setStrokeWidth(this.f24595l);
        Paint paint2 = new Paint();
        this.f24585b = paint2;
        paint2.setColor(this.f24596m);
        this.f24585b.setAntiAlias(true);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public int getFinishedStrokeColor() {
        return this.f24594k;
    }

    public float getFinishedStrokeWidth() {
        return this.f24595l;
    }

    public int getInnerBackgroundColor() {
        return this.f24596m;
    }

    public String getInnerBottomText() {
        return this.f24600q;
    }

    public int getInnerBottomTextColor() {
        return this.f24591h;
    }

    public float getInnerBottomTextSize() {
        return this.f24599p;
    }

    public int getMax() {
        return this.f24593j;
    }

    public String getPrefixText() {
        return this.f24597n;
    }

    public int getProgress() {
        return this.f24592i;
    }

    public String getSuffixText() {
        return this.f24598o;
    }

    public int getTextColor() {
        return this.f24590g;
    }

    public float getTextSize() {
        return this.f24589f;
    }

    @Override // android.view.View
    public void invalidate() {
        m12771b();
        super.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.f24595l;
        this.f24588e.set(f, f, getWidth() - f, getHeight() - f);
        float width = getWidth();
        float f2 = this.f24595l;
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((width - f2) + f2) / 2.0f, this.f24585b);
        canvas.drawArc(this.f24588e, 270.0f, -getProgressAngle(), false, this.f24584a);
        String str = this.f24597n + this.f24592i + this.f24598o;
        if (!TextUtils.isEmpty(str)) {
            canvas.drawText(str, (getWidth() - this.f24586c.measureText(str)) / 2.0f, (getWidth() - (this.f24586c.ascent() + this.f24586c.descent())) / 2.0f, this.f24586c);
        }
        if (TextUtils.isEmpty(getInnerBottomText())) {
            return;
        }
        this.f24587d.setTextSize(this.f24599p);
        canvas.drawText(getInnerBottomText(), (getWidth() - this.f24587d.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.f24601r) - ((this.f24586c.ascent() + this.f24586c.descent()) / 2.0f), this.f24587d);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(m12769a(i), m12769a(i2));
        this.f24601r = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f24590g = bundle.getInt("text_color");
        this.f24589f = bundle.getFloat("text_size");
        this.f24599p = bundle.getFloat("inner_bottom_text_size");
        this.f24600q = bundle.getString("inner_bottom_text");
        this.f24591h = bundle.getInt("inner_bottom_text_color");
        this.f24594k = bundle.getInt("finished_stroke_color");
        this.f24595l = bundle.getFloat("finished_stroke_width");
        this.f24596m = bundle.getInt("inner_background_color");
        m12771b();
        setMax(bundle.getInt(AppLovinMediationProvider.MAX));
        setProgress(bundle.getInt(ReactProgressBarViewManager.PROP_PROGRESS));
        this.f24597n = bundle.getString("prefix");
        this.f24598o = bundle.getString("suffix");
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        bundle.putFloat("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putString("inner_bottom_text", getInnerBottomText());
        bundle.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt(AppLovinMediationProvider.MAX, getMax());
        bundle.putInt(ReactProgressBarViewManager.PROP_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        return bundle;
    }

    public void setFinishedStrokeColor(int i) {
        this.f24594k = i;
        invalidate();
    }

    public void setFinishedStrokeWidth(float f) {
        this.f24595l = f;
        invalidate();
    }

    public void setInnerBackgroundColor(int i) {
        this.f24596m = i;
        invalidate();
    }

    public void setInnerBottomText(String str) {
        this.f24600q = str;
        invalidate();
    }

    public void setInnerBottomTextColor(int i) {
        this.f24591h = i;
        invalidate();
    }

    public void setInnerBottomTextSize(float f) {
        this.f24599p = f;
        invalidate();
    }

    public void setMax(int i) {
        if (i > 0) {
            this.f24593j = i;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.f24597n = str;
        invalidate();
    }

    public void setProgress(int i) {
        this.f24592i = i;
        if (i > getMax()) {
            this.f24592i %= getMax();
        }
        invalidate();
    }

    public void setSuffixText(String str) {
        this.f24598o = str;
        invalidate();
    }

    public void setTextColor(int i) {
        this.f24590g = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f24589f = f;
        invalidate();
    }

    public C2623k0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C2623k0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24588e = new RectF();
        this.f24592i = 0;
        this.f24597n = "";
        this.f24598o = "";
        this.f24600q = "";
        this.f24603t = a.m12775d(getResources(), 14.0f);
        this.f24605v = (int) a.m12774c(getResources(), 100.0f);
        this.f24602s = a.m12774c(getResources(), 4.0f);
        this.f24604u = a.m12775d(getResources(), 18.0f);
        m12770a();
        m12771b();
    }

    /* renamed from: a */
    private int m12769a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int i2 = this.f24605v;
        return mode == Integer.MIN_VALUE ? Math.min(i2, size) : i2;
    }
}
