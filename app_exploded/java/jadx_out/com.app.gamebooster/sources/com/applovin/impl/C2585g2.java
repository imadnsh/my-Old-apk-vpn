package com.applovin.impl;

import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.applovin.impl.g2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2585g2 {

    /* renamed from: a */
    private final Map f24158a;

    /* renamed from: b */
    private final C2782l f24159b;

    public C2585g2(Map map, C2782l c2782l) {
        this.f24158a = map == null ? Collections.EMPTY_MAP : map;
        this.f24159b = c2782l;
    }

    /* renamed from: a */
    public Drawable m12339a() {
        Object obj = this.f24158a.get("google_watermark");
        if (!m12338a(obj)) {
            this.f24159b.m14635Q();
            if (C2803p.m15039a()) {
                this.f24159b.m14635Q().m15053b("GoogleWatermarkGenerator", "Unable to render invalid watermark: " + obj);
            }
            return null;
        }
        try {
            byte[] decode = Base64.decode((String) obj, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(C2782l.m14609p().getResources(), BitmapFactory.decodeByteArray(decode, 0, decode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            return bitmapDrawable;
        } catch (Throwable th) {
            this.f24159b.m14635Q();
            if (C2803p.m15039a()) {
                this.f24159b.m14635Q().m15051a("GoogleWatermarkGenerator", "Failed to render watermark", th);
            }
            return null;
        }
    }

    /* renamed from: b */
    public String m12340b() {
        return "google watermark";
    }

    /* renamed from: c */
    public boolean m12341c() {
        return m12338a(this.f24158a.get("google_watermark"));
    }

    /* renamed from: a */
    private boolean m12338a(Object obj) {
        return (obj instanceof String) && StringUtils.isValidString((String) obj);
    }
}
