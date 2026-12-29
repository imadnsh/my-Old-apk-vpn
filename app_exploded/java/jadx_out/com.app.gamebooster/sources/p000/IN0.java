package p000;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.adapty.errors.AdaptyError;
import com.adapty.internal.utils.LifecycleAwareRequestRunner;
import com.adapty.utils.ErrorCallback;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.instrumentation.file.C7206d;
import io.sentry.instrumentation.file.InterfaceC7203a;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class IN0 implements ErrorCallback, InterfaceC14025yK1, InterfaceC7203a {

    /* renamed from: a */
    public final /* synthetic */ long f6343a;

    /* renamed from: b */
    public final /* synthetic */ Object f6344b;

    public /* synthetic */ IN0(long j, C1572Xk c1572Xk) {
        this.f6343a = j;
        this.f6344b = c1572Xk;
    }

    @Override // p000.InterfaceC14025yK1
    public Object apply(Object obj) {
        C1572Xk c1572Xk = (C1572Xk) this.f6344b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f6343a));
        String str = c1572Xk.f17937a;
        EnumC10196as1 enumC10196as1 = c1572Xk.f17939c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC10686ds1.m28930a(enumC10196as1))}) < 1) {
            contentValues.put("backend_name", c1572Xk.f17937a);
            contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(AbstractC10686ds1.m28930a(enumC10196as1)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // io.sentry.instrumentation.file.InterfaceC7203a
    public Object call() {
        C7206d c7206d = (C7206d) this.f6344b;
        return Long.valueOf(c7206d.f48795a.skip(this.f6343a));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.adapty.utils.Callback
    public void onResult(AdaptyError adaptyError) {
        LifecycleAwareRequestRunner.handleAppOpenedEvent$lambda$1((LifecycleAwareRequestRunner) this.f6344b, this.f6343a, adaptyError);
    }

    public /* synthetic */ IN0(Object obj, long j) {
        this.f6344b = obj;
        this.f6343a = j;
    }
}
