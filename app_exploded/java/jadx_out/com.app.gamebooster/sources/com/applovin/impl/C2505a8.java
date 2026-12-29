package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.a8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2505a8 implements InterfaceC2834v4 {

    /* renamed from: a */
    public final Set f23187a = new HashSet();

    /* renamed from: b */
    public final Set f23188b = new HashSet();

    /* renamed from: c */
    private Uri f23189c;

    /* renamed from: d */
    private Uri f23190d;

    /* renamed from: e */
    private int f23191e;

    /* renamed from: f */
    private int f23192f;

    /* renamed from: a */
    public static C2505a8 m11575a(C2818t8 c2818t8, C2782l c2782l) {
        if (c2818t8 == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        C2818t8 m15248c = c2818t8.m15248c("StaticResource");
        if (m15248c == null || !URLUtil.isValidUrl(m15248c.m15250d())) {
            c2782l.m14635Q();
            if (!C2803p.m15039a()) {
                return null;
            }
            c2782l.m14635Q().m15053b("VastIndustryIcon", "Unable to create industry icon.  No valid image URL found.");
            return null;
        }
        C2505a8 c2505a8 = new C2505a8();
        c2505a8.f23189c = Uri.parse(m15248c.m15250d());
        C2818t8 m15246b = c2818t8.m15246b("IconClickThrough");
        if (m15246b != null && URLUtil.isValidUrl(m15246b.m15250d())) {
            c2505a8.f23190d = Uri.parse(m15246b.m15250d());
        }
        String str = (String) c2818t8.m15245a().get("width");
        int i = 0;
        int parseInt = (str == null || Integer.parseInt(str) <= 0) ? 0 : Integer.parseInt(str);
        String str2 = (String) c2818t8.m15245a().get("height");
        if (str2 != null && Integer.parseInt(str2) > 0) {
            i = Integer.parseInt(str2);
        }
        int intValue = ((Integer) c2782l.m14652a(C2548c5.f23688g5)).intValue();
        if (parseInt <= 0 || i <= 0) {
            c2505a8.f23192f = intValue;
            c2505a8.f23191e = intValue;
            return c2505a8;
        }
        double d = parseInt / i;
        int min = Math.min(Math.max(parseInt, i), intValue);
        if (parseInt >= i) {
            c2505a8.f23191e = min;
            c2505a8.f23192f = (int) (min / d);
            return c2505a8;
        }
        c2505a8.f23192f = min;
        c2505a8.f23191e = (int) (min * d);
        return c2505a8;
    }

    /* renamed from: b */
    public Set m11578b() {
        return this.f23187a;
    }

    /* renamed from: c */
    public Uri m11579c() {
        return this.f23190d;
    }

    /* renamed from: d */
    public int m11580d() {
        return this.f23192f;
    }

    /* renamed from: e */
    public Uri m11581e() {
        return this.f23189c;
    }

    /* renamed from: f */
    public Set m11582f() {
        return this.f23188b;
    }

    /* renamed from: g */
    public int m11583g() {
        return this.f23191e;
    }

    public String toString() {
        return "VastIndustryIcon{imageUri='" + m11581e() + "', clickUri='" + m11579c() + "', width=" + m11583g() + ", height=" + m11580d() + "}";
    }

    /* renamed from: a */
    public static ImageView m11574a(Uri uri, Context context, C2782l c2782l) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClickable(true);
        imageView.setVisibility(8);
        ImageViewUtils.setImageUri(imageView, uri, c2782l);
        return imageView;
    }

    /* renamed from: a */
    public static C2505a8 m11576a(JSONObject jSONObject, C2782l c2782l) {
        C2571e8 m12175a;
        C2571e8 m12175a2;
        if (jSONObject == null) {
            return null;
        }
        C2505a8 c2505a8 = new C2505a8();
        String string = JsonUtils.getString(jSONObject, "image_uri", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        c2505a8.f23189c = Uri.parse(string);
        JSONArray m34595m = AbstractC13186t92.m34595m("click_trackers", jSONObject);
        for (int i = 0; i < m34595m.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(m34595m, i, (JSONObject) null);
            if (jSONObject2 != null && (m12175a2 = C2571e8.m12175a(jSONObject2, c2782l)) != null) {
                c2505a8.f23187a.add(m12175a2);
            }
        }
        JSONArray m34595m2 = AbstractC13186t92.m34595m("view_trackers", jSONObject);
        for (int i2 = 0; i2 < m34595m2.length(); i2++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(m34595m2, i2, (JSONObject) null);
            if (jSONObject3 != null && (m12175a = C2571e8.m12175a(jSONObject3, c2782l)) != null) {
                c2505a8.f23188b.add(m12175a);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "click_uri", null);
        c2505a8.f23190d = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        c2505a8.f23191e = JsonUtils.getInt(jSONObject, "width", 0);
        c2505a8.f23192f = JsonUtils.getInt(jSONObject, "height", 0);
        return c2505a8;
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f23187a.iterator();
        while (it.hasNext()) {
            jSONArray.put(((C2571e8) it.next()).mo11577a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = this.f23188b.iterator();
        while (it2.hasNext()) {
            jSONArray.put(((C2571e8) it2.next()).mo11577a());
        }
        JsonUtils.putJsonArray(jSONObject, "view_trackers", jSONArray2);
        Uri uri = this.f23189c;
        JsonUtils.putString(jSONObject, "image_uri", uri == null ? null : uri.toString());
        Uri uri2 = this.f23190d;
        JsonUtils.putString(jSONObject, "click_uri", uri2 != null ? uri2.toString() : null);
        JsonUtils.putInt(jSONObject, "width", this.f23191e);
        JsonUtils.putInt(jSONObject, "height", this.f23192f);
        return jSONObject;
    }
}
