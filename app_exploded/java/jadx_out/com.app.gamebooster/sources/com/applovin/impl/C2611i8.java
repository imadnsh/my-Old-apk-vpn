package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.C5336t;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC8432xM;

/* renamed from: com.applovin.impl.i8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2611i8 implements InterfaceC2834v4 {

    /* renamed from: a */
    private Uri f24500a;

    /* renamed from: b */
    private Uri f24501b;

    /* renamed from: c */
    private a f24502c;

    /* renamed from: d */
    private String f24503d;

    /* renamed from: e */
    private int f24504e;

    /* renamed from: f */
    private int f24505f;

    /* renamed from: g */
    private long f24506g;

    /* renamed from: com.applovin.impl.i8$a */
    public enum a {
        Progressive,
        Streaming
    }

    private C2611i8() {
    }

    /* renamed from: a */
    public static C2611i8 m12664a(C2818t8 c2818t8, C2782l c2782l) {
        if (c2818t8 == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String m15250d = c2818t8.m15250d();
            if (!URLUtil.isValidUrl(m15250d)) {
                c2782l.m14635Q();
                if (!C2803p.m15039a()) {
                    return null;
                }
                c2782l.m14635Q().m15053b("VastVideoFile", "Unable to create video file. Could not find URL.");
                return null;
            }
            Uri parse = Uri.parse(m15250d);
            C2611i8 c2611i8 = new C2611i8();
            c2611i8.f24500a = parse;
            c2611i8.f24501b = parse;
            c2611i8.f24506g = m12662a(c2818t8);
            c2611i8.f24502c = m12663a((String) c2818t8.m15245a().get(C5336t.f37822g));
            c2611i8.f24505f = StringUtils.parseInt((String) c2818t8.m15245a().get("height"));
            c2611i8.f24504e = StringUtils.parseInt((String) c2818t8.m15245a().get("width"));
            c2611i8.f24503d = ((String) c2818t8.m15245a().get("type")).toLowerCase(Locale.ENGLISH);
            return c2611i8;
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("VastVideoFile", "Error occurred while initializing", th);
            }
            c2782l.m14617E().m14054a("VastVideoFile", th);
            return null;
        }
    }

    /* renamed from: b */
    public long m12667b() {
        return this.f24506g;
    }

    /* renamed from: c */
    public String m12668c() {
        return this.f24503d;
    }

    /* renamed from: d */
    public Uri m12669d() {
        return this.f24500a;
    }

    /* renamed from: e */
    public Uri m12670e() {
        return this.f24501b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2611i8)) {
            return false;
        }
        C2611i8 c2611i8 = (C2611i8) obj;
        if (this.f24504e != c2611i8.f24504e || this.f24505f != c2611i8.f24505f || this.f24506g != c2611i8.f24506g) {
            return false;
        }
        Uri uri = this.f24500a;
        if (uri == null ? c2611i8.f24500a != null : !uri.equals(c2611i8.f24500a)) {
            return false;
        }
        Uri uri2 = this.f24501b;
        if (uri2 == null ? c2611i8.f24501b != null : !uri2.equals(c2611i8.f24501b)) {
            return false;
        }
        if (this.f24502c != c2611i8.f24502c) {
            return false;
        }
        String str = this.f24503d;
        String str2 = c2611i8.f24503d;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        Uri uri = this.f24500a;
        int hashCode = (uri != null ? uri.hashCode() : 0) * 31;
        Uri uri2 = this.f24501b;
        int hashCode2 = (hashCode + (uri2 != null ? uri2.hashCode() : 0)) * 31;
        a aVar = this.f24502c;
        int hashCode3 = (hashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        String str = this.f24503d;
        return Long.valueOf(this.f24506g).hashCode() + ((((((hashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.f24504e) * 31) + this.f24505f) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastVideoFile{sourceVideoUri=");
        sb.append(this.f24500a);
        sb.append(", videoUri=");
        sb.append(this.f24501b);
        sb.append(", deliveryType=");
        sb.append(this.f24502c);
        sb.append(", fileType='");
        sb.append(this.f24503d);
        sb.append("', width=");
        sb.append(this.f24504e);
        sb.append(", height=");
        sb.append(this.f24505f);
        sb.append(", bitrate=");
        return AbstractC8432xM.m35721g(sb, this.f24506g, '}');
    }

    /* renamed from: a */
    private static a m12663a(String str) {
        if (StringUtils.isValidString(str)) {
            if ("progressive".equalsIgnoreCase(str)) {
                return a.Progressive;
            }
            if ("streaming".equalsIgnoreCase(str)) {
                return a.Streaming;
            }
        }
        return a.Progressive;
    }

    /* renamed from: a */
    private static long m12662a(C2818t8 c2818t8) {
        Map m15245a = c2818t8.m15245a();
        long parseLong = StringUtils.parseLong((String) m15245a.get("bitrate"), 0L);
        if (parseLong != 0) {
            return parseLong;
        }
        return (StringUtils.parseLong((String) m15245a.get("maxBitrate"), 0L) + StringUtils.parseLong((String) m15245a.get("minBitrate"), 0L)) / 2;
    }

    /* renamed from: a */
    public void m12666a(Uri uri) {
        this.f24501b = uri;
    }

    /* renamed from: a */
    public static C2611i8 m12665a(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "source_video_uri", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Uri parse = Uri.parse(string);
        if (TextUtils.isEmpty(JsonUtils.getString(jSONObject, "video_uri", null))) {
            return null;
        }
        Uri parse2 = Uri.parse(string);
        String string2 = JsonUtils.getString(jSONObject, "file_type", null);
        if (TextUtils.isEmpty(string2)) {
            return null;
        }
        a valueOf = a.valueOf(JsonUtils.getString(jSONObject, "delivery_type", a.Progressive.toString()));
        int i = JsonUtils.getInt(jSONObject, "width", 0);
        int i2 = JsonUtils.getInt(jSONObject, "height", 0);
        int i3 = JsonUtils.getInt(jSONObject, "bitrate", 0);
        C2611i8 c2611i8 = new C2611i8();
        c2611i8.f24500a = parse;
        c2611i8.f24501b = parse2;
        c2611i8.f24502c = valueOf;
        c2611i8.f24503d = string2;
        c2611i8.f24504e = i;
        c2611i8.f24505f = i2;
        c2611i8.f24506g = i3;
        return c2611i8;
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        Uri uri = this.f24500a;
        if (uri != null) {
            JsonUtils.putString(jSONObject, "source_video_uri", uri.toString());
        }
        Uri uri2 = this.f24501b;
        if (uri2 != null) {
            JsonUtils.putString(jSONObject, "video_uri", uri2.toString());
        }
        a aVar = this.f24502c;
        JsonUtils.putString(jSONObject, "delivery_type", aVar == null ? null : aVar.toString());
        JsonUtils.putString(jSONObject, "file_type", this.f24503d);
        JsonUtils.putInt(jSONObject, "width", this.f24504e);
        JsonUtils.putInt(jSONObject, "height", this.f24505f);
        JsonUtils.putLong(jSONObject, "bitrate", this.f24506g);
        return jSONObject;
    }
}
