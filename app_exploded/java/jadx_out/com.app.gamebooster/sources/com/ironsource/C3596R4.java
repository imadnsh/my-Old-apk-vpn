package com.ironsource;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.provider.BaseColumns;

/* renamed from: com.ironsource.R4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3596R4 extends SQLiteOpenHelper implements InterfaceC3635T7 {

    /* renamed from: f */
    private static C3596R4 f29642f = null;

    /* renamed from: g */
    private static final String f29643g = " TEXT";

    /* renamed from: h */
    private static final String f29644h = " INTEGER";

    /* renamed from: i */
    private static final String f29645i = ",";

    /* renamed from: a */
    private final C3614S4 f29646a;

    /* renamed from: b */
    private final int f29647b;

    /* renamed from: c */
    private final int f29648c;

    /* renamed from: d */
    private final String f29649d;

    /* renamed from: e */
    private final String f29650e;

    /* renamed from: com.ironsource.R4$a */
    public static abstract class a implements BaseColumns {

        /* renamed from: a */
        public static final String f29651a = "events";

        /* renamed from: b */
        public static final int f29652b = 4;

        /* renamed from: c */
        public static final String f29653c = "eventid";

        /* renamed from: d */
        public static final String f29654d = "timestamp";

        /* renamed from: e */
        public static final String f29655e = "type";

        /* renamed from: f */
        public static final String f29656f = "data";
    }

    public C3596R4(Context context, String str, int i) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.f29646a = new C3614S4();
        this.f29647b = 4;
        this.f29648c = 400;
        this.f29649d = "DROP TABLE IF EXISTS events";
        this.f29650e = "CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )";
    }

    /* renamed from: a */
    public static synchronized C3596R4 m19444a(Context context, String str, int i) {
        C3596R4 c3596r4;
        synchronized (C3596R4.class) {
            try {
                if (f29642f == null) {
                    f29642f = new C3596R4(context, str, i);
                }
                c3596r4 = f29642f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3596r4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r1.isOpen() != false) goto L20;
     */
    @Override // com.ironsource.InterfaceC3635T7
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void mo19447b(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "type = ?"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L18
            r1 = 1
            android.database.sqlite.SQLiteDatabase r1 = r3.m19443a(r1)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = "events"
            r1.delete(r2, r0, r4)     // Catch: java.lang.Throwable -> L1a
            boolean r4 = r1.isOpen()     // Catch: java.lang.Throwable -> L18
            if (r4 == 0) goto L37
            goto L34
        L18:
            r4 = move-exception
            goto L46
        L1a:
            r4 = move-exception
            goto L1e
        L1c:
            r4 = move-exception
            r1 = 0
        L1e:
            com.ironsource.C4 r0 = com.ironsource.C3327C4.m17884d()     // Catch: java.lang.Throwable -> L39
            r0.m17887a(r4)     // Catch: java.lang.Throwable -> L39
            java.lang.String r0 = "IronSource"
            java.lang.String r2 = "Exception while clearing events: "
            android.util.Log.e(r0, r2, r4)     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L37
            boolean r4 = r1.isOpen()     // Catch: java.lang.Throwable -> L18
            if (r4 == 0) goto L37
        L34:
            r1.close()     // Catch: java.lang.Throwable -> L18
        L37:
            monitor-exit(r3)
            return
        L39:
            r4 = move-exception
            if (r1 == 0) goto L45
            boolean r0 = r1.isOpen()     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L45
            r1.close()     // Catch: java.lang.Throwable -> L18
        L45:
            throw r4     // Catch: java.lang.Throwable -> L18
        L46:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L18
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3596R4.mo19447b(java.lang.String):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS events");
        onCreate(sQLiteDatabase);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0037, code lost:
    
        if (r0.isOpen() != false) goto L31;
     */
    @Override // com.ironsource.InterfaceC3635T7
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void mo19446a(java.util.List<com.ironsource.C3526N5> r5, java.lang.String r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r5 == 0) goto L68
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto La
            goto L68
        La:
            r0 = 1
            r1 = 0
            android.database.sqlite.SQLiteDatabase r0 = r4.m19443a(r0)     // Catch: java.lang.Throwable -> L3c
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L2e
        L14:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L31
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Throwable -> L2e
            com.ironsource.N5 r2 = (com.ironsource.C3526N5) r2     // Catch: java.lang.Throwable -> L2e
            android.content.ContentValues r2 = r4.m19442a(r2, r6)     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L14
            if (r2 == 0) goto L14
            java.lang.String r3 = "events"
            r0.insert(r3, r1, r2)     // Catch: java.lang.Throwable -> L2e
            goto L14
        L2e:
            r5 = move-exception
            r1 = r0
            goto L3d
        L31:
            if (r0 == 0) goto L57
            boolean r5 = r0.isOpen()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L57
            goto L54
        L3a:
            r5 = move-exception
            goto L66
        L3c:
            r5 = move-exception
        L3d:
            com.ironsource.C4 r6 = com.ironsource.C3327C4.m17884d()     // Catch: java.lang.Throwable -> L59
            r6.m17887a(r5)     // Catch: java.lang.Throwable -> L59
            java.lang.String r6 = "IronSource"
            java.lang.String r0 = "Exception while saving events: "
            android.util.Log.e(r6, r0, r5)     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L57
            boolean r5 = r1.isOpen()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L57
            r0 = r1
        L54:
            r0.close()     // Catch: java.lang.Throwable -> L3a
        L57:
            monitor-exit(r4)
            return
        L59:
            r5 = move-exception
            if (r1 == 0) goto L65
            boolean r6 = r1.isOpen()     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L65
            r1.close()     // Catch: java.lang.Throwable -> L3a
        L65:
            throw r5     // Catch: java.lang.Throwable -> L3a
        L66:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3a
            throw r5
        L68:
            monitor-exit(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3596R4.mo19446a(java.util.List, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0076, code lost:
    
        if (r3.isOpen() != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009d, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x009b, code lost:
    
        if (r3.isOpen() != false) goto L42;
     */
    @Override // com.ironsource.InterfaceC3635T7
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.ArrayList<com.ironsource.C3526N5> mo19445a(java.lang.String r12) {
        /*
            r11 = this;
            monitor-enter(r11)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6f
            r1.<init>()     // Catch: java.lang.Throwable -> L6f
            r0 = 0
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.m19443a(r0)     // Catch: java.lang.Throwable -> L79
            java.lang.String r6 = "type = ?"
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L5f
            java.lang.String r10 = "timestamp ASC"
            java.lang.String r4 = "events"
            r8 = 0
            r9 = 0
            r5 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5f
            int r12 = r2.getCount()     // Catch: java.lang.Throwable -> L5f
            if (r12 <= 0) goto L65
            r2.moveToFirst()     // Catch: java.lang.Throwable -> L5f
        L26:
            boolean r12 = r2.isAfterLast()     // Catch: java.lang.Throwable -> L5f
            if (r12 != 0) goto L62
            java.lang.String r12 = "eventid"
            int r12 = r2.getColumnIndex(r12)     // Catch: java.lang.Throwable -> L5f
            if (r12 >= 0) goto L35
            goto L26
        L35:
            int r12 = r2.getInt(r12)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = "timestamp"
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L5f
            if (r0 >= 0) goto L42
            goto L26
        L42:
            long r4 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = "data"
            int r0 = r2.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L5f
            if (r0 >= 0) goto L4f
            goto L26
        L4f:
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L5f
            com.ironsource.N5 r6 = new com.ironsource.N5     // Catch: java.lang.Throwable -> L5f
            r6.<init>(r12, r4, r0)     // Catch: java.lang.Throwable -> L5f
            r1.add(r6)     // Catch: java.lang.Throwable -> L5f
            r2.moveToNext()     // Catch: java.lang.Throwable -> L5f
            goto L26
        L5f:
            r0 = move-exception
            r12 = r0
            goto L7c
        L62:
            r2.close()     // Catch: java.lang.Throwable -> L5f
        L65:
            boolean r12 = r2.isClosed()     // Catch: java.lang.Throwable -> L6f
            if (r12 != 0) goto L72
            r2.close()     // Catch: java.lang.Throwable -> L6f
            goto L72
        L6f:
            r0 = move-exception
            r12 = r0
            goto Lbb
        L72:
            boolean r12 = r3.isOpen()     // Catch: java.lang.Throwable -> L6f
            if (r12 == 0) goto La0
            goto L9d
        L79:
            r0 = move-exception
            r12 = r0
            r3 = r2
        L7c:
            com.ironsource.C4 r0 = com.ironsource.C3327C4.m17884d()     // Catch: java.lang.Throwable -> La2
            r0.m17887a(r12)     // Catch: java.lang.Throwable -> La2
            java.lang.String r0 = "IronSource"
            java.lang.String r4 = "Exception while loading events: "
            android.util.Log.e(r0, r4, r12)     // Catch: java.lang.Throwable -> La2
            if (r2 == 0) goto L95
            boolean r12 = r2.isClosed()     // Catch: java.lang.Throwable -> L6f
            if (r12 != 0) goto L95
            r2.close()     // Catch: java.lang.Throwable -> L6f
        L95:
            if (r3 == 0) goto La0
            boolean r12 = r3.isOpen()     // Catch: java.lang.Throwable -> L6f
            if (r12 == 0) goto La0
        L9d:
            r3.close()     // Catch: java.lang.Throwable -> L6f
        La0:
            monitor-exit(r11)
            return r1
        La2:
            r0 = move-exception
            r12 = r0
            if (r2 == 0) goto Laf
            boolean r0 = r2.isClosed()     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto Laf
            r2.close()     // Catch: java.lang.Throwable -> L6f
        Laf:
            if (r3 == 0) goto Lba
            boolean r0 = r3.isOpen()     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto Lba
            r3.close()     // Catch: java.lang.Throwable -> L6f
        Lba:
            throw r12     // Catch: java.lang.Throwable -> L6f
        Lbb:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L6f
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3596R4.mo19445a(java.lang.String):java.util.ArrayList");
    }

    /* renamed from: a */
    private ContentValues m19442a(C3526N5 c3526n5, String str) {
        if (c3526n5 == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues(4);
        contentValues.put("eventid", Integer.valueOf(c3526n5.m19108c()));
        contentValues.put("timestamp", Long.valueOf(c3526n5.m19109d()));
        contentValues.put("type", str);
        contentValues.put("data", c3526n5.m19103a());
        return contentValues;
    }

    /* renamed from: a */
    private synchronized SQLiteDatabase m19443a(boolean z) throws Throwable {
        int i = 0;
        while (true) {
            try {
                if (z) {
                    return this.f29646a.m19563a(true, this);
                }
                return this.f29646a.m19563a(false, this);
            } finally {
            }
        }
    }
}
