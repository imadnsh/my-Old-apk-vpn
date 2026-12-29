package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: Ql */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1122Ql {

    /* renamed from: a */
    public final C1051Pl f12646a;

    /* renamed from: b */
    public final C1051Pl f12647b = new C1051Pl();

    /* renamed from: c */
    public final float f12648c;

    /* renamed from: d */
    public final float f12649d;

    /* renamed from: e */
    public final float f12650e;

    /* renamed from: f */
    public final float f12651f;

    /* renamed from: g */
    public final float f12652g;

    /* renamed from: h */
    public final float f12653h;

    /* renamed from: i */
    public final int f12654i;

    /* renamed from: j */
    public final int f12655j;

    /* renamed from: k */
    public final int f12656k;

    /* renamed from: l */
    public int f12657l;

    public C1122Ql(Context context, C1051Pl c1051Pl) {
        AttributeSet attributeSet;
        int i;
        int next;
        C1051Pl c1051Pl2 = c1051Pl == null ? new C1051Pl() : c1051Pl;
        int i2 = c1051Pl2.f11834a;
        if (i2 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i2);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                attributeSet = asAttributeSet;
                i = asAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i2));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            i = 0;
        }
        TypedArray m29064g0 = AbstractC6490eM.m29064g0(context, attributeSet, AbstractC9615Rv1.f13482c, 2130968689, i == 0 ? 2132018605 : i, new int[0]);
        Resources resources = context.getResources();
        this.f12648c = m29064g0.getDimensionPixelSize(5, -1);
        this.f12654i = context.getResources().getDimensionPixelSize(2131166076);
        this.f12655j = context.getResources().getDimensionPixelSize(2131166079);
        this.f12649d = m29064g0.getDimensionPixelSize(15, -1);
        this.f12650e = m29064g0.getDimension(13, resources.getDimension(2131165420));
        this.f12652g = m29064g0.getDimension(18, resources.getDimension(2131165424));
        this.f12651f = m29064g0.getDimension(4, resources.getDimension(2131165420));
        this.f12653h = m29064g0.getDimension(14, resources.getDimension(2131165424));
        this.f12656k = m29064g0.getInt(25, 1);
        this.f12657l = m29064g0.getInt(2, 0);
        C1051Pl c1051Pl3 = this.f12647b;
        int i3 = c1051Pl2.f11842i;
        c1051Pl3.f11842i = i3 == -2 ? 255 : i3;
        int i4 = c1051Pl2.f11844k;
        if (i4 != -2) {
            c1051Pl3.f11844k = i4;
        } else if (m29064g0.hasValue(24)) {
            this.f12647b.f11844k = m29064g0.getInt(24, 0);
        } else {
            this.f12647b.f11844k = -1;
        }
        String str = c1051Pl2.f11843j;
        if (str != null) {
            this.f12647b.f11843j = str;
        } else if (m29064g0.hasValue(8)) {
            this.f12647b.f11843j = m29064g0.getString(8);
        }
        C1051Pl c1051Pl4 = this.f12647b;
        c1051Pl4.f11848o = c1051Pl2.f11848o;
        CharSequence charSequence = c1051Pl2.f11849p;
        c1051Pl4.f11849p = charSequence == null ? context.getString(2131952043) : charSequence;
        C1051Pl c1051Pl5 = this.f12647b;
        int i5 = c1051Pl2.f11850q;
        c1051Pl5.f11850q = i5 == 0 ? 2131820550 : i5;
        int i6 = c1051Pl2.f11851r;
        c1051Pl5.f11851r = i6 == 0 ? 2131952060 : i6;
        Boolean bool = c1051Pl2.f11853t;
        c1051Pl5.f11853t = Boolean.valueOf(bool == null || bool.booleanValue());
        C1051Pl c1051Pl6 = this.f12647b;
        int i7 = c1051Pl2.f11845l;
        c1051Pl6.f11845l = i7 == -2 ? m29064g0.getInt(22, -2) : i7;
        C1051Pl c1051Pl7 = this.f12647b;
        int i8 = c1051Pl2.f11846m;
        c1051Pl7.f11846m = i8 == -2 ? m29064g0.getInt(23, -2) : i8;
        C1051Pl c1051Pl8 = this.f12647b;
        Integer num = c1051Pl2.f11838e;
        c1051Pl8.f11838e = Integer.valueOf(num == null ? m29064g0.getResourceId(6, 2132017650) : num.intValue());
        C1051Pl c1051Pl9 = this.f12647b;
        Integer num2 = c1051Pl2.f11839f;
        c1051Pl9.f11839f = Integer.valueOf(num2 == null ? m29064g0.getResourceId(7, 0) : num2.intValue());
        C1051Pl c1051Pl10 = this.f12647b;
        Integer num3 = c1051Pl2.f11840g;
        c1051Pl10.f11840g = Integer.valueOf(num3 == null ? m29064g0.getResourceId(16, 2132017650) : num3.intValue());
        C1051Pl c1051Pl11 = this.f12647b;
        Integer num4 = c1051Pl2.f11841h;
        c1051Pl11.f11841h = Integer.valueOf(num4 == null ? m29064g0.getResourceId(17, 0) : num4.intValue());
        C1051Pl c1051Pl12 = this.f12647b;
        Integer num5 = c1051Pl2.f11835b;
        c1051Pl12.f11835b = Integer.valueOf(num5 == null ? AbstractC1609YI.m8529k(context, m29064g0, 1).getDefaultColor() : num5.intValue());
        C1051Pl c1051Pl13 = this.f12647b;
        Integer num6 = c1051Pl2.f11837d;
        c1051Pl13.f11837d = Integer.valueOf(num6 == null ? m29064g0.getResourceId(9, 2132017879) : num6.intValue());
        Integer num7 = c1051Pl2.f11836c;
        if (num7 != null) {
            this.f12647b.f11836c = num7;
        } else if (m29064g0.hasValue(10)) {
            this.f12647b.f11836c = Integer.valueOf(AbstractC1609YI.m8529k(context, m29064g0, 10).getDefaultColor());
        } else {
            int intValue = this.f12647b.f11837d.intValue();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(intValue, AbstractC10535cw1.f42942x);
            obtainStyledAttributes.getDimension(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            ColorStateList m8529k = AbstractC1609YI.m8529k(context, obtainStyledAttributes, 3);
            AbstractC1609YI.m8529k(context, obtainStyledAttributes, 4);
            AbstractC1609YI.m8529k(context, obtainStyledAttributes, 5);
            obtainStyledAttributes.getInt(2, 0);
            obtainStyledAttributes.getInt(1, 1);
            int i9 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
            obtainStyledAttributes.getResourceId(i9, 0);
            obtainStyledAttributes.getString(i9);
            obtainStyledAttributes.getBoolean(14, false);
            AbstractC1609YI.m8529k(context, obtainStyledAttributes, 6);
            obtainStyledAttributes.getFloat(7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            obtainStyledAttributes.getFloat(8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            obtainStyledAttributes.getFloat(9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            obtainStyledAttributes.recycle();
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(intValue, AbstractC9615Rv1.f13504y);
            obtainStyledAttributes2.hasValue(0);
            obtainStyledAttributes2.getFloat(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            obtainStyledAttributes2.getString(obtainStyledAttributes2.hasValue(3) ? 3 : 1);
            obtainStyledAttributes2.recycle();
            this.f12647b.f11836c = Integer.valueOf(m8529k.getDefaultColor());
        }
        C1051Pl c1051Pl14 = this.f12647b;
        Integer num8 = c1051Pl2.f11852s;
        c1051Pl14.f11852s = Integer.valueOf(num8 == null ? m29064g0.getInt(3, 8388661) : num8.intValue());
        C1051Pl c1051Pl15 = this.f12647b;
        Integer num9 = c1051Pl2.f11854u;
        c1051Pl15.f11854u = Integer.valueOf(num9 == null ? m29064g0.getDimensionPixelSize(12, resources.getDimensionPixelSize(2131166077)) : num9.intValue());
        C1051Pl c1051Pl16 = this.f12647b;
        Integer num10 = c1051Pl2.f11855v;
        c1051Pl16.f11855v = Integer.valueOf(num10 == null ? m29064g0.getDimensionPixelSize(11, resources.getDimensionPixelSize(2131165426)) : num10.intValue());
        C1051Pl c1051Pl17 = this.f12647b;
        Integer num11 = c1051Pl2.f11856w;
        c1051Pl17.f11856w = Integer.valueOf(num11 == null ? m29064g0.getDimensionPixelOffset(19, 0) : num11.intValue());
        C1051Pl c1051Pl18 = this.f12647b;
        Integer num12 = c1051Pl2.f11857x;
        c1051Pl18.f11857x = Integer.valueOf(num12 == null ? m29064g0.getDimensionPixelOffset(26, 0) : num12.intValue());
        C1051Pl c1051Pl19 = this.f12647b;
        Integer num13 = c1051Pl2.f11858y;
        c1051Pl19.f11858y = Integer.valueOf(num13 == null ? m29064g0.getDimensionPixelOffset(20, c1051Pl19.f11856w.intValue()) : num13.intValue());
        C1051Pl c1051Pl20 = this.f12647b;
        Integer num14 = c1051Pl2.f11859z;
        c1051Pl20.f11859z = Integer.valueOf(num14 == null ? m29064g0.getDimensionPixelOffset(27, c1051Pl20.f11857x.intValue()) : num14.intValue());
        C1051Pl c1051Pl21 = this.f12647b;
        Integer num15 = c1051Pl2.f11831C;
        c1051Pl21.f11831C = Integer.valueOf(num15 == null ? m29064g0.getDimensionPixelOffset(21, 0) : num15.intValue());
        C1051Pl c1051Pl22 = this.f12647b;
        Integer num16 = c1051Pl2.f11829A;
        c1051Pl22.f11829A = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        C1051Pl c1051Pl23 = this.f12647b;
        Integer num17 = c1051Pl2.f11830B;
        c1051Pl23.f11830B = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        C1051Pl c1051Pl24 = this.f12647b;
        Boolean bool2 = c1051Pl2.f11832D;
        c1051Pl24.f11832D = Boolean.valueOf(bool2 == null ? m29064g0.getBoolean(0, false) : bool2.booleanValue());
        m29064g0.recycle();
        Locale locale = c1051Pl2.f11847n;
        if (locale == null) {
            this.f12647b.f11847n = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f12647b.f11847n = locale;
        }
        this.f12646a = c1051Pl2;
    }

    /* renamed from: a */
    public final boolean m6092a() {
        return this.f12647b.f11843j != null;
    }
}
