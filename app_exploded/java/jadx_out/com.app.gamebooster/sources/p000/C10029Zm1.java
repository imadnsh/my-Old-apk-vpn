package p000;

import android.content.Context;
import android.os.AsyncTask;

/* renamed from: Zm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10029Zm1 extends C13040sG1 {

    /* renamed from: b */
    public final C8438xS f19577b;

    public C10029Zm1(Context context) {
        AbstractC10379bz0.m10865q(context, "applicationContext");
        SharedPreferencesOnSharedPreferenceChangeListenerC7806oS sharedPreferencesOnSharedPreferenceChangeListenerC7806oS = new SharedPreferencesOnSharedPreferenceChangeListenerC7806oS(context, new C10737e91());
        this.f19577b = new C8438xS(sharedPreferencesOnSharedPreferenceChangeListenerC7806oS, context, sharedPreferencesOnSharedPreferenceChangeListenerC7806oS.f53998c);
    }

    @Override // p000.C13040sG1, p000.InterfaceC0096BS
    /* renamed from: c */
    public final void mo604c() {
        C8438xS c8438xS = this.f19577b;
        c8438xS.getClass();
        new AsyncTaskC8237uS(c8438xS, 0).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @Override // p000.C13040sG1, p000.InterfaceC0096BS
    /* renamed from: q */
    public final void mo618q() {
        C8438xS c8438xS = this.f19577b;
        if (c8438xS.f60385i != null) {
            AbstractC13498v50.m35073s("ReactNative", "Inspector connection already open, nooping.");
        } else {
            new AsyncTaskC8237uS(c8438xS, 2).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }
}
