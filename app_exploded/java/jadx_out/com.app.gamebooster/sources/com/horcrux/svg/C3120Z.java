package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import p000.C12534p92;
import p000.C9478Ph0;
import p000.CK1;
import p000.EnumC12860r92;

/* renamed from: com.horcrux.svg.Z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3120Z extends C3130g {

    /* renamed from: f */
    public CK1 f27483f;

    /* renamed from: g */
    public CK1 f27484g;

    /* renamed from: h */
    public String f27485h;

    /* renamed from: i */
    public int f27486i;

    /* renamed from: j */
    public EnumC12860r92 f27487j;

    /* renamed from: k */
    public ArrayList f27488k;

    /* renamed from: l */
    public ArrayList f27489l;

    /* renamed from: m */
    public ArrayList f27490m;

    /* renamed from: n */
    public ArrayList f27491n;

    /* renamed from: o */
    public ArrayList f27492o;

    /* renamed from: p */
    public double f27493p;

    public C3120Z(ReactContext reactContext) {
        super(reactContext);
        this.f27483f = null;
        this.f27484g = null;
        this.f27485h = null;
        this.f27486i = 1;
        this.f27493p = Double.NaN;
    }

    @Override // com.horcrux.svg.VirtualView
    public void clearCache() {
        this.f27493p = Double.NaN;
        super.clearCache();
    }

    @Override // com.horcrux.svg.C3130g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float f) {
        m16838p(canvas);
        clip(canvas, paint);
        m16831q(canvas, paint);
        mo16830o();
        mo16834i(canvas, paint, f);
        mo16837n();
    }

    @Override // com.horcrux.svg.C3130g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        m16838p(canvas);
        return m16831q(canvas, paint);
    }

    @Override // com.horcrux.svg.VirtualView, android.view.View
    public void invalidate() {
        if (this.mPath == null) {
            return;
        }
        super.invalidate();
        ViewParent parent = getParent();
        C3120Z c3120z = this;
        while (parent instanceof C3120Z) {
            c3120z = (C3120Z) parent;
            parent = c3120z.getParent();
        }
        c3120z.clearChildCache();
    }

    @Override // com.horcrux.svg.C3130g
    /* renamed from: l */
    public final Path mo16829l(Canvas canvas, Paint paint) {
        return getPath(canvas, paint);
    }

    @Override // com.horcrux.svg.C3130g
    /* renamed from: o */
    public void mo16830o() {
        boolean z = ((this instanceof C12534p92) || (this instanceof C3119Y)) ? false : true;
        C9478Ph0 m16836m = m16836m();
        ReadableMap readableMap = this.f27522a;
        ArrayList arrayList = this.f27488k;
        ArrayList arrayList2 = this.f27489l;
        ArrayList arrayList3 = this.f27491n;
        ArrayList arrayList4 = this.f27492o;
        ArrayList arrayList5 = this.f27490m;
        if (z) {
            m16836m.f11759F = 0;
            m16836m.f11758E = 0;
            m16836m.f11757D = 0;
            m16836m.f11756C = 0;
            m16836m.f11755B = 0;
            m16836m.f11764K = -1;
            m16836m.f11763J = -1;
            m16836m.f11762I = -1;
            m16836m.f11761H = -1;
            m16836m.f11760G = -1;
            m16836m.f11790v = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            m16836m.f11789u = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            m16836m.f11788t = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            m16836m.f11787s = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        m16836m.m5676f(this, readableMap);
        if (arrayList != null && arrayList.size() != 0) {
            m16836m.f11755B++;
            m16836m.f11760G = -1;
            m16836m.f11775g.add(-1);
            CK1[] m5671a = C9478Ph0.m5671a(arrayList);
            m16836m.f11791w = m5671a;
            m16836m.f11770b.add(m5671a);
        }
        if (arrayList2 != null && arrayList2.size() != 0) {
            m16836m.f11756C++;
            m16836m.f11761H = -1;
            m16836m.f11776h.add(-1);
            CK1[] m5671a2 = C9478Ph0.m5671a(arrayList2);
            m16836m.f11792x = m5671a2;
            m16836m.f11771c.add(m5671a2);
        }
        if (arrayList3 != null && arrayList3.size() != 0) {
            m16836m.f11757D++;
            m16836m.f11762I = -1;
            m16836m.f11777i.add(-1);
            CK1[] m5671a3 = C9478Ph0.m5671a(arrayList3);
            m16836m.f11793y = m5671a3;
            m16836m.f11772d.add(m5671a3);
        }
        if (arrayList4 != null && arrayList4.size() != 0) {
            m16836m.f11758E++;
            m16836m.f11763J = -1;
            m16836m.f11778j.add(-1);
            CK1[] m5671a4 = C9478Ph0.m5671a(arrayList4);
            m16836m.f11794z = m5671a4;
            m16836m.f11773e.add(m5671a4);
        }
        if (arrayList5 != null && arrayList5.size() != 0) {
            m16836m.f11759F++;
            m16836m.f11764K = -1;
            m16836m.f11779k.add(-1);
            int size = arrayList5.size();
            double[] dArr = new double[size];
            for (int i = 0; i < size; i++) {
                dArr[i] = ((CK1) arrayList5.get(i)).f1794a;
            }
            m16836m.f11754A = dArr;
            m16836m.f11774f.add(dArr);
        }
        m16836m.m5675e();
    }

    /* renamed from: q */
    public final Path m16831q(Canvas canvas, Paint paint) {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        mo16830o();
        this.mPath = super.getPath(canvas, paint);
        mo16837n();
        return this.mPath;
    }

    /* renamed from: r */
    public double mo16825r(Paint paint) {
        if (!Double.isNaN(this.f27493p)) {
            return this.f27493p;
        }
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof C3120Z) {
                d = ((C3120Z) childAt).mo16825r(paint) + d;
            }
        }
        this.f27493p = d;
        return d;
    }

    /* renamed from: s */
    public void mo16832s(String str) {
        this.f27487j = EnumC12860r92.m33771a(str);
        invalidate();
    }
}
