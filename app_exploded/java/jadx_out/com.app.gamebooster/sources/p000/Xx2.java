package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import androidx.media3.common.util.Util;
import com.facebook.react.bridge.ReactApplicationContext;
import com.speedchecker.android.sdk.Room.AppDatabase;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import io.sentry.C6785A2;
import io.sentry.C6789B2;
import io.sentry.C6871W1;
import io.sentry.C7245m2;
import io.sentry.EnumC7361t2;
import io.sentry.RunnableC6850R0;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.config.AbstractC7152a;
import io.sentry.metrics.InterfaceC7247a;
import io.sentry.transport.C7378q;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Xx2 implements InterfaceC0107Bd, InterfaceC0779Ld, InterfaceC7247a {

    /* renamed from: a */
    public Object f18148a;

    /* renamed from: b */
    public Object f18149b;

    /* renamed from: c */
    public Object f18150c;

    /* renamed from: d */
    public Object f18151d;

    /* renamed from: e */
    public Object f18152e;

    /* renamed from: f */
    public Object f18153f;

    public Xx2(String str, String str2, String str3, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this(str, str3, bool, reactApplicationContext);
        this.f18151d = str2;
    }

    /* renamed from: F */
    public static ColorStateList m8315F(int i, Context context) {
        int m6257c = R92.m6257c(2130968880, context);
        int m6256b = R92.m6256b(2130968875, context);
        int[] iArr = R92.f12924b;
        int[] iArr2 = R92.f12926d;
        int m7802c = AbstractC1459Vz.m7802c(m6257c, i);
        return new ColorStateList(new int[][]{iArr, iArr2, R92.f12925c, R92.f12928f}, new int[]{m6256b, m7802c, AbstractC1459Vz.m7802c(m6257c, i), i});
    }

    /* renamed from: H */
    public static /* synthetic */ List m8316H(Xx2 xx2, AbstractC0392G abstractC0392G, C10465cZ0 c10465cZ0, Boolean bool, boolean z, int i) {
        boolean z2 = (i & 4) == 0;
        if ((i & 16) != 0) {
            bool = null;
        }
        return xx2.m8329G(abstractC0392G, c10465cZ0, z2, false, bool, (i & 32) != 0 ? false : z);
    }

    /* renamed from: K */
    public static C10465cZ0 m8317K(AbstractC0200D1 abstractC0200D1, InterfaceC12681q41 interfaceC12681q41, QU1 qu1, int i, boolean z) {
        AbstractC10379bz0.m10865q(abstractC0200D1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC8432xM.m35732r(i, "kind");
        if (abstractC0200D1 instanceof C9935Xt1) {
            X40 x40 = FD0.f4107a;
            C11400iD0 m2245a = FD0.m2245a((C9935Xt1) abstractC0200D1, interfaceC12681q41, qu1);
            if (m2245a != null) {
                return AbstractC9028Gz0.m2853K(m2245a);
            }
        } else if (abstractC0200D1 instanceof C11833ku1) {
            X40 x402 = FD0.f4107a;
            C11400iD0 m2247c = FD0.m2247c((C11833ku1) abstractC0200D1, interfaceC12681q41, qu1);
            if (m2247c != null) {
                return AbstractC9028Gz0.m2853K(m2247c);
            }
        } else if (abstractC0200D1 instanceof C13140su1) {
            C9582Rf0 c9582Rf0 = ED0.f3236d;
            AbstractC10379bz0.m10864p(c9582Rf0, "propertySignature");
            C14010yD0 c14010yD0 = (C14010yD0) C90.m1060L((AbstractC9420Of0) abstractC0200D1, c9582Rf0);
            if (c14010yD0 != null) {
                int m4582A = AbstractC0804Lz.m4582A(i);
                if (m4582A == 1) {
                    return R81.m6207E((C13140su1) abstractC0200D1, interfaceC12681q41, qu1, true, true, z);
                }
                if (m4582A != 2) {
                    if (m4582A != 3 || (c14010yD0.f60973b & 8) != 8) {
                        return null;
                    }
                    C13685wD0 c13685wD0 = c14010yD0.f60977f;
                    AbstractC10379bz0.m10864p(c13685wD0, "getSetter(...)");
                    return new C10465cZ0(interfaceC12681q41.getString(c13685wD0.f59604c).concat(interfaceC12681q41.getString(c13685wD0.f59605d)));
                }
                if (c14010yD0.m36050g()) {
                    C13685wD0 c13685wD02 = c14010yD0.f60976e;
                    AbstractC10379bz0.m10864p(c13685wD02, "getGetter(...)");
                    return new C10465cZ0(interfaceC12681q41.getString(c13685wD02.f59604c).concat(interfaceC12681q41.getString(c13685wD02.f59605d)));
                }
            }
        }
        return null;
    }

    /* renamed from: M */
    public static LayerDrawable m8318M(XH1 xh1, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable m8181c = xh1.m8181c(2131230847, context);
        Drawable m8181c2 = xh1.m8181c(2131230848, context);
        if ((m8181c instanceof BitmapDrawable) && m8181c.getIntrinsicWidth() == dimensionPixelSize && m8181c.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) m8181c;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            m8181c.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            m8181c.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((m8181c2 instanceof BitmapDrawable) && m8181c2.getIntrinsicWidth() == dimensionPixelSize && m8181c2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) m8181c2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            m8181c2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            m8181c2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    /* renamed from: b0 */
    public static void m8319b0(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = C7972qf.f55704b;
        }
        mutate.setColorFilter(C7972qf.m33568c(i, mode));
    }

    /* renamed from: o */
    public static C0287EN m8320o(DataInputStream dataInputStream) {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0) {
                throw new IOException(AbstractC9327Mm1.m4805l(readInt2, "Invalid value size: "));
            }
            int min = Math.min(readInt2, 10485760);
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            int i2 = 0;
            while (i2 != readInt2) {
                int i3 = i2 + min;
                bArr = Arrays.copyOf(bArr, i3);
                dataInputStream.readFully(bArr, i2, min);
                min = Math.min(readInt2 - i3, 10485760);
                i2 = i3;
            }
            hashMap.put(readUTF, bArr);
        }
        return new C0287EN(hashMap);
    }

    /* renamed from: r */
    public static void m8321r(C0287EN c0287en, DataOutputStream dataOutputStream) {
        Set<Map.Entry> entrySet = c0287en.f3318b.entrySet();
        dataOutputStream.writeInt(entrySet.size());
        for (Map.Entry entry : entrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    /* renamed from: u */
    public static final AbstractC0682KD m8322u(Xx2 xx2, C12352o41 c12352o41, Object obj) {
        AbstractC0682KD m29150u = C6505eZ.m29150u((C13161t11) xx2.f18150c, obj);
        if (m29150u != null) {
            return m29150u;
        }
        String str = "Unsupported annotation argument: " + c12352o41;
        AbstractC10379bz0.m10865q(str, "message");
        return new Y10(str);
    }

    /* renamed from: w */
    public static boolean m8323w(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: A */
    public void m8324A(String str) {
        AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) this.f18148a;
        abstractC13372uJ1.assertNotSuspendingTransaction();
        K42 k42 = (K42) this.f18151d;
        A32 m2469a = k42.m2469a();
        m2469a.mo30084J(1, str);
        abstractC13372uJ1.beginTransaction();
        try {
            m2469a.mo76n();
            abstractC13372uJ1.setTransactionSuccessful();
        } finally {
            abstractC13372uJ1.endTransaction();
            k42.m2474l(m2469a);
        }
    }

    /* renamed from: B */
    public void m8325B(Gw2... gw2Arr) {
        AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) this.f18148a;
        abstractC13372uJ1.assertNotSuspendingTransaction();
        abstractC13372uJ1.beginTransaction();
        try {
            C12981rv2 c12981rv2 = (C12981rv2) this.f18150c;
            c12981rv2.getClass();
            AbstractC10379bz0.m10865q(gw2Arr, "entities");
            A32 m2469a = c12981rv2.m2469a();
            try {
                for (Gw2 gw2 : gw2Arr) {
                    c12981rv2.mo30290p(m2469a, gw2);
                    m2469a.mo76n();
                }
                c12981rv2.m2474l(m2469a);
                abstractC13372uJ1.setTransactionSuccessful();
            } catch (Throwable th) {
                c12981rv2.m2474l(m2469a);
                throw th;
            }
        } finally {
            abstractC13372uJ1.endTransaction();
        }
    }

    /* renamed from: C */
    public C0853Mk m8326C() {
        String str = ((String) this.f18148a) == null ? " transportName" : "";
        if (((H00) this.f18150c) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f18151d) == null) {
            str = AbstractC0804Lz.m4593j(str, " eventMillis");
        }
        if (((Long) this.f18152e) == null) {
            str = AbstractC0804Lz.m4593j(str, " uptimeMillis");
        }
        if (((HashMap) this.f18153f) == null) {
            str = AbstractC0804Lz.m4593j(str, " autoMetadata");
        }
        if (str.isEmpty()) {
            return new C0853Mk((String) this.f18148a, (Integer) this.f18149b, (H00) this.f18150c, ((Long) this.f18151d).longValue(), ((Long) this.f18152e).longValue(), (HashMap) this.f18153f);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    /* renamed from: D */
    public Tn2 m8327D() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f18152e;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.f18153f;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(AbstractC11112gW0.m29786e0(linkedHashMap2.size()));
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            Object key = entry.getKey();
            M32 m32 = ((C0309Ei) entry.getValue()).f3588c;
            if (m32 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            linkedHashMap3.put(key, m32);
        }
        LinkedHashMap m29441n0 = AbstractC10949fW0.m29441n0(linkedHashMap, linkedHashMap3);
        Iterator it = m29441n0.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC6518em abstractC6518em = (AbstractC6518em) ((Map.Entry) it.next()).getValue();
            EnumC9399Nv1 enumC9399Nv1 = EnumC9399Nv1.f10538a;
            abstractC6518em.getClass();
            abstractC6518em.f44386g = enumC9399Nv1;
            abstractC6518em.f46422d = (C12723qL0) this.f18149b;
            abstractC6518em.f46421c = true;
        }
        return new Tn2((String) this.f18150c, new C2025ca(this, 20), AbstractC13019s81.m34065H((XD0) this.f18148a), (LinkedHashMap) this.f18151d, AbstractC8207tz.m34825u1(m29441n0.values()));
    }

    /* renamed from: E */
    public Gw2 m8328E() {
        C13698wJ1 m35348e = C13698wJ1.m35348e(0, "SELECT * FROM backupdata WHERE type='debugCounters' ORDER BY timestamp DESC LIMIT 1");
        AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) this.f18148a;
        abstractC13372uJ1.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(abstractC13372uJ1, m35348e, false);
        try {
            int m34329E = AbstractC13100sh0.m34329E(m34696Q, "id");
            int m34329E2 = AbstractC13100sh0.m34329E(m34696Q, "timestamp");
            int m34329E3 = AbstractC13100sh0.m34329E(m34696Q, "type");
            int m34329E4 = AbstractC13100sh0.m34329E(m34696Q, "data");
            Gw2 gw2 = null;
            if (m34696Q.moveToFirst()) {
                Gw2 gw22 = new Gw2();
                gw22.f5373a = m34696Q.getLong(m34329E);
                gw22.f5374b = m34696Q.getLong(m34329E2);
                if (m34696Q.isNull(m34329E3)) {
                    gw22.f5375c = null;
                } else {
                    gw22.f5375c = m34696Q.getString(m34329E3);
                }
                if (m34696Q.isNull(m34329E4)) {
                    gw22.f5376d = null;
                } else {
                    gw22.f5376d = m34696Q.getString(m34329E4);
                }
                gw2 = gw22;
            }
            m34696Q.close();
            m35348e.release();
            return gw2;
        } catch (Throwable th) {
            m34696Q.close();
            m35348e.release();
            throw th;
        }
    }

    /* renamed from: G */
    public List m8329G(AbstractC0392G abstractC0392G, C10465cZ0 c10465cZ0, boolean z, boolean z2, Boolean bool, boolean z3) {
        List list;
        EF1 m34072O = AbstractC13019s81.m34072O(abstractC0392G, z, z2, bool, z3, (C13316ty2) this.f18148a, (C12340o01) this.f18153f);
        if (m34072O == null) {
            if (abstractC0392G instanceof C9613Ru1) {
                IX1 ix1 = (IX1) ((C9613Ru1) abstractC0392G).f4719d;
                C12390oI0 c12390oI0 = ix1 instanceof C12390oI0 ? (C12390oI0) ix1 : null;
                if (c12390oI0 != null) {
                    m34072O = c12390oI0.f53900a;
                }
            }
            m34072O = null;
        }
        return (m34072O == null || (list = (List) ((C1431Vd) ((C13061sR0) this.f18149b).invoke(m34072O)).f16378a.get(c10465cZ0)) == null) ? C12994s00.f56619a : list;
    }

    /* renamed from: I */
    public void m8330I() {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f18150c;
        ArrayList arrayList = new ArrayList(1000);
        do {
            C6785A2 c6785a2 = (C6785A2) concurrentLinkedQueue.poll();
            if (c6785a2 != null) {
                arrayList.add(c6785a2);
            }
            if (concurrentLinkedQueue.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 1000);
        if (arrayList.isEmpty()) {
            return;
        }
        C11569jG0 c11569jG0 = (C11569jG0) this.f18149b;
        C6789B2 c6789b2 = new C6789B2(arrayList);
        c11569jG0.getClass();
        try {
            c11569jG0.m31460C(c11569jG0.m31469q(c6789b2), null);
        } catch (IOException e) {
            ((SentryAndroidOptions) c11569jG0.f49897b).getLogger().mo30503d(EnumC7361t2.WARNING, e, "Capturing metrics failed.", new Object[0]);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            C7378q c7378q = (C7378q) ((C6871W1) this.f18153f).f47566b;
            int i2 = C7378q.f49387a;
            c7378q.releaseShared(1);
        }
    }

    /* renamed from: J */
    public C1256Ss m8331J(String str) {
        return (C1256Ss) ((HashMap) this.f18148a).get(str);
    }

    /* renamed from: L */
    public C1256Ss m8332L(String str) {
        HashMap hashMap = (HashMap) this.f18148a;
        C1256Ss c1256Ss = (C1256Ss) hashMap.get(str);
        if (c1256Ss != null) {
            return c1256Ss;
        }
        SparseArray sparseArray = (SparseArray) this.f18149b;
        int size = sparseArray.size();
        int i = 0;
        int keyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (keyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            keyAt = i;
        }
        C1256Ss c1256Ss2 = new C1256Ss(keyAt, str, C0287EN.f3316c);
        hashMap.put(str, c1256Ss2);
        sparseArray.put(keyAt, str);
        ((SparseBooleanArray) this.f18151d).put(keyAt, true);
        ((InterfaceC1383Us) this.f18152e).mo7134g(c1256Ss2);
        return c1256Ss2;
    }

    /* renamed from: N */
    public ColorStateList m8333N(int i, Context context) {
        if (i == 2131230804) {
            return AbstractC6490eM.m29040I(2131099669, context);
        }
        if (i == 2131230850) {
            return AbstractC6490eM.m29040I(2131099672, context);
        }
        if (i != 2131230849) {
            if (i == 2131230792) {
                return m8315F(R92.m6257c(2130968875, context), context);
            }
            if (i == 2131230786) {
                return m8315F(0, context);
            }
            if (i == 2131230791) {
                return m8315F(R92.m6257c(2130968873, context), context);
            }
            if (i == 2131230845 || i == 2131230846) {
                return AbstractC6490eM.m29040I(2131099671, context);
            }
            if (m8323w(i, (int[]) this.f18149b)) {
                return R92.m6258d(2130968881, context);
            }
            if (m8323w(i, (int[]) this.f18152e)) {
                return AbstractC6490eM.m29040I(2131099668, context);
            }
            if (m8323w(i, (int[]) this.f18153f)) {
                return AbstractC6490eM.m29040I(2131099667, context);
            }
            if (i == 2131230842) {
                return AbstractC6490eM.m29040I(2131099670, context);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList m6258d = R92.m6258d(2130968932, context);
        if (m6258d == null || !m6258d.isStateful()) {
            iArr[0] = R92.f12924b;
            iArr2[0] = R92.m6256b(2130968932, context);
            iArr[1] = R92.f12927e;
            iArr2[1] = R92.m6257c(2130968879, context);
            iArr[2] = R92.f12928f;
            iArr2[2] = R92.m6257c(2130968932, context);
        } else {
            int[] iArr3 = R92.f12924b;
            iArr[0] = iArr3;
            iArr2[0] = m6258d.getColorForState(iArr3, 0);
            iArr[1] = R92.f12927e;
            iArr2[1] = R92.m6257c(2130968879, context);
            iArr[2] = R92.f12928f;
            iArr2[2] = m6258d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* renamed from: O */
    public Uri m8334O() {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f18148a;
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String str = (String) this.f18151d;
        if (str == null) {
            str = "*/*";
        }
        String extensionFromMimeType = singleton.getExtensionFromMimeType(str);
        if (!m8337R()) {
            if (m8339T()) {
                Uri parse = Uri.parse((String) this.f18149b);
                if (parse.getPath() != null) {
                    return AbstractC9511Px1.m5784a(reactApplicationContext, new File(parse.getPath()));
                }
            }
            return null;
        }
        String substring = ((Uri) this.f18150c).toString().substring(((String) this.f18151d).length() + 13);
        String str2 = (String) this.f18152e;
        if (str2 == null) {
            str2 = System.nanoTime() + "";
        }
        try {
            File file = new File(((Boolean) this.f18153f).booleanValue() ? reactApplicationContext.getCacheDir() : reactApplicationContext.getExternalCacheDir(), Environment.DIRECTORY_DOWNLOADS);
            if (!file.exists() && !file.mkdirs()) {
                throw new IOException("mkdirs failed on " + file.getAbsolutePath());
            }
            File file2 = new File(file, str2 + "." + extensionFromMimeType);
            FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file2), file2);
            m31041k.write(Base64.decode(substring, 0));
            m31041k.flush();
            m31041k.close();
            return AbstractC9511Px1.m5784a(reactApplicationContext, file2);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: P */
    public View m8335P(Context context, C6709hg c6709hg, Throwable th) {
        XD0 xd0 = (XD0) this.f18148a;
        AbstractC6925S.m30752i("ExpoModulesCore", "Couldn't create view of type " + xd0, th);
        C9136Iz0 c9136Iz0 = (C9136Iz0) c6709hg.f46459j.getValue();
        if (c9136Iz0 != null) {
            CodedException codedException = th instanceof CodedException ? (CodedException) th : null;
            if (codedException == null) {
                codedException = new UnexpectedException(th);
            }
            c9136Iz0.m3715d(codedException);
        }
        if (ViewGroup.class.isAssignableFrom(AbstractC13019s81.m34065H(xd0))) {
            AbstractC10379bz0.m10865q(context, "context");
            return new I10(context);
        }
        AbstractC10379bz0.m10865q(context, "context");
        return new Z10(context);
    }

    /* renamed from: Q */
    public void m8336Q(long j) {
        InterfaceC1383Us interfaceC1383Us;
        SparseArray sparseArray = (SparseArray) this.f18149b;
        HashMap hashMap = (HashMap) this.f18148a;
        InterfaceC1383Us interfaceC1383Us2 = (InterfaceC1383Us) this.f18152e;
        interfaceC1383Us2.mo7145n(j);
        InterfaceC1383Us interfaceC1383Us3 = (InterfaceC1383Us) this.f18153f;
        if (interfaceC1383Us3 != null) {
            interfaceC1383Us3.mo7145n(j);
        }
        if (interfaceC1383Us2.mo7136h() || (interfaceC1383Us = (InterfaceC1383Us) this.f18153f) == null || !interfaceC1383Us.mo7136h()) {
            interfaceC1383Us2.mo7111K(hashMap, sparseArray);
        } else {
            ((InterfaceC1383Us) this.f18153f).mo7111K(hashMap, sparseArray);
            interfaceC1383Us2.mo7149y(hashMap);
        }
        InterfaceC1383Us interfaceC1383Us4 = (InterfaceC1383Us) this.f18153f;
        if (interfaceC1383Us4 != null) {
            interfaceC1383Us4.delete();
            this.f18153f = null;
        }
    }

    /* renamed from: R */
    public boolean m8337R() {
        Uri uri = (Uri) this.f18150c;
        if (uri.getScheme() == null || !uri.getScheme().equals("data")) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        for (char c : uri.toString().substring(5).toCharArray()) {
            if (c == ';') {
                break;
            }
            sb.append(c);
        }
        this.f18151d = sb.toString();
        return true;
    }

    /* renamed from: S */
    public boolean m8338S(C7576kx c7576kx) {
        EF1 m1050B;
        if (c7576kx.m32098e() != null && AbstractC10379bz0.m10859k(c7576kx.m32099f().m32911b(), "Container") && (m1050B = C90.m1050B((C13316ty2) this.f18148a, c7576kx, (C12340o01) this.f18153f)) != null) {
            LinkedHashSet linkedHashSet = AbstractC10791eY1.f44216a;
            Class cls = m1050B.f3257a;
            AbstractC10379bz0.m10865q(cls, "klass");
            C6732i1 m33297y = AbstractC12586pY0.m33297y(cls.getDeclaredAnnotations());
            boolean z = false;
            while (m33297y.hasNext()) {
                Annotation annotation = (Annotation) m33297y.next();
                AbstractC10379bz0.m10862n(annotation);
                if (AbstractC10426cF1.m11011a(AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(annotation))).equals(JC0.f6955b)) {
                    z = true;
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: T */
    public boolean m8339T() {
        Uri uri = (Uri) this.f18150c;
        if (uri.getScheme() == null) {
            return false;
        }
        if (!uri.getScheme().equals("content") && !uri.getScheme().equals("file")) {
            return false;
        }
        if (((String) this.f18151d) == null) {
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
            String mimeTypeFromExtension = fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl) : null;
            this.f18151d = mimeTypeFromExtension;
            if (mimeTypeFromExtension == null) {
                String m5786c = AbstractC9511Px1.m5786c((ReactApplicationContext) this.f18148a, uri, (Boolean) this.f18153f);
                if (m5786c == null) {
                    return false;
                }
                String fileExtensionFromUrl2 = MimeTypeMap.getFileExtensionFromUrl(m5786c);
                this.f18151d = fileExtensionFromUrl2 != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl2) : null;
            }
            if (((String) this.f18151d) == null) {
                this.f18151d = "*/*";
            }
        }
        return true;
    }

    /* renamed from: U */
    public C0983Ok m8340U(C7576kx c7576kx, IX1 ix1, List list) {
        AbstractC10379bz0.m10865q(list, "result");
        InterfaceC6464dx m33617K = AbstractC12776qh2.m33617K((C13161t11) this.f18150c, c7576kx, (C1320Ts) this.f18151d);
        C0983Ok c0983Ok = new C0983Ok();
        c0983Ok.f11082c = this;
        c0983Ok.f11083d = m33617K;
        c0983Ok.f11084e = c7576kx;
        c0983Ok.f11085f = list;
        c0983Ok.f11086g = ix1;
        c0983Ok.f11080a = this;
        c0983Ok.f11081b = new HashMap();
        return c0983Ok;
    }

    /* renamed from: V */
    public C0983Ok m8341V(C7576kx c7576kx, C10263bF1 c10263bF1, List list) {
        AbstractC10379bz0.m10865q(list, "result");
        if (AbstractC10791eY1.f44216a.contains(c7576kx)) {
            return null;
        }
        return m8340U(c7576kx, c10263bF1, list);
    }

    /* renamed from: W */
    public Object m8342W(AbstractC0392G abstractC0392G, C13140su1 c13140su1, int i, AbstractC13206tI0 abstractC13206tI0, Function2 function2) {
        Object invoke;
        EF1 m34072O = AbstractC13019s81.m34072O(abstractC0392G, true, true, T80.f14450B.mo5911d(c13140su1.f57337d), FD0.m2248d(c13140su1), (C13316ty2) this.f18148a, (C12340o01) this.f18153f);
        if (m34072O == null) {
            if (abstractC0392G instanceof C9613Ru1) {
                IX1 ix1 = (IX1) ((C9613Ru1) abstractC0392G).f4719d;
                C12390oI0 c12390oI0 = ix1 instanceof C12390oI0 ? (C12390oI0) ix1 : null;
                if (c12390oI0 != null) {
                    m34072O = c12390oI0.f53900a;
                }
            }
            m34072O = null;
        }
        if (m34072O != null) {
            C12340o01 c12340o01 = m34072O.f3258b.f49913b;
            C12340o01 c12340o012 = C1953bS.f21798e;
            AbstractC10379bz0.m10865q(c12340o012, "version");
            C10465cZ0 m8317K = m8317K(c13140su1, (InterfaceC12681q41) abstractC0392G.f4717b, (QU1) abstractC0392G.f4718c, i, c12340o01.m6476a(c12340o012.f13346b, c12340o012.f13347c, c12340o012.f13348d));
            if (m8317K != null && (invoke = function2.invoke(((C13061sR0) this.f18149b).invoke(m34072O), m8317K)) != null) {
                if (AbstractC11478ik2.m30371a(abstractC13206tI0)) {
                    invoke = (AbstractC0682KD) invoke;
                    if (invoke instanceof C8395ws) {
                        return new Ah2(((Number) ((C8395ws) invoke).f7786a).byteValue());
                    }
                    if (invoke instanceof ST1) {
                        return new Ah2(((Number) ((ST1) invoke).f7786a).shortValue());
                    }
                    if (invoke instanceof C9132Ix0) {
                        return new Ah2(((Number) ((C9132Ix0) invoke).f7786a).intValue());
                    }
                    if (invoke instanceof TT0) {
                        return new Ah2(((Number) ((TT0) invoke).f7786a).longValue());
                    }
                }
                return invoke;
            }
        }
        return null;
    }

    /* renamed from: X */
    public List m8343X(AbstractC0392G abstractC0392G, C13140su1 c13140su1, EnumC0592J enumC0592J) {
        C10465cZ0 m6207E;
        C10465cZ0 m6207E2;
        QU1 qu1 = (QU1) abstractC0392G.f4718c;
        InterfaceC12681q41 interfaceC12681q41 = (InterfaceC12681q41) abstractC0392G.f4717b;
        Boolean mo5911d = T80.f14450B.mo5911d(c13140su1.f57337d);
        boolean m2248d = FD0.m2248d(c13140su1);
        if (enumC0592J == EnumC0592J.f6789a) {
            m6207E2 = R81.m6207E(c13140su1, interfaceC12681q41, qu1, (r12 & 8) == 0, (r12 & 16) == 0, true);
            if (m6207E2 != null) {
                return m8316H(this, abstractC0392G, m6207E2, mo5911d, m2248d, 8);
            }
        } else {
            m6207E = R81.m6207E(c13140su1, interfaceC12681q41, qu1, (r12 & 8) == 0, (r12 & 16) == 0, true);
            if (m6207E != null) {
                if (AbstractC13814x12.m35631y0(m6207E.f22603a, "$delegate", false) == (enumC0592J == EnumC0592J.f6791c)) {
                    return m8329G(abstractC0392G, m6207E, true, true, mo5911d, m2248d);
                }
            }
        }
        return C12994s00.f56619a;
    }

    /* renamed from: Y */
    public void m8344Y(String str) {
        SparseArray sparseArray = (SparseArray) this.f18149b;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f18151d;
        HashMap hashMap = (HashMap) this.f18148a;
        C1256Ss c1256Ss = (C1256Ss) hashMap.get(str);
        if (c1256Ss != null && c1256Ss.f14174c.isEmpty() && c1256Ss.f14175d.isEmpty()) {
            hashMap.remove(str);
            int i = c1256Ss.f14172a;
            boolean z = sparseBooleanArray.get(i);
            ((InterfaceC1383Us) this.f18152e).mo7107A(c1256Ss, z);
            if (z) {
                sparseArray.remove(i);
                sparseBooleanArray.delete(i);
            } else {
                sparseArray.put(i, null);
                ((SparseBooleanArray) this.f18150c).put(i, true);
            }
        }
    }

    /* renamed from: Z */
    public void m8345Z(boolean z) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f18152e;
        if (z) {
            atomicBoolean.set(true);
        } else if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        try {
            ((C7245m2) this.f18151d).mo31123a(z ? 0 : 5000, new RunnableC6850R0(this, 9));
        } catch (RejectedExecutionException e) {
            atomicBoolean.set(false);
            ((SentryAndroidOptions) this.f18148a).getLogger().mo30504f(EnumC7361t2.WARNING, "Metrics batch processor flush task rejected", e);
        }
    }

    @Override // io.sentry.metrics.InterfaceC7247a
    /* renamed from: a */
    public void mo8346a(long j) {
        m8345Z(true);
        try {
            C6871W1 c6871w1 = (C6871W1) this.f18153f;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c6871w1.getClass();
            ((C7378q) c6871w1.f47566b).tryAcquireSharedNanos(1, timeUnit.toNanos(j));
        } catch (InterruptedException e) {
            ((SentryAndroidOptions) this.f18148a).getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to flush metrics events", e);
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac A[Catch: all -> 0x00b1, TryCatch #1 {all -> 0x00b1, blocks: (B:31:0x0094, B:33:0x00ac, B:35:0x00b7, B:37:0x00bd, B:39:0x00c3, B:41:0x00cb, B:50:0x012b, B:51:0x012f, B:53:0x0135, B:57:0x0143, B:58:0x014a, B:59:0x0150, B:61:0x00f0, B:62:0x00f4, B:64:0x00fa, B:68:0x0108, B:69:0x010f, B:47:0x00d8, B:45:0x00e4, B:60:0x00ea), top: B:30:0x0094, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7 A[Catch: all -> 0x00b1, TryCatch #1 {all -> 0x00b1, blocks: (B:31:0x0094, B:33:0x00ac, B:35:0x00b7, B:37:0x00bd, B:39:0x00c3, B:41:0x00cb, B:50:0x012b, B:51:0x012f, B:53:0x0135, B:57:0x0143, B:58:0x014a, B:59:0x0150, B:61:0x00f0, B:62:0x00f4, B:64:0x00fa, B:68:0x0108, B:69:0x010f, B:47:0x00d8, B:45:0x00e4, B:60:0x00ea), top: B:30:0x0094, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bd A[Catch: all -> 0x00b1, TryCatch #1 {all -> 0x00b1, blocks: (B:31:0x0094, B:33:0x00ac, B:35:0x00b7, B:37:0x00bd, B:39:0x00c3, B:41:0x00cb, B:50:0x012b, B:51:0x012f, B:53:0x0135, B:57:0x0143, B:58:0x014a, B:59:0x0150, B:61:0x00f0, B:62:0x00f4, B:64:0x00fa, B:68:0x0108, B:69:0x010f, B:47:0x00d8, B:45:0x00e4, B:60:0x00ea), top: B:30:0x0094, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3 A[Catch: all -> 0x00b1, TryCatch #1 {all -> 0x00b1, blocks: (B:31:0x0094, B:33:0x00ac, B:35:0x00b7, B:37:0x00bd, B:39:0x00c3, B:41:0x00cb, B:50:0x012b, B:51:0x012f, B:53:0x0135, B:57:0x0143, B:58:0x014a, B:59:0x0150, B:61:0x00f0, B:62:0x00f4, B:64:0x00fa, B:68:0x0108, B:69:0x010f, B:47:0x00d8, B:45:0x00e4, B:60:0x00ea), top: B:30:0x0094, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb A[Catch: all -> 0x00b1, TRY_LEAVE, TryCatch #1 {all -> 0x00b1, blocks: (B:31:0x0094, B:33:0x00ac, B:35:0x00b7, B:37:0x00bd, B:39:0x00c3, B:41:0x00cb, B:50:0x012b, B:51:0x012f, B:53:0x0135, B:57:0x0143, B:58:0x014a, B:59:0x0150, B:61:0x00f0, B:62:0x00f4, B:64:0x00fa, B:68:0x0108, B:69:0x010f, B:47:0x00d8, B:45:0x00e4, B:60:0x00ea), top: B:30:0x0094, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa A[Catch: all -> 0x00b1, LOOP:2: B:62:0x00f4->B:64:0x00fa, LOOP_END, TryCatch #1 {all -> 0x00b1, blocks: (B:31:0x0094, B:33:0x00ac, B:35:0x00b7, B:37:0x00bd, B:39:0x00c3, B:41:0x00cb, B:50:0x012b, B:51:0x012f, B:53:0x0135, B:57:0x0143, B:58:0x014a, B:59:0x0150, B:61:0x00f0, B:62:0x00f4, B:64:0x00fa, B:68:0x0108, B:69:0x010f, B:47:0x00d8, B:45:0x00e4, B:60:0x00ea), top: B:30:0x0094, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00b4  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m8347a0(java.util.concurrent.atomic.AtomicBoolean r19) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Xx2.m8347a0(java.util.concurrent.atomic.AtomicBoolean):void");
    }

    @Override // io.sentry.metrics.InterfaceC7247a
    /* renamed from: b */
    public void mo8348b(boolean z) {
        C7245m2 c7245m2 = (C7245m2) this.f18151d;
        if (z) {
            m8345Z(true);
            c7245m2.submit(new RunnableC7022t(this, 15));
        } else {
            c7245m2.mo31124b(((SentryAndroidOptions) this.f18148a).getShutdownTimeoutMillis());
            while (!((ConcurrentLinkedQueue) this.f18150c).isEmpty()) {
                m8330I();
            }
        }
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: c */
    public List mo4450c(AbstractC0392G abstractC0392G, C11018fu1 c11018fu1) {
        AbstractC10379bz0.m10865q(abstractC0392G, "container");
        String string = ((InterfaceC12681q41) abstractC0392G.f4717b).getString(c11018fu1.f45273d);
        String m33102b = AbstractC7858ox.m33102b(((C9613Ru1) abstractC0392G).f13453g.m32096b());
        AbstractC10379bz0.m10865q(m33102b, "desc");
        return m8316H(this, abstractC0392G, new C10465cZ0(string + '#' + m33102b), null, false, 60);
    }

    /* renamed from: c0 */
    public void m8349c0() {
        ((InterfaceC1383Us) this.f18152e).mo7142k((HashMap) this.f18148a);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f18150c;
        int size = sparseBooleanArray.size();
        for (int i = 0; i < size; i++) {
            ((SparseArray) this.f18149b).remove(sparseBooleanArray.keyAt(i));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.f18151d).clear();
    }

    /* renamed from: d */
    public ArrayList m8350d() {
        C13698wJ1 m35348e = C13698wJ1.m35348e(0, "SELECT * FROM backupdata");
        AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) this.f18148a;
        abstractC13372uJ1.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(abstractC13372uJ1, m35348e, false);
        try {
            int m34329E = AbstractC13100sh0.m34329E(m34696Q, "id");
            int m34329E2 = AbstractC13100sh0.m34329E(m34696Q, "timestamp");
            int m34329E3 = AbstractC13100sh0.m34329E(m34696Q, "type");
            int m34329E4 = AbstractC13100sh0.m34329E(m34696Q, "data");
            ArrayList arrayList = new ArrayList(m34696Q.getCount());
            while (m34696Q.moveToNext()) {
                Gw2 gw2 = new Gw2();
                gw2.f5373a = m34696Q.getLong(m34329E);
                gw2.f5374b = m34696Q.getLong(m34329E2);
                if (m34696Q.isNull(m34329E3)) {
                    gw2.f5375c = null;
                } else {
                    gw2.f5375c = m34696Q.getString(m34329E3);
                }
                if (m34696Q.isNull(m34329E4)) {
                    gw2.f5376d = null;
                } else {
                    gw2.f5376d = m34696Q.getString(m34329E4);
                }
                arrayList.add(gw2);
            }
            m34696Q.close();
            m35348e.release();
            return arrayList;
        } catch (Throwable th) {
            m34696Q.close();
            m35348e.release();
            throw th;
        }
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: f */
    public List mo4451f(AbstractC0392G abstractC0392G, AbstractC0200D1 abstractC0200D1, int i) {
        AbstractC10379bz0.m10865q(abstractC0200D1, "proto");
        AbstractC8432xM.m35732r(i, "kind");
        if (i == 2) {
            return m8343X(abstractC0392G, (C13140su1) abstractC0200D1, EnumC0592J.f6789a);
        }
        C10465cZ0 m8317K = m8317K(abstractC0200D1, (InterfaceC12681q41) abstractC0392G.f4717b, (QU1) abstractC0392G.f4718c, i, false);
        return m8317K == null ? C12994s00.f56619a : m8316H(this, abstractC0392G, m8317K, null, false, 60);
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: h */
    public ArrayList mo4452h(C8803Cu1 c8803Cu1, InterfaceC12681q41 interfaceC12681q41) {
        AbstractC10379bz0.m10865q(c8803Cu1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        Object m5308i = c8803Cu1.m5308i(ED0.f3238f);
        AbstractC10379bz0.m10864p(m5308i, "getExtension(...)");
        Iterable<C9611Rt1> iterable = (Iterable) m5308i;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable, 10));
        for (C9611Rt1 c9611Rt1 : iterable) {
            AbstractC10379bz0.m10862n(c9611Rt1);
            arrayList.add(((C9076Hw0) this.f18152e).m3355f(c9611Rt1, interfaceC12681q41));
        }
        return arrayList;
    }

    /* renamed from: i */
    public ArrayList m8351i(Long l) {
        AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) this.f18148a;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT * FROM backupdata WHERE type='logPassive' AND timestamp>? ORDER BY timestamp ASC");
        m35348e.mo30085R(1, l.longValue());
        abstractC13372uJ1.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(abstractC13372uJ1, m35348e, false);
        try {
            int m34329E = AbstractC13100sh0.m34329E(m34696Q, "id");
            int m34329E2 = AbstractC13100sh0.m34329E(m34696Q, "timestamp");
            int m34329E3 = AbstractC13100sh0.m34329E(m34696Q, "type");
            int m34329E4 = AbstractC13100sh0.m34329E(m34696Q, "data");
            ArrayList arrayList = new ArrayList(m34696Q.getCount());
            while (m34696Q.moveToNext()) {
                Gw2 gw2 = new Gw2();
                gw2.f5373a = m34696Q.getLong(m34329E);
                gw2.f5374b = m34696Q.getLong(m34329E2);
                if (m34696Q.isNull(m34329E3)) {
                    gw2.f5375c = null;
                } else {
                    gw2.f5375c = m34696Q.getString(m34329E3);
                }
                if (m34696Q.isNull(m34329E4)) {
                    gw2.f5376d = null;
                } else {
                    gw2.f5376d = m34696Q.getString(m34329E4);
                }
                arrayList.add(gw2);
            }
            m34696Q.close();
            m35348e.release();
            return arrayList;
        } catch (Throwable th) {
            m34696Q.close();
            m35348e.release();
            throw th;
        }
    }

    /* renamed from: j */
    public ArrayList m8352j(String str) {
        AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) this.f18148a;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT * FROM backupdata WHERE type=? ORDER BY timestamp ASC");
        m35348e.mo30084J(1, str);
        abstractC13372uJ1.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(abstractC13372uJ1, m35348e, false);
        try {
            int m34329E = AbstractC13100sh0.m34329E(m34696Q, "id");
            int m34329E2 = AbstractC13100sh0.m34329E(m34696Q, "timestamp");
            int m34329E3 = AbstractC13100sh0.m34329E(m34696Q, "type");
            int m34329E4 = AbstractC13100sh0.m34329E(m34696Q, "data");
            ArrayList arrayList = new ArrayList(m34696Q.getCount());
            while (m34696Q.moveToNext()) {
                Gw2 gw2 = new Gw2();
                gw2.f5373a = m34696Q.getLong(m34329E);
                gw2.f5374b = m34696Q.getLong(m34329E2);
                if (m34696Q.isNull(m34329E3)) {
                    gw2.f5375c = null;
                } else {
                    gw2.f5375c = m34696Q.getString(m34329E3);
                }
                if (m34696Q.isNull(m34329E4)) {
                    gw2.f5376d = null;
                } else {
                    gw2.f5376d = m34696Q.getString(m34329E4);
                }
                arrayList.add(gw2);
            }
            m34696Q.close();
            m35348e.release();
            return arrayList;
        } catch (Throwable th) {
            m34696Q.close();
            m35348e.release();
            throw th;
        }
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: k */
    public ArrayList mo4453k(C9073Hu1 c9073Hu1, InterfaceC12681q41 interfaceC12681q41) {
        AbstractC10379bz0.m10865q(c9073Hu1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        Object m5308i = c9073Hu1.m5308i(ED0.f3240h);
        AbstractC10379bz0.m10864p(m5308i, "getExtension(...)");
        Iterable<C9611Rt1> iterable = (Iterable) m5308i;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable, 10));
        for (C9611Rt1 c9611Rt1 : iterable) {
            AbstractC10379bz0.m10862n(c9611Rt1);
            arrayList.add(((C9076Hw0) this.f18152e).m3355f(c9611Rt1, interfaceC12681q41));
        }
        return arrayList;
    }

    /* renamed from: l */
    public void m8353l(long j) {
        AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) this.f18148a;
        abstractC13372uJ1.assertNotSuspendingTransaction();
        K42 k42 = (K42) this.f18152e;
        A32 m2469a = k42.m2469a();
        m2469a.mo30085R(1, j);
        abstractC13372uJ1.beginTransaction();
        try {
            m2469a.mo76n();
            abstractC13372uJ1.setTransactionSuccessful();
        } finally {
            abstractC13372uJ1.endTransaction();
            k42.m2474l(m2469a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if ((r11 & 64) == 64) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r11.f13455i != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if ((r11 & 64) == 64) goto L11;
     */
    @Override // p000.InterfaceC0779Ld
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List mo4454m(p000.AbstractC0392G r10, p000.AbstractC0200D1 r11, int r12, int r13, p000.C9235Ku1 r14) {
        /*
            r9 = this;
            java.lang.String r14 = "callableProto"
            p000.AbstractC10379bz0.m10865q(r11, r14)
            java.lang.String r14 = "kind"
            p000.AbstractC8432xM.m35732r(r12, r14)
            java.lang.Object r14 = r10.f4717b
            q41 r14 = (p000.InterfaceC12681q41) r14
            java.lang.Object r0 = r10.f4718c
            QU1 r0 = (p000.QU1) r0
            r1 = 0
            cZ0 r12 = m8317K(r11, r14, r0, r12, r1)
            if (r12 == 0) goto L92
            boolean r14 = r11 instanceof p000.C11833ku1
            r0 = 32
            r2 = 64
            r3 = 1
            if (r14 == 0) goto L30
            ku1 r11 = (p000.C11833ku1) r11
            int r11 = r11.f51208c
            r14 = r11 & 32
            if (r14 != r0) goto L2b
            goto L2e
        L2b:
            r11 = r11 & r2
            if (r11 != r2) goto L55
        L2e:
            r1 = r3
            goto L55
        L30:
            boolean r14 = r11 instanceof p000.C13140su1
            if (r14 == 0) goto L41
            su1 r11 = (p000.C13140su1) r11
            int r11 = r11.f57336c
            r14 = r11 & 32
            if (r14 != r0) goto L3d
            goto L40
        L3d:
            r11 = r11 & r2
            if (r11 != r2) goto L55
        L40:
            goto L2e
        L41:
            boolean r14 = r11 instanceof p000.C9935Xt1
            if (r14 == 0) goto L7a
            r11 = r10
            Ru1 r11 = (p000.C9613Ru1) r11
            Tt1 r14 = r11.f13454h
            Tt1 r0 = p000.EnumC9719Tt1.ENUM_CLASS
            if (r14 != r0) goto L50
            r1 = 2
            goto L55
        L50:
            boolean r11 = r11.f13455i
            if (r11 == 0) goto L55
            goto L2e
        L55:
            int r13 = r13 + r1
            cZ0 r5 = new cZ0
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = r12.f22603a
            r11.append(r12)
            r11.append(r2)
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            r5.<init>(r11)
            r7 = 0
            r8 = 60
            r6 = 0
            r3 = r9
            r4 = r10
            java.util.List r10 = m8316H(r3, r4, r5, r6, r7, r8)
            return r10
        L7a:
            java.lang.UnsupportedOperationException r10 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Unsupported message: "
            r12.<init>(r13)
            java.lang.Class r11 = r11.getClass()
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            r10.<init>(r11)
            throw r10
        L92:
            s00 r10 = p000.C12994s00.f56619a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Xx2.mo4454m(G, D1, int, int, Ku1):java.util.List");
    }

    /* renamed from: n */
    public void m8354n(Gw2... gw2Arr) {
        AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) this.f18148a;
        abstractC13372uJ1.assertNotSuspendingTransaction();
        abstractC13372uJ1.beginTransaction();
        try {
            ((C6759iR) this.f18149b).m33126s(gw2Arr);
            abstractC13372uJ1.setTransactionSuccessful();
        } finally {
            abstractC13372uJ1.endTransaction();
        }
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: p */
    public ArrayList mo4455p(C9613Ru1 c9613Ru1) {
        AbstractC10379bz0.m10865q(c9613Ru1, "container");
        IX1 ix1 = (IX1) c9613Ru1.f4719d;
        C12390oI0 c12390oI0 = ix1 instanceof C12390oI0 ? (C12390oI0) ix1 : null;
        EF1 ef1 = c12390oI0 != null ? c12390oI0.f53900a : null;
        if (ef1 == null) {
            throw new IllegalStateException(("Class for loading annotations is not found: " + c9613Ru1.f13453g.m32095a()).toString());
        }
        ArrayList arrayList = new ArrayList(1);
        Class cls = ef1.f3257a;
        AbstractC10379bz0.m10865q(cls, "klass");
        C6732i1 m33297y = AbstractC12586pY0.m33297y(cls.getDeclaredAnnotations());
        while (m33297y.hasNext()) {
            Annotation annotation = (Annotation) m33297y.next();
            AbstractC10379bz0.m10862n(annotation);
            Class m34065H = AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(annotation));
            C0983Ok m8341V = m8341V(AbstractC10426cF1.m11011a(m34065H), new C10263bF1(annotation), arrayList);
            if (m8341V != null) {
                AbstractC11188gw2.m29880N(m8341V, annotation, m34065H);
            }
        }
        return arrayList;
    }

    @Override // p000.InterfaceC0107Bd
    /* renamed from: q */
    public Object mo703q(AbstractC0392G abstractC0392G, C13140su1 c13140su1, AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        return m8342W(abstractC0392G, c13140su1, 2, abstractC13206tI0, C0529I.f6129c);
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: s */
    public List mo4456s(AbstractC0392G abstractC0392G, C13140su1 c13140su1) {
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        return m8343X(abstractC0392G, c13140su1, EnumC0592J.f6790b);
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: t */
    public List mo4457t(AbstractC0392G abstractC0392G, C13140su1 c13140su1) {
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        return m8343X(abstractC0392G, c13140su1, EnumC0592J.f6791c);
    }

    /* renamed from: v */
    public void m8355v(String str, String str2) {
        HashMap hashMap = (HashMap) this.f18153f;
        if (hashMap == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap.put(str, str2);
    }

    @Override // p000.InterfaceC0107Bd
    /* renamed from: x */
    public Object mo704x(AbstractC0392G abstractC0392G, C13140su1 c13140su1, AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        return m8342W(abstractC0392G, c13140su1, 3, abstractC13206tI0, C0529I.f6128b);
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: y */
    public List mo4458y(AbstractC0392G abstractC0392G, AbstractC0200D1 abstractC0200D1, int i) {
        AbstractC10379bz0.m10865q(abstractC0200D1, "proto");
        AbstractC8432xM.m35732r(i, "kind");
        C10465cZ0 m8317K = m8317K(abstractC0200D1, (InterfaceC12681q41) abstractC0392G.f4717b, (QU1) abstractC0392G.f4718c, i, false);
        if (m8317K == null) {
            return C12994s00.f56619a;
        }
        return m8316H(this, abstractC0392G, new C10465cZ0(AbstractC0804Lz.m4595l(m8317K.f22603a, "@0", new StringBuilder())), null, false, 60);
    }

    /* renamed from: z */
    public void m8356z() {
        AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) this.f18148a;
        abstractC13372uJ1.assertNotSuspendingTransaction();
        K42 k42 = (K42) this.f18153f;
        A32 m2469a = k42.m2469a();
        abstractC13372uJ1.beginTransaction();
        try {
            m2469a.mo76n();
            abstractC13372uJ1.setTransactionSuccessful();
        } finally {
            abstractC13372uJ1.endTransaction();
            k42.m2474l(m2469a);
        }
    }

    public Xx2(XD0 xd0, C12723qL0 c12723qL0) {
        AbstractC10379bz0.m10865q(xd0, "viewClass");
        this.f18148a = xd0;
        this.f18149b = c12723qL0;
        this.f18150c = xd0.mo8168i();
        this.f18151d = new LinkedHashMap();
        this.f18152e = new LinkedHashMap();
        this.f18153f = new LinkedHashMap();
    }

    public Xx2(Z81 z81, C13052sM1 c13052sM1, XD0 xd0, InterfaceC9291Lv1 interfaceC9291Lv1, C13765wl1 c13765wl1) {
        AbstractC10379bz0.m10865q(z81, "logger");
        AbstractC10379bz0.m10865q(c13052sM1, "scope");
        AbstractC10379bz0.m10865q(xd0, "clazz");
        this.f18148a = z81;
        this.f18149b = c13052sM1;
        this.f18150c = xd0;
        this.f18151d = interfaceC9291Lv1;
        this.f18152e = c13765wl1;
        this.f18153f = "t:'" + YD0.m8480a(xd0) + "' - q:'" + interfaceC9291Lv1 + '\'';
    }

    public Xx2(String str, String str2, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this.f18149b = str;
        this.f18150c = Uri.parse(str);
        this.f18152e = str2;
        this.f18153f = bool;
        this.f18148a = reactApplicationContext;
    }

    public Xx2(AppDatabase appDatabase) {
        this.f18148a = appDatabase;
        this.f18149b = new C6759iR(appDatabase);
        this.f18150c = new C12981rv2(appDatabase, 1);
        this.f18151d = new K42(appDatabase, 20);
        this.f18152e = new K42(appDatabase, 21);
        this.f18153f = new K42(appDatabase, 22);
    }

    public Xx2(SentryAndroidOptions sentryAndroidOptions, C11569jG0 c11569jG0) {
        this.f18152e = new AtomicBoolean(false);
        this.f18153f = new C6871W1(10);
        this.f18148a = sentryAndroidOptions;
        this.f18149b = c11569jG0;
        this.f18150c = new ConcurrentLinkedQueue();
        this.f18151d = new C7245m2(sentryAndroidOptions);
    }

    public Xx2(boolean[] zArr, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5) {
        this.f18148a = zArr;
        this.f18149b = strArr;
        this.f18150c = strArr2;
        this.f18151d = strArr3;
        this.f18152e = strArr4;
        this.f18153f = strArr5;
    }
}
