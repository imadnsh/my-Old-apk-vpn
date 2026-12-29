package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import com.ironsource.C5087k6;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.N4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3525N4 implements InterfaceC3579Q4 {

    /* renamed from: a */
    private final SharedPreferences f29002a;

    /* renamed from: b */
    private final SharedPreferences.Editor f29003b;

    public C3525N4(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, C5087k6.c.f35393b);
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f29002a = sharedPreferences;
        this.f29003b = sharedPreferences.edit();
    }

    @Override // com.ironsource.InterfaceC3579Q4
    /* renamed from: a */
    public String mo19100a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "key");
        try {
            return this.f29002a.getString(str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ironsource.InterfaceC3579Q4
    public Map<String, ?> allData() {
        Map<String, ?> all = this.f29002a.getAll();
        AbstractC10379bz0.m10864p(all, "getAll(...)");
        return all;
    }

    @Override // com.ironsource.InterfaceC3579Q4
    /* renamed from: b */
    public void mo19102b(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(str2, "value");
        this.f29003b.putString(str, str2).apply();
    }

    @Override // com.ironsource.InterfaceC3579Q4
    /* renamed from: a */
    public void mo19101a(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        this.f29003b.remove(str).apply();
    }
}
