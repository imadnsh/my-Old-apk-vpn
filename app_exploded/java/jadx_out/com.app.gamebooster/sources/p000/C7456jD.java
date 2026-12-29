package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.HashMap;

/* renamed from: jD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7456jD implements Continuation, InterfaceC14025yK1, InterfaceC13171t42 {

    /* renamed from: a */
    public final /* synthetic */ long f49879a;

    /* renamed from: b */
    public final /* synthetic */ Object f49880b;

    /* renamed from: c */
    public final /* synthetic */ Object f49881c;

    public /* synthetic */ C7456jD(ConfigFetchHandler configFetchHandler, long j, HashMap hashMap) {
        this.f49880b = configFetchHandler;
        this.f49879a = j;
        this.f49881c = hashMap;
    }

    @Override // p000.InterfaceC14025yK1
    public Object apply(Object obj) {
        String str = (String) this.f49880b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i = ((VR0) this.f49881c).f16261a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.f49879a;
            if (z) {
                sQLiteDatabase.execSQL(AbstractC9327Mm1.m4806m(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(i)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // p000.InterfaceC13171t42
    public Object execute() {
        C14250zk2 c14250zk2 = (C14250zk2) this.f49880b;
        C1572Xk c1572Xk = (C1572Xk) this.f49881c;
        H20 h20 = c14250zk2.f62001c;
        long mo943b = c14250zk2.f62005g.mo943b() + this.f49879a;
        AK1 ak1 = (AK1) h20;
        ak1.getClass();
        ak1.m151g(new IN0(mo943b, c1572Xk));
        return null;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Task lambda$fetch$0;
        lambda$fetch$0 = ((ConfigFetchHandler) this.f49880b).lambda$fetch$0(this.f49879a, (HashMap) this.f49881c, task);
        return lambda$fetch$0;
    }

    public /* synthetic */ C7456jD(Object obj, long j, Object obj2) {
        this.f49880b = obj;
        this.f49881c = obj2;
        this.f49879a = j;
    }
}
