package p000;

import org.json.JSONObject;

/* renamed from: Js0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9176Js0 extends JSONObject {
    public C9176Js0(String str, C9446Os0 c9446Os0, String str2, String str3, String str4, boolean z) {
        put("app_id", str);
        put("device_type", ((C6630gT) c9446Os0.f11178b).m29774a().m32318a());
        put("player_id", str2);
        put("click_id", str3);
        put("variant_id", str4);
        if (z) {
            put("first_click", true);
        }
    }
}
