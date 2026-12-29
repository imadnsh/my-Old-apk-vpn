package p000;

import com.facebook.react.common.DebugServerException;
import com.ironsource.C5115lf;
import java.io.File;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: Gr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0454Gr implements Callback {

    /* renamed from: a */
    public final /* synthetic */ C0583Ir f5305a;

    /* renamed from: b */
    public final /* synthetic */ C0495HS f5306b;

    /* renamed from: c */
    public final /* synthetic */ File f5307c;

    /* renamed from: d */
    public final /* synthetic */ C0383Fr f5308d;

    public C0454Gr(C0583Ir c0583Ir, C0495HS c0495hs, File file, C0383Fr c0383Fr) {
        this.f5305a = c0583Ir;
        this.f5306b = c0495hs;
        this.f5307c = file;
        this.f5308d = c0383Fr;
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(iOException, "e");
        C0583Ir c0583Ir = this.f5305a;
        Call call2 = c0583Ir.f6634b;
        if (call2 == null || call2.getCanceled()) {
            c0583Ir.f6634b = null;
            return;
        }
        c0583Ir.f6634b = null;
        String url = call.request().getUrl().getUrl();
        int i = DebugServerException.f26752a;
        this.f5306b.m3163L(Y51.m8404K(url, "Could not connect to development server.", "URL: " + url, iOException));
    }

    /* JADX WARN: Type inference failed for: r11v11, types: [okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r11v4, types: [okhttp3.Call] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        Response response2;
        Response response3;
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        C0583Ir c0583Ir = this.f5305a;
        try {
            ?? r11 = c0583Ir.f6634b;
            try {
                if (r11 == 0 || r11.getCanceled()) {
                    c0583Ir.f6634b = null;
                    response.close();
                    return;
                }
                c0583Ir.f6634b = null;
                String url = response.getRequest().getUrl().getUrl();
                String header$default = Response.header$default(response, "content-type", null, 2, null);
                if (header$default == null) {
                    header$default = "";
                }
                Matcher matcher = Pattern.compile("multipart/mixed;.*boundary=\"([^\"]+)\"").matcher(header$default);
                int length = header$default.length();
                File file = this.f5307c;
                C0383Fr c0383Fr = this.f5308d;
                C0495HS c0495hs = this.f5306b;
                if (length <= 0 || !matcher.find()) {
                    r11 = response;
                    ResponseBody body = r11.getBody();
                    if (body != null) {
                        try {
                            C0583Ir.m3680a(c0583Ir, url, r11.getCode(), r11.getHeaders(), body.getSource(), file, c0383Fr, c0495hs);
                        } finally {
                        }
                    }
                    AbstractC8978Ga2.m2713q(body, null);
                    response3 = r11;
                } else {
                    String group = matcher.group(1);
                    R81.m6236m(group);
                    try {
                        C0583Ir.m3681b(c0583Ir, url, response, group, file, c0383Fr, c0495hs);
                        response3 = response;
                    } catch (Throwable th) {
                        th = th;
                        response2 = response;
                        Throwable th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC8978Ga2.m2713q(response2, th2);
                            throw th3;
                        }
                    }
                }
                response3.close();
            } catch (Throwable th4) {
                th = th4;
                response2 = r11;
            }
        } catch (Throwable th5) {
            th = th5;
            response2 = response;
        }
    }
}
