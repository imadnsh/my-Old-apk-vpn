package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.P8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3565P8 extends File {
    public C3565P8(String str, String str2) {
        super(str, str2);
    }

    /* renamed from: a */
    public JSONObject m19317a() throws JSONException {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put("name", getName());
        jsonObjectInit.put("path", getPath());
        jsonObjectInit.put("lastModified", lastModified());
        if (isFile()) {
            jsonObjectInit.put("size", length());
        }
        return jsonObjectInit;
    }

    @Override // java.io.File
    public String toString() {
        return "ISNFile(name: " + getName() + ", path: " + getPath() + ", isFile: " + isFile() + ", isDirectory: " + isDirectory() + ", lastModified: " + lastModified() + ", length: " + length() + ")";
    }

    public C3565P8(String str) {
        super(str);
    }
}
