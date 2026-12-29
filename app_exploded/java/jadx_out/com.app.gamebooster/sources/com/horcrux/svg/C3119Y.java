package com.horcrux.svg;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC6490eM;
import p000.AbstractC8323vk;
import p000.C12534p92;
import p000.C13807wz1;
import p000.C13893xZ1;
import p000.C13970xz1;
import p000.C8979Gb0;
import p000.C9478Ph0;
import p000.CK1;
import p000.EnumC13023s92;
import p000.S92;

/* renamed from: com.horcrux.svg.Y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3119Y extends C3120Z {

    /* renamed from: q */
    public Path f27477q;

    /* renamed from: r */
    public String f27478r;

    /* renamed from: s */
    public C12534p92 f27479s;

    /* renamed from: t */
    public final ArrayList f27480t;

    /* renamed from: u */
    public final ArrayList f27481u;

    /* renamed from: v */
    public final AssetManager f27482v;

    public C3119Y(S92 s92) {
        super(s92);
        this.f27480t = new ArrayList();
        this.f27481u = new ArrayList();
        this.f27482v = this.mContext.getResources().getAssets();
    }

    @Override // com.horcrux.svg.C3120Z, com.horcrux.svg.VirtualView
    public final void clearCache() {
        this.f27477q = null;
        super.clearCache();
    }

    @Override // com.horcrux.svg.C3120Z, com.horcrux.svg.C3130g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f) {
        if (this.f27478r == null) {
            clip(canvas, paint);
            mo16834i(canvas, paint, f);
            return;
        }
        CK1 ck1 = this.f27483f;
        if (ck1 != null && ck1.f1794a != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            if (setupFillPaint(paint, this.fillOpacity * f)) {
                m16828v(canvas, paint);
            }
            if (setupStrokePaint(paint, f * this.strokeOpacity)) {
                m16828v(canvas, paint);
                return;
            }
            return;
        }
        ArrayList arrayList = this.f27480t;
        int size = arrayList.size();
        if (size > 0) {
            m16827u(paint, m16836m().f11786r);
            for (int i = 0; i < size; i++) {
                String str = (String) arrayList.get(i);
                Matrix matrix = (Matrix) this.f27481u.get(i);
                canvas.save();
                canvas.concat(matrix);
                canvas.drawText(str, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
                canvas.restore();
            }
        }
        m16835k(canvas, paint, f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ad  */
    @Override // com.horcrux.svg.C3120Z, com.horcrux.svg.C3130g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Path getPath(android.graphics.Canvas r79, android.graphics.Paint r80) {
        /*
            Method dump skipped, instructions count: 1890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.horcrux.svg.C3119Y.getPath(android.graphics.Canvas, android.graphics.Paint):android.graphics.Path");
    }

    @Override // com.horcrux.svg.C3130g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final int hitTest(float[] fArr) {
        Region region;
        if (this.f27478r == null) {
            return super.hitTest(fArr);
        }
        if (this.mPath != null && this.mInvertible) {
            float[] fArr2 = new float[2];
            this.mInvMatrix.mapPoints(fArr2, fArr);
            int round = Math.round(fArr2[0]);
            int round2 = Math.round(fArr2[1]);
            initBounds();
            Region region2 = this.mRegion;
            if ((region2 != null && region2.contains(round, round2)) || ((region = this.mStrokeRegion) != null && region.contains(round, round2))) {
                if (getClipPath() == null || this.mClipRegion.contains(round, round2)) {
                    return getId();
                }
                return -1;
            }
        }
        return -1;
    }

    @Override // com.horcrux.svg.C3120Z, com.horcrux.svg.VirtualView, android.view.View
    public final void invalidate() {
        this.f27477q = null;
        super.invalidate();
    }

    @Override // com.horcrux.svg.C3120Z
    /* renamed from: r */
    public final double mo16825r(Paint paint) {
        if (!Double.isNaN(this.f27493p)) {
            return this.f27493p;
        }
        String str = this.f27478r;
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (str == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof C3120Z) {
                    d = ((C3120Z) childAt).mo16825r(paint) + d;
                }
            }
            this.f27493p = d;
            return d;
        }
        if (str.length() == 0) {
            this.f27493p = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        C8979Gb0 c8979Gb0 = m16836m().f11786r;
        m16827u(paint, c8979Gb0);
        m16826t(paint, c8979Gb0);
        double measureText = paint.measureText(str);
        this.f27493p = measureText;
        return measureText;
    }

    /* renamed from: t */
    public final void m16826t(Paint paint, C8979Gb0 c8979Gb0) {
        double d = c8979Gb0.f5121n;
        String str = c8979Gb0.f5114g;
        paint.setLetterSpacing((float) (d / (c8979Gb0.f5108a * this.mScale)));
        if (d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && c8979Gb0.f5116i == 1) {
            paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + str);
        } else {
            paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + str);
        }
        paint.setFontVariationSettings("'wght' " + c8979Gb0.f5113f + c8979Gb0.f5115h);
    }

    /* renamed from: u */
    public final void m16827u(Paint paint, C8979Gb0 c8979Gb0) {
        Typeface typeface;
        EnumC13023s92 enumC13023s92 = c8979Gb0.f5112e;
        String str = c8979Gb0.f5115h;
        int i = 0;
        boolean z = enumC13023s92 == EnumC13023s92.Bold || c8979Gb0.f5113f >= 550;
        boolean z2 = c8979Gb0.f5110c == 2;
        if (z && z2) {
            i = 3;
        } else if (z) {
            i = 1;
        } else if (z2) {
            i = 2;
        }
        int i2 = c8979Gb0.f5113f;
        String str2 = c8979Gb0.f5109b;
        AssetManager assetManager = this.f27482v;
        if (str2 == null || str2.length() <= 0) {
            typeface = null;
        } else {
            String m35203n = AbstractC8323vk.m35203n("fonts/", str2, ".otf");
            String m35203n2 = AbstractC8323vk.m35203n("fonts/", str2, ".ttf");
            Typeface.Builder builder = new Typeface.Builder(assetManager, m35203n);
            builder.setFontVariationSettings("'wght' " + i2 + str);
            builder.setWeight(i2);
            builder.setItalic(z2);
            typeface = builder.build();
            if (typeface == null) {
                Typeface.Builder builder2 = new Typeface.Builder(assetManager, m35203n2);
                builder2.setFontVariationSettings("'wght' " + i2 + str);
                builder2.setWeight(i2);
                builder2.setItalic(z2);
                typeface = builder2.build();
            }
        }
        if (typeface == null) {
            try {
                C13893xZ1 c13893xZ1 = C13893xZ1.f60440d;
                if (c13893xZ1 == null) {
                    c13893xZ1 = new C13893xZ1(C13970xz1.f60856e, 25);
                    C13893xZ1.f60440d = c13893xZ1;
                }
                AbstractC10379bz0.m10865q(str2, "fontFamilyName");
                AbstractC10379bz0.m10865q(assetManager, "assetManager");
                C13970xz1 c13970xz1 = (C13970xz1) c13893xZ1.f60442b;
                c13970xz1.getClass();
                typeface = c13970xz1.m35965a(str2, new C13807wz1(i, -1), assetManager);
            } catch (Exception unused) {
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            typeface = Typeface.create(typeface, i2, z2);
        }
        paint.setLinearText(true);
        paint.setSubpixelText(true);
        paint.setTypeface(typeface);
        paint.setTextSize((float) (c8979Gb0.f5108a * this.mScale));
        paint.setLetterSpacing(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: v */
    public final void m16828v(Canvas canvas, Paint paint) {
        C9478Ph0 m16836m = m16836m();
        mo16830o();
        C8979Gb0 c8979Gb0 = m16836m.f11786r;
        TextPaint textPaint = new TextPaint(paint);
        m16827u(textPaint, c8979Gb0);
        m16826t(textPaint, c8979Gb0);
        double d = m16836m.f11785q;
        int m4582A = AbstractC0804Lz.m4582A(c8979Gb0.f5117j);
        Layout.Alignment alignment = m4582A != 1 ? m4582A != 2 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
        SpannableString spannableString = new SpannableString(this.f27478r);
        StaticLayout build = StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, (int) AbstractC6490eM.m29039F(this.f27483f, canvas.getWidth(), this.mScale, d)).setAlignment(alignment).setLineSpacing(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f).setIncludePad(true).setBreakStrategy(1).setHyphenationFrequency(1).build();
        int lineAscent = build.getLineAscent(0);
        float m5673c = (float) m16836m.m5673c(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        float m5674d = (float) (m16836m.m5674d() + lineAscent);
        mo16837n();
        canvas.save();
        canvas.translate(m5673c, m5674d);
        build.draw(canvas);
        canvas.restore();
    }
}
