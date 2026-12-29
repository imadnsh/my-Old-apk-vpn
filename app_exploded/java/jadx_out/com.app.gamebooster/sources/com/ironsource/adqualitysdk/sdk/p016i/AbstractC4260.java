package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.র */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC4260 {

    /* renamed from: ﾒ */
    public static final String f32258 = StringFog.decrypt("MwU18L6UqLk=\n", "cnVFpcr9xMo=\n");

    /* renamed from: ﾇ */
    public static final String f32257 = StringFog.decrypt("dKI=\n", "BMzy9OtHMdM=\n");

    /* renamed from: ｋ */
    public static final String f32256 = StringFog.decrypt("DMI=\n", "b6QnZBh68sY=\n");

    /* renamed from: ﻛ */
    public static final String f32255 = StringFog.decrypt("+g4=\n", "jG1NovTmqhk=\n");

    /* renamed from: ﻐ */
    public static final String f32254 = StringFog.decrypt("DjQ=\n", "eFo8R7KT2HQ=\n");

    /* renamed from: ﻏ */
    public static final String f32253 = StringFog.decrypt("ysk=\n", "rqcK7m6XuLU=\n");

    /* renamed from: ﺙ */
    public static final String f32252 = StringFog.decrypt("Ig==\n", "V6MSh+dIWlU=\n");

    /* renamed from: ﱡ */
    public static final String f32251 = StringFog.decrypt("BA==\n", "ZdkDKFdl3K0=\n");

    /* renamed from: ﱟ */
    public static final String f32250 = StringFog.decrypt("cw==\n", "HTvve0x1FbU=\n");

    /* renamed from: ﾒ */
    public static void m20721(Context context, JSONObject jSONObject) {
        String packageName = context.getPackageName();
        try {
            jSONObject.put(f32257, packageName);
        } catch (JSONException e) {
            String str = f32258;
            AbstractC4050.m20627(str, str, StringFog.decrypt("G5KoEAYAGJB4nLkYQgxKijyRuDUGTlaKPpL9CA1OVZc3kw==\n", "WP3dfGJuP+Q=\n"), e, null, false);
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            jSONObject.put(f32256, packageManager.getInstallerPackageName(packageName));
        } catch (JSONException e2) {
            AbstractC4050.m20619(f32258, StringFog.decrypt("EbYIIrzfFAtyuBkq+NhdDCa4ESK9wxMPM7oWL7/UExEztBhurN4TFSG2E2D41EENPatHbg==\n", "Utl9TtixM38=\n") + e2.getLocalizedMessage());
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            jSONObject.put(f32255, Integer.toString(packageInfo.versionCode));
            jSONObject.put(f32254, packageInfo.versionName);
        } catch (PackageManager.NameNotFoundException e3) {
            String str2 = f32258;
            StringBuilder m20707 = AbstractC4229.m20707("/G0Fj6vt0uefZRWX7/OU8NRjF4bv7pT93mUVke/lmuGf\n", "vwJw48+D9ZM=\n", new StringBuilder(), packageName);
            m20707.append(StringFog.decrypt("u3517fIpEgahcw==\n", "m1NViIBbfXQ=\n"));
            m20707.append(e3.getLocalizedMessage());
            AbstractC4050.m20619(str2, m20707.toString());
        } catch (JSONException e4) {
            AbstractC4050.m20619(f32258, StringFog.decrypt("IVeozNqkbJNCWbnEnqs7l0JOuNLNoySJQlGzxtHqP4hCUq7P0ORrghBKstKE6g==\n", "YjjdoL7KS+c=\n") + e4.getLocalizedMessage());
        }
        try {
            jSONObject.put(f32253, packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString());
        } catch (PackageManager.NameNotFoundException e5) {
            String str3 = f32258;
            StringBuilder m207072 = AbstractC4229.m20707("/p2F0vHFYiidlZXKtdskP9aTl9u1xiQy3JWVzLXNKi6d\n", "vfLwvpWrRVw=\n", new StringBuilder(), packageName);
            m207072.append(StringFog.decrypt("90hDRrb8FXTtRQ==\n", "12VjI8SOegY=\n"));
            m207072.append(e5.getLocalizedMessage());
            AbstractC4050.m20619(str3, m207072.toString());
        } catch (JSONException e6) {
            AbstractC4050.m20619(f32258, StringFog.decrypt("9rt+9ZhTo1CVtW/93Fz0VJW6avSZHe1K07sr7ZMd7lfauiW5mU/2S8fuKw==\n", "tdQLmfw9hCQ=\n") + e6.getLocalizedMessage());
        }
    }

    /* renamed from: ﾒ */
    public static String m20720(Context context) {
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        try {
            return packageManager.getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            String str = f32258;
            StringBuilder m20707 = AbstractC4229.m20707("dabtMKjoR0IWrv0o7PYBVV2o/zns6wFYV679LuzgD0QW\n", "NsmYXMyGYDY=\n", new StringBuilder(), packageName);
            m20707.append(StringFog.decrypt("8WpErrWSKqjrZw==\n", "0Udky8fgRdo=\n"));
            m20707.append(e.getLocalizedMessage());
            AbstractC4050.m20619(str, m20707.toString());
            return null;
        }
    }
}
