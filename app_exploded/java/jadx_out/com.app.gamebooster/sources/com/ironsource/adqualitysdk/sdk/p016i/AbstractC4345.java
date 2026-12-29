package com.ironsource.adqualitysdk.sdk.p016i;

import android.util.Log;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᑉ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC4345 extends RuntimeException {

    /* renamed from: ｋ */
    public final Throwable f32555;

    /* renamed from: ﾇ */
    public final AbstractC4787 f32556;

    /* renamed from: ﾒ */
    public final String f32557;

    public AbstractC4345(String str, AbstractC4787 abstractC4787, Throwable th) {
        this.f32557 = str;
        this.f32556 = abstractC4787;
        this.f32555 = th;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(mo20492());
        sb.append(StringFog.decrypt("FZI=\n", "L7LWfXbSpD8=\n"));
        sb.append(this.f32557);
        sb.append('\n');
        sb.append(this.f32556);
        if (this.f32555 != null) {
            str = StringFog.decrypt("gjKlHjITQi/qCP5L\n", "iHHEa0F2Jg8=\n") + Log.getStackTraceString(this.f32555);
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: ﾒ */
    public abstract String mo20492();

    /* renamed from: ﾒ */
    public final void m20744(String str) {
        AbstractC4455.m20810(str, this.f32557, null, this);
    }
}
