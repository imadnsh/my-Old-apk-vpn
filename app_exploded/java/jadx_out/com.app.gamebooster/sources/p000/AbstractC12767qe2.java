package p000;

import android.app.Activity;
import android.content.Intent;
import com.app.gamebooster.SoftrouterService;
import io.sentry.android.core.AbstractC6925S;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: qe2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12767qe2 {

    /* renamed from: a */
    public static final ConcurrentHashMap f55702a = new ConcurrentHashMap();

    /* renamed from: b */
    public static volatile String f55703b;

    /* renamed from: a */
    public static final void m33565a(Activity activity, String str) {
        f55703b = str;
        if (activity == null) {
            return;
        }
        int i = SoftrouterService.f26608j;
        C7473jU c7473jU = C8364wN.f59684g;
        if (c7473jU == null) {
            throw new IllegalStateException("KoinApplication has not been started");
        }
        EnumC11822kq2 enumC11822kq2 = (EnumC11822kq2) ((C11985lq2) AbstractC0804Lz.m4589f(IF1.f6249a, C11985lq2.class, (C13052sM1) ((C1320Ts) c7473jU.f50020b).f15041e, null, null)).f51874f.f58302a.getValue();
        enumC11822kq2.getClass();
        if (enumC11822kq2 != EnumC11822kq2.f51182a) {
            Intent intent = new Intent(activity, (Class<?>) SoftrouterService.class);
            intent.setAction("com.app.gamebooster.LANGUAGE_CHANGE");
            activity.startForegroundService(intent);
        }
    }

    /* renamed from: b */
    public static final void m33566b(String str, String str2) {
        try {
            f55702a.put(str, new JSONObject(str2));
        } catch (JSONException e) {
            AbstractC6925S.m30751h("Translator", "Ignoring malformed translation data for '" + str + "': " + e.getMessage());
        }
    }
}
