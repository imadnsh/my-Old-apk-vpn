package com.applovin.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinSdkUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.net.nntp.NNTPReply;
import p000.AbstractC0804Lz;

/* renamed from: com.applovin.impl.p0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2710p0 {

    /* renamed from: a */
    private static final Map f25207a = Collections.synchronizedMap(new HashMap(4));

    /* renamed from: b */
    private static final Map f25208b = Collections.synchronizedMap(new HashMap(4));

    /* renamed from: c */
    private static final Map f25209c = Collections.synchronizedMap(new HashMap(4));

    /* renamed from: d */
    private static final Map f25210d = new HashMap(2);

    /* renamed from: com.applovin.impl.p0$a */
    public static class a {

        /* renamed from: a */
        private int f25211a;

        /* renamed from: b */
        private int f25212b;

        /* renamed from: c */
        private int f25213c;

        /* renamed from: d */
        private int f25214d;

        public a(int i, int i2, int i3, int i4) {
            this.f25211a = i;
            this.f25212b = i2;
            this.f25213c = i3;
            this.f25214d = i4;
        }

        /* renamed from: a */
        public boolean m13669a(Object obj) {
            return obj instanceof a;
        }

        /* renamed from: b */
        public int m13670b() {
            return this.f25211a;
        }

        /* renamed from: c */
        public int m13671c() {
            return this.f25213c;
        }

        /* renamed from: d */
        public int m13672d() {
            return this.f25212b;
        }

        /* renamed from: e */
        public Map m13673e() {
            HashMap hashMap = new HashMap();
            hashMap.put("left", Integer.valueOf(this.f25211a));
            hashMap.put("top", Integer.valueOf(this.f25212b));
            hashMap.put("right", Integer.valueOf(this.f25213c));
            hashMap.put("bottom", Integer.valueOf(this.f25214d));
            return hashMap;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.m13669a(this) && m13670b() == aVar.m13670b() && m13672d() == aVar.m13672d() && m13671c() == aVar.m13671c() && m13668a() == aVar.m13668a();
        }

        public int hashCode() {
            return m13668a() + ((m13671c() + ((m13672d() + ((m13670b() + 59) * 59)) * 59)) * 59);
        }

        public String toString() {
            return "CompatibilityUtils.Insets(left=" + m13670b() + ", top=" + m13672d() + ", right=" + m13671c() + ", bottom=" + m13668a() + ")";
        }

        /* renamed from: a */
        public int m13668a() {
            return this.f25214d;
        }

        /* renamed from: a */
        public static a m13667a(Insets insets) {
            int i;
            int i2;
            int i3;
            int i4;
            i = insets.left;
            i2 = insets.top;
            i3 = insets.right;
            i4 = insets.bottom;
            return new a(i, i2, i3, i4);
        }
    }

    /* renamed from: com.applovin.impl.p0$b */
    public static class b {

        /* renamed from: a */
        private int f25215a;

        /* renamed from: b */
        private int f25216b;

        /* renamed from: c */
        private int f25217c;

        /* renamed from: d */
        private int f25218d;

        /* renamed from: com.applovin.impl.p0$b$a */
        public static class a {

            /* renamed from: a */
            private int f25219a;

            /* renamed from: b */
            private int f25220b;

            /* renamed from: c */
            private int f25221c;

            /* renamed from: d */
            private int f25222d;

            /* renamed from: a */
            public a m13679a(int i) {
                this.f25221c = i;
                return this;
            }

            /* renamed from: b */
            public a m13681b(int i) {
                this.f25222d = i;
                return this;
            }

            /* renamed from: c */
            public a m13682c(int i) {
                this.f25219a = i;
                return this;
            }

            /* renamed from: d */
            public a m13683d(int i) {
                this.f25220b = i;
                return this;
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("CompatibilityUtils.ScreenCornerRadii.ScreenCornerRadiiBuilder(topLeft=");
                sb.append(this.f25219a);
                sb.append(", topRight=");
                sb.append(this.f25220b);
                sb.append(", bottomLeft=");
                sb.append(this.f25221c);
                sb.append(", bottomRight=");
                return AbstractC0804Lz.m4590g(this.f25222d, ")", sb);
            }

            /* renamed from: a */
            public b m13680a() {
                return new b(this.f25219a, this.f25220b, this.f25221c, this.f25222d);
            }
        }

        public b(int i, int i2, int i3, int i4) {
            this.f25215a = i;
            this.f25216b = i2;
            this.f25217c = i3;
            this.f25218d = i4;
        }

        /* renamed from: a */
        public boolean m13675a(Object obj) {
            return obj instanceof b;
        }

        /* renamed from: b */
        public int m13676b() {
            return this.f25218d;
        }

        /* renamed from: c */
        public int m13677c() {
            return this.f25215a;
        }

        /* renamed from: d */
        public int m13678d() {
            return this.f25216b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.m13675a(this) && m13677c() == bVar.m13677c() && m13678d() == bVar.m13678d() && m13674a() == bVar.m13674a() && m13676b() == bVar.m13676b();
        }

        public int hashCode() {
            return m13676b() + ((m13674a() + ((m13678d() + ((m13677c() + 59) * 59)) * 59)) * 59);
        }

        public String toString() {
            return "CompatibilityUtils.ScreenCornerRadii(topLeft=" + m13677c() + ", topRight=" + m13678d() + ", bottomLeft=" + m13674a() + ", bottomRight=" + m13676b() + ")";
        }

        /* renamed from: a */
        public int m13674a() {
            return this.f25217c;
        }
    }

    /* renamed from: a */
    public static void m13649a() {
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static Point m13652b(Context context) {
        WindowMetrics maximumWindowMetrics;
        Rect bounds;
        int orientation = AppLovinSdkUtils.getOrientation(context);
        C2782l c2782l = C2782l.f25691E0;
        boolean z = c2782l == null || ((Boolean) c2782l.m14652a(C2548c5.f23517L6)).booleanValue();
        if (!m13661c(context) || z) {
            Map map = f25210d;
            if (map.containsKey(Integer.valueOf(orientation))) {
                return (Point) map.get(Integer.valueOf(orientation));
            }
        }
        Point point = new Point();
        point.x = NNTPReply.AUTHENTICATION_REQUIRED;
        point.y = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        WindowManager m15226f = AbstractC2817t7.m15226f(context);
        if (m15226f != null) {
            Display defaultDisplay = m15226f.getDefaultDisplay();
            if (m13656b()) {
                maximumWindowMetrics = m15226f.getMaximumWindowMetrics();
                bounds = maximumWindowMetrics.getBounds();
                point = new Point(bounds.width(), bounds.height());
            } else {
                defaultDisplay.getRealSize(point);
            }
        }
        f25210d.put(Integer.valueOf(orientation), point);
        return point;
    }

    /* renamed from: c */
    public static boolean m13661c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        return packageManager.hasSystemFeature("android.hardware.type.foldable") || packageManager.hasSystemFeature("android.hardware.sensor.hinge_angle");
    }

    /* renamed from: d */
    public static boolean m13662d() {
        return true;
    }

    /* renamed from: e */
    public static boolean m13663e() {
        return Build.VERSION.SDK_INT >= 28;
    }

    /* renamed from: f */
    public static boolean m13664f() {
        return Build.VERSION.SDK_INT >= 29;
    }

    /* renamed from: g */
    public static boolean m13665g() {
        return Build.VERSION.SDK_INT >= 33;
    }

    /* renamed from: h */
    public static boolean m13666h() {
        return Build.VERSION.SDK_INT >= 31;
    }

    /* renamed from: c */
    public static a m13657c(WindowInsets windowInsets, C2782l c2782l) {
        int statusBars;
        Insets insetsIgnoringVisibility;
        if (c2782l == null || !((Boolean) c2782l.m14652a(C2548c5.f23523M4)).booleanValue() || windowInsets == null || !m13656b()) {
            return null;
        }
        statusBars = WindowInsets.Type.statusBars();
        insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(statusBars);
        return a.m13667a(insetsIgnoringVisibility);
    }

    /* renamed from: a */
    public static Point m13645a(Context context) {
        Display defaultDisplay = AbstractC2817t7.m15226f(context).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    /* renamed from: c */
    public static Map m13658c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Map) f25208b.get(str);
    }

    /* renamed from: a */
    public static a m13646a(WindowInsets windowInsets, C2782l c2782l) {
        int displayCutout;
        Insets insetsIgnoringVisibility;
        int i;
        int i2;
        int i3;
        int i4;
        if (c2782l == null || !((Boolean) c2782l.m14652a(C2548c5.f23523M4)).booleanValue() || windowInsets == null || !m13656b()) {
            return null;
        }
        displayCutout = WindowInsets.Type.displayCutout();
        insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(displayCutout);
        i = insetsIgnoringVisibility.left;
        i2 = insetsIgnoringVisibility.top;
        i3 = insetsIgnoringVisibility.right;
        i4 = insetsIgnoringVisibility.bottom;
        return new a(i, i2, i3, i4);
    }

    /* renamed from: c */
    public static void m13659c(a aVar, String str) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        f25208b.put(str, aVar.m13673e());
    }

    /* renamed from: c */
    public static boolean m13660c() {
        return Build.VERSION.SDK_INT >= 35;
    }

    /* renamed from: a */
    public static Map m13648a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Map) f25207a.get(str);
    }

    /* renamed from: a */
    public static void m13650a(a aVar, String str) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        f25207a.put(str, aVar.m13673e());
    }

    /* renamed from: b */
    public static a m13653b(WindowInsets windowInsets, C2782l c2782l) {
        int navigationBars;
        Insets insetsIgnoringVisibility;
        if (c2782l == null || !((Boolean) c2782l.m14652a(C2548c5.f23523M4)).booleanValue() || windowInsets == null || !m13656b()) {
            return null;
        }
        navigationBars = WindowInsets.Type.navigationBars();
        insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(navigationBars);
        return a.m13667a(insetsIgnoringVisibility);
    }

    /* renamed from: a */
    public static b m13647a(Context context, C2782l c2782l) {
        WindowManager m15226f;
        if (((Boolean) c2782l.m14652a(C2548c5.f23687g4)).booleanValue() && m13666h() && (m15226f = AbstractC2817t7.m15226f(context)) != null) {
            try {
                Display defaultDisplay = m15226f.getDefaultDisplay();
                return new b.a().m13682c(m13644a(0, defaultDisplay)).m13683d(m13644a(1, defaultDisplay)).m13679a(m13644a(3, defaultDisplay)).m13681b(m13644a(2, defaultDisplay)).m13680a();
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    public static Map m13654b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Map) f25209c.get(str);
    }

    /* renamed from: b */
    public static void m13655b(a aVar, String str) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        f25209c.put(str, aVar.m13673e());
    }

    /* renamed from: b */
    public static boolean m13656b() {
        return Build.VERSION.SDK_INT >= 30;
    }

    /* renamed from: a */
    private static int m13644a(int i, Display display) {
        RoundedCorner roundedCorner;
        int radius;
        roundedCorner = display.getRoundedCorner(i);
        if (roundedCorner == null) {
            return -1;
        }
        radius = roundedCorner.getRadius();
        return radius;
    }

    /* renamed from: a */
    public static boolean m13651a(String str, Context context) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
