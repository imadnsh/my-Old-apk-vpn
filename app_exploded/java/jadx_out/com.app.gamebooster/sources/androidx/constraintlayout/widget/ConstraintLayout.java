package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.commons.net.ftp.FTPReply;
import org.xmlpull.v1.XmlPullParserException;
import p000.AbstractC1474WD;
import p000.AbstractC1539XD;
import p000.AbstractC8011rE;
import p000.AbstractC9777Uv1;
import p000.C11197gz2;
import p000.C1603YD;
import p000.C1671ZD;
import p000.C1738aE;
import p000.C6746iE;
import p000.C7662mE;
import p000.C7725nE;
import p000.C8661Ad1;
import p000.C9858Wi0;
import p000.DT1;
import p000.GO0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: p */
    public static DT1 f20783p;

    /* renamed from: a */
    public final SparseArray f20784a;

    /* renamed from: b */
    public final ArrayList f20785b;

    /* renamed from: c */
    public final C7725nE f20786c;

    /* renamed from: d */
    public int f20787d;

    /* renamed from: e */
    public int f20788e;

    /* renamed from: f */
    public int f20789f;

    /* renamed from: g */
    public int f20790g;

    /* renamed from: h */
    public boolean f20791h;

    /* renamed from: i */
    public int f20792i;

    /* renamed from: j */
    public C6746iE f20793j;

    /* renamed from: k */
    public C11197gz2 f20794k;

    /* renamed from: l */
    public int f20795l;

    /* renamed from: m */
    public HashMap f20796m;

    /* renamed from: n */
    public final SparseArray f20797n;

    /* renamed from: o */
    public final C1671ZD f20798o;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20784a = new SparseArray();
        this.f20785b = new ArrayList(4);
        this.f20786c = new C7725nE();
        this.f20787d = 0;
        this.f20788e = 0;
        this.f20789f = Integer.MAX_VALUE;
        this.f20790g = Integer.MAX_VALUE;
        this.f20791h = true;
        this.f20792i = FTPReply.PATHNAME_CREATED;
        this.f20793j = null;
        this.f20794k = null;
        this.f20795l = -1;
        this.f20796m = new HashMap();
        this.f20797n = new SparseArray();
        this.f20798o = new C1671ZD(this, this);
        m9552f(attributeSet, 0);
    }

    /* renamed from: a */
    public static C1603YD m9550a() {
        C1603YD c1603yd = new C1603YD(-2, -2);
        c1603yd.f18376a = -1;
        c1603yd.f18378b = -1;
        c1603yd.f18380c = -1.0f;
        c1603yd.f18382d = true;
        c1603yd.f18384e = -1;
        c1603yd.f18386f = -1;
        c1603yd.f18388g = -1;
        c1603yd.f18390h = -1;
        c1603yd.f18392i = -1;
        c1603yd.f18394j = -1;
        c1603yd.f18396k = -1;
        c1603yd.f18398l = -1;
        c1603yd.f18400m = -1;
        c1603yd.f18402n = -1;
        c1603yd.f18404o = -1;
        c1603yd.f18406p = -1;
        c1603yd.f18408q = 0;
        c1603yd.f18409r = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1603yd.f18410s = -1;
        c1603yd.f18411t = -1;
        c1603yd.f18412u = -1;
        c1603yd.f18413v = -1;
        c1603yd.f18414w = Integer.MIN_VALUE;
        c1603yd.f18415x = Integer.MIN_VALUE;
        c1603yd.f18416y = Integer.MIN_VALUE;
        c1603yd.f18417z = Integer.MIN_VALUE;
        c1603yd.f18350A = Integer.MIN_VALUE;
        c1603yd.f18351B = Integer.MIN_VALUE;
        c1603yd.f18352C = Integer.MIN_VALUE;
        c1603yd.f18353D = 0;
        c1603yd.f18354E = 0.5f;
        c1603yd.f18355F = 0.5f;
        c1603yd.f18356G = null;
        c1603yd.f18357H = -1.0f;
        c1603yd.f18358I = -1.0f;
        c1603yd.f18359J = 0;
        c1603yd.f18360K = 0;
        c1603yd.f18361L = 0;
        c1603yd.f18362M = 0;
        c1603yd.f18363N = 0;
        c1603yd.f18364O = 0;
        c1603yd.f18365P = 0;
        c1603yd.f18366Q = 0;
        c1603yd.f18367R = 1.0f;
        c1603yd.f18368S = 1.0f;
        c1603yd.f18369T = -1;
        c1603yd.f18370U = -1;
        c1603yd.f18371V = -1;
        c1603yd.f18372W = false;
        c1603yd.f18373X = false;
        c1603yd.f18374Y = null;
        c1603yd.f18375Z = 0;
        c1603yd.f18377a0 = true;
        c1603yd.f18379b0 = true;
        c1603yd.f18381c0 = false;
        c1603yd.f18383d0 = false;
        c1603yd.f18385e0 = false;
        c1603yd.f18387f0 = -1;
        c1603yd.f18389g0 = -1;
        c1603yd.f18391h0 = -1;
        c1603yd.f18393i0 = -1;
        c1603yd.f18395j0 = Integer.MIN_VALUE;
        c1603yd.f18397k0 = Integer.MIN_VALUE;
        c1603yd.f18399l0 = 0.5f;
        c1603yd.f18407p0 = new C7662mE();
        return c1603yd;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    public static DT1 getSharedValues() {
        if (f20783p == null) {
            DT1 dt1 = new DT1();
            new SparseIntArray();
            new HashMap();
            f20783p = dt1;
        }
        return f20783p;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1603YD;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f20785b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((AbstractC1474WD) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i3 = (int) ((parseInt / 1080.0f) * width);
                        int i4 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i3;
                        float f2 = i4;
                        float f3 = i3 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float parseInt4 = i4 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, parseInt4, paint);
                        canvas.drawLine(f3, parseInt4, f, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f3, f2, paint);
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public final C7662mE m9551e(View view) {
        if (view == this) {
            return this.f20786c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C1603YD) {
            return ((C1603YD) view.getLayoutParams()).f18407p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C1603YD) {
            return ((C1603YD) view.getLayoutParams()).f18407p0;
        }
        return null;
    }

    /* renamed from: f */
    public final void m9552f(AttributeSet attributeSet, int i) {
        C7725nE c7725nE = this.f20786c;
        c7725nE.f52247f0 = this;
        C1671ZD c1671zd = this.f20798o;
        c7725nE.f53065u0 = c1671zd;
        c7725nE.f53063s0.f49998f = c1671zd;
        this.f20784a.put(getId(), this);
        this.f20793j = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC9777Uv1.f15860b, i, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.f20787d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f20787d);
                } else if (index == 17) {
                    this.f20788e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f20788e);
                } else if (index == 14) {
                    this.f20789f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f20789f);
                } else if (index == 15) {
                    this.f20790g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f20790g);
                } else if (index == 113) {
                    this.f20792i = obtainStyledAttributes.getInt(index, this.f20792i);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m9553j(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f20794k = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C6746iE c6746iE = new C6746iE();
                        this.f20793j = c6746iE;
                        c6746iE.m30265e(resourceId2, getContext());
                    } catch (Resources.NotFoundException unused2) {
                        this.f20793j = null;
                    }
                    this.f20795l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        c7725nE.f53052D0 = this.f20792i;
        GO0.f4930q = c7725nE.m32657W(512);
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f20791h = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m9550a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C1603YD c1603yd = new C1603YD(context, attributeSet);
        c1603yd.f18376a = -1;
        c1603yd.f18378b = -1;
        c1603yd.f18380c = -1.0f;
        c1603yd.f18382d = true;
        c1603yd.f18384e = -1;
        c1603yd.f18386f = -1;
        c1603yd.f18388g = -1;
        c1603yd.f18390h = -1;
        c1603yd.f18392i = -1;
        c1603yd.f18394j = -1;
        c1603yd.f18396k = -1;
        c1603yd.f18398l = -1;
        c1603yd.f18400m = -1;
        c1603yd.f18402n = -1;
        c1603yd.f18404o = -1;
        c1603yd.f18406p = -1;
        c1603yd.f18408q = 0;
        c1603yd.f18409r = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1603yd.f18410s = -1;
        c1603yd.f18411t = -1;
        c1603yd.f18412u = -1;
        c1603yd.f18413v = -1;
        c1603yd.f18414w = Integer.MIN_VALUE;
        c1603yd.f18415x = Integer.MIN_VALUE;
        c1603yd.f18416y = Integer.MIN_VALUE;
        c1603yd.f18417z = Integer.MIN_VALUE;
        c1603yd.f18350A = Integer.MIN_VALUE;
        c1603yd.f18351B = Integer.MIN_VALUE;
        c1603yd.f18352C = Integer.MIN_VALUE;
        c1603yd.f18353D = 0;
        c1603yd.f18354E = 0.5f;
        c1603yd.f18355F = 0.5f;
        c1603yd.f18356G = null;
        c1603yd.f18357H = -1.0f;
        c1603yd.f18358I = -1.0f;
        c1603yd.f18359J = 0;
        c1603yd.f18360K = 0;
        c1603yd.f18361L = 0;
        c1603yd.f18362M = 0;
        c1603yd.f18363N = 0;
        c1603yd.f18364O = 0;
        c1603yd.f18365P = 0;
        c1603yd.f18366Q = 0;
        c1603yd.f18367R = 1.0f;
        c1603yd.f18368S = 1.0f;
        c1603yd.f18369T = -1;
        c1603yd.f18370U = -1;
        c1603yd.f18371V = -1;
        c1603yd.f18372W = false;
        c1603yd.f18373X = false;
        c1603yd.f18374Y = null;
        c1603yd.f18375Z = 0;
        c1603yd.f18377a0 = true;
        c1603yd.f18379b0 = true;
        c1603yd.f18381c0 = false;
        c1603yd.f18383d0 = false;
        c1603yd.f18385e0 = false;
        c1603yd.f18387f0 = -1;
        c1603yd.f18389g0 = -1;
        c1603yd.f18391h0 = -1;
        c1603yd.f18393i0 = -1;
        c1603yd.f18395j0 = Integer.MIN_VALUE;
        c1603yd.f18397k0 = Integer.MIN_VALUE;
        c1603yd.f18399l0 = 0.5f;
        c1603yd.f18407p0 = new C7662mE();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9777Uv1.f15860b);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            int i2 = AbstractC1539XD.f17530a.get(index);
            switch (i2) {
                case 1:
                    c1603yd.f18371V = obtainStyledAttributes.getInt(index, c1603yd.f18371V);
                    break;
                case 2:
                    int resourceId = obtainStyledAttributes.getResourceId(index, c1603yd.f18406p);
                    c1603yd.f18406p = resourceId;
                    if (resourceId == -1) {
                        c1603yd.f18406p = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    c1603yd.f18408q = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18408q);
                    break;
                case 4:
                    float f = obtainStyledAttributes.getFloat(index, c1603yd.f18409r) % 360.0f;
                    c1603yd.f18409r = f;
                    if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        c1603yd.f18409r = (360.0f - f) % 360.0f;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    c1603yd.f18376a = obtainStyledAttributes.getDimensionPixelOffset(index, c1603yd.f18376a);
                    break;
                case 6:
                    c1603yd.f18378b = obtainStyledAttributes.getDimensionPixelOffset(index, c1603yd.f18378b);
                    break;
                case 7:
                    c1603yd.f18380c = obtainStyledAttributes.getFloat(index, c1603yd.f18380c);
                    break;
                case 8:
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, c1603yd.f18384e);
                    c1603yd.f18384e = resourceId2;
                    if (resourceId2 == -1) {
                        c1603yd.f18384e = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, c1603yd.f18386f);
                    c1603yd.f18386f = resourceId3;
                    if (resourceId3 == -1) {
                        c1603yd.f18386f = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, c1603yd.f18388g);
                    c1603yd.f18388g = resourceId4;
                    if (resourceId4 == -1) {
                        c1603yd.f18388g = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, c1603yd.f18390h);
                    c1603yd.f18390h = resourceId5;
                    if (resourceId5 == -1) {
                        c1603yd.f18390h = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, c1603yd.f18392i);
                    c1603yd.f18392i = resourceId6;
                    if (resourceId6 == -1) {
                        c1603yd.f18392i = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, c1603yd.f18394j);
                    c1603yd.f18394j = resourceId7;
                    if (resourceId7 == -1) {
                        c1603yd.f18394j = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, c1603yd.f18396k);
                    c1603yd.f18396k = resourceId8;
                    if (resourceId8 == -1) {
                        c1603yd.f18396k = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, c1603yd.f18398l);
                    c1603yd.f18398l = resourceId9;
                    if (resourceId9 == -1) {
                        c1603yd.f18398l = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, c1603yd.f18400m);
                    c1603yd.f18400m = resourceId10;
                    if (resourceId10 == -1) {
                        c1603yd.f18400m = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, c1603yd.f18410s);
                    c1603yd.f18410s = resourceId11;
                    if (resourceId11 == -1) {
                        c1603yd.f18410s = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, c1603yd.f18411t);
                    c1603yd.f18411t = resourceId12;
                    if (resourceId12 == -1) {
                        c1603yd.f18411t = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 19:
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, c1603yd.f18412u);
                    c1603yd.f18412u = resourceId13;
                    if (resourceId13 == -1) {
                        c1603yd.f18412u = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 20:
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, c1603yd.f18413v);
                    c1603yd.f18413v = resourceId14;
                    if (resourceId14 == -1) {
                        c1603yd.f18413v = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 21:
                    c1603yd.f18414w = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18414w);
                    break;
                case 22:
                    c1603yd.f18415x = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18415x);
                    break;
                case 23:
                    c1603yd.f18416y = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18416y);
                    break;
                case 24:
                    c1603yd.f18417z = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18417z);
                    break;
                case 25:
                    c1603yd.f18350A = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18350A);
                    break;
                case 26:
                    c1603yd.f18351B = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18351B);
                    break;
                case 27:
                    c1603yd.f18372W = obtainStyledAttributes.getBoolean(index, c1603yd.f18372W);
                    break;
                case 28:
                    c1603yd.f18373X = obtainStyledAttributes.getBoolean(index, c1603yd.f18373X);
                    break;
                case 29:
                    c1603yd.f18354E = obtainStyledAttributes.getFloat(index, c1603yd.f18354E);
                    break;
                case 30:
                    c1603yd.f18355F = obtainStyledAttributes.getFloat(index, c1603yd.f18355F);
                    break;
                case 31:
                    int i3 = obtainStyledAttributes.getInt(index, 0);
                    c1603yd.f18361L = i3;
                    if (i3 == 1) {
                        AbstractC6925S.m30751h("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 32:
                    int i4 = obtainStyledAttributes.getInt(index, 0);
                    c1603yd.f18362M = i4;
                    if (i4 == 1) {
                        AbstractC6925S.m30751h("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 33:
                    try {
                        c1603yd.f18363N = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18363N);
                        break;
                    } catch (Exception unused) {
                        if (obtainStyledAttributes.getInt(index, c1603yd.f18363N) == -2) {
                            c1603yd.f18363N = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 34:
                    try {
                        c1603yd.f18365P = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18365P);
                        break;
                    } catch (Exception unused2) {
                        if (obtainStyledAttributes.getInt(index, c1603yd.f18365P) == -2) {
                            c1603yd.f18365P = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 35:
                    c1603yd.f18367R = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, obtainStyledAttributes.getFloat(index, c1603yd.f18367R));
                    c1603yd.f18361L = 2;
                    break;
                case 36:
                    try {
                        c1603yd.f18364O = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18364O);
                        break;
                    } catch (Exception unused3) {
                        if (obtainStyledAttributes.getInt(index, c1603yd.f18364O) == -2) {
                            c1603yd.f18364O = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 37:
                    try {
                        c1603yd.f18366Q = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18366Q);
                        break;
                    } catch (Exception unused4) {
                        if (obtainStyledAttributes.getInt(index, c1603yd.f18366Q) == -2) {
                            c1603yd.f18366Q = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 38:
                    c1603yd.f18368S = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, obtainStyledAttributes.getFloat(index, c1603yd.f18368S));
                    c1603yd.f18362M = 2;
                    break;
                default:
                    switch (i2) {
                        case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                            C6746iE.m30262h(c1603yd, obtainStyledAttributes.getString(index));
                            break;
                        case SDK_INIT_API_VALUE:
                            c1603yd.f18357H = obtainStyledAttributes.getFloat(index, c1603yd.f18357H);
                            break;
                        case AD_START_EVENT_VALUE:
                            c1603yd.f18358I = obtainStyledAttributes.getFloat(index, c1603yd.f18358I);
                            break;
                        case AD_CLICK_EVENT_VALUE:
                            c1603yd.f18359J = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                            c1603yd.f18360K = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                            c1603yd.f18369T = obtainStyledAttributes.getDimensionPixelOffset(index, c1603yd.f18369T);
                            break;
                        case 50:
                            c1603yd.f18370U = obtainStyledAttributes.getDimensionPixelOffset(index, c1603yd.f18370U);
                            break;
                        case AD_REWARD_USER_VALUE:
                            c1603yd.f18374Y = obtainStyledAttributes.getString(index);
                            break;
                        case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                            int resourceId15 = obtainStyledAttributes.getResourceId(index, c1603yd.f18402n);
                            c1603yd.f18402n = resourceId15;
                            if (resourceId15 == -1) {
                                c1603yd.f18402n = obtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                            int resourceId16 = obtainStyledAttributes.getResourceId(index, c1603yd.f18404o);
                            c1603yd.f18404o = resourceId16;
                            if (resourceId16 == -1) {
                                c1603yd.f18404o = obtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                            c1603yd.f18353D = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18353D);
                            break;
                        case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                            c1603yd.f18352C = obtainStyledAttributes.getDimensionPixelSize(index, c1603yd.f18352C);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    C6746iE.m30261g(c1603yd, obtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    C6746iE.m30261g(c1603yd, obtainStyledAttributes, index, 1);
                                    break;
                                case BLACK_SCREEN_IS_DETECTED_VALUE:
                                    c1603yd.f18375Z = obtainStyledAttributes.getInt(index, c1603yd.f18375Z);
                                    break;
                                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                                    c1603yd.f18382d = obtainStyledAttributes.getBoolean(index, c1603yd.f18382d);
                                    break;
                            }
                    }
            }
        }
        obtainStyledAttributes.recycle();
        c1603yd.m8479a();
        return c1603yd;
    }

    public int getMaxHeight() {
        return this.f20790g;
    }

    public int getMaxWidth() {
        return this.f20789f;
    }

    public int getMinHeight() {
        return this.f20788e;
    }

    public int getMinWidth() {
        return this.f20787d;
    }

    public int getOptimizationLevel() {
        return this.f20786c.f53052D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        C7725nE c7725nE = this.f20786c;
        if (c7725nE.f52254j == null) {
            int id2 = getId();
            if (id2 != -1) {
                c7725nE.f52254j = getContext().getResources().getResourceEntryName(id2);
            } else {
                c7725nE.f52254j = "parent";
            }
        }
        if (c7725nE.f52251h0 == null) {
            c7725nE.f52251h0 = c7725nE.f52254j;
            Log.v("ConstraintLayout", " setDebugName " + c7725nE.f52251h0);
        }
        Iterator it = c7725nE.f53061q0.iterator();
        while (it.hasNext()) {
            C7662mE c7662mE = (C7662mE) it.next();
            View view = c7662mE.f52247f0;
            if (view != null) {
                if (c7662mE.f52254j == null && (id = view.getId()) != -1) {
                    c7662mE.f52254j = getContext().getResources().getResourceEntryName(id);
                }
                if (c7662mE.f52251h0 == null) {
                    c7662mE.f52251h0 = c7662mE.f52254j;
                    Log.v("ConstraintLayout", " setDebugName " + c7662mE.f52251h0);
                }
            }
        }
        c7725nE.mo32430n(sb);
        return sb.toString();
    }

    /* renamed from: j */
    public final void m9553j(int i) {
        int eventType;
        C8661Ad1 c8661Ad1;
        Context context = getContext();
        C11197gz2 c11197gz2 = new C11197gz2(9, (char) 0);
        c11197gz2.f45979b = new SparseArray();
        c11197gz2.f45980c = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            eventType = xml.getEventType();
            c8661Ad1 = null;
        } catch (IOException e) {
            AbstractC6925S.m30752i("ConstraintLayoutStates", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            AbstractC6925S.m30752i("ConstraintLayoutStates", "Error parsing resource: " + i, e2);
        }
        while (true) {
            char c = 1;
            if (eventType == 1) {
                this.f20794k = c11197gz2;
                return;
            }
            if (eventType == 2) {
                String name = xml.getName();
                switch (name.hashCode()) {
                    case -1349929691:
                        if (name.equals("ConstraintSet")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 80204913:
                        if (name.equals("State")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1382829617:
                        if (name.equals("StateSet")) {
                            break;
                        }
                        c = 65535;
                        break;
                    case 1657696882:
                        if (name.equals("layoutDescription")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1901439077:
                        if (name.equals("Variant")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c == 2) {
                    C8661Ad1 c8661Ad12 = new C8661Ad1(context, xml);
                    ((SparseArray) c11197gz2.f45979b).put(c8661Ad12.f373a, c8661Ad12);
                    c8661Ad1 = c8661Ad12;
                } else if (c == 3) {
                    C1738aE c1738aE = new C1738aE(context, xml);
                    if (c8661Ad1 != null) {
                        ((ArrayList) c8661Ad1.f375c).add(c1738aE);
                    }
                } else if (c == 4) {
                    c11197gz2.m29969r(context, xml);
                }
            }
            eventType = xml.next();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x034f  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9554k(p000.C7725nE r28, int r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 1759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.m9554k(nE, int, int, int):void");
    }

    /* renamed from: l */
    public final void m9555l(C7662mE c7662mE, C1603YD c1603yd, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.f20784a.get(i);
        C7662mE c7662mE2 = (C7662mE) sparseArray.get(i);
        if (c7662mE2 == null || view == null || !(view.getLayoutParams() instanceof C1603YD)) {
            return;
        }
        c1603yd.f18381c0 = true;
        if (i2 == 6) {
            C1603YD c1603yd2 = (C1603YD) view.getLayoutParams();
            c1603yd2.f18381c0 = true;
            c1603yd2.f18407p0.f52214E = true;
        }
        c7662mE.mo8000i(6).m6270b(c7662mE2.mo8000i(i2), c1603yd.f18353D, c1603yd.f18352C, true);
        c7662mE.f52214E = true;
        c7662mE.mo8000i(3).m6278j();
        c7662mE.mo8000i(5).m6278j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            C1603YD c1603yd = (C1603YD) childAt.getLayoutParams();
            C7662mE c7662mE = c1603yd.f18407p0;
            if (childAt.getVisibility() != 8 || c1603yd.f18383d0 || c1603yd.f18385e0 || isInEditMode) {
                int m32432r = c7662mE.m32432r();
                int m32433s = c7662mE.m32433s();
                childAt.layout(m32432r, m32433s, c7662mE.m32431q() + m32432r, c7662mE.m32427k() + m32433s);
            }
        }
        ArrayList arrayList = this.f20785b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((AbstractC1474WD) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:280:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0357  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r35, int r36) {
        /*
            Method dump skipped, instructions count: 1571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        C7662mE m9551e = m9551e(view);
        if ((view instanceof Guideline) && !(m9551e instanceof C9858Wi0)) {
            C1603YD c1603yd = (C1603YD) view.getLayoutParams();
            C9858Wi0 c9858Wi0 = new C9858Wi0();
            c1603yd.f18407p0 = c9858Wi0;
            c1603yd.f18383d0 = true;
            c9858Wi0.m7997S(c1603yd.f18371V);
        }
        if (view instanceof AbstractC1474WD) {
            AbstractC1474WD abstractC1474WD = (AbstractC1474WD) view;
            abstractC1474WD.m7878i();
            ((C1603YD) view.getLayoutParams()).f18385e0 = true;
            ArrayList arrayList = this.f20785b;
            if (!arrayList.contains(abstractC1474WD)) {
                arrayList.add(abstractC1474WD);
            }
        }
        this.f20784a.put(view.getId(), view);
        this.f20791h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f20784a.remove(view.getId());
        C7662mE m9551e = m9551e(view);
        this.f20786c.f53061q0.remove(m9551e);
        m9551e.mo32408C();
        this.f20785b.remove(view);
        this.f20791h = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f20791h = true;
        super.requestLayout();
    }

    public void setConstraintSet(C6746iE c6746iE) {
        this.f20793j = c6746iE;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.f20784a;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.f20790g) {
            return;
        }
        this.f20790g = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f20789f) {
            return;
        }
        this.f20789f = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f20788e) {
            return;
        }
        this.f20788e = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.f20787d) {
            return;
        }
        this.f20787d = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC8011rE abstractC8011rE) {
        C11197gz2 c11197gz2 = this.f20794k;
        if (c11197gz2 != null) {
            c11197gz2.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.f20792i = i;
        C7725nE c7725nE = this.f20786c;
        c7725nE.f53052D0 = i;
        GO0.f4930q = c7725nE.m32657W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f20784a = new SparseArray();
        this.f20785b = new ArrayList(4);
        this.f20786c = new C7725nE();
        this.f20787d = 0;
        this.f20788e = 0;
        this.f20789f = Integer.MAX_VALUE;
        this.f20790g = Integer.MAX_VALUE;
        this.f20791h = true;
        this.f20792i = FTPReply.PATHNAME_CREATED;
        this.f20793j = null;
        this.f20794k = null;
        this.f20795l = -1;
        this.f20796m = new HashMap();
        this.f20797n = new SparseArray();
        this.f20798o = new C1671ZD(this, this);
        m9552f(attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C1603YD c1603yd = new C1603YD(layoutParams);
        c1603yd.f18376a = -1;
        c1603yd.f18378b = -1;
        c1603yd.f18380c = -1.0f;
        c1603yd.f18382d = true;
        c1603yd.f18384e = -1;
        c1603yd.f18386f = -1;
        c1603yd.f18388g = -1;
        c1603yd.f18390h = -1;
        c1603yd.f18392i = -1;
        c1603yd.f18394j = -1;
        c1603yd.f18396k = -1;
        c1603yd.f18398l = -1;
        c1603yd.f18400m = -1;
        c1603yd.f18402n = -1;
        c1603yd.f18404o = -1;
        c1603yd.f18406p = -1;
        c1603yd.f18408q = 0;
        c1603yd.f18409r = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1603yd.f18410s = -1;
        c1603yd.f18411t = -1;
        c1603yd.f18412u = -1;
        c1603yd.f18413v = -1;
        c1603yd.f18414w = Integer.MIN_VALUE;
        c1603yd.f18415x = Integer.MIN_VALUE;
        c1603yd.f18416y = Integer.MIN_VALUE;
        c1603yd.f18417z = Integer.MIN_VALUE;
        c1603yd.f18350A = Integer.MIN_VALUE;
        c1603yd.f18351B = Integer.MIN_VALUE;
        c1603yd.f18352C = Integer.MIN_VALUE;
        c1603yd.f18353D = 0;
        c1603yd.f18354E = 0.5f;
        c1603yd.f18355F = 0.5f;
        c1603yd.f18356G = null;
        c1603yd.f18357H = -1.0f;
        c1603yd.f18358I = -1.0f;
        c1603yd.f18359J = 0;
        c1603yd.f18360K = 0;
        c1603yd.f18361L = 0;
        c1603yd.f18362M = 0;
        c1603yd.f18363N = 0;
        c1603yd.f18364O = 0;
        c1603yd.f18365P = 0;
        c1603yd.f18366Q = 0;
        c1603yd.f18367R = 1.0f;
        c1603yd.f18368S = 1.0f;
        c1603yd.f18369T = -1;
        c1603yd.f18370U = -1;
        c1603yd.f18371V = -1;
        c1603yd.f18372W = false;
        c1603yd.f18373X = false;
        c1603yd.f18374Y = null;
        c1603yd.f18375Z = 0;
        c1603yd.f18377a0 = true;
        c1603yd.f18379b0 = true;
        c1603yd.f18381c0 = false;
        c1603yd.f18383d0 = false;
        c1603yd.f18385e0 = false;
        c1603yd.f18387f0 = -1;
        c1603yd.f18389g0 = -1;
        c1603yd.f18391h0 = -1;
        c1603yd.f18393i0 = -1;
        c1603yd.f18395j0 = Integer.MIN_VALUE;
        c1603yd.f18397k0 = Integer.MIN_VALUE;
        c1603yd.f18399l0 = 0.5f;
        c1603yd.f18407p0 = new C7662mE();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) c1603yd).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) c1603yd).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) c1603yd).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) c1603yd).bottomMargin = marginLayoutParams.bottomMargin;
            c1603yd.setMarginStart(marginLayoutParams.getMarginStart());
            c1603yd.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof C1603YD)) {
            return c1603yd;
        }
        C1603YD c1603yd2 = (C1603YD) layoutParams;
        c1603yd.f18376a = c1603yd2.f18376a;
        c1603yd.f18378b = c1603yd2.f18378b;
        c1603yd.f18380c = c1603yd2.f18380c;
        c1603yd.f18382d = c1603yd2.f18382d;
        c1603yd.f18384e = c1603yd2.f18384e;
        c1603yd.f18386f = c1603yd2.f18386f;
        c1603yd.f18388g = c1603yd2.f18388g;
        c1603yd.f18390h = c1603yd2.f18390h;
        c1603yd.f18392i = c1603yd2.f18392i;
        c1603yd.f18394j = c1603yd2.f18394j;
        c1603yd.f18396k = c1603yd2.f18396k;
        c1603yd.f18398l = c1603yd2.f18398l;
        c1603yd.f18400m = c1603yd2.f18400m;
        c1603yd.f18402n = c1603yd2.f18402n;
        c1603yd.f18404o = c1603yd2.f18404o;
        c1603yd.f18406p = c1603yd2.f18406p;
        c1603yd.f18408q = c1603yd2.f18408q;
        c1603yd.f18409r = c1603yd2.f18409r;
        c1603yd.f18410s = c1603yd2.f18410s;
        c1603yd.f18411t = c1603yd2.f18411t;
        c1603yd.f18412u = c1603yd2.f18412u;
        c1603yd.f18413v = c1603yd2.f18413v;
        c1603yd.f18414w = c1603yd2.f18414w;
        c1603yd.f18415x = c1603yd2.f18415x;
        c1603yd.f18416y = c1603yd2.f18416y;
        c1603yd.f18417z = c1603yd2.f18417z;
        c1603yd.f18350A = c1603yd2.f18350A;
        c1603yd.f18351B = c1603yd2.f18351B;
        c1603yd.f18352C = c1603yd2.f18352C;
        c1603yd.f18353D = c1603yd2.f18353D;
        c1603yd.f18354E = c1603yd2.f18354E;
        c1603yd.f18355F = c1603yd2.f18355F;
        c1603yd.f18356G = c1603yd2.f18356G;
        c1603yd.f18357H = c1603yd2.f18357H;
        c1603yd.f18358I = c1603yd2.f18358I;
        c1603yd.f18359J = c1603yd2.f18359J;
        c1603yd.f18360K = c1603yd2.f18360K;
        c1603yd.f18372W = c1603yd2.f18372W;
        c1603yd.f18373X = c1603yd2.f18373X;
        c1603yd.f18361L = c1603yd2.f18361L;
        c1603yd.f18362M = c1603yd2.f18362M;
        c1603yd.f18363N = c1603yd2.f18363N;
        c1603yd.f18365P = c1603yd2.f18365P;
        c1603yd.f18364O = c1603yd2.f18364O;
        c1603yd.f18366Q = c1603yd2.f18366Q;
        c1603yd.f18367R = c1603yd2.f18367R;
        c1603yd.f18368S = c1603yd2.f18368S;
        c1603yd.f18369T = c1603yd2.f18369T;
        c1603yd.f18370U = c1603yd2.f18370U;
        c1603yd.f18371V = c1603yd2.f18371V;
        c1603yd.f18377a0 = c1603yd2.f18377a0;
        c1603yd.f18379b0 = c1603yd2.f18379b0;
        c1603yd.f18381c0 = c1603yd2.f18381c0;
        c1603yd.f18383d0 = c1603yd2.f18383d0;
        c1603yd.f18387f0 = c1603yd2.f18387f0;
        c1603yd.f18389g0 = c1603yd2.f18389g0;
        c1603yd.f18391h0 = c1603yd2.f18391h0;
        c1603yd.f18393i0 = c1603yd2.f18393i0;
        c1603yd.f18395j0 = c1603yd2.f18395j0;
        c1603yd.f18397k0 = c1603yd2.f18397k0;
        c1603yd.f18399l0 = c1603yd2.f18399l0;
        c1603yd.f18374Y = c1603yd2.f18374Y;
        c1603yd.f18375Z = c1603yd2.f18375Z;
        c1603yd.f18407p0 = c1603yd2.f18407p0;
        return c1603yd;
    }
}
