package com.vungle.ads.internal;

import android.content.Context;
import android.view.MotionEvent;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.network.C6171p;
import com.vungle.ads.internal.network.C6173r;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6344c0;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.OM0;

/* renamed from: com.vungle.ads.internal.r0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6251r0 {

    /* renamed from: d */
    public static final String f42490d = Pattern.quote("{{{req_width}}}");

    /* renamed from: e */
    public static final String f42491e = Pattern.quote("{{{req_height}}}");

    /* renamed from: f */
    public static final String f42492f = Pattern.quote("{{{width}}}");

    /* renamed from: g */
    public static final String f42493g = Pattern.quote("{{{height}}}");

    /* renamed from: h */
    public static final String f42494h = Pattern.quote("{{{down_x}}}");

    /* renamed from: i */
    public static final String f42495i = Pattern.quote("{{{down_y}}}");

    /* renamed from: j */
    public static final String f42496j = Pattern.quote("{{{up_x}}}");

    /* renamed from: k */
    public static final String f42497k = Pattern.quote("{{{up_y}}}");

    /* renamed from: a */
    public final Context f42498a;

    /* renamed from: b */
    public final C6071m0 f42499b;

    /* renamed from: c */
    public final C6141n0 f42500c;

    public C6251r0(Context context, C6071m0 c6071m0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
        this.f42498a = context;
        this.f42499b = c6071m0;
        this.f42500c = new C6141n0(new C6183o0(Integer.MIN_VALUE, Integer.MIN_VALUE), new C6183o0(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }

    /* renamed from: a */
    public final void m28291a(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        if (this.f42499b.m27971x()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f42500c.m28071a(new C6183o0((int) motionEvent.getX(), (int) motionEvent.getY()));
                return;
            }
            if (action != 1) {
                return;
            }
            this.f42500c.m28073b(new C6183o0((int) motionEvent.getX(), (int) motionEvent.getY()));
            if (this.f42500c.m28074c()) {
                List<String> m27933a = C6071m0.m27933a(this.f42499b, "video.clickCoordinates", (String) null, 6);
                if (m27933a == null || m27933a.isEmpty()) {
                    new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "Empty urls for tpat: video.clickCoordinates").setLogEntry$vungle_ads_release(this.f42499b.m27964q()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                int m27951d = this.f42499b.m27951d();
                int m28510a = m27951d == 0 ? new C6193p0(this.f42498a).f42361b.widthPixels : AbstractC6344c0.m28510a(this.f42498a, m27951d);
                int m27940a = this.f42499b.m27940a();
                int m28510a2 = m27940a == 0 ? new C6193p0(this.f42498a).f42361b.heightPixels : AbstractC6344c0.m28510a(this.f42498a, m27940a);
                int m27951d2 = this.f42499b.m27951d();
                int m28510a3 = m27951d2 == 0 ? new C6193p0(this.f42498a).f42361b.widthPixels : AbstractC6344c0.m28510a(this.f42498a, m27951d2);
                int m27940a2 = this.f42499b.m27940a();
                int m28510a4 = m27940a2 == 0 ? new C6193p0(this.f42498a).f42361b.heightPixels : AbstractC6344c0.m28510a(this.f42498a, m27940a2);
                Lazy m34079V = AbstractC13019s81.m34079V(OM0.f10861a, new C6247q0(this.f42498a));
                for (String str : m27933a) {
                    String str2 = f42490d;
                    AbstractC10379bz0.m10864p(str2, "MACRO_REQ_WIDTH");
                    Pattern compile = Pattern.compile(str2);
                    AbstractC10379bz0.m10864p(compile, "compile(...)");
                    String valueOf = String.valueOf(m28510a);
                    AbstractC10379bz0.m10865q(str, "input");
                    AbstractC10379bz0.m10865q(valueOf, "replacement");
                    String replaceAll = compile.matcher(str).replaceAll(valueOf);
                    AbstractC10379bz0.m10864p(replaceAll, "replaceAll(...)");
                    String str3 = f42491e;
                    AbstractC10379bz0.m10864p(str3, "MACRO_REQ_HEIGHT");
                    Pattern compile2 = Pattern.compile(str3);
                    AbstractC10379bz0.m10864p(compile2, "compile(...)");
                    String valueOf2 = String.valueOf(m28510a2);
                    AbstractC10379bz0.m10865q(valueOf2, "replacement");
                    String replaceAll2 = compile2.matcher(replaceAll).replaceAll(valueOf2);
                    AbstractC10379bz0.m10864p(replaceAll2, "replaceAll(...)");
                    String str4 = f42492f;
                    AbstractC10379bz0.m10864p(str4, "MACRO_WIDTH");
                    Pattern compile3 = Pattern.compile(str4);
                    AbstractC10379bz0.m10864p(compile3, "compile(...)");
                    String valueOf3 = String.valueOf(m28510a3);
                    AbstractC10379bz0.m10865q(valueOf3, "replacement");
                    String replaceAll3 = compile3.matcher(replaceAll2).replaceAll(valueOf3);
                    AbstractC10379bz0.m10864p(replaceAll3, "replaceAll(...)");
                    String str5 = f42493g;
                    AbstractC10379bz0.m10864p(str5, "MACRO_HEIGHT");
                    Pattern compile4 = Pattern.compile(str5);
                    AbstractC10379bz0.m10864p(compile4, "compile(...)");
                    String valueOf4 = String.valueOf(m28510a4);
                    AbstractC10379bz0.m10865q(valueOf4, "replacement");
                    String replaceAll4 = compile4.matcher(replaceAll3).replaceAll(valueOf4);
                    AbstractC10379bz0.m10864p(replaceAll4, "replaceAll(...)");
                    String str6 = f42494h;
                    AbstractC10379bz0.m10864p(str6, "MACRO_DOWN_X");
                    Pattern compile5 = Pattern.compile(str6);
                    AbstractC10379bz0.m10864p(compile5, "compile(...)");
                    String valueOf5 = String.valueOf(this.f42500c.m28070a().m28163a());
                    AbstractC10379bz0.m10865q(valueOf5, "replacement");
                    String replaceAll5 = compile5.matcher(replaceAll4).replaceAll(valueOf5);
                    AbstractC10379bz0.m10864p(replaceAll5, "replaceAll(...)");
                    String str7 = f42495i;
                    AbstractC10379bz0.m10864p(str7, "MACRO_DOWN_Y");
                    Pattern compile6 = Pattern.compile(str7);
                    AbstractC10379bz0.m10864p(compile6, "compile(...)");
                    String valueOf6 = String.valueOf(this.f42500c.m28070a().m28164b());
                    AbstractC10379bz0.m10865q(valueOf6, "replacement");
                    String replaceAll6 = compile6.matcher(replaceAll5).replaceAll(valueOf6);
                    AbstractC10379bz0.m10864p(replaceAll6, "replaceAll(...)");
                    String str8 = f42496j;
                    AbstractC10379bz0.m10864p(str8, "MACRO_UP_X");
                    Pattern compile7 = Pattern.compile(str8);
                    AbstractC10379bz0.m10864p(compile7, "compile(...)");
                    String valueOf7 = String.valueOf(this.f42500c.m28072b().m28163a());
                    AbstractC10379bz0.m10865q(valueOf7, "replacement");
                    String replaceAll7 = compile7.matcher(replaceAll6).replaceAll(valueOf7);
                    AbstractC10379bz0.m10864p(replaceAll7, "replaceAll(...)");
                    String str9 = f42497k;
                    AbstractC10379bz0.m10864p(str9, "MACRO_UP_Y");
                    Pattern compile8 = Pattern.compile(str9);
                    AbstractC10379bz0.m10864p(compile8, "compile(...)");
                    String valueOf8 = String.valueOf(this.f42500c.m28072b().m28164b());
                    AbstractC10379bz0.m10865q(valueOf8, "replacement");
                    String replaceAll8 = compile8.matcher(replaceAll7).replaceAll(valueOf8);
                    AbstractC10379bz0.m10864p(replaceAll8, "replaceAll(...)");
                    ((C6173r) m34079V.getValue()).m28159a(new C6171p(replaceAll8).m28143b("coordinate").m28142a(), false);
                }
            }
        }
    }
}
