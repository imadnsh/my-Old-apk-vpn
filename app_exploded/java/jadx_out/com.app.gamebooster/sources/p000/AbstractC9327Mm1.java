package p000;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.AbstractC1831x;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.gms.common.Scopes;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;

/* renamed from: Mm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract /* synthetic */ class AbstractC9327Mm1 {
    /* renamed from: A */
    public static /* synthetic */ String m4793A(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "INVISIBLE" : "GONE" : "VISIBLE" : "REMOVED";
    }

    /* renamed from: a */
    public static final void m4794a(int i, View view, ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(viewGroup, "container");
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Calling apply state");
        }
        int m4582A = AbstractC0804Lz.m4582A(i);
        if (m4582A == 0) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                if (AbstractC1831x.m9841M(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup2);
                }
                viewGroup2.removeView(view);
                return;
            }
            return;
        }
        if (m4582A == 1) {
            if (AbstractC1831x.m9841M(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                if (AbstractC1831x.m9841M(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + viewGroup);
                }
                viewGroup.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        if (m4582A == 2) {
            if (AbstractC1831x.m9841M(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (m4582A != 3) {
            return;
        }
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }

    /* renamed from: b */
    public static AbstractC7457jE m4795b(ReactApplicationContext reactApplicationContext, String str) {
        int i;
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("facebook")) {
            i = 1;
        } else if (str.equals("facebookstories")) {
            i = 2;
        } else if (str.equals("generic")) {
            i = 3;
        } else if (str.equals("pagesmanager")) {
            i = 4;
        } else if (str.equals("twitter")) {
            i = 5;
        } else if (str.equals("whatsapp")) {
            i = 6;
        } else if (str.equals("whatsappbusiness")) {
            i = 7;
        } else if (str.equals("instagram")) {
            i = 8;
        } else if (str.equals("instagramstories")) {
            i = 9;
        } else if (str.equals("googleplus")) {
            i = 10;
        } else if (str.equals(Scopes.EMAIL)) {
            i = 11;
        } else if (str.equals("pinterest")) {
            i = 12;
        } else if (str.equals("messenger")) {
            i = 13;
        } else if (str.equals("snapchat")) {
            i = 14;
        } else if (str.equals("sms")) {
            i = 15;
        } else if (str.equals("linkedin")) {
            i = 16;
        } else if (str.equals("telegram")) {
            i = 17;
        } else if (str.equals("viber")) {
            i = 18;
        } else {
            if (!str.equals("discord")) {
                throw new IllegalArgumentException("No enum constant cl.json.RNShareImpl.SHARES.".concat(str));
            }
            i = 19;
        }
        switch (AbstractC0804Lz.m4582A(i)) {
            case 0:
                return new C6567fU(reactApplicationContext, 3);
            case 1:
                C6567fU c6567fU = new C6567fU(reactApplicationContext, 4);
                c6567fU.f49883b = new Intent("com.facebook.stories.ADD_TO_STORY");
                return c6567fU;
            case 2:
                return new C10649dg0(reactApplicationContext);
            case 3:
                return new C6567fU(reactApplicationContext, 2);
            case 4:
                return new C6567fU(reactApplicationContext, 13);
            case 5:
                return new C6567fU(reactApplicationContext, 16);
            case 6:
                return new C6567fU(reactApplicationContext, 15);
            case 7:
                return new C6567fU(reactApplicationContext, 6);
            case 8:
                C6567fU c6567fU2 = new C6567fU(reactApplicationContext, 7);
                c6567fU2.f49883b = new Intent("com.instagram.share.ADD_TO_STORY");
                return c6567fU2;
            case 9:
                return new C6567fU(reactApplicationContext, 5);
            case 10:
                return new C6567fU(reactApplicationContext, 1);
            case 11:
                return new C6567fU(reactApplicationContext, 10);
            case 12:
                return new C6567fU(reactApplicationContext, 9);
            case 13:
                return new C6567fU(reactApplicationContext, 11);
            case 14:
                C13700wK1 c13700wK1 = new C13700wK1(reactApplicationContext);
                c13700wK1.f59665f = reactApplicationContext;
                return c13700wK1;
            case 15:
                return new C6567fU(reactApplicationContext, 8);
            case 16:
                return new C6567fU(reactApplicationContext, 12);
            case 17:
                return new C6567fU(reactApplicationContext, 14);
            case 18:
                return new C6567fU(reactApplicationContext, 0);
            default:
                return null;
        }
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m4796c(int i) {
        if (i == 1 || i == 2 || i == 3) {
            return false;
        }
        if (i == 4 || i == 5) {
            return true;
        }
        throw null;
    }

    /* renamed from: d */
    public static double m4797d(double d, double d2, double d3, double d4) {
        return (d * d2 * d3) + d4;
    }

    /* renamed from: e */
    public static int m4798e(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }

    /* renamed from: f */
    public static int m4799f(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    /* renamed from: g */
    public static int m4800g(int i, int i2, F92 f92) {
        return (f92.hashCode() + i) * i2;
    }

    /* renamed from: h */
    public static IE0 m4801h(Class cls, String str, String str2, int i, JF1 jf1) {
        return jf1.mo3772f(new L31(cls, str, str2, i));
    }

    /* renamed from: i */
    public static FileInputStream m4802i(File file, File file2) {
        return AbstractC7152a.m31037g(new FileInputStream(file), file2);
    }

    /* renamed from: j */
    public static String m4803j(char c, String str, String str2) {
        return str + str2 + c;
    }

    /* renamed from: k */
    public static String m4804k(int i, int i2, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        return sb.toString();
    }

    /* renamed from: l */
    public static String m4805l(int i, String str) {
        return str + i;
    }

    /* renamed from: m */
    public static String m4806m(long j, String str, String str2) {
        return str + j + str2;
    }

    /* renamed from: n */
    public static String m4807n(Uri uri, String str) {
        return str + uri;
    }

    /* renamed from: o */
    public static String m4808o(File file, String str, String str2) {
        return str + file + str2;
    }

    /* renamed from: p */
    public static String m4809p(Class cls, String str) {
        return str + cls;
    }

    /* renamed from: q */
    public static String m4810q(Object obj, String str, String str2) {
        return str + obj + str2;
    }

    /* renamed from: r */
    public static String m4811r(String str, String str2, Class cls) {
        return str + cls + str2;
    }

    /* renamed from: s */
    public static String m4812s(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    /* renamed from: t */
    public static String m4813t(StringBuilder sb, String str, int i, String str2) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: u */
    public static StringBuilder m4814u(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    /* renamed from: v */
    public static StringBuilder m4815v(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    /* renamed from: w */
    public static StringBuilder m4816w(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    /* renamed from: x */
    public static void m4817x(String str, String str2, String str3) {
        androidx.media3.common.util.Log.m10132w(str3, str + str2);
    }

    /* renamed from: y */
    public static /* synthetic */ String m4818y(int i) {
        switch (i) {
            case 1:
                return "facebook";
            case 2:
                return "facebookstories";
            case 3:
                return "generic";
            case 4:
                return "pagesmanager";
            case 5:
                return "twitter";
            case 6:
                return "whatsapp";
            case 7:
                return "whatsappbusiness";
            case 8:
                return "instagram";
            case 9:
                return "instagramstories";
            case 10:
                return "googleplus";
            case 11:
                return Scopes.EMAIL;
            case 12:
                return "pinterest";
            case 13:
                return "messenger";
            case 14:
                return "snapchat";
            case 15:
                return "sms";
            case 16:
                return "linkedin";
            case 17:
                return "telegram";
            case 18:
                return "viber";
            case 19:
                return "discord";
            default:
                throw null;
        }
    }

    /* renamed from: z */
    public static /* synthetic */ String m4819z(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "REMOVING" : "ADDING" : "NONE";
    }
}
