package p000;

import android.app.Activity;
import android.app.Notification;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.compose.p003ui.platform.AndroidComposeView;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.Pools$SimplePool;
import androidx.media3.common.C1848C;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.database.DatabaseIOException;
import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.ViewManager;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.Inflater;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Lazy;
import kotlin.Pair;

/* renamed from: Ts */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1320Ts implements InterfaceC1383Us, InterfaceC12225nI0, InterfaceC1639Yk, InterfaceC11899lI0, InterfaceC12062mI0, InterfaceC13890xY0, InterfaceC8107sX, X22, InterfaceC1920ax, InterfaceC10981fi0, InterfaceC10348bo2, B32 {

    /* renamed from: f */
    public static final String[] f15033f = {"id", "key", "metadata"};

    /* renamed from: g */
    public static final TA1 f15034g = new TA1(28);

    /* renamed from: h */
    public static final Ui2 f15035h = new Ui2(2);

    /* renamed from: i */
    public static final C13325u12 f15036i = new C13325u12("_root_");

    /* renamed from: a */
    public final /* synthetic */ int f15037a;

    /* renamed from: b */
    public Object f15038b;

    /* renamed from: c */
    public Object f15039c;

    /* renamed from: d */
    public Object f15040d;

    /* renamed from: e */
    public Object f15041e;

    public /* synthetic */ C1320Ts(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f15037a = i;
        this.f15038b = obj;
        this.f15039c = obj2;
        this.f15040d = obj3;
        this.f15041e = obj4;
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: A */
    public void mo7107A(C1256Ss c1256Ss, boolean z) {
        int i = c1256Ss.f14172a;
        SparseArray sparseArray = (SparseArray) this.f15039c;
        if (z) {
            sparseArray.delete(i);
        } else {
            sparseArray.put(i, null);
        }
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: B */
    public void mo5091B(C12352o41 c12352o41, Object obj) {
        ((C0983Ok) this.f15038b).mo5091B(c12352o41, obj);
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: C */
    public void mo7108C(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0) {
        if (m7130d0(i, c12912rY0)) {
            ((C13727wY0) this.f15039c).m35465e(yp0, m7132e0(c11279hY0, c12912rY0));
        }
    }

    @Override // p000.InterfaceC12062mI0
    /* renamed from: D */
    public void mo6260D(Object obj) {
        ((ArrayList) this.f15038b).add(Xx2.m8322u((Xx2) this.f15039c, (C12352o41) this.f15040d, obj));
    }

    @Override // p000.InterfaceC12062mI0
    /* renamed from: E */
    public void mo6261E(C7576kx c7576kx, C12352o41 c12352o41) {
        ((ArrayList) this.f15038b).add(new B10(c7576kx, c12352o41));
    }

    @Override // p000.B32
    /* renamed from: F */
    public void mo434F() {
        this.f15041e = null;
    }

    @Override // p000.InterfaceC10348bo2
    /* renamed from: G */
    public ViewManager mo7109G(String str) {
        ViewManager viewManager;
        ViewManager createViewManager;
        AbstractC10379bz0.m10865q(str, "viewManagerName");
        synchronized (this) {
            if (!((HashMap) this.f15040d).containsKey(str)) {
                Iterator it = ((ArrayList) this.f15038b).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        viewManager = null;
                        break;
                    }
                    InterfaceC12047mB1 interfaceC12047mB1 = (InterfaceC12047mB1) it.next();
                    if ((interfaceC12047mB1 instanceof Vn2) && (createViewManager = ((Vn2) interfaceC12047mB1).createViewManager((C8127sq) this.f15039c, str)) != null) {
                        ((HashMap) this.f15040d).put(str, createViewManager);
                        viewManager = createViewManager;
                        break;
                    }
                }
            } else {
                viewManager = (ViewManager) ((HashMap) this.f15040d).get(str);
            }
        }
        return viewManager != null ? viewManager : (ViewManager) ((HashMap) m7124Z()).get(str);
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: H */
    public void mo7110H(int i, C12912rY0 c12912rY0) {
        if (m7130d0(i, c12912rY0)) {
            ((C8030rX) this.f15040d).m33834e();
        }
    }

    @Override // p000.X22
    /* renamed from: I */
    public int mo66I() {
        return 2;
    }

    @Override // p000.InterfaceC1920ax
    /* renamed from: J */
    public C1718Zw mo3343J(C7576kx c7576kx) {
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        C9773Ut1 c9773Ut1 = (C9773Ut1) ((LinkedHashMap) this.f15041e).get(c7576kx);
        if (c9773Ut1 == null) {
            return null;
        }
        C10251bA2 c10251bA2 = (C10251bA2) this.f15038b;
        C8330vr c8330vr = (C8330vr) this.f15039c;
        ((C0824MH) this.f15040d).invoke(c7576kx);
        return new C1718Zw(c10251bA2, c9773Ut1, c8330vr, IX1.f6443j9);
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: K */
    public void mo7111K(HashMap hashMap, SparseArray sparseArray) {
        AZ1 az1 = (AZ1) this.f15038b;
        Assertions.checkState(((SparseArray) this.f15039c).size() == 0);
        try {
            if (Cm2.m1391a(az1.getReadableDatabase(), (String) Assertions.checkNotNull((String) this.f15040d), 1) != 1) {
                SQLiteDatabase writableDatabase = az1.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    m7128c0(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            Cursor query = az1.getReadableDatabase().query((String) Assertions.checkNotNull((String) this.f15041e), f15033f, null, null, null, null, null);
            while (query.moveToNext()) {
                try {
                    int i = query.getInt(0);
                    String str = (String) Assertions.checkNotNull(query.getString(1));
                    hashMap.put(str, new C1256Ss(i, str, Xx2.m8320o(new DataInputStream(new ByteArrayInputStream(query.getBlob(2))))));
                    sparseArray.put(i, str);
                } finally {
                }
            }
            query.close();
        } catch (SQLiteException e) {
            hashMap.clear();
            sparseArray.clear();
            throw new DatabaseIOException(e);
        }
    }

    @Override // p000.InterfaceC12225nI0
    /* renamed from: L */
    public InterfaceC11899lI0 mo7112L(C7576kx c7576kx, C10263bF1 c10263bF1) {
        return ((Xx2) ((C10251bA2) this.f15040d).f21692b).m8341V(c7576kx, c10263bF1, (ArrayList) this.f15039c);
    }

    @Override // p000.InterfaceC12062mI0
    /* renamed from: M */
    public void mo6262M(C7773nx c7773nx) {
        ((ArrayList) this.f15038b).add(new C11565jE0(new C11239hE0(c7773nx)));
    }

    @Override // p000.B32
    /* renamed from: N */
    public void mo435N() {
        try {
            IR0 ir0 = (IR0) this.f15040d;
            if (ir0 != null) {
                ir0.dismiss();
            }
        } catch (IllegalArgumentException e) {
            AbstractC13498v50.m35063i("ReactNative", "RedBoxDialogSurfaceDelegate: error while dismissing dialog: ", e);
        }
        this.f15041e = null;
        this.f15040d = null;
    }

    /* renamed from: O */
    public synchronized void m7113O(KF0 kf0, C10059a10 c10059a10) {
        C1529X3 c1529x3 = (C1529X3) ((HashMap) this.f15039c).put(kf0, new C1529X3(kf0, c10059a10, (ReferenceQueue) this.f15040d));
        if (c1529x3 != null) {
            c1529x3.f17375c = null;
            c1529x3.clear();
        }
    }

    /* renamed from: P */
    public void m7114P(SQLiteDatabase sQLiteDatabase, C1256Ss c1256Ss) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Xx2.m8321r(c1256Ss.f14176e, new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(c1256Ss.f14172a));
        contentValues.put("key", c1256Ss.f14173b);
        contentValues.put("metadata", byteArray);
        sQLiteDatabase.replaceOrThrow((String) Assertions.checkNotNull((String) this.f15041e), null, contentValues);
    }

    /* renamed from: Q */
    public synchronized V01 m7115Q(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) this.f15038b).iterator();
            boolean z = false;
            while (it.hasNext()) {
                R21 r21 = (R21) it.next();
                if (((HashSet) this.f15040d).contains(r21)) {
                    z = true;
                } else if (r21.f12870a.isAssignableFrom(cls) && r21.f12871b.isAssignableFrom(cls2)) {
                    ((HashSet) this.f15040d).add(r21);
                    arrayList.add(r21.f12872c.mo8G(this));
                    ((HashSet) this.f15040d).remove(r21);
                }
            }
            if (arrayList.size() > 1) {
                TA1 ta1 = (TA1) this.f15039c;
                C7473jU c7473jU = (C7473jU) this.f15041e;
                ta1.getClass();
                return new C8587zi(2, arrayList, c7473jU);
            }
            if (arrayList.size() == 1) {
                return (V01) arrayList.get(0);
            }
            if (z) {
                return f15035h;
            }
            throw new Registry$NoModelLoaderAvailableException("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th) {
            ((HashSet) this.f15040d).clear();
            throw th;
        }
    }

    /* renamed from: R */
    public synchronized ArrayList m7116R(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = ((ArrayList) this.f15038b).iterator();
            while (it.hasNext()) {
                R21 r21 = (R21) it.next();
                if (!((HashSet) this.f15040d).contains(r21) && r21.f12870a.isAssignableFrom(cls)) {
                    ((HashSet) this.f15040d).add(r21);
                    arrayList.add(r21.f12872c.mo8G(this));
                    ((HashSet) this.f15040d).remove(r21);
                }
            }
        } finally {
        }
        return arrayList;
    }

    /* renamed from: S */
    public void m7117S(C1529X3 c1529x3) {
        JH1 jh1;
        synchronized (this) {
            ((HashMap) this.f15039c).remove(c1529x3.f17373a);
            if (c1529x3.f17374b && (jh1 = c1529x3.f17375c) != null) {
                ((S00) this.f15041e).m6563e(c1529x3.f17373a, new C10059a10(jh1, true, false, c1529x3.f17373a, (S00) this.f15041e));
            }
        }
    }

    /* renamed from: T */
    public void m7118T(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((C10456cU1) this.f15039c).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                m7118T(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: U */
    public void m7119U(C9279Lp1 c9279Lp1, boolean z) {
        C10353bq1 c10353bq1 = (C10353bq1) this.f15041e;
        ?? r1 = c9279Lp1.f8964a;
        Collection collection = (Collection) r1;
        int size = collection.size();
        for (int i = 0; i < size; i++) {
            if (((C9765Up1) r1.get(i)).m7424b()) {
                m7141j0(c9279Lp1);
                return;
            }
        }
        AbstractC11715k91 abstractC11715k91 = (AbstractC11715k91) this.f15038b;
        if (abstractC11715k91 == null) {
            throw new IllegalStateException("layoutCoordinates not set");
        }
        AbstractC10075a61.m9135E0(c9279Lp1, abstractC11715k91.mo8551W(0L), new C6471e3(16, this, c10353bq1), false);
        if (((EnumC10035Zp1) this.f15039c) == EnumC10035Zp1.f19605b) {
            if (z) {
                int size2 = collection.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((C9765Up1) r1.get(i2)).m7423a();
                }
            }
            C11437iV1 c11437iV1 = c9279Lp1.f8965b;
            if (c11437iV1 != null) {
                c11437iV1.f47147b = !c10353bq1.f22051c;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m7120V(p000.AbstractC0017AF r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f15041e
            AK r0 = (p000.C0022AK) r0
            boolean r1 = r7 instanceof p000.C1348UJ
            if (r1 == 0) goto L17
            r1 = r7
            UJ r1 = (p000.C1348UJ) r1
            int r2 = r1.f15318i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f15318i = r2
            goto L1c
        L17:
            UJ r1 = new UJ
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.f15316g
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f15318i
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L3e
            if (r3 == r5) goto L38
            if (r3 != r4) goto L30
            Ts r0 = r1.f15315f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L64
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L38:
            Ts r0 = r1.f15315f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L74
        L3e:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r7 = r6.f15040d
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L67
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L4e
            goto L67
        L4e:
            VU1 r7 = r0.m143g()
            XJ r3 = new XJ
            r5 = 0
            r3.<init>(r0, r6, r5)
            r1.f15315f = r6
            r1.f15318i = r4
            java.lang.Object r7 = r7.m7632b(r3, r1)
            if (r7 != r2) goto L63
            goto L72
        L63:
            r0 = r6
        L64:
            tJ r7 = (p000.C8163tJ) r7
            goto L76
        L67:
            r1.f15315f = r6
            r1.f15318i = r5
            r7 = 0
            java.lang.Object r7 = p000.C0022AK.m141f(r0, r7, r1)
            if (r7 != r2) goto L73
        L72:
            return r2
        L73:
            r0 = r6
        L74:
            tJ r7 = (p000.C8163tJ) r7
        L76:
            java.lang.Object r0 = r0.f15041e
            AK r0 = (p000.C0022AK) r0
            Q71 r0 = r0.f162h
            r0.m5889K(r7)
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1320Ts.m7120V(AF):java.lang.Object");
    }

    /* renamed from: W */
    public InterfaceC6464dx m7121W(C7576kx c7576kx, List list) {
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        return (InterfaceC6464dx) ((C13061sR0) this.f15041e).invoke(new C14000y91(c7576kx, list));
    }

    /* renamed from: X */
    public synchronized ArrayList m7122X(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f15038b).iterator();
        while (it.hasNext()) {
            R21 r21 = (R21) it.next();
            if (!arrayList.contains(r21.f12871b) && r21.f12870a.isAssignableFrom(cls)) {
                arrayList.add(r21.f12871b);
            }
        }
        return arrayList;
    }

    /* renamed from: Y */
    public String m7123Y() {
        String str;
        Context context = (Context) this.f15038b;
        String string = ((SharedPreferences) this.f15039c).getString("debug_http_host", null);
        if (string != null && string.length() != 0) {
            return string;
        }
        V81 v81 = V81.f16062c;
        AbstractC10379bz0.m10865q(context, "context");
        V81 v812 = V81.f16062c;
        int integer = context.getResources().getInteger(2131427405);
        if (v812.m7580m().length() > 0) {
            str = v812.m7580m();
        } else {
            String str2 = Build.FINGERPRINT;
            AbstractC10379bz0.m10864p(str2, "FINGERPRINT");
            str = AbstractC13814x12.m35631y0(str2, "vbox", false) ? "10.0.3.2" : (AbstractC13814x12.m35631y0(str2, "generic", false) || E12.m1735v0(str2, "google/sdk_gphone", false)) ? "10.0.2.2" : "localhost";
        }
        String format = String.format(Locale.US, "%s:%d", Arrays.copyOf(new Object[]{str, Integer.valueOf(integer)}, 2));
        if (format.equals("localhost")) {
            AbstractC13498v50.m35073s("Ts", "You seem to be running on device. Run '" + V81.m7575j(context) + "' to forward the debug server's port to the device.");
        }
        return format;
    }

    /* renamed from: Z */
    public synchronized Map m7124Z() {
        try {
            HashMap hashMap = (HashMap) this.f15041e;
            if (hashMap != null) {
                return hashMap;
            }
            HashMap hashMap2 = new HashMap();
            Iterator it = ((ArrayList) this.f15038b).iterator();
            while (it.hasNext()) {
                InterfaceC12047mB1 interfaceC12047mB1 = (InterfaceC12047mB1) it.next();
                if (!(interfaceC12047mB1 instanceof Vn2)) {
                    for (ViewManager viewManager : interfaceC12047mB1.createViewManagers((C8127sq) this.f15039c)) {
                        hashMap2.put(viewManager.getName(), viewManager);
                    }
                }
            }
            this.f15041e = hashMap2;
            return hashMap2;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: a */
    public void mo5092a() {
        switch (this.f15037a) {
            case 4:
                ArrayList arrayList = (ArrayList) this.f15039c;
                if (!arrayList.isEmpty()) {
                    ((HashMap) ((C10251bA2) this.f15040d).f21691a).put((C10465cZ0) this.f15038b, arrayList);
                    break;
                }
                break;
            case 8:
                ((C0983Ok) this.f15039c).mo5092a();
                ((ArrayList) ((C1320Ts) this.f15040d).f15038b).add(new C1241Sd((InterfaceC0569Id) AbstractC8207tz.m34814j1((ArrayList) this.f15041e)));
                break;
            default:
                C0983Ok c0983Ok = (C0983Ok) this.f15041e;
                C12352o41 c12352o41 = (C12352o41) this.f15040d;
                ArrayList arrayList2 = (ArrayList) this.f15038b;
                c0983Ok.getClass();
                AbstractC10379bz0.m10865q(arrayList2, "elements");
                if (c12352o41 != null) {
                    Ml2 m7471C = Uv2.m7471C(c12352o41, (InterfaceC6464dx) c0983Ok.f11083d);
                    if (m7471C == null) {
                        if (((Xx2) c0983Ok.f11082c).m8338S((C7576kx) c0983Ok.f11084e) && AbstractC10379bz0.m10859k(c12352o41.m32911b(), "value")) {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (next instanceof C1241Sd) {
                                    arrayList3.add(next);
                                }
                            }
                            List list = (List) c0983Ok.f11085f;
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                list.add((InterfaceC0569Id) ((C1241Sd) it2.next()).f7786a);
                            }
                            break;
                        }
                    } else {
                        HashMap hashMap = (HashMap) c0983Ok.f11081b;
                        List m10792n = AbstractC10369bv2.m10792n(arrayList2);
                        AbstractC13206tI0 type = m7471C.getType();
                        AbstractC10379bz0.m10864p(type, "getType(...)");
                        hashMap.put(c12352o41, new C10327bh2(m10792n, type));
                        break;
                    }
                }
                break;
        }
    }

    /* renamed from: a0 */
    public C0025AN m7125a0() {
        C0025AN c0025an;
        InterfaceC0993Os interfaceC0993Os;
        C1741aH c1741aH;
        boolean z;
        do {
            synchronized (this) {
                Iterator it = ((LinkedHashSet) this.f15041e).iterator();
                c0025an = null;
                if (it.hasNext()) {
                    interfaceC0993Os = (InterfaceC0993Os) it.next();
                    it.remove();
                } else {
                    interfaceC0993Os = null;
                }
            }
            if (interfaceC0993Os == null) {
                return null;
            }
            ZU0 zu0 = (ZU0) ((InterfaceC1942bH) this.f15039c);
            zu0.getClass();
            synchronized (zu0) {
                try {
                    c1741aH = (C1741aH) ((C0473H9) zu0.f19292b).m3002u(interfaceC0993Os);
                    if (c1741aH != null) {
                        C1741aH c1741aH2 = (C1741aH) ((C0473H9) zu0.f19293c).m3002u(interfaceC0993Os);
                        c1741aH2.getClass();
                        AbstractC8978Ga2.m2710o(c1741aH2.f19920c == 0);
                        c0025an = c1741aH2.f19919b;
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                ZU0.m8972i(c1741aH);
            }
        } while (c0025an == null);
        return c0025an;
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: b */
    public void mo7126b(int i, C12912rY0 c12912rY0, Exception exc) {
        if (m7130d0(i, c12912rY0)) {
            ((C8030rX) this.f15040d).m33833d(exc);
        }
    }

    /* renamed from: b0 */
    public synchronized HashSet m7127b0() {
        HashSet hashSet;
        try {
            hashSet = new HashSet();
            Iterator it = ((ArrayList) this.f15038b).iterator();
            while (it.hasNext()) {
                InterfaceC12047mB1 interfaceC12047mB1 = (InterfaceC12047mB1) it.next();
                if (interfaceC12047mB1 instanceof Vn2) {
                    Collection viewManagerNames = ((Vn2) interfaceC12047mB1).getViewManagerNames((C8127sq) this.f15039c);
                    if (viewManagerNames == null) {
                        AbstractC9028Gz0.m2882g0((C8127sq) this.f15039c, "The ReactPackage called: `" + interfaceC12047mB1.getClass().getSimpleName() + "` is returning null for getViewManagerNames(). This is violating the signature of the method. That method should be updated to return an empty collection.");
                    } else {
                        hashSet.addAll(viewManagerNames);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return hashSet;
    }

    @Override // p000.B32
    /* renamed from: c */
    public boolean mo436c() {
        return ((QE1) this.f15041e) != null;
    }

    /* renamed from: c0 */
    public void m7128c0(SQLiteDatabase sQLiteDatabase) {
        Cm2.m1392b(sQLiteDatabase, (String) Assertions.checkNotNull((String) this.f15040d), 1);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + ((String) Assertions.checkNotNull((String) this.f15041e)));
        sQLiteDatabase.execSQL("CREATE TABLE " + ((String) this.f15041e) + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: d */
    public void mo7129d(int i, C12912rY0 c12912rY0, C11279hY0 c11279hY0) {
        if (m7130d0(i, c12912rY0)) {
            ((C13727wY0) this.f15039c).m35470j(m7132e0(c11279hY0, c12912rY0));
        }
    }

    /* renamed from: d0 */
    public boolean m7130d0(int i, C12912rY0 c12912rY0) {
        C12912rY0 c12912rY02;
        Object obj = this.f15038b;
        AbstractC7790oC abstractC7790oC = (AbstractC7790oC) this.f15041e;
        if (c12912rY0 != null) {
            c12912rY02 = abstractC7790oC.mo4848v(obj, c12912rY0);
            if (c12912rY02 == null) {
                return false;
            }
        } else {
            c12912rY02 = null;
        }
        int mo4850x = abstractC7790oC.mo4850x(i, obj);
        C13727wY0 c13727wY0 = (C13727wY0) this.f15039c;
        if (c13727wY0.f59768a != mo4850x || !Util.areEqual(c13727wY0.f59769b, c12912rY02)) {
            this.f15039c = new C13727wY0(abstractC7790oC.f497c.f59770c, mo4850x, c12912rY02);
        }
        C8030rX c8030rX = (C8030rX) this.f15040d;
        if (c8030rX.f56191a == mo4850x && Util.areEqual(c8030rX.f56192b, c12912rY02)) {
            return true;
        }
        this.f15040d = new C8030rX(abstractC7790oC.f498d.f56193c, mo4850x, c12912rY02);
        return true;
    }

    @Override // p000.InterfaceC1383Us
    public void delete() {
        AZ1 az1 = (AZ1) this.f15038b;
        String str = (String) Assertions.checkNotNull((String) this.f15040d);
        try {
            String str2 = "ExoPlayerCacheIndex" + str;
            SQLiteDatabase writableDatabase = az1.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                int i = Cm2.f2215a;
                try {
                    if (Util.tableExists(writableDatabase, "ExoPlayerVersions")) {
                        writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + str2);
                    writableDatabase.setTransactionSuccessful();
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: e */
    public void mo7131e(int i, C12912rY0 c12912rY0, int i2) {
        if (m7130d0(i, c12912rY0)) {
            ((C8030rX) this.f15040d).m33832c(i2);
        }
    }

    /* renamed from: e0 */
    public C11279hY0 m7132e0(C11279hY0 c11279hY0, C12912rY0 c12912rY0) {
        AbstractC7790oC abstractC7790oC = (AbstractC7790oC) this.f15041e;
        Object obj = this.f15038b;
        long j = c11279hY0.f46350f;
        long mo4849w = abstractC7790oC.mo4849w(j, obj);
        long j2 = c11279hY0.f46351g;
        long mo4849w2 = abstractC7790oC.mo4849w(j2, obj);
        return (mo4849w == j && mo4849w2 == j2) ? c11279hY0 : new C11279hY0(c11279hY0.f46345a, c11279hY0.f46346b, c11279hY0.f46347c, c11279hY0.f46348d, c11279hY0.f46349e, mo4849w, mo4849w2);
    }

    /* renamed from: f0 */
    public Pair m7133f0(float f, float f2, float f3, float f4, EnumC9997Yx1 enumC9997Yx1) {
        int i;
        Float valueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Pair[] pairArr = {new Pair(valueOf, valueOf), new Pair(Float.valueOf(f3), valueOf), new Pair(Float.valueOf(f3), Float.valueOf(f4)), new Pair(valueOf, Float.valueOf(f4))};
        int i2 = 0;
        double d = 2;
        float sqrt = (float) Math.sqrt(((float) Math.pow(f - ((Number) pairArr[0].f51157a).floatValue(), d)) + ((float) Math.pow(f2 - ((Number) pairArr[0].f51158b).floatValue(), d)));
        boolean z = enumC9997Yx1 == EnumC9997Yx1.f18928e;
        while (i < 4) {
            float sqrt2 = (float) Math.sqrt(((float) Math.pow(f - ((Number) pairArr[i].f51157a).floatValue(), d)) + ((float) Math.pow(f2 - ((Number) pairArr[i].f51158b).floatValue(), d)));
            if (z) {
                i = sqrt2 >= sqrt ? i + 1 : 1;
                i2 = i;
                sqrt = sqrt2;
            } else {
                if (sqrt2 <= sqrt) {
                }
                i2 = i;
                sqrt = sqrt2;
            }
        }
        if (((EnumC10051Zx1) this.f15038b) == EnumC10051Zx1.f19720b) {
            return new Pair(Float.valueOf(sqrt), Float.valueOf(sqrt));
        }
        Pair m7135g0 = m7135g0(f, f2, f3, f4, z ? EnumC9997Yx1.f18926c : EnumC9997Yx1.f18927d);
        float floatValue = ((Number) pairArr[i2].f51157a).floatValue() - f;
        float floatValue2 = ((Number) pairArr[i2].f51158b).floatValue() - f2;
        float floatValue3 = ((Number) m7135g0.f51157a).floatValue() / ((Number) m7135g0.f51158b).floatValue();
        if (floatValue3 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || Math.abs(floatValue3) > Float.MAX_VALUE) {
            return new Pair(valueOf, valueOf);
        }
        float sqrt3 = (float) Math.sqrt((floatValue2 * floatValue2 * floatValue3 * floatValue3) + (floatValue * floatValue));
        return new Pair(Float.valueOf(sqrt3), Float.valueOf(sqrt3 / floatValue3));
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: g */
    public void mo7134g(C1256Ss c1256Ss) {
        ((SparseArray) this.f15039c).put(c1256Ss.f14172a, c1256Ss);
    }

    /* renamed from: g0 */
    public Pair m7135g0(float f, float f2, float f3, float f4, EnumC9997Yx1 enumC9997Yx1) {
        float max;
        float max2;
        float f5 = f3 - f;
        float f6 = f4 - f2;
        EnumC9997Yx1 enumC9997Yx12 = EnumC9997Yx1.f18926c;
        if (enumC9997Yx1 == enumC9997Yx12) {
            max = Math.min(f, f5);
            max2 = Math.min(f2, f6);
        } else {
            max = Math.max(f, f5);
            max2 = Math.max(f2, f6);
        }
        if (((EnumC10051Zx1) this.f15038b) != EnumC10051Zx1.f19720b) {
            return new Pair(Float.valueOf(max), Float.valueOf(max2));
        }
        float min = enumC9997Yx1 == enumC9997Yx12 ? Math.min(max, max2) : Math.max(max, max2);
        return new Pair(Float.valueOf(min), Float.valueOf(min));
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: h */
    public boolean mo7136h() {
        try {
            return Cm2.m1391a(((AZ1) this.f15038b).getReadableDatabase(), (String) Assertions.checkNotNull((String) this.f15040d), 1) != -1;
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: all -> 0x0090, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:25:0x0064, B:29:0x0074), top: B:24:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m7137h0(p000.AbstractC0017AF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p000.C12559pK1
            if (r0 == 0) goto L13
            r0 = r8
            pK1 r0 = (p000.C12559pK1) r0
            int r1 = r0.f54733j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f54733j = r1
            goto L18
        L13:
            pK1 r0 = new pK1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f54731h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f54733j
            r3 = 2
            r4 = 1
            Ti2 r5 = p000.Ti2.f14964a
            r6 = 0
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            kotlinx.coroutines.sync.Mutex r1 = r0.f54730g
            Ts r0 = r0.f54729f
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L31
            goto L83
        L31:
            r8 = move-exception
            goto L93
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3b:
            kotlinx.coroutines.sync.Mutex r2 = r0.f54730g
            Ts r4 = r0.f54729f
            p000.AbstractC13426uh0.m34954S(r8)
            r8 = r2
            goto L64
        L44:
            p000.AbstractC13426uh0.m34954S(r8)
            java.lang.Object r8 = r7.f15039c
            QA r8 = (p000.C1079QA) r8
            boolean r8 = r8.m32621R()
            if (r8 == 0) goto L52
            return r5
        L52:
            java.lang.Object r8 = r7.f15038b
            j41 r8 = (p000.C11537j41) r8
            r0.f54729f = r7
            r0.f54730g = r8
            r0.f54733j = r4
            java.lang.Object r2 = r8.m31419e(r0)
            if (r2 != r1) goto L63
            goto L80
        L63:
            r4 = r7
        L64:
            java.lang.Object r2 = r4.f15039c     // Catch: java.lang.Throwable -> L90
            QA r2 = (p000.C1079QA) r2     // Catch: java.lang.Throwable -> L90
            boolean r2 = r2.m32621R()     // Catch: java.lang.Throwable -> L90
            if (r2 == 0) goto L74
            j41 r8 = (p000.C11537j41) r8
            r8.m31421g(r6)
            return r5
        L74:
            r0.f54729f = r4     // Catch: java.lang.Throwable -> L90
            r0.f54730g = r8     // Catch: java.lang.Throwable -> L90
            r0.f54733j = r3     // Catch: java.lang.Throwable -> L90
            java.lang.Object r0 = r4.m7120V(r0)     // Catch: java.lang.Throwable -> L90
            if (r0 != r1) goto L81
        L80:
            return r1
        L81:
            r1 = r8
            r0 = r4
        L83:
            java.lang.Object r8 = r0.f15039c     // Catch: java.lang.Throwable -> L31
            QA r8 = (p000.C1079QA) r8     // Catch: java.lang.Throwable -> L31
            r8.m32623T(r5)     // Catch: java.lang.Throwable -> L31
            j41 r1 = (p000.C11537j41) r1
            r1.m31421g(r6)
            return r5
        L90:
            r0 = move-exception
            r1 = r8
            r8 = r0
        L93:
            j41 r1 = (p000.C11537j41) r1
            r1.m31421g(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1320Ts.m7137h0(AF):java.lang.Object");
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: i */
    public void mo7138i(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0, IOException iOException, boolean z) {
        if (m7130d0(i, c12912rY0)) {
            ((C13727wY0) this.f15039c).m35467g(yp0, m7132e0(c11279hY0, c12912rY0), iOException, z);
        }
    }

    /* renamed from: i0 */
    public void m7139i0(String str) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f15039c;
        AbstractC10379bz0.m10865q(str, "host");
        if (str.length() == 0) {
            sharedPreferences.edit().remove("debug_http_host").apply();
        } else {
            sharedPreferences.edit().putString("debug_http_host", str).apply();
        }
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: j */
    public void mo7140j(int i, C12912rY0 c12912rY0) {
        if (m7130d0(i, c12912rY0)) {
            ((C8030rX) this.f15040d).m33831b();
        }
    }

    /* renamed from: j0 */
    public void m7141j0(C9279Lp1 c9279Lp1) {
        if (((EnumC10035Zp1) this.f15039c) == EnumC10035Zp1.f19605b) {
            AbstractC11715k91 abstractC11715k91 = (AbstractC11715k91) this.f15038b;
            if (abstractC11715k91 == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            AbstractC10075a61.m9135E0(c9279Lp1, abstractC11715k91.mo8551W(0L), new C10190aq1((C10353bq1) this.f15041e, 1), true);
        }
        this.f15039c = EnumC10035Zp1.f19606c;
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: k */
    public void mo7142k(HashMap hashMap) {
        SparseArray sparseArray = (SparseArray) this.f15039c;
        if (sparseArray.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = ((AZ1) this.f15038b).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i = 0; i < sparseArray.size(); i++) {
                try {
                    C1256Ss c1256Ss = (C1256Ss) sparseArray.valueAt(i);
                    if (c1256Ss == null) {
                        writableDatabase.delete((String) Assertions.checkNotNull((String) this.f15041e), "id = ?", new String[]{Integer.toString(sparseArray.keyAt(i))});
                    } else {
                        m7114P(writableDatabase, c1256Ss);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            sparseArray.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: k0 */
    public C0983Ok m7143k0(int i, C7576kx c7576kx, C10263bF1 c10263bF1) {
        C10465cZ0 c10465cZ0 = new C10465cZ0(((C10465cZ0) this.f15038b).f22603a + '@' + i);
        C10251bA2 c10251bA2 = (C10251bA2) this.f15041e;
        HashMap hashMap = (HashMap) c10251bA2.f21691a;
        List list = (List) hashMap.get(c10465cZ0);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(c10465cZ0, list);
        }
        return ((Xx2) c10251bA2.f21692b).m8341V(c7576kx, c10263bF1, list);
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: l */
    public void mo7144l(int i, C12912rY0 c12912rY0) {
        if (m7130d0(i, c12912rY0)) {
            ((C8030rX) this.f15040d).m33830a();
        }
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: m */
    public void mo5102m(C12352o41 c12352o41, C7773nx c7773nx) {
        ((C0983Ok) this.f15038b).mo5102m(c12352o41, c7773nx);
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: n */
    public void mo7145n(long j) {
        String hexString = Long.toHexString(j);
        this.f15040d = hexString;
        this.f15041e = AbstractC8323vk.m35202m("ExoPlayerCacheIndex", hexString);
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: o */
    public InterfaceC12062mI0 mo5103o(C12352o41 c12352o41) {
        return ((C0983Ok) this.f15038b).mo5103o(c12352o41);
    }

    @Override // p000.B32
    /* renamed from: p */
    public void mo437p(String str) {
        InterfaceC0096BS interfaceC0096BS = (InterfaceC0096BS) this.f15038b;
        Activity currentActivity = interfaceC0096BS.getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            String mo603b = interfaceC0096BS.mo603b();
            if (mo603b == null) {
                mo603b = "N/A";
            }
            AbstractC13498v50.m35062h("ReactNative", "Unable to launch redbox because react activity is not available, here is the error that redbox would've displayed: ".concat(mo603b));
            return;
        }
        QE1 qe1 = new QE1(currentActivity, interfaceC0096BS);
        LayoutInflater.from(qe1.getContext()).inflate(2131559243, qe1);
        ListView listView = (ListView) qe1.findViewById(2131362481);
        listView.setOnItemClickListener(qe1);
        qe1.f12347b = listView;
        ((Button) qe1.findViewById(2131362478)).setOnClickListener(new ME1(qe1, 1));
        ((Button) qe1.findViewById(2131362475)).setOnClickListener(new ME1(qe1, 2));
        this.f15041e = qe1;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: q */
    public void mo5104q(C12352o41 c12352o41, C7576kx c7576kx, C12352o41 c12352o412) {
        ((C0983Ok) this.f15038b).mo5104q(c12352o41, c7576kx, c12352o412);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000.X22
    /* renamed from: r */
    public void mo67r(byte[] bArr, int i, int i2, W22 w22, Consumer consumer) {
        ArrayList arrayList;
        Cue cue;
        int i3;
        int i4;
        int readUnsignedInt24;
        C9113In1 c9113In1 = (C9113In1) this.f15040d;
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.f15038b;
        parsableByteArray.reset(bArr, i + i2);
        parsableByteArray.setPosition(i);
        ParsableByteArray parsableByteArray2 = (ParsableByteArray) this.f15039c;
        if (parsableByteArray.bytesLeft() > 0 && parsableByteArray.peekUnsignedByte() == 120) {
            if (((Inflater) this.f15041e) == null) {
                this.f15041e = new Inflater();
            }
            if (Util.inflate(parsableByteArray, parsableByteArray2, (Inflater) this.f15041e)) {
                parsableByteArray.reset(parsableByteArray2.getData(), parsableByteArray2.limit());
            }
        }
        int i5 = 0;
        c9113In1.f6604d = 0;
        int[] iArr = c9113In1.f6602b;
        ParsableByteArray parsableByteArray3 = c9113In1.f6601a;
        c9113In1.f6605e = 0;
        c9113In1.f6606f = 0;
        c9113In1.f6607g = 0;
        c9113In1.f6608h = 0;
        c9113In1.f6609i = 0;
        parsableByteArray3.reset(0);
        c9113In1.f6603c = false;
        ArrayList arrayList2 = new ArrayList();
        while (parsableByteArray.bytesLeft() >= 3) {
            int limit = parsableByteArray.limit();
            int readUnsignedByte = parsableByteArray.readUnsignedByte();
            int readUnsignedShort = parsableByteArray.readUnsignedShort();
            int position = parsableByteArray.getPosition() + readUnsignedShort;
            if (position > limit) {
                parsableByteArray.setPosition(limit);
                arrayList = arrayList2;
                cue = null;
                i3 = i5;
            } else {
                char c = 128;
                if (readUnsignedByte != 128) {
                    switch (readUnsignedByte) {
                        case 20:
                            if (readUnsignedShort % 5 == 2) {
                                parsableByteArray.skipBytes(2);
                                Arrays.fill(iArr, i5);
                                int i6 = readUnsignedShort / 5;
                                int i7 = i5;
                                while (i7 < i6) {
                                    int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                                    char c2 = c;
                                    double readUnsignedByte3 = parsableByteArray.readUnsignedByte();
                                    double readUnsignedByte4 = parsableByteArray.readUnsignedByte() - 128;
                                    double readUnsignedByte5 = parsableByteArray.readUnsignedByte() - 128;
                                    iArr[readUnsignedByte2] = Util.constrainValue((int) ((readUnsignedByte5 * 1.772d) + readUnsignedByte3), 0, 255) | (parsableByteArray.readUnsignedByte() << 24) | (Util.constrainValue((int) ((1.402d * readUnsignedByte4) + readUnsignedByte3), 0, 255) << 16) | (Util.constrainValue((int) ((readUnsignedByte3 - (0.34414d * readUnsignedByte5)) - (readUnsignedByte4 * 0.71414d)), 0, 255) << 8);
                                    i7++;
                                    arrayList2 = arrayList2;
                                    c = c2;
                                    c9113In1 = c9113In1;
                                }
                                arrayList = arrayList2;
                                c9113In1.f6603c = true;
                                break;
                            }
                            arrayList = arrayList2;
                            break;
                        case 21:
                            if (readUnsignedShort >= 4) {
                                parsableByteArray.skipBytes(3);
                                int i8 = readUnsignedShort - 4;
                                if (((128 & parsableByteArray.readUnsignedByte()) != 0 ? 1 : i5) != 0) {
                                    if (i8 >= 7 && (readUnsignedInt24 = parsableByteArray.readUnsignedInt24()) >= 4) {
                                        c9113In1.f6608h = parsableByteArray.readUnsignedShort();
                                        c9113In1.f6609i = parsableByteArray.readUnsignedShort();
                                        parsableByteArray3.reset(readUnsignedInt24 - 4);
                                        i8 = readUnsignedShort - 11;
                                    }
                                }
                                int position2 = parsableByteArray3.getPosition();
                                int limit2 = parsableByteArray3.limit();
                                if (position2 < limit2 && i8 > 0) {
                                    int min = Math.min(i8, limit2 - position2);
                                    parsableByteArray.readBytes(parsableByteArray3.getData(), position2, min);
                                    parsableByteArray3.setPosition(position2 + min);
                                }
                            }
                            arrayList = arrayList2;
                            break;
                        case 22:
                            if (readUnsignedShort >= 19) {
                                c9113In1.f6604d = parsableByteArray.readUnsignedShort();
                                c9113In1.f6605e = parsableByteArray.readUnsignedShort();
                                parsableByteArray.skipBytes(11);
                                c9113In1.f6606f = parsableByteArray.readUnsignedShort();
                                c9113In1.f6607g = parsableByteArray.readUnsignedShort();
                            }
                            arrayList = arrayList2;
                            break;
                        default:
                            arrayList = arrayList2;
                            break;
                    }
                    i3 = 0;
                    cue = null;
                } else {
                    arrayList = arrayList2;
                    if (c9113In1.f6604d == 0 || c9113In1.f6605e == 0 || c9113In1.f6608h == 0 || c9113In1.f6609i == 0 || parsableByteArray3.limit() == 0 || parsableByteArray3.getPosition() != parsableByteArray3.limit() || !c9113In1.f6603c) {
                        cue = null;
                    } else {
                        parsableByteArray3.setPosition(0);
                        int i9 = c9113In1.f6608h * c9113In1.f6609i;
                        int[] iArr2 = new int[i9];
                        int i10 = 0;
                        while (i10 < i9) {
                            int readUnsignedByte6 = parsableByteArray3.readUnsignedByte();
                            if (readUnsignedByte6 != 0) {
                                i4 = i10 + 1;
                                iArr2[i10] = iArr[readUnsignedByte6];
                            } else {
                                int readUnsignedByte7 = parsableByteArray3.readUnsignedByte();
                                if (readUnsignedByte7 != 0) {
                                    i4 = ((readUnsignedByte7 & 64) == 0 ? readUnsignedByte7 & 63 : ((readUnsignedByte7 & 63) << 8) | parsableByteArray3.readUnsignedByte()) + i10;
                                    Arrays.fill(iArr2, i10, i4, (readUnsignedByte7 & 128) == 0 ? iArr[0] : iArr[parsableByteArray3.readUnsignedByte()]);
                                }
                            }
                            i10 = i4;
                        }
                        cue = new Cue.Builder().setBitmap(Bitmap.createBitmap(iArr2, c9113In1.f6608h, c9113In1.f6609i, Bitmap.Config.ARGB_8888)).setPosition(c9113In1.f6606f / c9113In1.f6604d).setPositionAnchor(0).setLine(c9113In1.f6607g / c9113In1.f6605e, 0).setLineAnchor(0).setSize(c9113In1.f6608h / c9113In1.f6604d).setBitmapHeight(c9113In1.f6609i / c9113In1.f6605e).build();
                    }
                    i3 = 0;
                    c9113In1.f6604d = 0;
                    c9113In1.f6605e = 0;
                    c9113In1.f6606f = 0;
                    c9113In1.f6607g = 0;
                    c9113In1.f6608h = 0;
                    c9113In1.f6609i = 0;
                    parsableByteArray3.reset(0);
                    c9113In1.f6603c = false;
                }
                parsableByteArray.setPosition(position);
            }
            ArrayList arrayList3 = arrayList;
            if (cue != null) {
                arrayList3.add(cue);
            }
            int i11 = i3;
            arrayList2 = arrayList3;
            i5 = i11;
        }
        consumer.accept(new C1346UH(arrayList2, C1848C.TIME_UNSET, C1848C.TIME_UNSET));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    @Override // p000.InterfaceC10981fi0
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Shader mo6148s(float r12, float r13) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1320Ts.mo6148s(float, float):android.graphics.Shader");
    }

    @Override // p000.B32
    public void show() {
        InterfaceC0096BS interfaceC0096BS = (InterfaceC0096BS) this.f15038b;
        String mo603b = interfaceC0096BS.mo603b();
        Activity currentActivity = interfaceC0096BS.getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            ReactContext mo620s = interfaceC0096BS.mo620s();
            if (mo620s != null) {
                mo620s.addLifecycleEventListener(new RE1(new RunnableC10740eA1(this, 7), mo620s));
                return;
            }
            if (mo603b == null) {
                mo603b = "N/A";
            }
            AbstractC13498v50.m35062h("ReactNative", "Unable to launch redbox because react activity and react context is not available, here is the error that redbox would've displayed: ".concat(mo603b));
            return;
        }
        QE1 qe1 = (QE1) this.f15041e;
        if ((qe1 != null ? qe1.getContext() : null) != currentActivity) {
            mo437p(NativeRedBoxSpec.NAME);
        }
        QE1 qe12 = (QE1) this.f15041e;
        if (qe12 != null) {
            InterfaceC0096BS interfaceC0096BS2 = qe12.f12346a;
            String mo603b2 = interfaceC0096BS2.mo603b();
            C12425oZ1[] mo619r = interfaceC0096BS2.mo619r();
            if (mo619r == null) {
                mo619r = new C12425oZ1[0];
            }
            if (interfaceC0096BS2.mo612k() == null) {
                throw new IllegalStateException("Required value was null.");
            }
            android.util.Pair create = android.util.Pair.create(mo603b2, mo619r);
            AbstractC10379bz0.m10864p(create, "create(...)");
            android.util.Pair mo610i = interfaceC0096BS2.mo610i(create);
            Object obj = mo610i.first;
            AbstractC10379bz0.m10864p(obj, "first");
            String str = (String) obj;
            Object obj2 = mo610i.second;
            AbstractC10379bz0.m10864p(obj2, "second");
            C12425oZ1[] c12425oZ1Arr = (C12425oZ1[]) obj2;
            ListView listView = qe12.f12347b;
            if (listView == null) {
                AbstractC10379bz0.m10851d0("stackView");
                throw null;
            }
            listView.setAdapter((ListAdapter) new PE1(str, c12425oZ1Arr));
        }
        if (((IR0) this.f15040d) == null) {
            IR0 ir0 = new IR0(currentActivity, this);
            ir0.requestWindowFeature(1);
            QE1 qe13 = (QE1) this.f15041e;
            if (qe13 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ir0.setContentView(qe13);
            this.f15040d = ir0;
        }
        IR0 ir02 = (IR0) this.f15040d;
        if (ir02 != null) {
            ir02.show();
        }
    }

    @Override // p000.InterfaceC12062mI0
    /* renamed from: t */
    public InterfaceC11899lI0 mo6268t(C7576kx c7576kx) {
        ArrayList arrayList = new ArrayList();
        return new C1320Ts(((Xx2) this.f15039c).m8340U(c7576kx, IX1.f6443j9, arrayList), this, arrayList);
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: u */
    public InterfaceC11899lI0 mo5105u(C7576kx c7576kx, C12352o41 c12352o41) {
        return ((C0983Ok) this.f15038b).mo5105u(c7576kx, c12352o41);
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: v */
    public void mo7146v(int i, C12912rY0 c12912rY0, C11279hY0 c11279hY0) {
        if (m7130d0(i, c12912rY0)) {
            ((C13727wY0) this.f15039c).m35461a(m7132e0(c11279hY0, c12912rY0));
        }
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: w */
    public void mo7147w(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0) {
        if (m7130d0(i, c12912rY0)) {
            ((C13727wY0) this.f15039c).m35469i(yp0, m7132e0(c11279hY0, c12912rY0));
        }
    }

    @Override // p000.InterfaceC10348bo2
    /* renamed from: x */
    public Collection mo7148x() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(m7127b0());
        hashSet.addAll(((HashMap) m7124Z()).keySet());
        return hashSet;
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: y */
    public void mo7149y(HashMap hashMap) {
        try {
            SQLiteDatabase writableDatabase = ((AZ1) this.f15038b).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                m7128c0(writableDatabase);
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    m7114P(writableDatabase, (C1256Ss) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                ((SparseArray) this.f15039c).clear();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: z */
    public void mo7150z(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0) {
        if (m7130d0(i, c12912rY0)) {
            ((C13727wY0) this.f15039c).m35463c(yp0, m7132e0(c11279hY0, c12912rY0));
        }
    }

    public C1320Ts(Context context) {
        this.f15037a = 21;
        AbstractC10379bz0.m10865q(context, "appContext");
        this.f15038b = context;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        AbstractC10379bz0.m10864p(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        this.f15039c = defaultSharedPreferences;
        String packageName = context.getPackageName();
        AbstractC10379bz0.m10864p(packageName, "getPackageName(...)");
        this.f15040d = packageName;
        this.f15041e = new LinkedHashMap();
    }

    public C1320Ts(C14038yR0 c14038yR0, InterfaceC12998s11 interfaceC12998s11) {
        this.f15037a = 19;
        AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
        this.f15038b = c14038yR0;
        this.f15039c = interfaceC12998s11;
        this.f15040d = c14038yR0.m36093b(new C13837x91(this, 0));
        this.f15041e = c14038yR0.m36093b(new C13837x91(this, 1));
    }

    public C1320Ts(C12814qu1 c12814qu1, C10251bA2 c10251bA2, C8330vr c8330vr, C0824MH c0824mh) {
        this.f15037a = 24;
        this.f15038b = c10251bA2;
        this.f15039c = c8330vr;
        this.f15040d = c0824mh;
        List list = c12814qu1.f55850g;
        AbstractC10379bz0.m10864p(list, "getClass_List(...)");
        List list2 = list;
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        for (Object obj : list2) {
            linkedHashMap.put(AbstractC10369bv2.m10799u((C10251bA2) this.f15038b, ((C9773Ut1) obj).f15804e), obj);
        }
        this.f15041e = linkedHashMap;
    }

    public C1320Ts(int i) {
        this.f15037a = i;
        switch (i) {
            case 11:
                break;
            case 15:
                this.f15038b = new Pools$SimplePool(10);
                this.f15039c = new C10456cU1(0);
                this.f15040d = new ArrayList();
                this.f15041e = new HashSet();
                break;
            case 22:
                this.f15038b = new ParsableByteArray();
                this.f15039c = new ParsableByteArray();
                this.f15040d = new C9113In1();
                break;
            default:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC1395V3(0));
                this.f15039c = new HashMap();
                this.f15040d = new ReferenceQueue();
                this.f15038b = newSingleThreadExecutor;
                newSingleThreadExecutor.execute(new RunnableC1464W3(this, 0));
                break;
        }
    }

    public C1320Ts(InterfaceC0096BS interfaceC0096BS) {
        this.f15037a = 28;
        this.f15038b = interfaceC0096BS;
        this.f15039c = new CU1();
    }

    public C1320Ts(C7473jU c7473jU, byte b) {
        this.f15037a = 2;
        this.f15038b = c7473jU;
        Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        AbstractC10379bz0.m10864p(newSetFromMap, "newSetFromMap(...)");
        this.f15039c = newSetFromMap;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f15040d = concurrentHashMap;
        C13325u12 c13325u12 = f15036i;
        C13052sM1 c13052sM1 = new C13052sM1(c13325u12, "_root_", true, c7473jU);
        this.f15041e = c13052sM1;
        newSetFromMap.add(c13325u12);
        concurrentHashMap.put("_root_", c13052sM1);
    }

    public C1320Ts(C7473jU c7473jU) {
        this.f15037a = 1;
        this.f15038b = new ArrayList();
        this.f15040d = new HashSet();
        this.f15041e = c7473jU;
        this.f15039c = f15034g;
    }

    public C1320Ts(AndroidComposeView androidComposeView, C2039cl c2039cl) {
        this.f15037a = 6;
        this.f15038b = androidComposeView;
        this.f15039c = c2039cl;
        AutofillManager autofillManager = (AutofillManager) androidComposeView.getContext().getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            this.f15040d = autofillManager;
            androidComposeView.setImportantForAutofill(1);
            AutofillId autofillId = androidComposeView.getAutofillId();
            if (autofillId != null) {
                this.f15041e = autofillId;
                return;
            }
            throw AbstractC0804Lz.m4600q("Required value was null.");
        }
        throw new IllegalStateException("Autofill service could not be located.");
    }

    public C1320Ts(ArrayList arrayList, InterfaceC8762Ca2 interfaceC8762Ca2, C13210tK0 c13210tK0, ContentResolver contentResolver) {
        this.f15037a = 3;
        this.f15038b = interfaceC8762Ca2;
        this.f15039c = c13210tK0;
        this.f15040d = contentResolver;
        this.f15041e = arrayList;
    }

    public C1320Ts(C10353bq1 c10353bq1) {
        this.f15037a = 23;
        this.f15041e = c10353bq1;
        this.f15039c = EnumC10035Zp1.f19604a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1320Ts(V91 v91) {
        Bundle bundle;
        int i;
        ArrayList arrayList;
        Bundle bundle2;
        int i2;
        this.f15037a = 20;
        new ArrayList();
        this.f15041e = new Bundle();
        this.f15040d = v91;
        Context context = v91.f16082a;
        ArrayList arrayList2 = v91.f16105x;
        ArrayList arrayList3 = v91.f16084c;
        ArrayList arrayList4 = v91.f16085d;
        this.f15038b = context;
        Notification.Builder builder = new Notification.Builder(context, v91.f16101t);
        this.f15039c = builder;
        Notification notification = v91.f16104w;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(v91.f16086e).setContentText(v91.f16087f).setContentInfo(null).setContentIntent(v91.f16088g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(v91.f16090i).setProgress(0, 0, false);
        IconCompat iconCompat = v91.f16089h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.m9586e(context));
        builder.setSubText(null).setUsesChronometer(false).setPriority(v91.f16091j);
        Iterator it = v91.f16083b.iterator();
        while (it.hasNext()) {
            P91 p91 = (P91) it.next();
            int i3 = Build.VERSION.SDK_INT;
            if (p91.f11376b == null && (i2 = p91.f11379e) != 0) {
                p91.f11376b = IconCompat.m9582a(i2);
            }
            IconCompat iconCompat2 = p91.f11376b;
            boolean z = p91.f11377c;
            Bundle bundle3 = p91.f11375a;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompat2 != null ? iconCompat2.m9586e(context2) : context2, p91.f11380f, p91.f11381g);
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            builder2.setAllowGeneratedReplies(z);
            bundle2.putInt("android.support.action.semanticAction", 0);
            if (i3 >= 28) {
                AbstractC7595lF.m32183s(builder2);
            }
            if (i3 >= 29) {
                AbstractC0572Ig.m3648z(builder2);
            }
            if (i3 >= 31) {
                AbstractC8381we.m35489e(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", p91.f11378d);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.f15039c).addAction(builder2.build());
            context2 = null;
        }
        Bundle bundle4 = v91.f16098q;
        if (bundle4 != null) {
            ((Bundle) this.f15041e).putAll(bundle4);
        }
        int i4 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f15039c).setShowWhen(v91.f16092k);
        ((Notification.Builder) this.f15039c).setLocalOnly(v91.f16096o);
        ((Notification.Builder) this.f15039c).setGroup(v91.f16094m);
        ((Notification.Builder) this.f15039c).setSortKey(null);
        ((Notification.Builder) this.f15039c).setGroupSummary(v91.f16095n);
        ((Notification.Builder) this.f15039c).setCategory(v91.f16097p);
        ((Notification.Builder) this.f15039c).setColor(v91.f16099r);
        ((Notification.Builder) this.f15039c).setVisibility(v91.f16100s);
        ((Notification.Builder) this.f15039c).setPublicVersion(null);
        ((Notification.Builder) this.f15039c).setSound(notification.sound, notification.audioAttributes);
        if (i4 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    throw GD0.m2522d(it2);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    C6646gi c6646gi = new C6646gi(arrayList2.size() + arrayList.size());
                    c6646gi.addAll(arrayList);
                    c6646gi.addAll(arrayList2);
                    arrayList2 = new ArrayList(c6646gi);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                ((Notification.Builder) this.f15039c).addPerson((String) it3.next());
            }
        }
        if (arrayList4.size() > 0) {
            if (v91.f16098q == null) {
                v91.f16098q = new Bundle();
            }
            Bundle bundle5 = v91.f16098q.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                String num = Integer.toString(i5);
                P91 p912 = (P91) arrayList4.get(i5);
                Bundle bundle8 = new Bundle();
                if (p912.f11376b == null && (i = p912.f11379e) != 0) {
                    p912.f11376b = IconCompat.m9582a(i);
                }
                IconCompat iconCompat3 = p912.f11376b;
                Bundle bundle9 = p912.f11375a;
                bundle8.putInt(C5126m4.i.f35933K0, iconCompat3 != null ? iconCompat3.m9583b() : 0);
                bundle8.putCharSequence(C5126m4.i.f35925G0, p912.f11380f);
                bundle8.putParcelable("actionIntent", p912.f11381g);
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", p912.f11377c);
                bundle8.putBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS, bundle);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", p912.f11378d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (v91.f16098q == null) {
                v91.f16098q = new Bundle();
            }
            v91.f16098q.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.f15041e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i6 = Build.VERSION.SDK_INT;
        ((Notification.Builder) this.f15039c).setExtras(v91.f16098q);
        ((Notification.Builder) this.f15039c).setRemoteInputHistory(null);
        ((Notification.Builder) this.f15039c).setBadgeIconType(0);
        ((Notification.Builder) this.f15039c).setSettingsText(null);
        ((Notification.Builder) this.f15039c).setShortcutId(null);
        ((Notification.Builder) this.f15039c).setTimeoutAfter(0L);
        ((Notification.Builder) this.f15039c).setGroupAlertBehavior(v91.f16102u);
        if (!TextUtils.isEmpty(v91.f16101t)) {
            ((Notification.Builder) this.f15039c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i6 >= 28) {
            Iterator it4 = arrayList3.iterator();
            if (it4.hasNext()) {
                throw GD0.m2522d(it4);
            }
        }
        if (i6 >= 29) {
            AbstractC0572Ig.m3645w((Notification.Builder) this.f15039c, v91.f16103v);
            AbstractC0572Ig.m3647y((Notification.Builder) this.f15039c);
        }
        if (i6 >= 36) {
            AbstractC1463W2.m7817e((Notification.Builder) this.f15039c);
        }
    }

    public C1320Ts(Typeface typeface, C11525j01 c11525j01) {
        int i;
        int i2;
        int i3;
        int i4;
        this.f15037a = 18;
        this.f15041e = typeface;
        this.f15038b = c11525j01;
        this.f15040d = new C12014m01(1024);
        int m2293a = c11525j01.m2293a(6);
        if (m2293a != 0) {
            int i5 = m2293a + c11525j01.f4281a;
            i = ((ByteBuffer) c11525j01.f4284d).getInt(((ByteBuffer) c11525j01.f4284d).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.f15039c = new char[i * 2];
        int m2293a2 = c11525j01.m2293a(6);
        if (m2293a2 != 0) {
            int i6 = m2293a2 + c11525j01.f4281a;
            i2 = ((ByteBuffer) c11525j01.f4284d).getInt(((ByteBuffer) c11525j01.f4284d).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            C11306hh2 c11306hh2 = new C11306hh2(this, i7);
            C11362i01 m30098b = c11306hh2.m30098b();
            int m2293a3 = m30098b.m2293a(4);
            Character.toChars(m2293a3 != 0 ? ((ByteBuffer) m30098b.f4284d).getInt(m2293a3 + m30098b.f4281a) : 0, (char[]) this.f15039c, i7 * 2);
            C11362i01 m30098b2 = c11306hh2.m30098b();
            int m2293a4 = m30098b2.m2293a(16);
            if (m2293a4 != 0) {
                int i8 = m2293a4 + m30098b2.f4281a;
                i3 = ((ByteBuffer) m30098b2.f4284d).getInt(((ByteBuffer) m30098b2.f4284d).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            AbstractC12776qh2.m33651n(i3 > 0, "invalid metadata codepoint length");
            C12014m01 c12014m01 = (C12014m01) this.f15040d;
            C11362i01 m30098b3 = c11306hh2.m30098b();
            int m2293a5 = m30098b3.m2293a(16);
            if (m2293a5 != 0) {
                int i9 = m2293a5 + m30098b3.f4281a;
                i4 = ((ByteBuffer) m30098b3.f4284d).getInt(((ByteBuffer) m30098b3.f4284d).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            c12014m01.m32347a(c11306hh2, 0, i4 - 1);
        }
    }

    public C1320Ts(C1629Yc c1629Yc, InterfaceC1942bH interfaceC1942bH) {
        this.f15037a = 7;
        this.f15038b = c1629Yc;
        this.f15039c = interfaceC1942bH;
        this.f15041e = new LinkedHashSet();
        this.f15040d = new T41(this, 4);
    }

    public C1320Ts(C10251bA2 c10251bA2, C10465cZ0 c10465cZ0) {
        this.f15037a = 4;
        this.f15041e = c10251bA2;
        this.f15037a = 4;
        this.f15040d = c10251bA2;
        this.f15038b = c10465cZ0;
        this.f15039c = new ArrayList();
    }

    public C1320Ts(C13024sA0 c13024sA0, Gg2 gg2, Lazy lazy) {
        this.f15037a = 17;
        AbstractC10379bz0.m10865q(gg2, "typeParameterResolver");
        this.f15038b = c13024sA0;
        this.f15039c = gg2;
        this.f15040d = lazy;
        this.f15041e = new C7473jU(this, gg2);
    }

    public C1320Ts(Xx2 xx2, C12352o41 c12352o41, C0983Ok c0983Ok) {
        this.f15037a = 9;
        this.f15039c = xx2;
        this.f15040d = c12352o41;
        this.f15041e = c0983Ok;
        this.f15038b = new ArrayList();
    }

    public C1320Ts(C0983Ok c0983Ok, C1320Ts c1320Ts, ArrayList arrayList) {
        this.f15037a = 8;
        this.f15039c = c0983Ok;
        this.f15040d = c1320Ts;
        this.f15041e = arrayList;
        this.f15038b = c0983Ok;
    }

    public C1320Ts(AbstractC7790oC abstractC7790oC, Object obj) {
        this.f15037a = 12;
        this.f15041e = abstractC7790oC;
        this.f15039c = new C13727wY0(abstractC7790oC.f497c.f59770c, 0, null);
        this.f15040d = new C8030rX(abstractC7790oC.f498d.f56193c, 0, null);
        this.f15038b = obj;
    }

    public C1320Ts(Signature signature) {
        this.f15037a = 10;
        this.f15038b = signature;
        this.f15039c = null;
        this.f15040d = null;
        this.f15041e = null;
    }

    public C1320Ts(Cipher cipher) {
        this.f15037a = 10;
        this.f15038b = null;
        this.f15039c = cipher;
        this.f15040d = null;
        this.f15041e = null;
    }

    public C1320Ts(Mac mac) {
        this.f15037a = 10;
        this.f15038b = null;
        this.f15039c = null;
        this.f15040d = mac;
        this.f15041e = null;
    }

    public C1320Ts(IdentityCredential identityCredential) {
        this.f15037a = 10;
        this.f15038b = null;
        this.f15039c = null;
        this.f15040d = null;
        this.f15041e = identityCredential;
    }

    public C1320Ts(C1553XR c1553xr) {
        this.f15037a = 14;
        this.f15041e = c1553xr;
        List list = c1553xr.f17652e.f15819t;
        AbstractC10379bz0.m10864p(list, "getEnumEntryList(...)");
        List list2 = list;
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        for (Object obj : list2) {
            linkedHashMap.put(AbstractC10369bv2.m10801w((InterfaceC12681q41) c1553xr.f17659l.f988b, ((C11018fu1) obj).f45273d), obj);
        }
        this.f15038b = linkedHashMap;
        C1553XR c1553xr2 = (C1553XR) this.f15041e;
        this.f15039c = ((C14038yR0) ((C0834MR) c1553xr2.f17659l.f987a).f9334a).m36094c(new C6405d2(4, this, c1553xr2));
        C14038yR0 c14038yR0 = (C14038yR0) ((C0834MR) ((C1553XR) this.f15041e).f17659l.f987a).f9334a;
        C6733i2 c6733i2 = new C6733i2(this, 8);
        c14038yR0.getClass();
        this.f15040d = new C13550vR0(c14038yR0, c6733i2);
    }

    public C1320Ts(ArrayList arrayList, C8127sq c8127sq) {
        this.f15037a = 27;
        this.f15038b = arrayList;
        this.f15039c = c8127sq;
        this.f15040d = new HashMap();
    }

    public C1320Ts(C0022AK c0022ak, List list) {
        this.f15037a = 13;
        this.f15041e = c0022ak;
        this.f15038b = new C11537j41();
        this.f15039c = C90.m1075a();
        this.f15040d = AbstractC8207tz.m34825u1(list);
    }

    public C1320Ts(AZ1 az1) {
        this.f15037a = 0;
        this.f15038b = az1;
        this.f15039c = new SparseArray();
    }
}
