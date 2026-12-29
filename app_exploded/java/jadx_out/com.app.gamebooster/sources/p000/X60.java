package p000;

import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X60 extends AbstractC9625Sa1 {

    /* renamed from: a */
    public final /* synthetic */ int f17409a;

    /* renamed from: b */
    public final /* synthetic */ Z60 f17410b;

    public /* synthetic */ X60(Z60 z60, int i) {
        this.f17409a = i;
        this.f17410b = z60;
    }

    @Override // p000.AbstractC9625Sa1
    /* renamed from: b */
    public final void mo6744b(C9076Hw0 c9076Hw0, Object obj) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        switch (this.f17409a) {
            case 0:
                Z60 z60 = this.f17410b;
                synchronized (z60.f19014c) {
                    try {
                        try {
                            jSONObject = (JSONObject) obj;
                        } catch (Exception e) {
                            c9076Hw0.m3374y(e.toString());
                        }
                        if (jSONObject == null) {
                            throw new Exception("params must be an object { mode: string, filename: string }");
                        }
                        String optString = jSONObject.optString(C5126m4.a.f35779t);
                        if (optString == null) {
                            throw new Exception("missing params.mode");
                        }
                        String optString2 = jSONObject.optString("filename");
                        if (optString2 == null) {
                            throw new Exception("missing params.filename");
                        }
                        if (!optString.equals(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ)) {
                            throw new IllegalArgumentException("unsupported mode: ".concat(optString).toString());
                        }
                        c9076Hw0.m3348O(Integer.valueOf(Z60.m8816a(z60, optString2)));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                Z60 z602 = this.f17410b;
                synchronized (z602.f19014c) {
                    try {
                        try {
                        } catch (Exception e2) {
                            c9076Hw0.m3374y(e2.toString());
                        }
                        if (!(obj instanceof Number)) {
                            throw new Exception("params must be a file handle");
                        }
                        Y60 y60 = (Y60) z602.f19014c.get(obj);
                        if (y60 == null) {
                            throw new Exception("invalid file handle, it might have timed out");
                        }
                        Cg2.m1334m(z602.f19014c).remove(obj);
                        y60.f18259a.close();
                        c9076Hw0.m3348O("");
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            default:
                Z60 z603 = this.f17410b;
                synchronized (z603.f19014c) {
                    try {
                        jSONObject2 = (JSONObject) obj;
                    } catch (Exception e3) {
                        c9076Hw0.m3374y(e3.toString());
                    } finally {
                    }
                    if (jSONObject2 == null) {
                        throw new Exception("params must be an object { file: handle, size: number }");
                    }
                    int optInt = jSONObject2.optInt("file");
                    if (optInt == 0) {
                        throw new Exception("invalid or missing file handle");
                    }
                    int optInt2 = jSONObject2.optInt("size");
                    if (optInt2 == 0) {
                        throw new Exception("invalid or missing read size");
                    }
                    Y60 y602 = (Y60) z603.f19014c.get(Integer.valueOf(optInt));
                    if (y602 == null) {
                        throw new Exception("invalid file handle, it might have timed out");
                    }
                    c9076Hw0.m3348O(y602.m8443a(optInt2));
                }
                return;
        }
    }
}
