package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Random;
import org.json.JSONException;

/* renamed from: com.ironsource.A5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3292A5 {

    /* renamed from: d */
    public static final int f27976d = 1;

    /* renamed from: e */
    public static final int f27977e = 2;

    /* renamed from: f */
    public static final String f27978f = "C38FB23A402222A0C17D34A92F971D1F";

    /* renamed from: g */
    public static final String f27979g = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDaUZaiASqhU4+s3JiQaIzVYtC+rZiPX2K+ZRg4C21kBZDNQM5+SEkp5GT5a9W/IR2oz6Q/ucifXcc7QEo5Xl5GX1BAhFI+8KaxPmn5Km5zFdH0aCvrrpDYQpH239Q+2uuUC79G5MpfSIw0zixU4VkF0WbVdHDpgQDds39cPl6cTwIDAQAB";

    /* renamed from: h */
    public static final String f27980h = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

    /* renamed from: i */
    public static final int f27981i = 32;

    /* renamed from: j */
    private static final C3292A5 f27982j = new C3292A5();

    /* renamed from: a */
    private String f27983a = "";

    /* renamed from: b */
    private String f27984b = "";

    /* renamed from: c */
    private String f27985c = "";

    /* renamed from: a */
    private String m17584a(String str, int i) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(str.charAt(random.nextInt(str.length())));
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static C3292A5 m17585b() {
        return f27982j;
    }

    /* renamed from: c */
    public String m17587c() {
        if (TextUtils.isEmpty(this.f27983a)) {
            this.f27983a = f27978f;
        }
        return this.f27983a;
    }

    /* renamed from: d */
    public synchronized String m17588d() {
        try {
            if (TextUtils.isEmpty(this.f27984b)) {
                this.f27984b = m17584a(f27980h, 32);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f27984b;
    }

    /* renamed from: a */
    public String m17586a() throws JSONException {
        if (TextUtils.isEmpty(this.f27985c)) {
            try {
                this.f27985c = C5347ta.m24282a(m17588d(), f27979g);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                String str = "Session key encryption exception: " + e.getLocalizedMessage();
                IronLog.INTERNAL.error(str);
                throw new JSONException(str);
            }
        }
        return this.f27985c;
    }
}
