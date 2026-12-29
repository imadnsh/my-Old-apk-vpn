package com.applovin.impl;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.p7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2717p7 {

    /* renamed from: a */
    private final Intent f25236a = new Intent();

    /* renamed from: a */
    public C2717p7 m13705a(String str, String str2) {
        boolean isValidString = StringUtils.isValidString(str);
        boolean isValidString2 = StringUtils.isValidString(str2);
        if (isValidString && isValidString2) {
            this.f25236a.setDataAndType(Uri.parse(str), str2);
            return this;
        }
        if (isValidString) {
            this.f25236a.setData(Uri.parse(str));
            return this;
        }
        if (isValidString2) {
            this.f25236a.setType(str2);
        }
        return this;
    }

    /* renamed from: b */
    public C2717p7 m13707b(String str) {
        if (StringUtils.isValidString(str)) {
            this.f25236a.addFlags(Integer.parseInt(str));
        }
        return this;
    }

    /* renamed from: c */
    public Intent m13709c(String str) {
        Intent createChooser = Intent.createChooser(this.f25236a, StringUtils.emptyIfNull(str));
        createChooser.addFlags(this.f25236a.getFlags());
        return createChooser;
    }

    /* renamed from: d */
    public C2717p7 m13710d(String str) {
        if (StringUtils.isValidString(str)) {
            this.f25236a.setAction(str);
        }
        return this;
    }

    /* renamed from: e */
    public C2717p7 m13711e(String str) {
        if (StringUtils.isValidString(str)) {
            this.f25236a.putExtras(JsonUtils.toBundle(JsonUtils.jsonObjectFromJsonString(str, new JSONObject())));
        }
        return this;
    }

    /* renamed from: f */
    public C2717p7 m13712f(String str) {
        if (StringUtils.isValidString(str) && AbstractC2710p0.m13664f()) {
            this.f25236a.setIdentifier(str);
        }
        return this;
    }

    /* renamed from: g */
    public C2717p7 m13713g(String str) {
        if (StringUtils.isValidString(str)) {
            this.f25236a.setSelector(new Intent(str));
        }
        return this;
    }

    /* renamed from: h */
    public C2717p7 m13714h(String str) {
        if (StringUtils.isValidString(str)) {
            String[] split = str.split(",");
            if (split.length == 4) {
                this.f25236a.setSourceBounds(new Rect(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), Integer.parseInt(split[3])));
            }
        }
        return this;
    }

    /* renamed from: b */
    public C2717p7 m13708b(String str, String str2, String str3) {
        if (StringUtils.isValidString(str)) {
            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
            if (unflattenFromString != null) {
                this.f25236a.setComponent(unflattenFromString);
                return this;
            }
        } else {
            if (StringUtils.isValidString(str2) && StringUtils.isValidString(str3)) {
                this.f25236a.setClassName(str3, str2);
                return this;
            }
            if (StringUtils.isValidString(str3)) {
                this.f25236a.setPackage(str3);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2717p7 m13704a(String str) {
        if (StringUtils.isValidString(str)) {
            for (String str2 : str.split(",")) {
                this.f25236a.addCategory(str2);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C2717p7 m13706a(String str, String str2, String str3) {
        ClipData newRawUri;
        if (StringUtils.isValidString(str)) {
            Uri parse = Uri.parse(str);
            if (StringUtils.isValidString(str2)) {
                newRawUri = new ClipData(new ClipDescription(StringUtils.emptyIfNull(str3), new String[]{str2}), new ClipData.Item(parse));
            } else {
                newRawUri = ClipData.newRawUri(StringUtils.emptyIfNull(str3), parse);
            }
            this.f25236a.setClipData(newRawUri);
        }
        return this;
    }

    /* renamed from: a */
    public Intent m13703a() {
        return this.f25236a;
    }
}
