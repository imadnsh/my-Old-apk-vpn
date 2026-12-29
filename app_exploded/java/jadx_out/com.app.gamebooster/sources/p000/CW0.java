package p000;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class CW0 {

    /* renamed from: a */
    public final MaterialButton f1954a;

    /* renamed from: b */
    public BS1 f1955b;

    /* renamed from: c */
    public KY1 f1956c;

    /* renamed from: d */
    public C7647m f1957d;

    /* renamed from: e */
    public int f1958e;

    /* renamed from: f */
    public int f1959f;

    /* renamed from: g */
    public int f1960g;

    /* renamed from: h */
    public int f1961h;

    /* renamed from: i */
    public int f1962i;

    /* renamed from: j */
    public int f1963j;

    /* renamed from: k */
    public PorterDuff.Mode f1964k;

    /* renamed from: l */
    public ColorStateList f1965l;

    /* renamed from: m */
    public ColorStateList f1966m;

    /* renamed from: n */
    public ColorStateList f1967n;

    /* renamed from: o */
    public RW0 f1968o;

    /* renamed from: s */
    public boolean f1972s;

    /* renamed from: u */
    public RippleDrawable f1974u;

    /* renamed from: v */
    public int f1975v;

    /* renamed from: p */
    public boolean f1969p = false;

    /* renamed from: q */
    public boolean f1970q = false;

    /* renamed from: r */
    public boolean f1971r = false;

    /* renamed from: t */
    public boolean f1973t = true;

    public CW0(MaterialButton materialButton, BS1 bs1) {
        this.f1954a = materialButton;
        this.f1955b = bs1;
    }

    /* renamed from: a */
    public final RW0 m1221a(boolean z) {
        RippleDrawable rippleDrawable = this.f1974u;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (RW0) ((LayerDrawable) ((InsetDrawable) this.f1974u.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    /* renamed from: b */
    public final void m1222b(int i, int i2) {
        MaterialButton materialButton = this.f1954a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.f1960g;
        int i4 = this.f1961h;
        this.f1961h = i2;
        this.f1960g = i;
        if (!this.f1970q) {
            m1223c();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    /* renamed from: c */
    public final void m1223c() {
        RW0 rw0 = new RW0(this.f1955b);
        KY1 ky1 = this.f1956c;
        if (ky1 != null) {
            rw0.m6415o(ky1);
        }
        C7647m c7647m = this.f1957d;
        if (c7647m != null) {
            rw0.f13170E = c7647m;
        }
        MaterialButton materialButton = this.f1954a;
        rw0.m6413m(materialButton.getContext());
        rw0.setTintList(this.f1965l);
        PorterDuff.Mode mode = this.f1964k;
        if (mode != null) {
            rw0.setTintMode(mode);
        }
        float f = this.f1963j;
        ColorStateList colorStateList = this.f1966m;
        rw0.f13172b.f11622j = f;
        rw0.invalidateSelf();
        PW0 pw0 = rw0.f13172b;
        if (pw0.f11616d != colorStateList) {
            pw0.f11616d = colorStateList;
            rw0.onStateChange(rw0.getState());
        }
        RW0 rw02 = new RW0(this.f1955b);
        KY1 ky12 = this.f1956c;
        if (ky12 != null) {
            rw02.m6415o(ky12);
        }
        rw02.setTint(0);
        float f2 = this.f1963j;
        int m4369Y = this.f1969p ? LV1.m4369Y(materialButton.getContext(), AbstractC0677K8.m4033j0(2130968922, materialButton)) : 0;
        rw02.f13172b.f11622j = f2;
        rw02.invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(m4369Y);
        PW0 pw02 = rw02.f13172b;
        if (pw02.f11616d != valueOf) {
            pw02.f11616d = valueOf;
            rw02.onStateChange(rw02.getState());
        }
        RW0 rw03 = new RW0(this.f1955b);
        this.f1968o = rw03;
        KY1 ky13 = this.f1956c;
        if (ky13 != null) {
            rw03.m6415o(ky13);
        }
        this.f1968o.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(AbstractC12557pJ1.m33213b(this.f1967n), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{rw02, rw0}), this.f1958e, this.f1960g, this.f1959f, this.f1961h), this.f1968o);
        this.f1974u = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        RW0 m1221a = m1221a(false);
        if (m1221a != null) {
            m1221a.m6416p(this.f1975v);
            m1221a.setState(materialButton.getDrawableState());
        }
    }

    /* renamed from: d */
    public final void m1224d() {
        RW0 m1221a = m1221a(false);
        if (m1221a != null) {
            m1221a.m6418r(this.f1955b);
            KY1 ky1 = this.f1956c;
            if (ky1 != null) {
                m1221a.m6415o(ky1);
            }
        }
        RW0 m1221a2 = m1221a(true);
        if (m1221a2 != null) {
            m1221a2.m6418r(this.f1955b);
            KY1 ky12 = this.f1956c;
            if (ky12 != null) {
                m1221a2.m6415o(ky12);
            }
        }
        RippleDrawable rippleDrawable = this.f1974u;
        InterfaceC10781eT1 interfaceC10781eT1 = (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) ? null : this.f1974u.getNumberOfLayers() > 2 ? (InterfaceC10781eT1) this.f1974u.getDrawable(2) : (InterfaceC10781eT1) this.f1974u.getDrawable(1);
        if (interfaceC10781eT1 != null) {
            if (!(interfaceC10781eT1 instanceof RW0)) {
                interfaceC10781eT1.setShapeAppearanceModel(this.f1955b.mo631c());
                return;
            }
            RW0 rw0 = (RW0) interfaceC10781eT1;
            rw0.m6418r(this.f1955b);
            KY1 ky13 = this.f1956c;
            if (ky13 != null) {
                rw0.m6415o(ky13);
            }
        }
    }

    /* renamed from: e */
    public final void m1225e() {
        int i = 0;
        RW0 m1221a = m1221a(false);
        RW0 m1221a2 = m1221a(true);
        if (m1221a != null) {
            float f = this.f1963j;
            ColorStateList colorStateList = this.f1966m;
            m1221a.f13172b.f11622j = f;
            m1221a.invalidateSelf();
            PW0 pw0 = m1221a.f13172b;
            if (pw0.f11616d != colorStateList) {
                pw0.f11616d = colorStateList;
                m1221a.onStateChange(m1221a.getState());
            }
            if (m1221a2 != null) {
                float f2 = this.f1963j;
                if (this.f1969p) {
                    MaterialButton materialButton = this.f1954a;
                    i = LV1.m4369Y(materialButton.getContext(), AbstractC0677K8.m4033j0(2130968922, materialButton));
                }
                m1221a2.f13172b.f11622j = f2;
                m1221a2.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(i);
                PW0 pw02 = m1221a2.f13172b;
                if (pw02.f11616d != valueOf) {
                    pw02.f11616d = valueOf;
                    m1221a2.onStateChange(m1221a2.getState());
                }
            }
        }
    }
}
