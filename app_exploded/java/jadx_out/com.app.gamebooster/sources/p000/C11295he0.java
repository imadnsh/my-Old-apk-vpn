package p000;

import android.database.sqlite.SQLiteProgram;

/* renamed from: he0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C11295he0 implements InterfaceC13983y32 {

    /* renamed from: a */
    public final SQLiteProgram f46425a;

    public C11295he0(SQLiteProgram sQLiteProgram) {
        AbstractC10379bz0.m10865q(sQLiteProgram, "delegate");
        this.f46425a = sQLiteProgram;
    }

    @Override // p000.InterfaceC13983y32
    /* renamed from: J */
    public final void mo30084J(int i, String str) {
        AbstractC10379bz0.m10865q(str, "value");
        this.f46425a.bindString(i, str);
    }

    @Override // p000.InterfaceC13983y32
    /* renamed from: R */
    public final void mo30085R(int i, long j) {
        this.f46425a.bindLong(i, j);
    }

    @Override // p000.InterfaceC13983y32
    /* renamed from: T */
    public final void mo30086T(int i, byte[] bArr) {
        this.f46425a.bindBlob(i, bArr);
    }

    @Override // p000.InterfaceC13983y32
    /* renamed from: a0 */
    public final void mo30087a0(int i) {
        this.f46425a.bindNull(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f46425a.close();
    }

    @Override // p000.InterfaceC13983y32
    /* renamed from: q */
    public final void mo30088q(int i, double d) {
        this.f46425a.bindDouble(i, d);
    }
}
