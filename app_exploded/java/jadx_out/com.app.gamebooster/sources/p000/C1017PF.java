package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: PF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1017PF extends ViewGroup.MarginLayoutParams {

    /* renamed from: a */
    public AbstractC0822MF f11431a;

    /* renamed from: b */
    public boolean f11432b;

    /* renamed from: c */
    public final int f11433c;

    /* renamed from: d */
    public final int f11434d;

    /* renamed from: e */
    public final int f11435e;

    /* renamed from: f */
    public final int f11436f;

    /* renamed from: g */
    public final int f11437g;

    /* renamed from: h */
    public int f11438h;

    /* renamed from: i */
    public int f11439i;

    /* renamed from: j */
    public int f11440j;

    /* renamed from: k */
    public View f11441k;

    /* renamed from: l */
    public View f11442l;

    /* renamed from: m */
    public boolean f11443m;

    /* renamed from: n */
    public boolean f11444n;

    /* renamed from: o */
    public boolean f11445o;

    /* renamed from: p */
    public final Rect f11446p;

    public C1017PF(int i, int i2) {
        super(i, i2);
        this.f11432b = false;
        this.f11433c = 0;
        this.f11434d = 0;
        this.f11435e = -1;
        this.f11436f = -1;
        this.f11437g = 0;
        this.f11438h = 0;
        this.f11446p = new Rect();
    }

    /* renamed from: a */
    public final boolean m5562a(int i) {
        if (i == 0) {
            return this.f11443m;
        }
        if (i != 1) {
            return false;
        }
        return this.f11444n;
    }

    /* renamed from: b */
    public final void m5563b(AbstractC0822MF abstractC0822MF) {
        AbstractC0822MF abstractC0822MF2 = this.f11431a;
        if (abstractC0822MF2 != abstractC0822MF) {
            if (abstractC0822MF2 != null) {
                abstractC0822MF2.mo4689f();
            }
            this.f11431a = abstractC0822MF;
            this.f11432b = true;
            if (abstractC0822MF != null) {
                abstractC0822MF.mo4686c(this);
            }
        }
    }

    public C1017PF(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC0822MF abstractC0822MF;
        this.f11432b = false;
        this.f11433c = 0;
        this.f11434d = 0;
        this.f11435e = -1;
        this.f11436f = -1;
        this.f11437g = 0;
        this.f11438h = 0;
        this.f11446p = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9831Vv1.f16580b);
        this.f11433c = obtainStyledAttributes.getInteger(0, 0);
        this.f11436f = obtainStyledAttributes.getResourceId(1, -1);
        this.f11434d = obtainStyledAttributes.getInteger(2, 0);
        this.f11435e = obtainStyledAttributes.getInteger(6, -1);
        this.f11437g = obtainStyledAttributes.getInt(5, 0);
        this.f11438h = obtainStyledAttributes.getInt(4, 0);
        boolean hasValue = obtainStyledAttributes.hasValue(3);
        this.f11432b = hasValue;
        if (hasValue) {
            String string = obtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f20800s;
            if (TextUtils.isEmpty(string)) {
                abstractC0822MF = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f20800s;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + FilenameUtils.EXTENSION_SEPARATOR + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f20802u;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f20801t);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    abstractC0822MF = (AbstractC0822MF) constructor.newInstance(context, attributeSet);
                } catch (Exception e) {
                    throw new RuntimeException(AbstractC8323vk.m35202m("Could not inflate Behavior subclass ", string), e);
                }
            }
            this.f11431a = abstractC0822MF;
        }
        obtainStyledAttributes.recycle();
        AbstractC0822MF abstractC0822MF2 = this.f11431a;
        if (abstractC0822MF2 != null) {
            abstractC0822MF2.mo4686c(this);
        }
    }

    public C1017PF(C1017PF c1017pf) {
        super((ViewGroup.MarginLayoutParams) c1017pf);
        this.f11432b = false;
        this.f11433c = 0;
        this.f11434d = 0;
        this.f11435e = -1;
        this.f11436f = -1;
        this.f11437g = 0;
        this.f11438h = 0;
        this.f11446p = new Rect();
    }

    public C1017PF(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f11432b = false;
        this.f11433c = 0;
        this.f11434d = 0;
        this.f11435e = -1;
        this.f11436f = -1;
        this.f11437g = 0;
        this.f11438h = 0;
        this.f11446p = new Rect();
    }

    public C1017PF(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f11432b = false;
        this.f11433c = 0;
        this.f11434d = 0;
        this.f11435e = -1;
        this.f11436f = -1;
        this.f11437g = 0;
        this.f11438h = 0;
        this.f11446p = new Rect();
    }
}
