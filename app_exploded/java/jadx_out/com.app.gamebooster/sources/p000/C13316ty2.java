package p000;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.Choreographer;
import com.adjust.sdk.OnGoogleAdIdReadListener;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSBundleLoaderDelegate;
import com.facebook.react.runtime.ReactInstance;
import com.ironsource.C5087k6;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: ty2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13316ty2 implements InterfaceC8762Ca2, OnGoogleAdIdReadListener, InterfaceC8247uc, InterfaceC9469Pc1, InterfaceC13044sI1, JSBundleLoaderDelegate, W01, InterfaceC12761qc2 {

    /* renamed from: b */
    public static int f58123b = 120000;

    /* renamed from: c */
    public static C13316ty2 f58124c;

    /* renamed from: d */
    public static final String[] f58125d = {"_data"};

    /* renamed from: a */
    public Object f58126a;

    public /* synthetic */ C13316ty2(Object obj) {
        this.f58126a = obj;
    }

    /* renamed from: a */
    public static C13316ty2 m34775a() {
        if (f58124c == null) {
            synchronized (C13316ty2.class) {
                try {
                    if (f58124c == null) {
                        C13316ty2 c13316ty2 = new C13316ty2();
                        c13316ty2.f58126a = null;
                        f58124c = c13316ty2;
                    }
                } finally {
                }
            }
        }
        return f58124c;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: h */
    public static java.util.ArrayList m34776h(p000.C13316ty2 r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13316ty2.m34776h(ty2, java.lang.String):java.util.ArrayList");
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C8587zi((Resources) this.f58126a, Ui2.f15678b);
    }

    @Override // p000.InterfaceC8762Ca2
    /* renamed from: b */
    public Cursor mo1257b(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.f58126a).query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f58125d, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
    }

    /* renamed from: c */
    public InterfaceC0149CG m34777c(InterfaceC0149CG interfaceC0149CG) {
        return interfaceC0149CG instanceof C12387oG1 ? interfaceC0149CG : new C8548z6(-((RW0) this.f58126a).m6410j(), interfaceC0149CG);
    }

    /* renamed from: d */
    public void m34778d(CancellationException cancellationException) {
        X31 x31 = (X31) this.f58126a;
        int i = x31.f17380c;
        InterfaceC7640lu[] interfaceC7640luArr = new InterfaceC7640lu[i];
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC7640luArr[i2] = ((C0885NE) x31.f17378a[i2]).f9990b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            interfaceC7640luArr[i3].mo30169j(cancellationException);
        }
        if (x31.f17380c == 0) {
            return;
        }
        AbstractC13634vw0.m35246c("uncancelled requests present");
    }

    /* renamed from: e */
    public T41 m34779e(C7576kx c7576kx, C12340o01 c12340o01) {
        EF1 m4399p;
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        AbstractC10379bz0.m10865q(c12340o01, "metadataVersion");
        String m1731r0 = E12.m1731r0(c7576kx.f51276b.f13237a.f14001a, FilenameUtils.EXTENSION_SEPARATOR, '$');
        C9576Rc0 c9576Rc0 = c7576kx.f51275a;
        if (!c9576Rc0.f13237a.m6760c()) {
            m1731r0 = c9576Rc0 + FilenameUtils.EXTENSION_SEPARATOR + m1731r0;
        }
        Class m34170X = AbstractC13032sC2.m34170X(m1731r0, (ClassLoader) this.f58126a);
        if (m34170X == null || (m4399p = LV1.m4399p(m34170X)) == null) {
            return null;
        }
        return new T41(m4399p, 17);
    }

    /* renamed from: f */
    public Iterator m34780f(C1253Sp c1253Sp, CharSequence charSequence) {
        return new FY1(this, c1253Sp, charSequence);
    }

    @Override // p000.InterfaceC8247uc
    /* renamed from: g */
    public C8183tc mo5155g(C0173Cc c0173Cc, Rect rect) {
        AnimatedFactoryV2Impl animatedFactoryV2Impl = (AnimatedFactoryV2Impl) this.f58126a;
        if (animatedFactoryV2Impl.f26672g == null) {
            animatedFactoryV2Impl.f26672g = new Z81(11);
        }
        return new C8183tc(animatedFactoryV2Impl.f26672g, c0173Cc, rect, animatedFactoryV2Impl.f26669d);
    }

    /* renamed from: i */
    public void m34781i() {
        X31 x31 = (X31) this.f58126a;
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, x31.f17380c);
        int i = m29598w0.f62137a;
        int i2 = m29598w0.f62138b;
        if (i <= i2) {
            while (true) {
                ((C0885NE) x31.f17378a[i]).f9990b.resumeWith(Ti2.f14964a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        x31.m8112h();
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void loadScriptFromAssets(AssetManager assetManager, String str, boolean z) {
        AbstractC10379bz0.m10865q(assetManager, "assetManager");
        AbstractC10379bz0.m10865q(str, "assetURL");
        ReactInstance reactInstance = (ReactInstance) this.f58126a;
        reactInstance.f26830a.f57265b.set(str);
        reactInstance.loadJSBundleFromAssets(assetManager, str);
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void loadScriptFromFile(String str, String str2, boolean z) {
        AbstractC10379bz0.m10865q(str, C5087k6.c.f35393b);
        AbstractC10379bz0.m10865q(str2, "sourceURL");
        ReactInstance reactInstance = (ReactInstance) this.f58126a;
        reactInstance.f26830a.f57265b.set(str2);
        reactInstance.loadJSBundleFromFile(str, str2);
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void loadSplitBundleFromFile(String str, String str2) {
        AbstractC10379bz0.m10865q(str, C5087k6.c.f35393b);
        AbstractC10379bz0.m10865q(str2, "sourceURL");
        ((ReactInstance) this.f58126a).loadJSBundleFromFile(str, str2);
    }

    @Override // com.adjust.sdk.OnGoogleAdIdReadListener
    public void onGoogleAdIdRead(String str) {
        Callback callback = (Callback) this.f58126a;
        if (callback != null) {
            callback.invoke(str);
        }
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void setSourceURLs(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "deviceURL");
        AbstractC10379bz0.m10865q(str2, "remoteURL");
        ((ReactInstance) this.f58126a).f26830a.f57265b.set(str);
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        Constructor constructor = (Constructor) this.f58126a;
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e) {
            AbstractC6490eM abstractC6490eM = NF1.f10043a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Failed to invoke constructor '" + NF1.m4909b(constructor) + "' with no args", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("Failed to invoke constructor '" + NF1.m4909b(constructor) + "' with no args", e3.getCause());
        }
    }

    public C13316ty2(String[] strArr) {
        AbstractC10379bz0.m10865q(strArr, "names");
        this.f58126a = strArr;
    }

    public C13316ty2(int i) {
        switch (i) {
            case 6:
                this.f58126a = new X31(new C0885NE[16]);
                break;
            case 9:
                this.f58126a = new HashSet();
                break;
            case 13:
                this.f58126a = new C12928re0(5, 1.0f, false, 0);
                break;
            case 16:
                C13069sV0 c13069sV0 = new C13069sV0();
                this.f58126a = c13069sV0;
                if (!c13069sV0.f57032b) {
                    if (c13069sV0.f57033c) {
                        AbstractC9173Jq1.m3913a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    c13069sV0.m34261c();
                    c13069sV0.f57033c = true;
                    break;
                }
                break;
            case 26:
                this.f58126a = AbstractC11621je0.m31648I(Boolean.FALSE);
                break;
            default:
                Choreographer choreographer = Choreographer.getInstance();
                AbstractC10379bz0.m10864p(choreographer, "getInstance(...)");
                this.f58126a = choreographer;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0026, code lost:
    
        if (r6 == 1) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[LOOP:1: B:14:0x0042->B:15:0x0044, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C13316ty2(int[] r23, float[] r24, float[][] r25) {
        /*
            r22 = this;
            r0 = r24
            r22.<init>()
            int r1 = r0.length
            r2 = 1
            int r1 = r1 - r2
            Dh[][] r3 = new p000.C0244Dh[r1][]
            r4 = 0
            r6 = r2
            r7 = r6
            r5 = r4
        Le:
            if (r5 >= r1) goto L73
            r8 = r23[r5]
            r9 = 3
            r10 = 2
            if (r8 == 0) goto L24
            if (r8 == r2) goto L2d
            if (r8 == r10) goto L2b
            if (r8 == r9) goto L26
            r9 = 4
            if (r8 == r9) goto L24
            r9 = 5
            if (r8 == r9) goto L24
            r12 = r7
            goto L2f
        L24:
            r12 = r9
            goto L2f
        L26:
            if (r6 != r2) goto L2d
            goto L2b
        L29:
            r12 = r6
            goto L2f
        L2b:
            r6 = r10
            goto L29
        L2d:
            r6 = r2
            goto L29
        L2f:
            r7 = r25[r5]
            int r8 = r5 + 1
            r9 = r25[r8]
            r13 = r0[r5]
            r14 = r0[r8]
            int r11 = r7.length
            int r11 = r11 / r10
            int r15 = r7.length
            int r15 = r15 % r10
            int r10 = r15 + r11
            Dh[] r11 = new p000.C0244Dh[r10]
            r15 = r4
        L42:
            if (r15 >= r10) goto L6c
            int r16 = r15 * 2
            r17 = r11
            Dh r11 = new Dh
            r18 = r15
            r15 = r7[r16]
            int r19 = r16 + 1
            r20 = r16
            r16 = r7[r19]
            r20 = r9[r20]
            r19 = r9[r19]
            r21 = r19
            r19 = r17
            r17 = r20
            r20 = r18
            r18 = r21
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r19[r20] = r11
            int r15 = r20 + 1
            r11 = r19
            goto L42
        L6c:
            r19 = r11
            r3[r5] = r19
            r5 = r8
            r7 = r12
            goto Le
        L73:
            r5 = r22
            r5.f58126a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13316ty2.<init>(int[], float[], float[][]):void");
    }
}
