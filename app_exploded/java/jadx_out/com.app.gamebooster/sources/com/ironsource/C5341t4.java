package com.ironsource;

import android.content.Context;
import com.ironsource.C5087k6;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.io.InputStream;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC6595fw;
import p000.FB1;
import p000.Uv2;

/* renamed from: com.ironsource.t4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5341t4 {

    /* renamed from: b */
    private static final String f37873b = "iads/";

    /* renamed from: c */
    private static final String f37874c = "CONTROLLER_FROM_BUNDLE";

    /* renamed from: d */
    private static final String f37875d = "controllerVersion";

    /* renamed from: e */
    private static final String f37876e = "controller_html_loaded_from_bundle";

    /* renamed from: g */
    private static volatile boolean f37878g;

    /* renamed from: a */
    public static final C5341t4 f37872a = new C5341t4();

    /* renamed from: f */
    private static final List<String> f37877f = Uv2.m7484S(C5126m4.f35740f, C5126m4.f35741g, "mobileController.min.css", "index.html", "index.css", "index.js");

    private C5341t4() {
    }

    /* renamed from: a */
    public static final List<String> m24235a() {
        return f37877f;
    }

    /* renamed from: b */
    public static /* synthetic */ void m24238b() {
    }

    /* renamed from: a */
    public static final void m24236a(Context context, boolean z) {
        IronLog.INTERNAL.verbose("CONTROLLER_FROM_BUNDLE controller html was loaded from bundle, setting in html params");
        f37878g = z;
        if (context != null) {
            IronSourceUtils.m23046b(context, f37876e, z);
        }
    }

    /* renamed from: b */
    public static final boolean m24239b(Context context) {
        if (context != null) {
            f37878g = IronSourceUtils.m23034a(context, f37876e, false);
        }
        return f37878g;
    }

    /* renamed from: a */
    public static final byte[] m24237a(Context context, String str) {
        AbstractC10379bz0.m10865q(str, C5087k6.c.f35393b);
        byte[] bArr = null;
        if (context != null) {
            try {
                InputStream open = context.getAssets().open(f37873b.concat(str));
                try {
                    AbstractC10379bz0.m10862n(open);
                    bArr = FB1.m2173w0(open);
                    open.close();
                    return bArr;
                } finally {
                }
            } catch (Exception e) {
                IronLog.INTERNAL.error("CONTROLLER_FROM_BUNDLE failed to load from bundle controller file: iads/".concat(str));
                e.printStackTrace();
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static final String m24234a(Context context) {
        if (context != null) {
            try {
                byte[] m24237a = m24237a(context, f37875d);
                String obj = m24237a != null ? AbstractC13814x12.m35628n1(new String(m24237a, AbstractC6595fw.f45310a)).toString() : null;
                if (obj != null) {
                    IronLog.INTERNAL.verbose("CONTROLLER_FROM_BUNDLE loaded controller version from file: ".concat(obj));
                    return obj;
                }
                IronLog.INTERNAL.error("CONTROLLER_FROM_BUNDLE failed to load controller version from file");
            } catch (Exception e) {
                IronLog.INTERNAL.error("CONTROLLER_FROM_BUNDLE exception while loading version from file: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return null;
    }
}
