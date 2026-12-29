package p000;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.media3.common.util.Assertions;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.data.C2921a;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C3597R5;
import com.ironsource.C5115lf;
import com.reactnativecommunity.webview.RNCWebViewModule;
import io.sentry.config.AbstractC7152a;
import java.io.BufferedReader;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.security.Signature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.enums.EnumEntries;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.koin.androidx.scope.ScopeActivity;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.error.ScopeAlreadyCreatedException;

/* renamed from: jU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7473jU implements ZH1, InterfaceC13291tq1, ReadableMapKeySetIterator, B32, Callback, InterfaceC10671dn1 {

    /* renamed from: a */
    public final /* synthetic */ int f50019a;

    /* renamed from: b */
    public Object f50020b;

    /* renamed from: c */
    public Object f50021c;

    /* renamed from: d */
    public Object f50022d;

    public /* synthetic */ C7473jU(int i, boolean z) {
        this.f50019a = i;
    }

    /* renamed from: l */
    public static boolean m31519l(Editable editable, KeyEvent keyEvent, boolean z) {
        C11469ih2[] c11469ih2Arr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (c11469ih2Arr = (C11469ih2[]) editable.getSpans(selectionStart, selectionEnd, C11469ih2.class)) != null && c11469ih2Arr.length > 0) {
                for (C11469ih2 c11469ih2 : c11469ih2Arr) {
                    int spanStart = editable.getSpanStart(c11469ih2);
                    int spanEnd = editable.getSpanEnd(c11469ih2);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: v */
    private final void m31520v() {
    }

    /* renamed from: w */
    private final void m31521w() {
    }

    @Override // p000.B32
    /* renamed from: F */
    public void mo434F() {
        View view = (View) this.f50021c;
        if (view != null) {
            ((InterfaceC0096BS) this.f50020b).mo614m(view);
            this.f50021c = null;
        }
    }

    @Override // p000.B32
    /* renamed from: N */
    public void mo435N() {
        IR0 ir0;
        IR0 ir02 = (IR0) this.f50022d;
        if ((ir02 != null ? ir02.isShowing() : false) && (ir0 = (IR0) this.f50022d) != null) {
            ir0.dismiss();
        }
        View view = (View) this.f50021c;
        ViewGroup viewGroup = (ViewGroup) (view != null ? view.getParent() : null);
        if (viewGroup != null) {
            viewGroup.removeView((View) this.f50021c);
        }
        this.f50022d = null;
    }

    @Override // p000.InterfaceC13291tq1
    /* renamed from: a */
    public boolean mo3939a(Object obj) {
        if (obj instanceof F50) {
            ((F50) obj).mo1511b().f56622a = true;
        }
        ((G50) this.f50021c).mo2487b(obj);
        return ((C13454uq1) this.f50022d).mo3939a(obj);
    }

    @Override // p000.InterfaceC13291tq1
    /* renamed from: b */
    public Object mo3940b() {
        Object mo3940b = ((C13454uq1) this.f50022d).mo3940b();
        if (mo3940b == null) {
            mo3940b = ((E50) this.f50020b).create();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + mo3940b.getClass());
            }
        }
        if (mo3940b instanceof F50) {
            ((F50) mo3940b).mo1511b().f56622a = false;
        }
        return mo3940b;
    }

    @Override // p000.B32
    /* renamed from: c */
    public boolean mo436c() {
        return ((View) this.f50021c) != null;
    }

    /* renamed from: d */
    public void m31522d(int i, String str) {
        m31524f(String.valueOf(i), str);
    }

    /* renamed from: e */
    public void m31523e(String str, boolean z) {
        m31524f(String.valueOf(z), str);
    }

    /* renamed from: f */
    public void m31524f(Object obj, String str) {
        C7473jU c7473jU = new C7473jU(23, false);
        ((C7473jU) this.f50022d).f50022d = c7473jU;
        this.f50022d = c7473jU;
        c7473jU.f50021c = obj;
        c7473jU.f50020b = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x0131, code lost:
    
        if (r7 != p000.Rl2.f13335e) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x020b, code lost:
    
        if (r2.isEmpty() == false) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [KU1] */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.KU1 m31525g(p000.C12549pF1 r23, p000.OA0 r24, p000.KU1 r25) {
        /*
            Method dump skipped, instructions count: 1083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7473jU.m31525g(pF1, OA0, KU1):KU1");
    }

    /* renamed from: h */
    public void m31526h() {
        Z81 z81 = (Z81) this.f50022d;
        z81.m8828u("Create eager instances ...");
        long m5486a = P11.m5486a();
        C7473jU c7473jU = (C7473jU) this.f50021c;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c7473jU.f50022d;
        PU1[] pu1Arr = (PU1[]) concurrentHashMap.values().toArray(new PU1[0]);
        ArrayList m7510j = Uv2.m7510j(Arrays.copyOf(pu1Arr, pu1Arr.length));
        concurrentHashMap.clear();
        C7473jU c7473jU2 = (C7473jU) c7473jU.f50020b;
        Xx2 xx2 = new Xx2((Z81) c7473jU2.f50022d, (C13052sM1) ((C1320Ts) c7473jU2.f50020b).f15041e, IF1.f6249a.mo3768b(R81.class), (InterfaceC9291Lv1) null, (C13765wl1) null);
        Iterator it = m7510j.iterator();
        while (it.hasNext()) {
            ((PU1) it.next()).mo1463b(xx2);
        }
        long m1258b = C8765Cb2.m1258b(m5486a);
        StringBuilder sb = new StringBuilder("Created eager instances in ");
        C1624YX c1624yx = C1691ZX.f19391b;
        sb.append(C1691ZX.m9005k(m1258b, EnumC6439dY.f43420c) / 1000.0d);
        sb.append(" ms");
        z81.m8828u(sb.toString());
    }

    @Override // com.facebook.react.bridge.ReadableMapKeySetIterator
    public boolean hasNextKey() {
        return ((String) this.f50022d) != null;
    }

    /* renamed from: i */
    public C13052sM1 m31527i(String str, Jg2 jg2, ScopeActivity scopeActivity) {
        AbstractC10379bz0.m10865q(str, "scopeId");
        C1320Ts c1320Ts = (C1320Ts) this.f50020b;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c1320Ts.f15040d;
        C7473jU c7473jU = (C7473jU) c1320Ts.f15038b;
        Z81 z81 = (Z81) c7473jU.f50022d;
        z81.m8828u("| (+) Scope - id:'" + str + "' q:'" + jg2 + '\'');
        Set set = (Set) c1320Ts.f15039c;
        if (!set.contains(jg2)) {
            z81.m8828u("| Scope '" + jg2 + "' not defined. Creating it ...");
            set.add(jg2);
        }
        if (concurrentHashMap.containsKey(str)) {
            String str2 = "Scope with id '" + str + "' is already created";
            AbstractC10379bz0.m10865q(str2, "s");
            throw new ScopeAlreadyCreatedException(str2);
        }
        C13052sM1 c13052sM1 = new C13052sM1(jg2, str, false, c7473jU);
        if (scopeActivity != null) {
            z81.m8828u("|- Scope source set id:'" + str + "' -> " + scopeActivity);
            c13052sM1.f56933f = scopeActivity;
        }
        AbstractC8539yz.m36253y0(c13052sM1.f56932e, new C13052sM1[]{(C13052sM1) c1320Ts.f15041e});
        concurrentHashMap.put(str, c13052sM1);
        return c13052sM1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r0 != null) goto L26;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Bitmap m31528j(android.graphics.BitmapFactory.Options r6) {
        /*
            r5 = this;
            int r0 = r5.f50019a
            switch(r0) {
                case 10: goto L7f;
                case 11: goto L6f;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f50022d
            com.bumptech.glide.load.data.a r0 = (com.bumptech.glide.load.data.C2921a) r0
            android.os.ParcelFileDescriptor r0 = r0.m16011a()
            java.io.FileDescriptor r0 = r0.getFileDescriptor()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 0
            r3 = 34
            if (r1 != r3) goto L6a
            r4 = 0
            if (r1 == r3) goto L1c
            goto L22
        L1c:
            android.graphics.Bitmap$Config r1 = r6.inPreferredConfig
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.HARDWARE
            if (r1 == r3) goto L24
        L22:
            r1 = r4
            goto L30
        L24:
            vy2 r1 = p000.AbstractC8978Ga2.f5097d
            java.lang.Object r1 = r1.get()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
        L30:
            if (r1 == 0) goto L6a
            boolean r1 = p000.AbstractC1609YI.m8540v(r5)
            if (r1 == 0) goto L6a
            android.graphics.Bitmap$Config r1 = r6.inPreferredConfig
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.HARDWARE
            if (r1 != r3) goto L3f
            r4 = 1
        L3f:
            java.lang.String r1 = ""
            p000.H02.m2939n(r4, r1)
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            r6.inPreferredConfig = r1
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeFileDescriptor(r0, r2, r6)     // Catch: java.lang.Throwable -> L5f
            if (r0 != 0) goto L54
            if (r0 == 0) goto L51
            goto L58
        L51:
            r6.inPreferredConfig = r3
            goto L6e
        L54:
            android.graphics.Bitmap r2 = p000.AbstractC1609YI.m8503L(r0)     // Catch: java.lang.Throwable -> L5c
        L58:
            r0.recycle()
            goto L51
        L5c:
            r1 = move-exception
            r2 = r0
            goto L60
        L5f:
            r1 = move-exception
        L60:
            if (r2 == 0) goto L65
            r2.recycle()
        L65:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.HARDWARE
            r6.inPreferredConfig = r0
            throw r1
        L6a:
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeFileDescriptor(r0, r2, r6)
        L6e:
            return r2
        L6f:
            java.lang.Object r0 = r5.f50020b
            K71 r0 = (p000.K71) r0
            java.lang.Object r0 = r0.f7670b
            pE1 r0 = (p000.C12547pE1) r0
            r0.reset()
            android.graphics.Bitmap r6 = p000.AbstractC1609YI.m8526h(r0, r6, r5)
            return r6
        L7f:
            java.lang.Object r0 = r5.f50020b
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            java.nio.ByteBuffer r0 = p000.AbstractC6656gs.m29852c(r0)
            fs r1 = new fs
            r1.<init>(r0)
            android.graphics.Bitmap r6 = p000.AbstractC1609YI.m8526h(r1, r6, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7473jU.m31528j(android.graphics.BitmapFactory$Options):android.graphics.Bitmap");
    }

    @Override // p000.ZH1
    /* renamed from: k */
    public JH1 mo3984k(JH1 jh1, C8721Bg1 c8721Bg1) {
        Drawable drawable = (Drawable) jh1.get();
        if (drawable instanceof BitmapDrawable) {
            return ((C6454dm) this.f50021c).mo3984k(C0726Ko.m4190b((InterfaceC0655Jo) this.f50020b, ((BitmapDrawable) drawable).getBitmap()), c8721Bg1);
        }
        if (drawable instanceof C13260tg0) {
            return ((C6505eZ) this.f50022d).mo3984k(jh1, c8721Bg1);
        }
        return null;
    }

    /* renamed from: m */
    public void m31529m() {
        ReadableMapKeySetIterator readableMapKeySetIterator = (ReadableMapKeySetIterator) this.f50020b;
        while (readableMapKeySetIterator.hasNextKey()) {
            String nextKey = readableMapKeySetIterator.nextKey();
            this.f50022d = nextKey;
            if (((S70) this.f50021c).m6645a(nextKey)) {
                return;
            }
        }
        this.f50022d = null;
    }

    /* renamed from: n */
    public ImageHeaderParser$ImageType m31530n() {
        switch (this.f50019a) {
            case 10:
                return AbstractC6490eM.m29048R((List) this.f50021c, AbstractC6656gs.m29852c((ByteBuffer) this.f50020b));
            case 11:
                List list = (List) this.f50022d;
                C12547pE1 c12547pE1 = (C12547pE1) ((K71) this.f50020b).f7670b;
                c12547pE1.reset();
                return AbstractC6490eM.m29047Q(list, c12547pE1, (C13210tK0) this.f50021c);
            default:
                List list2 = (List) this.f50021c;
                C2921a c2921a = (C2921a) this.f50022d;
                C13210tK0 c13210tK0 = (C13210tK0) this.f50020b;
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    InterfaceC11334hr0 interfaceC11334hr0 = (InterfaceC11334hr0) list2.get(i);
                    C12547pE1 c12547pE12 = null;
                    try {
                        FileDescriptor fileDescriptor = c2921a.m16011a().getFileDescriptor();
                        C12547pE1 c12547pE13 = new C12547pE1(AbstractC7152a.m31038h(new FileInputStream(fileDescriptor), fileDescriptor), c13210tK0);
                        try {
                            ImageHeaderParser$ImageType mo2268d = interfaceC11334hr0.mo2268d(c12547pE13);
                            c12547pE13.release();
                            c2921a.m16011a();
                            if (mo2268d != ImageHeaderParser$ImageType.UNKNOWN) {
                                return mo2268d;
                            }
                        } catch (Throwable th) {
                            th = th;
                            c12547pE12 = c12547pE13;
                            if (c12547pE12 != null) {
                                c12547pE12.release();
                            }
                            c2921a.m16011a();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    @Override // com.facebook.react.bridge.ReadableMapKeySetIterator
    public String nextKey() {
        String str = (String) this.f50022d;
        AbstractC10379bz0.m10862n(str);
        m31529m();
        return str;
    }

    /* renamed from: o */
    public boolean m31531o(CharSequence charSequence, int i, int i2, C11306hh2 c11306hh2) {
        if ((c11306hh2.f46510c & 3) == 0) {
            InterfaceC0775LZ interfaceC0775LZ = (InterfaceC0775LZ) this.f50022d;
            C11362i01 m30098b = c11306hh2.m30098b();
            int m2293a = m30098b.m2293a(8);
            if (m2293a != 0) {
                ((ByteBuffer) m30098b.f4284d).getShort(m2293a + m30098b.f4281a);
            }
            C7802oO c7802oO = (C7802oO) interfaceC0775LZ;
            c7802oO.getClass();
            ThreadLocal threadLocal = C7802oO.f53961b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = c7802oO.f53962a;
            String sb2 = sb.toString();
            int i3 = AbstractC11154gl1.f45810a;
            boolean hasGlyph = textPaint.hasGlyph(sb2);
            int i4 = c11306hh2.f46510c & 4;
            c11306hh2.f46510c = hasGlyph ? i4 | 2 : i4 | 1;
        }
        return (c11306hh2.f46510c & 3) == 2;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(iOException, "e");
        C9039Hd1.m3242t0((C9039Hd1) this.f50021c, call, iOException, (C9568Qz0) this.f50022d);
    }

    @Override // p000.InterfaceC10671dn1
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        ReactApplicationContext reactApplicationContext;
        DownloadManager.Request request;
        RNCWebViewModule rNCWebViewModule = (RNCWebViewModule) this.f50022d;
        if (i != 1) {
            return false;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            reactApplicationContext = rNCWebViewModule.mContext;
            Toast.makeText(reactApplicationContext, (String) this.f50021c, 1).show();
            return true;
        }
        request = rNCWebViewModule.mDownloadRequest;
        if (request != null) {
            rNCWebViewModule.downloadFile((String) this.f50020b);
        }
        return true;
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        C9568Qz0 c9568Qz0 = (C9568Qz0) this.f50022d;
        C9039Hd1 c9039Hd1 = (C9039Hd1) this.f50021c;
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        C8985Gd1 c8985Gd1 = (C8985Gd1) this.f50020b;
        c8985Gd1.f5151h = SystemClock.elapsedRealtime();
        ResponseBody body = response.body();
        try {
            if (body == null) {
                C9039Hd1.m3242t0(c9039Hd1, call, C9039Hd1.m3243u0(c9039Hd1, "Response body null: " + response, response), c9568Qz0);
                return;
            }
            try {
                if (response.isSuccessful()) {
                    C13497v42 c13497v42 = C8464xs.f60699c;
                    C8464xs m6951j = TA1.m6951j(response.header("Content-Range"));
                    if (m6951j != null && (m6951j.f60700a != 0 || m6951j.f60701b != Integer.MAX_VALUE)) {
                        c8985Gd1.f6185f = m6951j;
                        c8985Gd1.f6182c = 8;
                    }
                    c9568Qz0.m6153z(body.getContentLength() < 0 ? 0 : (int) body.getContentLength(), body.byteStream());
                } else {
                    C9039Hd1.m3242t0(c9039Hd1, call, C9039Hd1.m3243u0(c9039Hd1, "Unexpected HTTP code " + response, response), c9568Qz0);
                }
            } catch (Exception e) {
                C9039Hd1.m3242t0(c9039Hd1, call, e, c9568Qz0);
            }
            body.close();
        } finally {
        }
    }

    @Override // p000.B32
    /* renamed from: p */
    public void mo437p(String str) {
        View mo616o = ((InterfaceC0096BS) this.f50020b).mo616o();
        this.f50021c = mo616o;
        if (mo616o == null) {
            AbstractC13498v50.m35062h("ReactNative", "Unable to launch logbox because react was unable to create the root view");
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: q */
    public boolean m31532q() {
        switch (this.f50019a) {
            case 10:
                List list = (List) this.f50021c;
                ByteBuffer m29852c = AbstractC6656gs.m29852c((ByteBuffer) this.f50020b);
                C13210tK0 c13210tK0 = (C13210tK0) this.f50022d;
                if (m29852c == null) {
                    return false;
                }
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    try {
                        if (((InterfaceC11334hr0) list.get(i)).mo2269e(m29852c, c13210tK0)) {
                            return true;
                        }
                    } finally {
                    }
                }
                return false;
            case 11:
                List list2 = (List) this.f50022d;
                C12547pE1 c12547pE1 = (C12547pE1) ((K71) this.f50020b).f7670b;
                c12547pE1.reset();
                C13210tK0 c13210tK02 = (C13210tK0) this.f50021c;
                c12547pE1.mark(5242880);
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    try {
                        boolean mo2266b = ((InterfaceC11334hr0) list2.get(i2)).mo2266b(c12547pE1, c13210tK02);
                        c12547pE1.reset();
                        if (mo2266b) {
                            return true;
                        }
                    } catch (Throwable th) {
                        c12547pE1.reset();
                        throw th;
                    }
                }
                return false;
            default:
                List list3 = (List) this.f50021c;
                C2921a c2921a = (C2921a) this.f50022d;
                C13210tK0 c13210tK03 = (C13210tK0) this.f50020b;
                int size3 = list3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    InterfaceC11334hr0 interfaceC11334hr0 = (InterfaceC11334hr0) list3.get(i3);
                    C12547pE1 c12547pE12 = null;
                    try {
                        FileDescriptor fileDescriptor = c2921a.m16011a().getFileDescriptor();
                        C12547pE1 c12547pE13 = new C12547pE1(AbstractC7152a.m31038h(new FileInputStream(fileDescriptor), fileDescriptor), c13210tK03);
                        try {
                            boolean mo2266b2 = interfaceC11334hr0.mo2266b(c12547pE13, c13210tK03);
                            c12547pE13.release();
                            c2921a.m16011a();
                            if (mo2266b2) {
                                return true;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c12547pE12 = c12547pE13;
                            if (c12547pE12 != null) {
                                c12547pE12.release();
                            }
                            c2921a.m16011a();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return false;
        }
    }

    /* renamed from: r */
    public boolean m31533r() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.f50021c;
        if (((String) this.f50022d) == null) {
            if (!arrayDeque.isEmpty()) {
                this.f50022d = (String) Assertions.checkNotNull((String) arrayDeque.poll());
                return true;
            }
            do {
                String readLine = ((BufferedReader) this.f50020b).readLine();
                this.f50022d = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.f50022d = trim;
            } while (trim.isEmpty());
        }
        return true;
    }

    /* renamed from: s */
    public void m31534s(List list, boolean z) {
        AbstractC10379bz0.m10865q(list, "modules");
        LinkedHashSet<C12017m11> linkedHashSet = new LinkedHashSet();
        C1181Rh c1181Rh = new C1181Rh(AbstractC8207tz.m34785G0(list));
        while (!c1181Rh.isEmpty()) {
            C12017m11 c12017m11 = (C12017m11) c1181Rh.removeLast();
            if (linkedHashSet.add(c12017m11)) {
                Iterator it = c12017m11.f52029e.iterator();
                while (it.hasNext()) {
                    C12017m11 c12017m112 = (C12017m11) it.next();
                    if (!linkedHashSet.contains(c12017m112)) {
                        c1181Rh.addLast(c12017m112);
                    }
                }
            }
        }
        C7473jU c7473jU = (C7473jU) this.f50021c;
        c7473jU.getClass();
        for (C12017m11 c12017m113 : linkedHashSet) {
            for (Map.Entry entry : c12017m113.f52027c.entrySet()) {
                String str = (String) entry.getKey();
                AbstractC11189gx0 abstractC11189gx0 = (AbstractC11189gx0) entry.getValue();
                C7473jU c7473jU2 = (C7473jU) c7473jU.f50020b;
                AbstractC10379bz0.m10865q(str, "mapping");
                AbstractC10379bz0.m10865q(abstractC11189gx0, "factory");
                C8459xn c8459xn = abstractC11189gx0.f45946a;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c7473jU.f50021c;
                if (((AbstractC11189gx0) concurrentHashMap.get(str)) != null) {
                    if (!z) {
                        String str2 = "Already existing definition for " + c8459xn + " at " + str;
                        AbstractC10379bz0.m10865q(str2, "msg");
                        throw new DefinitionOverrideException(str2);
                    }
                    Z81 z81 = (Z81) c7473jU2.f50022d;
                    String str3 = "(+) override index '" + str + "' -> '" + c8459xn + '\'';
                    z81.getClass();
                    AbstractC10379bz0.m10865q(str3, "msg");
                    z81.m8829z(EnumC11909lN0.f51526c, str3);
                }
                ((Z81) c7473jU2.f50022d).m8828u("(+) index '" + str + "' -> '" + c8459xn + '\'');
                concurrentHashMap.put(str, abstractC11189gx0);
            }
            for (PU1 pu1 : c12017m113.f52026b) {
                ((ConcurrentHashMap) c7473jU.f50022d).put(Integer.valueOf(pu1.f45946a.hashCode()), pu1);
            }
        }
        C1320Ts c1320Ts = (C1320Ts) this.f50020b;
        c1320Ts.getClass();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            ((Set) c1320Ts.f15039c).addAll(((C12017m11) it2.next()).f52028d);
        }
    }

    @Override // p000.B32
    public void show() {
        IR0 ir0 = (IR0) this.f50022d;
        if ((ir0 != null ? ir0.isShowing() : false) || !mo436c()) {
            return;
        }
        Activity currentActivity = ((InterfaceC0096BS) this.f50020b).getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            AbstractC13498v50.m35062h("ReactNative", "Unable to launch logbox because react activity is not available, here is the error that logbox would've displayed: ");
            return;
        }
        IR0 ir02 = new IR0((View) this.f50021c, currentActivity);
        this.f50022d = ir02;
        ir02.setCancelable(false);
        ir02.show();
    }

    /* renamed from: t */
    public String m31535t() {
        if (!m31533r()) {
            throw new NoSuchElementException();
        }
        String str = (String) this.f50022d;
        this.f50022d = null;
        return str;
    }

    public String toString() {
        switch (this.f50019a) {
            case 21:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f50020b);
                sb.append('{');
                C9568Qz0 c9568Qz0 = (C9568Qz0) ((C9568Qz0) this.f50021c).f12838b;
                String str = "";
                while (c9568Qz0 != null) {
                    Object obj = c9568Qz0.f12837a;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    c9568Qz0 = (C9568Qz0) c9568Qz0.f12838b;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 24:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f50020b);
                sb2.append('{');
                C7473jU c7473jU = (C7473jU) ((C7473jU) this.f50021c).f50022d;
                String str2 = "";
                while (c7473jU != null) {
                    Object obj2 = c7473jU.f50021c;
                    sb2.append(str2);
                    String str3 = (String) c7473jU.f50020b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append(C3597R5.f29677U);
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        String deepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) deepToString2, 1, deepToString2.length() - 1);
                    }
                    c7473jU = (C7473jU) c7473jU.f50022d;
                    str2 = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public Object m31536u(CharSequence charSequence, int i, int i2, int i3, boolean z, InterfaceC1693ZZ interfaceC1693ZZ) {
        int i4;
        char c;
        C10219b00 c10219b00 = new C10219b00((C12014m01) ((C1320Ts) this.f50021c).f15040d);
        int codePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean z2 = true;
        int i6 = i;
        loop0: while (true) {
            i4 = i6;
            while (i6 < i2 && i5 < i3 && z2) {
                SparseArray sparseArray = ((C12014m01) c10219b00.f21618e).f52011a;
                C12014m01 c12014m01 = sparseArray == null ? null : (C12014m01) sparseArray.get(codePointAt);
                if (c10219b00.f21614a == 2) {
                    if (c12014m01 != null) {
                        c10219b00.f21618e = c12014m01;
                        c10219b00.f21616c++;
                    } else {
                        if (codePointAt == 65038) {
                            c10219b00.m10529a();
                        } else if (codePointAt != 65039) {
                            C12014m01 c12014m012 = (C12014m01) c10219b00.f21618e;
                            if (c12014m012.f52012b != null) {
                                if (c10219b00.f21616c != 1) {
                                    c10219b00.f21619f = c12014m012;
                                    c10219b00.m10529a();
                                } else if (c10219b00.m10530b()) {
                                    c10219b00.f21619f = (C12014m01) c10219b00.f21618e;
                                    c10219b00.m10529a();
                                } else {
                                    c10219b00.m10529a();
                                }
                                c = 3;
                            } else {
                                c10219b00.m10529a();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (c12014m01 == null) {
                    c10219b00.m10529a();
                    c = 1;
                } else {
                    c10219b00.f21614a = 2;
                    c10219b00.f21618e = c12014m01;
                    c10219b00.f21616c = 1;
                    c = 2;
                }
                c10219b00.f21615b = codePointAt;
                if (c == 1) {
                    i6 = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (i6 < i2) {
                        codePointAt = Character.codePointAt(charSequence, i6);
                    }
                } else if (c == 2) {
                    int charCount = Character.charCount(codePointAt) + i6;
                    if (charCount < i2) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i6 = charCount;
                } else if (c == 3) {
                    if (z || !m31531o(charSequence, i4, i6, ((C12014m01) c10219b00.f21619f).f52012b)) {
                        z2 = interfaceC1693ZZ.mo3353c(charSequence, i4, i6, ((C12014m01) c10219b00.f21619f).f52012b);
                        i5++;
                    }
                }
            }
        }
        if (c10219b00.f21614a == 2 && ((C12014m01) c10219b00.f21618e).f52012b != null && ((c10219b00.f21616c > 1 || c10219b00.m10530b()) && i5 < i3 && z2 && (z || !m31531o(charSequence, i4, i6, ((C12014m01) c10219b00.f21618e).f52012b)))) {
            interfaceC1693ZZ.mo3353c(charSequence, i4, i6, ((C12014m01) c10219b00.f21618e).f52012b);
        }
        return interfaceC1693ZZ.getResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.AbstractC11967lk2 m31537x(p000.C11242hF1 r8, p000.OA0 r9, boolean r10) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f50020b
            Ts r0 = (p000.C1320Ts) r0
            java.lang.Object r1 = r0.f15038b
            sA0 r1 = (p000.C13024sA0) r1
            java.lang.String r2 = "arrayType"
            p000.AbstractC10379bz0.m10865q(r8, r2)
            boolean r9 = r9.f10709d
            AF1 r2 = r8.f46196b
            boolean r3 = r2 instanceof p000.C14015yF1
            r4 = 0
            if (r3 == 0) goto L1a
            r3 = r2
            yF1 r3 = (p000.C14015yF1) r3
            goto L1b
        L1a:
            r3 = r4
        L1b:
            if (r3 == 0) goto L35
            java.lang.Class r3 = r3.f60987a
            java.lang.Class r5 = java.lang.Void.TYPE
            boolean r5 = p000.AbstractC10379bz0.m10859k(r3, r5)
            if (r5 == 0) goto L28
            goto L35
        L28:
            java.lang.String r3 = r3.getName()
            nD0 r3 = p000.EnumC12215nD0.m32649b(r3)
            Xr1 r3 = r3.m32651d()
            goto L36
        L35:
            r3 = r4
        L36:
            SK0 r5 = new SK0
            r6 = 1
            r5.<init>(r0, r8, r6)
            if (r3 == 0) goto L70
            s11 r8 = r1.f56770o
            hI0 r8 = r8.mo3720e()
            KU1 r8 = r8.m30020r(r3)
            Wd r10 = new Wd
            Ud r0 = r8.getAnnotations()
            r1 = 2
            Ud[] r1 = new p000.InterfaceC1368Ud[r1]
            r2 = 0
            r1[r2] = r0
            r1[r6] = r5
            r10.<init>(r1)
            tI0 r8 = p000.Uv2.m7499d0(r8, r10)
            java.lang.String r10 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"
            p000.AbstractC10379bz0.m10863o(r8, r10)
            KU1 r8 = (p000.KU1) r8
            if (r9 == 0) goto L67
            return r8
        L67:
            KU1 r9 = r8.mo365w0(r6)
            lk2 r8 = p000.AbstractC11621je0.m31696y(r8, r9)
            return r8
        L70:
            Sg2 r8 = p000.Sg2.f14064b
            r0 = 6
            OA0 r8 = p000.AbstractC12937rh0.m33906O(r8, r9, r4, r0)
            tI0 r8 = r7.m31538y(r2, r8)
            if (r9 == 0) goto L8f
            if (r10 == 0) goto L82
            Rl2 r9 = p000.Rl2.f13335e
            goto L84
        L82:
            Rl2 r9 = p000.Rl2.f13333c
        L84:
            s11 r10 = r1.f56770o
            hI0 r10 = r10.mo3720e()
            KU1 r8 = r10.m30013i(r9, r8, r5)
            return r8
        L8f:
            s11 r9 = r1.f56770o
            hI0 r9 = r9.mo3720e()
            Rl2 r10 = p000.Rl2.f13333c
            KU1 r9 = r9.m30013i(r10, r8, r5)
            s11 r10 = r1.f56770o
            hI0 r10 = r10.mo3720e()
            Rl2 r0 = p000.Rl2.f13335e
            KU1 r8 = r10.m30013i(r0, r8, r5)
            KU1 r8 = r8.mo365w0(r6)
            lk2 r8 = p000.AbstractC11621je0.m31696y(r9, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7473jU.m31537x(hF1, OA0, boolean):lk2");
    }

    /* renamed from: y */
    public AbstractC13206tI0 m31538y(MA0 ma0, OA0 oa0) {
        KU1 m31525g;
        C13024sA0 c13024sA0 = (C13024sA0) ((C1320Ts) this.f50020b).f15038b;
        if (ma0 instanceof C14015yF1) {
            Class cls = ((C14015yF1) ma0).f60987a;
            EnumC9931Xr1 m32651d = AbstractC10379bz0.m10859k(cls, Void.TYPE) ? null : EnumC12215nD0.m32649b(cls.getName()).m32651d();
            return m32651d != null ? c13024sA0.f56770o.mo3720e().m30021t(m32651d) : c13024sA0.f56770o.mo3720e().m30024x();
        }
        boolean z = false;
        if (!(ma0 instanceof C12549pF1)) {
            if (ma0 instanceof C11242hF1) {
                return m31537x((C11242hF1) ma0, oa0, false);
            }
            if (ma0 instanceof DF1) {
                AF1 m1482c = ((DF1) ma0).m1482c();
                return m1482c != null ? m31538y(m1482c, oa0) : c13024sA0.f56770o.mo3720e().m30017n();
            }
            if (ma0 == null) {
                return c13024sA0.f56770o.mo3720e().m30017n();
            }
            throw new UnsupportedOperationException("Unsupported type: " + ma0);
        }
        C12549pF1 c12549pF1 = (C12549pF1) ma0;
        if (!oa0.f10709d && oa0.f10706a != Sg2.f14063a) {
            z = true;
        }
        boolean m33193d = c12549pF1.m33193d();
        Type type = c12549pF1.f54682a;
        if (!m33193d && !z) {
            KU1 m31525g2 = m31525g(c12549pF1, oa0, null);
            return m31525g2 != null ? m31525g2 : X10.m8101c(W10.f16651c, type.toString());
        }
        KU1 m31525g3 = m31525g(c12549pF1, OA0.m5181a(oa0, PA0.f11384c, false, null, null, 61), null);
        if (m31525g3 != null && (m31525g = m31525g(c12549pF1, OA0.m5181a(oa0, PA0.f11383b, false, null, null, 61), m31525g3)) != null) {
            return m33193d ? new C12334ny1(m31525g3, m31525g) : AbstractC11621je0.m31696y(m31525g3, m31525g);
        }
        return X10.m8101c(W10.f16651c, type.toString());
    }

    public /* synthetic */ C7473jU(Object obj, Object obj2, Object obj3, int i) {
        this.f50019a = i;
        this.f50020b = obj;
        this.f50021c = obj2;
        this.f50022d = obj3;
    }

    public /* synthetic */ C7473jU(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.f50019a = i;
        this.f50022d = obj;
        this.f50020b = obj2;
        this.f50021c = obj3;
    }

    public C7473jU(ReadableMapKeySetIterator readableMapKeySetIterator, S70 s70) {
        this.f50019a = 7;
        AbstractC10379bz0.m10865q(readableMapKeySetIterator, "iterator");
        this.f50020b = readableMapKeySetIterator;
        this.f50021c = s70;
        m31529m();
    }

    public C7473jU(L31 l31, S80 s80, EnumEntries enumEntries, ArrayList arrayList) {
        this.f50019a = 4;
        AbstractC10379bz0.m10865q(s80, "protoSet");
        AbstractC10379bz0.m10865q(enumEntries, RemoteConfigConstants.ResponseFieldKey.ENTRIES);
        this.f50020b = l31;
        this.f50021c = s80;
        this.f50022d = enumEntries;
    }

    public C7473jU(List list) {
        this.f50019a = 20;
        this.f50022d = list;
        this.f50020b = new ArrayList(list.size());
        this.f50021c = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ((ArrayList) this.f50020b).add(new OS1((List) ((C11438iW0) list.get(i)).f47154b.f1b));
            ((ArrayList) this.f50021c).add(((C11438iW0) list.get(i)).f47155c.mo5012l0());
        }
    }

    public C7473jU(C1953bS c1953bS, C13316ty2 c13316ty2) {
        this.f50019a = 26;
        this.f50020b = c1953bS;
        this.f50021c = c13316ty2;
        this.f50022d = new ConcurrentHashMap();
    }

    public C7473jU(InterfaceC0096BS interfaceC0096BS) {
        this.f50019a = 17;
        this.f50020b = interfaceC0096BS;
    }

    public C7473jU(OD1 od1) {
        this.f50019a = 22;
        this.f50020b = new C6451dj(0);
        this.f50021c = new C8500yQ(1);
        this.f50022d = new C1401V9(23, this, od1);
    }

    public C7473jU(C7473jU c7473jU) {
        this.f50019a = 14;
        this.f50020b = c7473jU;
        this.f50021c = new ConcurrentHashMap();
        this.f50022d = new ConcurrentHashMap();
    }

    public C7473jU(C1320Ts c1320Ts, Gg2 gg2) {
        this.f50019a = 15;
        AbstractC10379bz0.m10865q(gg2, "typeParameterResolver");
        this.f50020b = c1320Ts;
        this.f50021c = gg2;
        this.f50022d = new HU1(new C9695Th1());
    }

    public C7473jU(int i) {
        this.f50019a = i;
        switch (i) {
            case 28:
                long[] jArr = XL1.f17624a;
                this.f50020b = new O31();
                break;
            default:
                this.f50020b = new C1320Ts(this, (byte) 0);
                this.f50021c = new C7473jU(this);
                new ConcurrentHashMap();
                new HashMap();
                EnumC11909lN0 enumC11909lN0 = EnumC11909lN0.f51524a;
                this.f50022d = new Z81(20);
                break;
        }
    }

    public C7473jU(View view) {
        this.f50019a = 13;
        this.f50020b = view;
        this.f50021c = AbstractC13019s81.m34079V(OM0.f10863c, new C7684ma(this, 14));
        this.f50022d = new C14213zX1(view);
    }

    public C7473jU(InterfaceC0063Ax interfaceC0063Ax, List list, C7473jU c7473jU) {
        this.f50019a = 27;
        AbstractC10379bz0.m10865q(interfaceC0063Ax, "classifierDescriptor");
        AbstractC10379bz0.m10865q(list, "arguments");
        this.f50020b = interfaceC0063Ax;
        this.f50021c = list;
        this.f50022d = c7473jU;
    }

    public C7473jU(C1320Ts c1320Ts, W81 w81, C7802oO c7802oO, Set set) {
        this.f50019a = 2;
        this.f50020b = w81;
        this.f50021c = c1320Ts;
        this.f50022d = c7802oO;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m31536u(str, 0, str.length(), 1, true, new C7894pV(str, 1));
        }
    }

    public C7473jU(String str, int i) {
        this.f50019a = i;
        switch (i) {
            case 24:
                C7473jU c7473jU = new C7473jU(23, false);
                this.f50021c = c7473jU;
                this.f50022d = c7473jU;
                this.f50020b = str;
                break;
            default:
                C9568Qz0 c9568Qz0 = new C9568Qz0();
                this.f50021c = c9568Qz0;
                this.f50022d = c9568Qz0;
                this.f50020b = str;
                break;
        }
    }

    public C7473jU(Context context) {
        this.f50019a = 0;
        this.f50021c = new W81(18);
        this.f50022d = context;
    }

    public C7473jU(Signature signature) {
        this.f50019a = 8;
        this.f50020b = signature;
        this.f50021c = null;
        this.f50022d = null;
    }

    public C7473jU(Cipher cipher) {
        this.f50019a = 8;
        this.f50021c = cipher;
        this.f50020b = null;
        this.f50022d = null;
    }

    public C7473jU(Mac mac) {
        this.f50019a = 8;
        this.f50022d = mac;
        this.f50021c = null;
        this.f50020b = null;
    }

    public C7473jU(C0069B1 c0069b1, ArrayList arrayList, C13210tK0 c13210tK0) {
        this.f50019a = 11;
        H02.m2941p(c13210tK0, "Argument must not be null");
        this.f50021c = c13210tK0;
        H02.m2941p(arrayList, "Argument must not be null");
        this.f50022d = arrayList;
        this.f50020b = new K71(c0069b1, c13210tK0);
    }

    public C7473jU(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, C13210tK0 c13210tK0) {
        this.f50019a = 12;
        H02.m2941p(c13210tK0, "Argument must not be null");
        this.f50020b = c13210tK0;
        H02.m2941p(arrayList, "Argument must not be null");
        this.f50021c = arrayList;
        this.f50022d = new C2921a(parcelFileDescriptor);
    }

    public C7473jU(S00 s00, WU1 wu1, W00 w00) {
        this.f50019a = 3;
        this.f50022d = s00;
        this.f50021c = wu1;
        this.f50020b = w00;
    }

    public C7473jU(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.f50019a = 9;
        this.f50021c = arrayDeque;
        this.f50020b = bufferedReader;
    }
}
