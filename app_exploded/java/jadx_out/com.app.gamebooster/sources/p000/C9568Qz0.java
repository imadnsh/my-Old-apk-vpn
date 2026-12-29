package p000;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import androidx.media3.common.util.Assertions;
import androidx.media3.database.DatabaseIOException;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.ads.BuildConfig;
import com.unity3d.services.UnityAdsConstants;
import io.invertase.firebase.common.RNFBHandleCollisionException;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: Qz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C9568Qz0 implements InterfaceC1177Re, LQ1, InterfaceC14090yl1, InterfaceC13341u70, InterfaceC10981fi0, YH1, InterfaceC9691Tf1, InterfaceC9767Uq1 {

    /* renamed from: c */
    public static final /* synthetic */ int f12835c = 0;

    /* renamed from: d */
    public static final String[] f12836d = {"name", "length", "last_touch_timestamp"};

    /* renamed from: a */
    public Object f12837a;

    /* renamed from: b */
    public Object f12838b;

    public /* synthetic */ C9568Qz0(Object obj, Object obj2) {
        this.f12837a = obj;
        this.f12838b = obj2;
    }

    /* renamed from: p */
    public static int m6128p(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    /* renamed from: v */
    public static boolean m6129v(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        if (bitmap.isRecycled()) {
            AbstractC13498v50.m35077w("BitmapPoolBackend", "Cannot reuse a recycled bitmap: %s", bitmap);
            return false;
        }
        if (bitmap.isMutable()) {
            return true;
        }
        AbstractC13498v50.m35077w("BitmapPoolBackend", "Cannot reuse an immutable bitmap: %s", bitmap);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: IOException -> 0x0069, TryCatch #0 {IOException -> 0x0069, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:13:0x0042, B:15:0x003a, B:16:0x003d, B:27:0x0047, B:29:0x004a, B:32:0x0059), top: B:1:0x0000 }] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C9568Qz0 m6130w(java.lang.String... r12) {
        /*
            int r0 = r12.length     // Catch: java.io.IOException -> L69
            okio.ByteString[] r0 = new okio.ByteString[r0]     // Catch: java.io.IOException -> L69
            okio.Buffer r1 = new okio.Buffer     // Catch: java.io.IOException -> L69
            r1.<init>()     // Catch: java.io.IOException -> L69
            r2 = 0
            r3 = r2
        La:
            int r4 = r12.length     // Catch: java.io.IOException -> L69
            if (r3 >= r4) goto L59
            r4 = r12[r3]     // Catch: java.io.IOException -> L69
            java.lang.String[] r5 = p000.AbstractC12704qC0.f55395e     // Catch: java.io.IOException -> L69
            r6 = 34
            r1.writeByte(r6)     // Catch: java.io.IOException -> L69
            int r7 = r4.length()     // Catch: java.io.IOException -> L69
            r8 = r2
            r9 = r8
        L1c:
            if (r8 >= r7) goto L45
            char r10 = r4.charAt(r8)     // Catch: java.io.IOException -> L69
            r11 = 128(0x80, float:1.794E-43)
            if (r10 >= r11) goto L2b
            r10 = r5[r10]     // Catch: java.io.IOException -> L69
            if (r10 != 0) goto L38
            goto L42
        L2b:
            r11 = 8232(0x2028, float:1.1535E-41)
            if (r10 != r11) goto L32
            java.lang.String r10 = "\\u2028"
            goto L38
        L32:
            r11 = 8233(0x2029, float:1.1537E-41)
            if (r10 != r11) goto L42
            java.lang.String r10 = "\\u2029"
        L38:
            if (r9 >= r8) goto L3d
            r1.writeUtf8(r4, r9, r8)     // Catch: java.io.IOException -> L69
        L3d:
            r1.writeUtf8(r10)     // Catch: java.io.IOException -> L69
            int r9 = r8 + 1
        L42:
            int r8 = r8 + 1
            goto L1c
        L45:
            if (r9 >= r7) goto L4a
            r1.writeUtf8(r4, r9, r7)     // Catch: java.io.IOException -> L69
        L4a:
            r1.writeByte(r6)     // Catch: java.io.IOException -> L69
            r1.readByte()     // Catch: java.io.IOException -> L69
            okio.ByteString r4 = r1.readByteString()     // Catch: java.io.IOException -> L69
            r0[r3] = r4     // Catch: java.io.IOException -> L69
            int r3 = r3 + 1
            goto La
        L59:
            Qz0 r1 = new Qz0     // Catch: java.io.IOException -> L69
            java.lang.Object r12 = r12.clone()     // Catch: java.io.IOException -> L69
            java.lang.String[] r12 = (java.lang.String[]) r12     // Catch: java.io.IOException -> L69
            okio.Options r0 = okio.Options.m33077of(r0)     // Catch: java.io.IOException -> L69
            r1.<init>(r12, r0)     // Catch: java.io.IOException -> L69
            return r1
        L69:
            r12 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9568Qz0.m6130w(java.lang.String[]):Qz0");
    }

    /* renamed from: A */
    public void m6131A(C9951Yb0 c9951Yb0) {
        ExecutorC2042co executorC2042co = (ExecutorC2042co) this.f12838b;
        CY1 cy1 = (CY1) this.f12837a;
        int i = c9951Yb0.f18694b;
        if (i != 0) {
            executorC2042co.execute(new RunnableC8598zt(cy1, i, 0));
        } else {
            executorC2042co.execute(new RunnableC12605pf0(27, cy1, c9951Yb0.f18693a));
        }
    }

    /* renamed from: B */
    public Object m6132B() {
        Object obj;
        C0495HS c0495hs = (C0495HS) this.f12838b;
        synchronized (c0495hs) {
            C1447Vq c1447Vq = (C1447Vq) c0495hs.f5795c;
            if (c1447Vq == null) {
                obj = null;
            } else {
                Object pollLast = c1447Vq.f16502c.pollLast();
                if (c1447Vq.f16502c.isEmpty()) {
                    c0495hs.m3166O(c1447Vq);
                    ((SparseArray) c0495hs.f5793a).remove(c1447Vq.f16501b);
                }
                obj = pollLast;
            }
        }
        if (obj == null) {
            return obj;
        }
        synchronized (this) {
            ((HashSet) this.f12837a).remove(obj);
        }
        return obj;
    }

    /* renamed from: C */
    public void m6133C(String str, C13013s61 c13013s61) {
        synchronized (this.f12837a) {
            try {
                if (((HashMap) this.f12838b).containsKey(str)) {
                    throw new RNFBHandleCollisionException("Handle id already registered: " + ((Object) str));
                }
                ((HashMap) this.f12838b).put(str, c13013s61);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: D */
    public void m6134D(Set set) {
        Assertions.checkNotNull((String) this.f12838b);
        try {
            SQLiteDatabase writableDatabase = ((AZ1) this.f12837a).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete((String) this.f12838b, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: E */
    public void m6135E(long j, long j2, String str) {
        Assertions.checkNotNull((String) this.f12838b);
        try {
            SQLiteDatabase writableDatabase = ((AZ1) this.f12837a).getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow((String) this.f12838b, null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: F */
    public void m6136F(Object obj) {
        this.f12838b = obj;
        LinkedList linkedList = (LinkedList) this.f12837a;
        if (obj == null) {
            return;
        }
        for (InterfaceC0016AE interfaceC0016AE = (InterfaceC0016AE) linkedList.poll(); interfaceC0016AE != null; interfaceC0016AE = (InterfaceC0016AE) linkedList.poll()) {
            interfaceC0016AE.apply(this.f12838b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    @Override // p000.YH1
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo836a(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r5 = r4.f12838b
            ZU0 r5 = (p000.ZU0) r5
            java.lang.Object r0 = r4.f12837a
            aH r0 = (p000.C1741aH) r0
            monitor-enter(r5)
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L52
            int r1 = r0.f19920c     // Catch: java.lang.Throwable -> L56
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto L12
            r1 = r3
            goto L13
        L12:
            r1 = r2
        L13:
            p000.AbstractC8978Ga2.m2710o(r1)     // Catch: java.lang.Throwable -> L56
            int r1 = r0.f19920c     // Catch: java.lang.Throwable -> L56
            int r1 = r1 - r3
            r0.f19920c = r1     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L52
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L52
            boolean r1 = r0.f19921d     // Catch: java.lang.Throwable -> L31
            if (r1 != 0) goto L33
            int r1 = r0.f19920c     // Catch: java.lang.Throwable -> L31
            if (r1 != 0) goto L33
            java.lang.Object r1 = r5.f19292b     // Catch: java.lang.Throwable -> L31
            H9 r1 = (p000.C0473H9) r1     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = r0.f19918a     // Catch: java.lang.Throwable -> L31
            r1.m3001t(r2, r0)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L52
            r2 = r3
            goto L34
        L31:
            r0 = move-exception
            goto L54
        L33:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L52
        L34:
            AN r1 = r5.m8984m(r0)     // Catch: java.lang.Throwable -> L52
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L52
            p000.C0025AN.m164h(r1)
            if (r2 == 0) goto L3f
            goto L40
        L3f:
            r0 = 0
        L40:
            if (r0 == 0) goto L4b
            T41 r1 = r0.f19922e
            if (r1 == 0) goto L4b
            java.lang.Object r0 = r0.f19918a
            r1.m6929z(r0, r3)
        L4b:
            r5.m8981j()
            r5.m8979g()
            return
        L52:
            r0 = move-exception
            goto L59
        L54:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L31
            throw r0     // Catch: java.lang.Throwable -> L52
        L56:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L56
            throw r0     // Catch: java.lang.Throwable -> L52
        L59:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L52
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9568Qz0.mo836a(java.lang.Object):void");
    }

    @Override // p000.InterfaceC9691Tf1
    /* renamed from: b */
    public List mo3753b(Integer num) {
        List mo3753b = ((InterfaceC9691Tf1) this.f12837a).mo3753b(null);
        C11602jW1 c11602jW1 = (C11602jW1) this.f12838b;
        int i = c11602jW1.f50065v;
        if (i < 0) {
            return mo3753b;
        }
        return AbstractC8207tz.m34810f1(mo3753b, AbstractC13100sh0.m34370r(c11602jW1, num, i, Integer.valueOf(c11602jW1.m31545E(i, c11602jW1.f50045b))));
    }

    @Override // p000.InterfaceC14090yl1
    /* renamed from: c */
    public Object mo6137c(XD0 xd0, ArrayList arrayList) {
        Object m34972o;
        Object putIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f12838b;
        Class m34065H = AbstractC13019s81.m34065H(xd0);
        Object obj = concurrentHashMap.get(m34065H);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(m34065H, (obj = new C13928xl1()))) != null) {
            obj = putIfAbsent;
        }
        C13928xl1 c13928xl1 = (C13928xl1) obj;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new HF0((InterfaceC14176zF0) it.next()));
        }
        ConcurrentHashMap concurrentHashMap2 = c13928xl1.f60583a;
        Object obj2 = concurrentHashMap2.get(arrayList2);
        if (obj2 == null) {
            try {
                m34972o = (InterfaceC14014yF0) ((Function2) this.f12837a).invoke(xd0, arrayList);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            C11574jI1 c11574jI1 = new C11574jI1(m34972o);
            Object putIfAbsent2 = concurrentHashMap2.putIfAbsent(arrayList2, c11574jI1);
            obj2 = putIfAbsent2 == null ? c11574jI1 : putIfAbsent2;
        }
        return ((C11574jI1) obj2).f49919a;
    }

    @Override // p000.InterfaceC13341u70
    /* renamed from: d */
    public void mo5389d(File file) {
    }

    @Override // p000.InterfaceC1177Re
    /* renamed from: e */
    public void mo6138e(C1333U4 c1333u4) {
        ((CopyOnWriteArrayList) ((C11197gz2) this.f12838b).f45979b).remove(c1333u4);
    }

    @Override // p000.InterfaceC13341u70
    /* renamed from: f */
    public void mo5391f(File file) {
        C11197gz2 m6354h = C1160RN.m6354h((C1160RN) this.f12838b, file);
        if (m6354h == null || ((String) m6354h.f45979b) != ".cnt") {
            return;
        }
        ((ArrayList) this.f12837a).add(new C1025PN(file, (String) m6354h.f45980c));
    }

    @Override // p000.LQ1
    /* renamed from: g */
    public InterfaceC14014yF0 mo4341g(XD0 xd0) {
        Object obj;
        obj = ((C8205tx) this.f12838b).get(AbstractC13019s81.m34065H(xd0));
        AbstractC10379bz0.m10864p(obj, "get(...)");
        U31 u31 = (U31) obj;
        Object obj2 = u31.f15158a.get();
        if (obj2 == null) {
            synchronized (u31) {
                obj2 = u31.f15158a.get();
                if (obj2 == null) {
                    obj2 = new C0730Ks((InterfaceC14014yF0) ((Function1) this.f12837a).invoke(xd0));
                    u31.f15158a = new SoftReference(obj2);
                }
            }
        }
        return ((C0730Ks) obj2).f8240a;
    }

    @Override // p000.InterfaceC13341u70
    /* renamed from: h */
    public void mo5393h(File file) {
    }

    /* renamed from: i */
    public void m6139i(Object obj, String str) {
        if (obj != null) {
            new C9076Hw0(this, obj).m3374y(str);
        }
        AbstractC13498v50.m35062h("Qz0", "Handling the message failed with reason: " + str);
    }

    /* renamed from: j */
    public void m6140j(InterfaceC0016AE interfaceC0016AE) {
        Object obj = this.f12838b;
        if (obj != null) {
            interfaceC0016AE.apply(obj);
        } else {
            ((LinkedList) this.f12837a).add(interfaceC0016AE);
        }
    }

    /* renamed from: k */
    public Bitmap m6141k(int i) {
        Object pollFirst;
        C0495HS c0495hs = (C0495HS) this.f12838b;
        synchronized (c0495hs) {
            C1447Vq c1447Vq = (C1447Vq) ((SparseArray) c0495hs.f5793a).get(i);
            if (c1447Vq == null) {
                pollFirst = null;
            } else {
                pollFirst = c1447Vq.f16502c.pollFirst();
                if (((C1447Vq) c0495hs.f5794b) != c1447Vq) {
                    c0495hs.m3166O(c1447Vq);
                    C1447Vq c1447Vq2 = (C1447Vq) c0495hs.f5794b;
                    if (c1447Vq2 == null) {
                        c0495hs.f5794b = c1447Vq;
                        c0495hs.f5795c = c1447Vq;
                    } else {
                        c1447Vq.f16503d = c1447Vq2;
                        c1447Vq2.f16500a = c1447Vq;
                        c0495hs.f5794b = c1447Vq;
                    }
                }
            }
        }
        if (pollFirst != null) {
            synchronized (this) {
                ((HashSet) this.f12837a).remove(pollFirst);
            }
        }
        Bitmap bitmap = (Bitmap) pollFirst;
        if (bitmap == null || !m6129v(bitmap)) {
            return null;
        }
        bitmap.eraseColor(0);
        return bitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.datatransport.cct.CctBackendFactory m6142l(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9568Qz0.m6142l(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    /* renamed from: m */
    public Object m6143m(String str) {
        Object obj;
        synchronized (this.f12837a) {
            obj = ((HashMap) this.f12838b).get(str);
        }
        return obj;
    }

    /* renamed from: n */
    public HashMap m6144n() {
        try {
            Assertions.checkNotNull((String) this.f12838b);
            Cursor query = ((AZ1) this.f12837a).getReadableDatabase().query((String) this.f12838b, f12836d, null, null, null, null, null);
            try {
                HashMap hashMap = new HashMap(query.getCount());
                while (query.moveToNext()) {
                    hashMap.put((String) Assertions.checkNotNull(query.getString(0)), new C0861Ms(query.getLong(1), query.getLong(2)));
                }
                query.close();
                return hashMap;
            } finally {
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: o */
    public Long m6145o(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f12837a;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        Long l = null;
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.PreferenceDao") : null;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT long_value FROM Preference where `key`=?");
        m35348e.mo30084J(1, str);
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
        try {
            if (m34696Q.moveToFirst() && !m34696Q.isNull(0)) {
                l = Long.valueOf(m34696Q.getLong(0));
            }
            return l;
        } finally {
            m34696Q.close();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            m35348e.release();
        }
    }

    /* renamed from: q */
    public void m6146q(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z) {
        C9676Sz0 c9676Sz0 = (C9676Sz0) this.f12837a;
        Method method = (Method) ((C13497v42) this.f12838b).getValue();
        if (method != null) {
            if (method.getParameterCount() == 3) {
                method.invoke(c9676Sz0, motionEvent, eventDispatcher, Boolean.valueOf(z));
            } else {
                method.invoke(c9676Sz0, motionEvent, eventDispatcher);
            }
        }
    }

    /* renamed from: r */
    public void m6147r(long j) {
        AZ1 az1 = (AZ1) this.f12837a;
        try {
            String hexString = Long.toHexString(j);
            this.f12838b = "ExoPlayerCacheFileMetadata" + hexString;
            if (Cm2.m1391a(az1.getReadableDatabase(), hexString, 2) != 1) {
                SQLiteDatabase writableDatabase = az1.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    Cm2.m1392b(writableDatabase, hexString, 2);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + ((String) this.f12838b));
                    writableDatabase.execSQL("CREATE TABLE " + ((String) this.f12838b) + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // p000.InterfaceC10981fi0
    /* renamed from: s */
    public Shader mo6148s(float f, float f2) {
        double degrees;
        double degrees2;
        double d;
        int i;
        Pair pair;
        Pair pair2;
        AbstractC12602pe0 abstractC12602pe0 = (AbstractC12602pe0) this.f12837a;
        if (abstractC12602pe0 instanceof C13381uO0) {
            degrees = ((C13381uO0) abstractC12602pe0).f58406h;
        } else {
            if (!(abstractC12602pe0 instanceof C13544vO0)) {
                throw new NoWhenBranchMatchedException();
            }
            double d2 = f;
            double d3 = f2;
            int ordinal = ((C13544vO0) abstractC12602pe0).f59031h.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        degrees2 = Math.toDegrees(Math.atan(d2 / d3));
                        i = 270;
                    } else {
                        if (ordinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        degrees2 = Math.toDegrees(Math.atan(d3 / d2));
                        i = 180;
                    }
                    d = i;
                } else {
                    degrees2 = Math.toDegrees(Math.atan(d2 / d3));
                    d = 90;
                }
                degrees = degrees2 + d;
            } else {
                degrees = 90 - Math.toDegrees(Math.atan(d2 / d3));
            }
        }
        double d4 = 360;
        double d5 = degrees % d4;
        if (d5 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d5 += d4;
        }
        if (d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            pair = new Pair(new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
        } else {
            if (d5 == 90.0d) {
                pair2 = new Pair(new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT}, new float[]{f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
            } else if (d5 == 180.0d) {
                pair = new Pair(new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2});
            } else if (d5 == 270.0d) {
                pair2 = new Pair(new float[]{f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT});
            } else {
                float tan = (float) Math.tan(Math.toRadians(90 - d5));
                float f3 = (-1) / tan;
                float f4 = 2;
                float f5 = f2 / f4;
                float f6 = f / f4;
                float[] fArr = d5 < 90.0d ? new float[]{f6, f5} : d5 < 180.0d ? new float[]{f6, -f5} : d5 < 270.0d ? new float[]{-f6, -f5} : new float[]{-f6, f5};
                float f7 = fArr[1] - (fArr[0] * f3);
                float f8 = f7 / (tan - f3);
                float f9 = (f3 * f8) + f7;
                pair = new Pair(new float[]{f6 - f8, f5 + f9}, new float[]{f6 + f8, f5 - f9});
            }
            pair = pair2;
        }
        float[] fArr2 = (float[]) pair.f51157a;
        float[] fArr3 = (float[]) pair.f51158b;
        float f10 = fArr3[0] - fArr2[0];
        float f11 = fArr3[1] - fArr2[1];
        ArrayList m4010F = AbstractC0677K8.m4010F((ArrayList) this.f12838b, (float) Math.sqrt((f11 * f11) + (f10 * f10)));
        int[] iArr = new int[m4010F.size()];
        float[] fArr4 = new float[m4010F.size()];
        Iterator it = m4010F.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                Uv2.m7523p0();
                throw null;
            }
            C12645ps1 c12645ps1 = (C12645ps1) next;
            Integer num = c12645ps1.f55151a;
            Float f12 = c12645ps1.f55152b;
            if (num != null && f12 != null) {
                iArr[i2] = num.intValue();
                fArr4[i2] = f12.floatValue();
            }
            i2 = i3;
        }
        return new LinearGradient(fArr2[0], fArr2[1], fArr3[0], fArr3[1], iArr, fArr4, Shader.TileMode.CLAMP);
    }

    /* renamed from: t */
    public void m6149t(C9713Tq1 c9713Tq1) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f12837a;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.PreferenceDao") : null;
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            ((C6759iR) this.f12838b).m33125q(c9713Tq1);
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
        } finally {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
        }
    }

    /* renamed from: u */
    public void m6150u() {
        ((SparseIntArray) this.f12837a).clear();
    }

    /* renamed from: x */
    public void m6151x(Exception exc) {
        AbstractC0535I5 abstractC0535I5 = (AbstractC0535I5) this.f12837a;
        InterfaceC14111ys1 m3421g = abstractC0535I5.m3421g();
        InterfaceC13623vs1 interfaceC13623vs1 = (InterfaceC13623vs1) abstractC0535I5.f6184e;
        m3421g.mo3614h(interfaceC13623vs1, "NetworkFetchProducer", exc, null);
        abstractC0535I5.m3421g().mo3609c(interfaceC13623vs1, "NetworkFetchProducer", false);
        ((C0249Dm) interfaceC13623vs1).m1595j("network", BuildConfig.FLAVOR);
        ((AbstractC7491jm) abstractC0535I5.f6181b).m31767e(exc);
    }

    /* renamed from: y */
    public void m6152y(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("version");
            String optString = jSONObject.optString("method");
            Object opt = jSONObject.opt("id");
            Object opt2 = jSONObject.opt("params");
            if (optInt != 2) {
                AbstractC13498v50.m35062h("Qz0", "Message with incompatible or missing version of protocol received: " + optInt);
            } else {
                if (optString == null) {
                    m6139i(opt, "No method provided");
                    return;
                }
                AbstractC9625Sa1 abstractC9625Sa1 = (AbstractC9625Sa1) ((LinkedHashMap) this.f12837a).get(optString);
                if (abstractC9625Sa1 == null) {
                    m6139i(opt, "No request handler for method: ".concat(optString));
                } else if (opt == null) {
                    abstractC9625Sa1.mo6743a();
                } else {
                    abstractC9625Sa1.mo6744b(new C9076Hw0(this, opt), opt2);
                }
            }
        } catch (Exception e) {
            AbstractC13498v50.m35063i("Qz0", "Handling the message failed", e);
        }
    }

    /* renamed from: z */
    public void m6153z(int i, InputStream inputStream) {
        C11770kZ0 c11770kZ0;
        AbstractC12602pe0.m33331F();
        C7678mU c7678mU = (C7678mU) this.f12838b;
        AbstractC0535I5 abstractC0535I5 = (AbstractC0535I5) this.f12837a;
        C9076Hw0 c9076Hw0 = (C9076Hw0) c7678mU.f52484b;
        C9960Yf0 c9960Yf0 = (C9960Yf0) c7678mU.f52485c;
        if (i > 0) {
            c9076Hw0.getClass();
            c11770kZ0 = new C11770kZ0((AbstractC11281hZ0) c9076Hw0.f6090b, i);
        } else {
            c9076Hw0.getClass();
            AbstractC11281hZ0 abstractC11281hZ0 = (AbstractC11281hZ0) c9076Hw0.f6090b;
            c11770kZ0 = new C11770kZ0(abstractC11281hZ0, abstractC11281hZ0.f46363j[0]);
        }
        byte[] bArr = (byte[]) c9960Yf0.get(16384);
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read < 0) {
                    ((Cg2) c7678mU.f52486d).mo1358f0(abstractC0535I5);
                    c7678mU.m32479d(c11770kZ0, abstractC0535I5);
                    c9960Yf0.mo836a(bArr);
                    c11770kZ0.close();
                    AbstractC12602pe0.m33331F();
                    return;
                }
                if (read > 0) {
                    c11770kZ0.write(bArr, 0, read);
                    c7678mU.m32480e(c11770kZ0, abstractC0535I5);
                    ((AbstractC7491jm) abstractC0535I5.f6181b).m31769i(i > 0 ? c11770kZ0.f50989c / i : 1.0f - ((float) Math.exp((-r6) / 50000.0d)));
                }
            } catch (Throwable th) {
                c9960Yf0.mo836a(bArr);
                c11770kZ0.close();
                throw th;
            }
        }
    }

    public /* synthetic */ C9568Qz0(boolean z, Object obj, Object obj2) {
        this.f12837a = obj2;
        this.f12838b = obj;
    }

    public C9568Qz0(Function1 function1) {
        this.f12837a = function1;
        this.f12838b = new C8205tx();
    }

    public C9568Qz0(Function2 function2) {
        this.f12837a = function2;
        this.f12838b = new ConcurrentHashMap();
    }

    public C9568Qz0(Object obj) {
        this(25);
        this.f12838b = AbstractC11621je0.m31648I(obj);
        AbstractC11621je0.m31648I(obj);
    }

    public C9568Qz0(int i) {
        switch (i) {
            case 6:
                this.f12837a = new HashSet();
                this.f12838b = new C0495HS(17);
                break;
            case 11:
                this.f12837a = new LinkedList();
                break;
            case 13:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.f12837a = byteArrayOutputStream;
                this.f12838b = new DataOutputStream(byteArrayOutputStream);
                break;
            case 16:
                this.f12837a = new SparseIntArray();
                this.f12838b = new SparseIntArray();
                break;
            case 25:
                this.f12837a = AbstractC11621je0.m31648I(Boolean.FALSE);
                break;
            case 29:
                this.f12837a = new Object();
                this.f12838b = new HashMap();
                break;
            default:
                this.f12837a = new Rect();
                this.f12838b = new Rect();
                break;
        }
    }
}
