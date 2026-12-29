package p000;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Base64;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.datastore.preferences.protobuf.AbstractC1790a;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.recyclerview.widget.AbstractC1900l;
import com.adjust.sdk.OnLastDeeplinkReadListener;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.JsonIOException;
import com.ironsource.C5115lf;
import com.unity3d.services.core.fid.Constants;
import com.vungle.ads.internal.executor.FutureC5932b;
import expo.modules.securestore.KeyStoreException;
import expo.modules.securestore.SecureStoreOptions;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* renamed from: xZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C13893xZ1 implements InterfaceC0130C, OnLastDeeplinkReadListener, HZ0, InterfaceC13403uZ0, InterfaceC9469Pc1, InterfaceC7884pM, W01, InterfaceC0288EO, InterfaceC13317tz0, InterfaceC0268E4, MF0, InterfaceC13886xW0, Callback, InterfaceC11899lI0, InterfaceC11650jn2 {

    /* renamed from: c */
    public static final C8934Ff0 f60439c = new C8934Ff0(1);

    /* renamed from: d */
    public static C13893xZ1 f60440d;

    /* renamed from: a */
    public final /* synthetic */ int f60441a;

    /* renamed from: b */
    public Object f60442b;

    public /* synthetic */ C13893xZ1(Object obj, int i) {
        this.f60441a = i;
        this.f60442b = obj;
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: A */
    public Object mo5883A(AbstractC7864p2 abstractC7864p2, Object obj) {
        return null;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: B */
    public void mo5091B(C12352o41 c12352o41, Object obj) {
    }

    @Override // p000.MF0
    /* renamed from: C */
    public KeyStore.Entry mo4702C(KeyStore keyStore, SecureStoreOptions secureStoreOptions) {
        AbstractC10379bz0.m10865q(keyStore, "keyStore");
        AbstractC10379bz0.m10865q(secureStoreOptions, "options");
        throw new KeyStoreException("Tried to initialize HybridAESEncryptor key store entry on Android SDK >= 23. This shouldn't happen. If you see this message report an issue at https://github.com/expo/expo.");
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: D */
    public Object mo5885D(C9125It1 c9125It1, Object obj) {
        return mo5904r(c9125It1, obj);
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: E */
    public Object mo5886E(BM0 bm0, Object obj) {
        return null;
    }

    @Override // p000.InterfaceC0130C
    /* renamed from: F */
    public long mo952F(int i) {
        byte[] bArr = new byte[i];
        long j = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (i2 < 8) {
                i2 = 64;
                j = ((C0066B) this.f60442b).getAsLong();
            }
            i2 -= 8;
            bArr[i3] = (byte) (j >>> i2);
        }
        return IK1.m3500y0(0, bArr, bArr.length);
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        switch (this.f60441a) {
            case 12:
                return new C1448Vr((C8364wN) this.f60442b, 1);
            default:
                return new IY0((Context) this.f60442b, 0);
        }
    }

    @Override // p000.InterfaceC11650jn2
    /* renamed from: H */
    public int mo31773H() {
        AbstractC1900l abstractC1900l = (AbstractC1900l) this.f60442b;
        return abstractC1900l.f21457n - abstractC1900l.m10413F();
    }

    @Override // p000.InterfaceC0288EO
    /* renamed from: I */
    public short mo1876I() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f60442b;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: J */
    public Object mo5888J(C8747Bt1 c8747Bt1, Object obj) {
        AbstractC12872rE0 abstractC12872rE0 = (AbstractC12872rE0) this.f60442b;
        AbstractC10379bz0.m10865q(c8747Bt1, "descriptor");
        int i = (c8747Bt1.f1383u != null ? 1 : 0) + (c8747Bt1.f1384v != null ? 1 : 0);
        if (c8747Bt1.f1369g) {
            if (i == 0) {
                return new GE0(abstractC12872rE0, c8747Bt1);
            }
            if (i == 1) {
                return new KE0(abstractC12872rE0, c8747Bt1);
            }
            if (i == 2) {
                return new ME0(abstractC12872rE0, c8747Bt1);
            }
        } else {
            if (i == 0) {
                return new C10915fF0(abstractC12872rE0, c8747Bt1);
            }
            if (i == 1) {
                return new C11730kF0(abstractC12872rE0, c8747Bt1);
            }
            if (i == 2) {
                return new C12548pF0(abstractC12872rE0, c8747Bt1);
            }
        }
        throw new C12554pI0("Unsupported property: " + c8747Bt1);
    }

    @Override // p000.InterfaceC13317tz0
    /* renamed from: K */
    public ListenableFuture mo7039K(String str) {
        return AbstractC14007yB2.m36045v(new C7647m(this, 22));
    }

    @Override // p000.InterfaceC11650jn2
    /* renamed from: L */
    public View mo31774L(int i) {
        return ((AbstractC1900l) this.f60442b).m10427u(i);
    }

    @Override // p000.InterfaceC11650jn2
    /* renamed from: M */
    public int mo31775M(View view) {
        return view.getRight() + ((AE1) view.getLayoutParams()).f123b.right + ((ViewGroup.MarginLayoutParams) ((AE1) view.getLayoutParams())).rightMargin;
    }

    /* renamed from: N */
    public Object mo5892N(C1652Yw c1652Yw, Object obj) {
        return mo5904r(c1652Yw, obj);
    }

    /* renamed from: O */
    public void m35798O() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(((HashMap) this.f60442b).values());
            ((HashMap) this.f60442b).clear();
        }
        for (int i = 0; i < arrayList.size(); i++) {
            F00 f00 = (F00) arrayList.get(i);
            if (f00 != null) {
                f00.close();
            }
        }
    }

    /* renamed from: P */
    public Object m35799P(String str, JSONObject jSONObject, KeyStore.PrivateKeyEntry privateKeyEntry, SecureStoreOptions secureStoreOptions, C11437iV1 c11437iV1, QO1 qo1) {
        byte[] decode = Base64.decode(jSONObject.getString("esk"), 0);
        Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
        AbstractC10379bz0.m10864p(cipher, "getInstance(...)");
        cipher.init(2, privateKeyEntry.getPrivateKey());
        return ((C14046yV0) this.f60442b).m36108i(str, jSONObject, new KeyStore.SecretKeyEntry(new SecretKeySpec(cipher.doFinal(decode), "AES")), secureStoreOptions, c11437iV1, qo1);
    }

    /* renamed from: Q */
    public synchronized F00 m35800Q(C13231tU1 c13231tU1) {
        F00 f00 = (F00) ((HashMap) this.f60442b).get(c13231tU1);
        if (f00 != null) {
            synchronized (f00) {
                if (!F00.m2048G(f00)) {
                    ((HashMap) this.f60442b).remove(c13231tU1);
                    AbstractC13498v50.m35071q(C13893xZ1.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(f00)), c13231tU1.f57777a, Integer.valueOf(System.identityHashCode(c13231tU1)));
                    return null;
                }
                f00 = F00.m2049c(f00);
            }
        }
        return f00;
    }

    /* renamed from: R */
    public synchronized SH1 m35801R(Class cls) {
        int size = ((ArrayList) this.f60442b).size();
        for (int i = 0; i < size; i++) {
            TH1 th1 = (TH1) ((ArrayList) this.f60442b).get(i);
            if (th1.f14609a.isAssignableFrom(cls)) {
                return th1.f14610b;
            }
        }
        return null;
    }

    /* renamed from: S */
    public Object m35802S(AQ1 aq1, C8364wN c8364wN) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        Map map = (Map) ((ConcurrentHashMap) this.f60442b).get(aq1);
        Object obj = map != null ? map.get(c8364wN) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* renamed from: T */
    public int m35803T() {
        return ((C8183tc) this.f60442b).f57843c.m16101e();
    }

    /* renamed from: U */
    public int m35804U() {
        return ((C8183tc) this.f60442b).f57843c.m16105i();
    }

    /* renamed from: V */
    public synchronized void m35805V() {
        AbstractC13498v50.m35066l(C13893xZ1.class, "Count = %d", Integer.valueOf(((HashMap) this.f60442b).size()));
    }

    /* renamed from: W */
    public void m35806W(InterfaceC0993Os interfaceC0993Os) {
        F00 f00;
        interfaceC0993Os.getClass();
        synchronized (this) {
            f00 = (F00) ((HashMap) this.f60442b).remove(interfaceC0993Os);
        }
        if (f00 == null) {
            return;
        }
        try {
            f00.m2052D();
        } finally {
            f00.close();
        }
    }

    /* renamed from: X */
    public synchronized void m35807X(InterfaceC0993Os interfaceC0993Os, F00 f00) {
        interfaceC0993Os.getClass();
        f00.getClass();
        if (!F00.m2048G(f00)) {
            throw new IllegalArgumentException();
        }
        F00 f002 = (F00) ((HashMap) this.f60442b).get(interfaceC0993Os);
        if (f002 == null) {
            return;
        }
        C0025AN m163g = C0025AN.m163g(f002.f3893a);
        C0025AN m163g2 = C0025AN.m163g(f00.f3893a);
        if (m163g != null && m163g2 != null) {
            try {
                if (m163g.m169p() == m163g2.m169p()) {
                    ((HashMap) this.f60442b).remove(interfaceC0993Os);
                    m163g2.close();
                    m163g.close();
                    f002.close();
                    m35805V();
                    return;
                }
            } catch (Throwable th) {
                m163g2.close();
                m163g.close();
                f002.close();
                throw th;
            }
        }
        C0025AN.m164h(m163g2);
        C0025AN.m164h(m163g);
        f002.close();
    }

    /* renamed from: Y */
    public void m35808Y(int i, Object obj, InterfaceC12563pM1 interfaceC12563pM1) {
        C7440iz c7440iz = (C7440iz) this.f60442b;
        c7440iz.m31379S0(i, 3);
        interfaceC12563pM1.mo9720g((AbstractC1790a) obj, c7440iz.f49667i);
        c7440iz.m31379S0(i, 4);
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: a */
    public void mo5092a() {
    }

    @Override // p000.InterfaceC13317tz0
    /* renamed from: b */
    public boolean mo7041b() {
        return false;
    }

    @Override // p000.HZ0
    /* renamed from: c */
    public void mo3228c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
        ((LayoutInflaterFactory2C7823of) this.f60442b).m33045s(menuC12588pZ0);
    }

    @Override // p000.InterfaceC13317tz0
    public void close() {
    }

    @Override // p000.InterfaceC13403uZ0
    /* renamed from: d */
    public void mo2664d(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        ((ViewOnKeyListenerC0995Ou) this.f60442b).f11216g.removeCallbacksAndMessages(menuC12588pZ0);
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: e */
    public Object mo5895e(C8801Ct1 c8801Ct1, Object obj) {
        return mo5904r(c8801Ct1, obj);
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: f */
    public Object mo5896f(Ml2 ml2, Object obj) {
        return null;
    }

    @Override // p000.InterfaceC11650jn2
    /* renamed from: g */
    public int mo31776g(View view) {
        return (view.getLeft() - ((AE1) view.getLayoutParams()).f123b.left) - ((ViewGroup.MarginLayoutParams) ((AE1) view.getLayoutParams())).leftMargin;
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: h */
    public Object mo5897h(C11251hK0 c11251hK0, Object obj) {
        return null;
    }

    @Override // p000.InterfaceC0288EO
    /* renamed from: i */
    public int mo1877i() {
        return (mo1876I() << 8) | mo1876I();
    }

    @Override // p000.InterfaceC11650jn2
    /* renamed from: j */
    public int mo31777j() {
        return ((AbstractC1900l) this.f60442b).m10412E();
    }

    @Override // p000.MF0
    /* renamed from: k */
    public String mo4703k(SecureStoreOptions secureStoreOptions, boolean z) {
        AbstractC10379bz0.m10865q(secureStoreOptions, "options");
        return AbstractC8323vk.m35212w(mo4704y(secureStoreOptions), ":", z ? "keystoreAuthenticated" : "keystoreUnauthenticated");
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: l */
    public Object mo5901l(C7609lS c7609lS, Object obj) {
        return null;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: m */
    public void mo5102m(C12352o41 c12352o41, C7773nx c7773nx) {
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: n */
    public Object mo5902n(C13161t11 c13161t11, Object obj) {
        return null;
    }

    @Override // p000.InterfaceC0130C
    public long nextLong() {
        return ((C0066B) this.f60442b).getAsLong();
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: o */
    public InterfaceC12062mI0 mo5103o(C12352o41 c12352o41) {
        if (FutureC5932b.f41786b.equals(c12352o41.m32911b())) {
            return new C10749eD1(this, 2);
        }
        return null;
    }

    @Override // p000.InterfaceC0268E4
    public void onActivityResult(Object obj) {
        C0204D4 c0204d4 = (C0204D4) obj;
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f60442b;
        C11618jd0 c11618jd0 = (C11618jd0) abstractC1831x.f21033F.pollLast();
        if (c11618jd0 == null) {
            AbstractC6925S.m30769z("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = c11618jd0.f50155a;
        int i = c11618jd0.f50156b;
        AbstractComponentCallbacksC1822o m9784c = abstractC1831x.f21046c.m9784c(str);
        if (m9784c != null) {
            m9784c.onActivityResult(i, c0204d4.f2411a, c0204d4.f2412b);
            return;
        }
        AbstractC6925S.m30769z("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(iOException, "e");
        AbstractC13498v50.m35073s("ReactNative", "The packager does not seem to be running as we got an IOException requesting its status: " + iOException.getMessage());
        ((InterfaceC10988fk1) this.f60442b).mo5151c(false);
    }

    @Override // com.adjust.sdk.OnLastDeeplinkReadListener
    public void onLastDeeplinkRead(Uri uri) {
        com.facebook.react.bridge.Callback callback = (com.facebook.react.bridge.Callback) this.f60442b;
        if (callback != null) {
            callback.invoke(uri != null ? uri.toString() : null);
        }
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        InterfaceC10988fk1 interfaceC10988fk1 = (InterfaceC10988fk1) this.f60442b;
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        if (!response.isSuccessful()) {
            AbstractC13498v50.m35062h("ReactNative", "Got non-success http code from packager when requesting status: " + response.getCode());
            interfaceC10988fk1.mo5151c(false);
            return;
        }
        ResponseBody body = response.getBody();
        if (body == null) {
            AbstractC13498v50.m35062h("ReactNative", "Got null body response from packager when requesting status");
            interfaceC10988fk1.mo5151c(false);
            return;
        }
        String string = body.string();
        if ("packager-status:running".equals(string)) {
            interfaceC10988fk1.mo5151c(true);
            return;
        }
        AbstractC13498v50.m35062h("ReactNative", "Got unexpected response from packager when requesting status: " + string);
        interfaceC10988fk1.mo5151c(false);
    }

    @Override // p000.InterfaceC13403uZ0
    /* renamed from: p */
    public void mo2666p(MenuC12588pZ0 menuC12588pZ0, C13566vZ0 c13566vZ0) {
        ViewOnKeyListenerC0995Ou viewOnKeyListenerC0995Ou = (ViewOnKeyListenerC0995Ou) this.f60442b;
        Handler handler = viewOnKeyListenerC0995Ou.f11216g;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC0995Ou.f11218i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuC12588pZ0 == ((C0929Nu) arrayList.get(i)).f10527b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new RunnableC0863Mu(this, i2 < arrayList.size() ? (C0929Nu) arrayList.get(i2) : null, c13566vZ0, menuC12588pZ0, 0), menuC12588pZ0, SystemClock.uptimeMillis() + 200);
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: q */
    public void mo5104q(C12352o41 c12352o41, C7576kx c7576kx, C12352o41 c12352o412) {
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: r */
    public Object mo5904r(InterfaceC9850We0 interfaceC9850We0, Object obj) {
        return new C13524vE0((AbstractC12872rE0) this.f60442b, interfaceC9850We0);
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: s */
    public Object mo5905s(AbstractC12343o11 abstractC12343o11, Object obj) {
        return null;
    }

    @Override // p000.InterfaceC0288EO
    public long skip(long j) {
        ByteBuffer byteBuffer = (ByteBuffer) this.f60442b;
        int min = (int) Math.min(byteBuffer.remaining(), j);
        byteBuffer.position(byteBuffer.position() + min);
        return min;
    }

    @Override // p000.InterfaceC7884pM
    /* renamed from: t */
    public Object mo5906t(AbstractC9807Vj1 abstractC9807Vj1, Object obj) {
        return null;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: u */
    public InterfaceC11899lI0 mo5105u(C7576kx c7576kx, C12352o41 c12352o41) {
        return null;
    }

    @Override // p000.InterfaceC0288EO
    /* renamed from: v */
    public int mo1878v(int i, byte[] bArr) {
        ByteBuffer byteBuffer = (ByteBuffer) this.f60442b;
        int min = Math.min(i, byteBuffer.remaining());
        if (min == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, min);
        return min;
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        Type type = (Type) this.f60442b;
        if (!(type instanceof ParameterizedType)) {
            throw new JsonIOException("Invalid EnumSet type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        throw new JsonIOException("Invalid EnumSet type: " + type.toString());
    }

    @Override // p000.HZ0
    /* renamed from: x */
    public boolean mo3229x(MenuC12588pZ0 menuC12588pZ0) {
        Window.Callback callback = ((LayoutInflaterFactory2C7823of) this.f60442b).f54165l.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, menuC12588pZ0);
        return true;
    }

    @Override // p000.MF0
    /* renamed from: y */
    public String mo4704y(SecureStoreOptions secureStoreOptions) {
        AbstractC10379bz0.m10865q(secureStoreOptions, "options");
        return AbstractC8323vk.m35202m("RSA/None/PKCS1Padding:", secureStoreOptions.getKeychainService());
    }

    public C13893xZ1(int i) {
        XZ0 xz0;
        this.f60441a = i;
        int i2 = 1;
        switch (i) {
            case 1:
                C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
                try {
                    xz0 = (XZ0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                } catch (Exception unused) {
                    xz0 = f60439c;
                }
                XZ0[] xz0Arr = {C8934Ff0.f4446b, xz0};
                C13558vV0 c13558vV0 = new C13558vV0();
                c13558vV0.f59086a = xz0Arr;
                Charset charset = AbstractC12662py0.f55237a;
                this.f60442b = c13558vV0;
                break;
            case 2:
                this.f60442b = new C0066B();
                break;
            case 6:
                this.f60442b = new AtomicReference(null);
                break;
            case 12:
                this.f60442b = new C8364wN(18);
                break;
            case 14:
                this.f60442b = new ConcurrentHashMap(16);
                break;
            case 20:
                this.f60442b = new X31(new C12886rL0[16]);
                break;
            case 24:
                this.f60442b = Build.VERSION.SDK_INT >= 28 ? new C13252td1(i2) : new C13750wg1();
                break;
            case 28:
                this.f60442b = new ArrayList();
                break;
        }
    }

    public C13893xZ1(C8183tc c8183tc) {
        this.f60441a = 4;
        AbstractC10379bz0.m10865q(c8183tc, "animatedDrawableBackend");
        this.f60442b = c8183tc;
    }

    public C13893xZ1(C7440iz c7440iz) {
        this.f60441a = 9;
        AbstractC12662py0.m33457a(c7440iz, "output");
        this.f60442b = c7440iz;
        c7440iz.f49667i = this;
    }

    public C13893xZ1(ReactApplicationContext reactApplicationContext, C14046yV0 c14046yV0) {
        this.f60441a = 19;
        AbstractC10379bz0.m10865q(c14046yV0, "mAESEncryptor");
        this.f60442b = c14046yV0;
        new SecureRandom();
    }

    public C13893xZ1(EditText editText) {
        this.f60441a = 16;
        C10251bA2 c10251bA2 = new C10251bA2();
        c10251bA2.f21691a = editText;
        C11035g00 c11035g00 = new C11035g00(editText);
        c10251bA2.f21692b = c11035g00;
        editText.addTextChangedListener(c11035g00);
        if (C1300TZ.f14796b == null) {
            synchronized (C1300TZ.f14795a) {
                try {
                    if (C1300TZ.f14796b == null) {
                        C1300TZ c1300tz = new C1300TZ();
                        try {
                            C1300TZ.f14797c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C1300TZ.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C1300TZ.f14796b = c1300tz;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(C1300TZ.f14796b);
        this.f60442b = c10251bA2;
    }

    public C13893xZ1(ByteBuffer byteBuffer) {
        this.f60441a = 13;
        this.f60442b = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
