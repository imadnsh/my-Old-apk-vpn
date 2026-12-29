package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.UUID;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ʋ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC3994 {

    /* renamed from: ﾒ */
    public static final String f31366 = StringFog.decrypt("YOF1Oy4YTC524H8kIw0HLXrq\n", "E44aVkJ5Ykk=\n");

    /* renamed from: ﾒ */
    public static String m20607(Context context) {
        String string = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), StringFog.decrypt("y9ZHkCYuW/7D3A==\n", "qrgj4klHP6E=\n"));
        if (string != null) {
            return string;
        }
        AbstractC4050.m20618(StringFog.decrypt("vdTxTayTLr275clrnLcK+afv23qMoT/vkeHfeoyrDPiH\n", "9Ie6COnFb50=\n"), StringFog.decrypt("sTYmQKLiiRjSPzZYpeSOLbwdAWOPyPEltndzebXlwAvSPjZCo/7PGJc9c0Wiog==\n", "8llTLMaMrmw=\n"));
        SharedPreferences sharedPreferences = context.getSharedPreferences(StringFog.decrypt("Vbp21bFiuBAIqns=\n", "Js4Zp9RM02Y=\n"), 0);
        String str = f31366;
        String string2 = sharedPreferences.getString(str, null);
        if (!TextUtils.isEmpty(string2)) {
            return string2;
        }
        String uuid = UUID.randomUUID().toString();
        sharedPreferences.edit().putString(str, uuid).commit();
        return uuid;
    }
}
