package p000;

import android.content.Context;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Room.AppDatabase;
import com.speedchecker.android.sdk.Workers.PassiveWorker;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: is2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11502is2 {
    /* renamed from: a */
    public static void m31344a(Context context, Integer num) {
        ArrayList<Gw2> m8350d;
        Xx2 mo27047c = AppDatabase.m27046d(context).mo27047c();
        try {
            m8350d = mo27047c.m8350d();
        } catch (OutOfMemoryError unused) {
            mo27047c.m8353l(System.currentTimeMillis() - 259200000);
            m8350d = mo27047c.m8350d();
        }
        ArrayList arrayList = new ArrayList();
        for (Gw2 gw2 : m8350d) {
            EDebug.m27038l(gw2.f5374b + C5626m.f40461ad + gw2.f5375c);
            if (System.currentTimeMillis() - gw2.f5374b > 604800000) {
                mo27047c.m8325B(gw2);
            } else if (gw2.f5375c.contentEquals("logPassive")) {
                arrayList.add(gw2);
            }
        }
        if (arrayList.size() >= num.intValue()) {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < num.intValue(); i++) {
                try {
                    jSONArray.put(new JSONObject(((Gw2) arrayList.get(i)).f5376d));
                    arrayList2.add((Gw2) arrayList.get(i));
                } catch (JSONException e) {
                    EDebug.m27040l(e);
                }
            }
            if (PassiveWorker.m27069a(context, jSONArray.toString())) {
                mo27047c.m8325B((Gw2[]) arrayList2.toArray(new Gw2[arrayList2.size()]));
                EDebug.m27038l("PassiveMeasurements:SENT SUCCESS");
            } else {
                EDebug.m27038l("PassiveMeasurements:SENT FAILED");
            }
            arrayList2.clear();
        }
    }

    /* renamed from: b */
    public static List m31345b(ReadableMap readableMap, String str) {
        String string;
        ReadableArray array = readableMap.getArray(str);
        if (array == null) {
            return C12994s00.f56619a;
        }
        ArrayList arrayList = new ArrayList(array.size());
        int size = array.size();
        for (int i = 0; i < size; i++) {
            if (array.getType(i) == ReadableType.String && (string = array.getString(i)) != null) {
                arrayList.add(string);
            }
        }
        return arrayList;
    }
}
