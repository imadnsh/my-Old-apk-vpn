package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import javax.inject.Provider;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AK1 implements H20, InterfaceC13334u42, InterfaceC0998Ox {

    /* renamed from: f */
    public static final L00 f169f = new L00("proto");

    /* renamed from: a */
    public final C12889rM1 f170a;

    /* renamed from: b */
    public final InterfaceC0128By f171b;

    /* renamed from: c */
    public final InterfaceC0128By f172c;

    /* renamed from: d */
    public final C0918Nk f173d;

    /* renamed from: e */
    public final Provider f174e;

    public AK1(InterfaceC0128By interfaceC0128By, InterfaceC0128By interfaceC0128By2, C0918Nk c0918Nk, C12889rM1 c12889rM1, Provider provider) {
        this.f170a = c12889rM1;
        this.f171b = interfaceC0128By;
        this.f172c = interfaceC0128By2;
        this.f173d = c0918Nk;
        this.f174e = provider;
    }

    /* renamed from: A */
    public static String m147A(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((C1312Tk) it.next()).f14971a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: C */
    public static Object m148C(Cursor cursor, InterfaceC14025yK1 interfaceC14025yK1) {
        try {
            return interfaceC14025yK1.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: e */
    public static Long m149e(SQLiteDatabase sQLiteDatabase, C1572Xk c1572Xk) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(c1572Xk.f17937a, String.valueOf(AbstractC10686ds1.m28930a(c1572Xk.f17939c))));
        byte[] bArr = c1572Xk.f17938b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !query.moveToNext() ? null : Long.valueOf(query.getLong(0));
        } finally {
            query.close();
        }
    }

    /* renamed from: c */
    public final SQLiteDatabase m150c() {
        C12889rM1 c12889rM1 = this.f170a;
        Objects.requireNonNull(c12889rM1);
        InterfaceC0128By interfaceC0128By = this.f172c;
        long mo943b = interfaceC0128By.mo943b();
        while (true) {
            try {
                return c12889rM1.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (interfaceC0128By.mo943b() >= this.f173d.f10412c + mo943b) {
                    throw new SynchronizationException("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f170a.close();
    }

    /* renamed from: g */
    public final Object m151g(InterfaceC14025yK1 interfaceC14025yK1) {
        SQLiteDatabase m150c = m150c();
        m150c.beginTransaction();
        try {
            Object apply = interfaceC14025yK1.apply(m150c);
            m150c.setTransactionSuccessful();
            return apply;
        } finally {
            m150c.endTransaction();
        }
    }

    /* renamed from: h */
    public final ArrayList m152h(SQLiteDatabase sQLiteDatabase, C1572Xk c1572Xk, int i) {
        ArrayList arrayList = new ArrayList();
        Long m149e = m149e(sQLiteDatabase, c1572Xk);
        if (m149e == null) {
            return arrayList;
        }
        m148C(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", HandleInvocationsFromAdViewer.KEY_PAYLOAD, BackendInternalErrorDeserializer.CODE, "inline"}, "context_id = ?", new String[]{m149e.toString()}, null, null, null, String.valueOf(i)), new C1531X5(this, arrayList, c1572Xk, 12));
        return arrayList;
    }

    /* renamed from: i */
    public final void m153i(long j, VR0 vr0, String str) {
        m151g(new C7456jD(str, j, vr0));
    }

    /* renamed from: p */
    public final Object m154p(InterfaceC13171t42 interfaceC13171t42) {
        SQLiteDatabase m150c = m150c();
        InterfaceC0128By interfaceC0128By = this.f172c;
        long mo943b = interfaceC0128By.mo943b();
        while (true) {
            try {
                m150c.beginTransaction();
                try {
                    Object execute = interfaceC13171t42.execute();
                    m150c.setTransactionSuccessful();
                    return execute;
                } finally {
                    m150c.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (interfaceC0128By.mo943b() >= this.f173d.f10412c + mo943b) {
                    throw new SynchronizationException("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
