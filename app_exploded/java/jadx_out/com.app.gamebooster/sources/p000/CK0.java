package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.TimestampAdjuster;
import com.safedk.android.utils.C5668j;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CK0 implements Gg2, IO1 {

    /* renamed from: a */
    public int f1789a;

    /* renamed from: b */
    public Object f1790b;

    /* renamed from: c */
    public final Object f1791c;

    /* renamed from: d */
    public final Object f1792d;

    /* renamed from: e */
    public Object f1793e;

    public CK0(C12394oK0 c12394oK0) {
        this.f1790b = c12394oK0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C14046yV0(0, 0));
        this.f1791c = arrayList;
        this.f1792d = new ArrayList();
        this.f1793e = C12994s00.f56619a;
    }

    /* renamed from: c */
    public static void m1146c(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = AbstractC10379bz0.m10869u(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        AbstractC6925S.m30769z("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            AbstractC6925S.m30742A("SupportSQLite", "delete failed: ", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c2  */
    @Override // p000.IO1
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo1147a(androidx.media3.common.util.ParsableByteArray r38) {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.CK0.mo1147a(androidx.media3.common.util.ParsableByteArray):void");
    }

    @Override // p000.IO1
    /* renamed from: b */
    public void mo1148b(TimestampAdjuster timestampAdjuster, InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: d */
    public C12759qc0 m1149d(int i) {
        ArrayList arrayList;
        int i2 = this.f1789a;
        int i3 = i * i2;
        int m1151f = m1151f() - i3;
        if (i2 > m1151f) {
            i2 = m1151f;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i2 == this.f1793e.size()) {
            arrayList = this.f1793e;
        } else {
            ArrayList arrayList2 = new ArrayList(i2);
            for (int i4 = 0; i4 < i2; i4++) {
                arrayList2.add(new C8994Gi0(1));
            }
            this.f1793e = arrayList2;
            arrayList = arrayList2;
        }
        return new C12759qc0(i3, arrayList);
    }

    /* renamed from: e */
    public int m1150e(int i) {
        if (m1151f() <= 0) {
            return 0;
        }
        if (i >= m1151f()) {
            AbstractC13634vw0.m35244a("ItemIndex > total count");
        }
        return i / this.f1789a;
    }

    /* renamed from: f */
    public int m1151f() {
        return ((C12394oK0) this.f1790b).f53918g.f5503b;
    }

    /* renamed from: g */
    public void m1152g(C10479ce0 c10479ce0) {
    }

    @Override // p000.Gg2
    /* renamed from: h */
    public Eg2 mo1153h(BF1 bf1) {
        AbstractC10379bz0.m10865q(bf1, "javaTypeParameter");
        C12560pL0 c12560pL0 = (C12560pL0) ((C13713wR0) this.f1793e).invoke(bf1);
        return c12560pL0 != null ? c12560pL0 : ((Gg2) ((C1320Ts) this.f1790b).f15039c).mo1153h(bf1);
    }

    /* renamed from: i */
    public void m1154i(C10479ce0 c10479ce0) {
        AbstractC1506Wi abstractC1506Wi = (AbstractC1506Wi) this.f1791c;
        Cursor mo11076V = c10479ce0.mo11076V("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (mo11076V.moveToFirst()) {
                if (mo11076V.getInt(0) == 0) {
                    z = true;
                }
            }
            mo11076V.close();
            abstractC1506Wi.mo7986f(c10479ce0);
            if (!z) {
                C13535vJ1 mo7992r = abstractC1506Wi.mo7992r(c10479ce0);
                if (!mo7992r.f58968a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + mo7992r.f58969b);
                }
            }
            m1158m(c10479ce0);
            abstractC1506Wi.mo7989o(c10479ce0);
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m1155j(p000.C10479ce0 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f1791c
            Wi r0 = (p000.AbstractC1506Wi) r0
            java.lang.Object r1 = r6.f1792d
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"
            android.database.Cursor r2 = r7.mo11076V(r2)
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L1d
            r4 = 0
            if (r3 == 0) goto L20
            int r3 = r2.getInt(r4)     // Catch: java.lang.Throwable -> L1d
            if (r3 == 0) goto L20
            r3 = 1
            goto L21
        L1d:
            r7 = move-exception
            goto L8f
        L20:
            r3 = r4
        L21:
            r2.close()
            r2 = 0
            if (r3 == 0) goto L68
            HU1 r3 = new HU1
            java.lang.String r5 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            r3.<init>(r5)
            android.database.Cursor r3 = r7.mo11081l(r3)
            boolean r5 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L3d
            if (r5 == 0) goto L3f
            java.lang.String r4 = r3.getString(r4)     // Catch: java.lang.Throwable -> L3d
            goto L40
        L3d:
            r7 = move-exception
            goto L62
        L3f:
            r4 = r2
        L40:
            r3.close()
            boolean r3 = r1.equals(r4)
            if (r3 != 0) goto L73
            java.lang.Object r3 = r6.f1793e
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L54
            goto L73
        L54:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "
            java.lang.String r2 = ", found: "
            java.lang.String r0 = p000.AbstractC9327Mm1.m4812s(r0, r1, r2, r4)
            r7.<init>(r0)
            throw r7
        L62:
            throw r7     // Catch: java.lang.Throwable -> L63
        L63:
            r0 = move-exception
            p000.AbstractC8978Ga2.m2713q(r3, r7)
            throw r0
        L68:
            vJ1 r1 = r0.mo7992r(r7)
            boolean r3 = r1.f58968a
            if (r3 == 0) goto L79
            r6.m1158m(r7)
        L73:
            r0.mo7990p(r7)
            r6.f1790b = r2
            return
        L79:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r0.<init>(r2)
            java.lang.String r1 = r1.f58969b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L8f:
            throw r7     // Catch: java.lang.Throwable -> L90
        L90:
            r0 = move-exception
            p000.AbstractC8978Ga2.m2713q(r2, r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.CK0.m1155j(ce0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0085 A[EDGE_INSN: B:61:0x0085->B:44:0x0085 BREAK  A[LOOP:1: B:23:0x0022->B:45:?], SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m1156k(p000.C10479ce0 r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.CK0.m1156k(ce0, int, int):void");
    }

    /* renamed from: l */
    public int m1157l(int i) {
        C9512Py0 m2990h = ((C12394oK0) this.f1790b).f53918g.m2990h(i);
        int i2 = i - m2990h.f12069a;
        return (int) ((C8994Gi0) ((C12229nK0) m2990h.f12071c).f53116a.invoke(BK0.f976a, Integer.valueOf(i2))).f5194a;
    }

    /* renamed from: m */
    public void m1158m(C10479ce0 c10479ce0) {
        c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        c10479ce0.mo11082m("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) this.f1792d) + "')");
    }

    public CK0(C1320Ts c1320Ts, InterfaceC7733nM interfaceC7733nM, QA0 qa0, int i) {
        AbstractC10379bz0.m10865q(c1320Ts, "c");
        AbstractC10379bz0.m10865q(qa0, "typeParameterOwner");
        this.f1790b = c1320Ts;
        this.f1791c = interfaceC7733nM;
        this.f1789a = i;
        ArrayList typeParameters = qa0.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i2));
            i2++;
        }
        this.f1792d = linkedHashMap;
        this.f1793e = ((C14038yR0) ((C13024sA0) ((C1320Ts) this.f1790b).f15038b).f56756a).m36094c(new C0463H(this, 20));
    }

    public CK0(C0614JK c0614jk, AbstractC1506Wi abstractC1506Wi, String str, String str2) {
        AbstractC10379bz0.m10865q(c0614jk, C5668j.f41191c);
        this.f1789a = abstractC1506Wi.f17139b;
        this.f1790b = c0614jk;
        this.f1791c = abstractC1506Wi;
        this.f1792d = str;
        this.f1793e = str2;
    }

    public CK0(C10158af2 c10158af2, int i) {
        this.f1793e = c10158af2;
        this.f1790b = new ParsableBitArray(new byte[5]);
        this.f1791c = new SparseArray();
        this.f1792d = new SparseIntArray();
        this.f1789a = i;
    }
}
