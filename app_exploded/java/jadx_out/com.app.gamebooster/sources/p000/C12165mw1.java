package p000;

import android.view.ActionMode;
import android.view.MenuItem;
import android.webkit.ValueCallback;
import com.facebook.react.bridge.WritableMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: mw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12165mw1 implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ MenuItem f52826a;

    /* renamed from: b */
    public final /* synthetic */ WritableMap f52827b;

    /* renamed from: c */
    public final /* synthetic */ ActionMode f52828c;

    /* renamed from: d */
    public final /* synthetic */ C12328nw1 f52829d;

    public C12165mw1(C12328nw1 c12328nw1, MenuItem menuItem, WritableMap writableMap, ActionMode actionMode) {
        this.f52829d = c12328nw1;
        this.f52826a = menuItem;
        this.f52827b = writableMap;
        this.f52828c = actionMode;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str;
        String str2 = (String) obj;
        C12657pw1 c12657pw1 = this.f52829d.f53640b;
        Map map = (Map) c12657pw1.f55224n.get(this.f52826a.getItemId());
        String str3 = (String) map.get("label");
        WritableMap writableMap = this.f52827b;
        writableMap.putString("label", str3);
        writableMap.putString("key", (String) map.get("key"));
        try {
            str = new JSONObject(str2).getString("selection");
        } catch (JSONException unused) {
            str = "";
        }
        writableMap.putString("selectedText", str);
        c12657pw1.m33450a(c12657pw1, new C13152sy1(LV1.m4350F(c12657pw1), C8699Aw1.m391a(c12657pw1), writableMap, 2));
        this.f52828c.finish();
    }
}
