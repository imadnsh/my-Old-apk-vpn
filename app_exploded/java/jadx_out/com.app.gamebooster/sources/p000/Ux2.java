package p000;

import android.content.res.Resources;
import android.graphics.Point;
import android.util.Log;
import android.view.WindowManager;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class Ux2 {

    /* renamed from: a */
    public static WindowManager f15892a;

    /* renamed from: b */
    public static final String[] f15893b = {"x", "y", "width", "height"};

    /* renamed from: c */
    public static float f15894c = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: a */
    public static JSONObject m7541a(int i, int i2, int i3, int i4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", i / f15894c);
            jSONObject.put("y", i2 / f15894c);
            jSONObject.put("width", i3 / f15894c);
            jSONObject.put("height", i4 / f15894c);
            return jSONObject;
        } catch (JSONException e) {
            Log.e("OMIDLIB", "Error with creating viewStateObject", e);
            return jSONObject;
        }
    }

    /* renamed from: b */
    public static void m7542b(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e) {
            Log.e("OMIDLIB", "JSONException during JSONObject.put for name [" + str + C5126m4.j.f36039e, e);
        }
    }

    /* renamed from: c */
    public static void m7543c(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
                jSONObject.put("childViews", optJSONArray);
            }
            optJSONArray.put(jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    public static void m7544d(JSONObject jSONObject) {
        float f;
        float f2;
        if (f15892a != null) {
            Point point = new Point(0, 0);
            f15892a.getDefaultDisplay().getRealSize(point);
            float f3 = point.x;
            float f4 = f15894c;
            f = f3 / f4;
            f2 = point.y / f4;
        } else {
            f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            f2 = 0.0f;
        }
        try {
            jSONObject.put("width", f);
            jSONObject.put("height", f2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e5 A[ORIG_RETURN, RETURN] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m7545e(org.json.JSONObject r7, org.json.JSONObject r8) {
        /*
            if (r7 != 0) goto L6
            if (r8 != 0) goto L6
            goto Le5
        L6:
            r0 = 0
            if (r7 == 0) goto Le7
            if (r8 != 0) goto Ld
            goto Le7
        Ld:
            r1 = r0
        Le:
            r2 = 4
            if (r1 >= r2) goto L26
            java.lang.String[] r2 = p000.Ux2.f15893b
            r2 = r2[r1]
            double r3 = r7.optDouble(r2)
            double r5 = r8.optDouble(r2)
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 == 0) goto L23
            goto Le7
        L23:
            int r1 = r1 + 1
            goto Le
        L26:
            java.lang.String r1 = "adSessionId"
            java.lang.String r2 = ""
            java.lang.String r3 = r7.optString(r1, r2)
            java.lang.String r1 = r8.optString(r1, r2)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto Le7
            java.lang.String r1 = "noOutputDevice"
            boolean r3 = r7.optBoolean(r1)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r8.optBoolean(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto Le7
            java.lang.String r1 = "hasWindowFocus"
            boolean r3 = r7.optBoolean(r1)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r8.optBoolean(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto Le7
            java.lang.String r1 = "isFriendlyObstructionFor"
            org.json.JSONArray r3 = r7.optJSONArray(r1)
            org.json.JSONArray r1 = r8.optJSONArray(r1)
            if (r3 != 0) goto L77
            if (r1 != 0) goto L77
            goto La5
        L77:
            if (r3 != 0) goto L7c
            if (r1 != 0) goto L7c
            goto L8c
        L7c:
            if (r3 == 0) goto Le7
            if (r1 != 0) goto L82
            goto Le7
        L82:
            int r4 = r3.length()
            int r5 = r1.length()
            if (r4 != r5) goto Le7
        L8c:
            r4 = r0
        L8d:
            int r5 = r3.length()
            if (r4 >= r5) goto La5
            java.lang.String r5 = r3.optString(r4, r2)
            java.lang.String r6 = r1.optString(r4, r2)
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto La2
            goto Le7
        La2:
            int r4 = r4 + 1
            goto L8d
        La5:
            java.lang.String r1 = "childViews"
            org.json.JSONArray r7 = r7.optJSONArray(r1)
            org.json.JSONArray r8 = r8.optJSONArray(r1)
            if (r7 != 0) goto Lb4
            if (r8 != 0) goto Lb4
            goto Le2
        Lb4:
            r1 = 0
            if (r7 != 0) goto Lba
            if (r8 != 0) goto Lba
            goto Lc9
        Lba:
            if (r7 == 0) goto Le3
            if (r8 != 0) goto Lbf
            goto Le3
        Lbf:
            int r2 = r7.length()
            int r3 = r8.length()
            if (r2 != r3) goto Le3
        Lc9:
            r2 = r1
        Lca:
            int r3 = r7.length()
            if (r2 >= r3) goto Le2
            org.json.JSONObject r3 = r7.optJSONObject(r2)
            org.json.JSONObject r4 = r8.optJSONObject(r2)
            boolean r3 = m7545e(r3, r4)
            if (r3 != 0) goto Ldf
            goto Le3
        Ldf:
            int r2 = r2 + 1
            goto Lca
        Le2:
            r1 = 1
        Le3:
            if (r1 == 0) goto Le7
        Le5:
            r7 = 1
            return r7
        Le7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Ux2.m7545e(org.json.JSONObject, org.json.JSONObject):boolean");
    }
}
