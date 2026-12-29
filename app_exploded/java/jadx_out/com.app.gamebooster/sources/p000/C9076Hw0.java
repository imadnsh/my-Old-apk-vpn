package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ImageDecoder;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.soloader.NoBaseApkException;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.task.C6282f;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: Hw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C9076Hw0 implements SH1, InterfaceC10914fE1, InterfaceC13946xr1, InterfaceC1693ZZ, InterfaceC10027Zl1, InterfaceC1920ax, InterfaceC7855ou, InterfaceC1124Qn {

    /* renamed from: d */
    public static final int[] f6088d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a */
    public final /* synthetic */ int f6089a;

    /* renamed from: b */
    public Object f6090b;

    /* renamed from: c */
    public Object f6091c;

    public /* synthetic */ C9076Hw0(int i, Object obj, Object obj2) {
        this.f6089a = i;
        this.f6090b = obj;
        this.f6091c = obj2;
    }

    /* renamed from: e */
    public static C8581zc m3334e(ImageDecoder.Source source, int i, int i2, C8721Bg1 c8721Bg1) {
        Drawable decodeDrawable;
        decodeDrawable = ImageDecoder.decodeDrawable(source, new C7673mP(i, i2, c8721Bg1));
        if (AbstractC1004P2.m5514x(decodeDrawable)) {
            return new C8581zc(AbstractC1004P2.m5496f(decodeDrawable), 0);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + decodeDrawable);
    }

    /* renamed from: A */
    public Object m3335A(Class cls) {
        AbstractC10379bz0.m10865q(cls, "key");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f6091c;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        Object invoke = ((Function1) this.f6090b).invoke(cls);
        Object putIfAbsent = concurrentHashMap.putIfAbsent(cls, invoke);
        return putIfAbsent == null ? invoke : putIfAbsent;
    }

    /* renamed from: B */
    public C13783wr1 m3336B(String str) {
        AbstractC10379bz0.m10865q(str, "service");
        C10037Zq1 m29889Z = AbstractC11188gw2.m29889Z(str.concat(":u"));
        C0154CK c0154ck = new C0154CK(this, null);
        C8224uF c8224uF = (C8224uF) this.f6090b;
        String str2 = (String) ((AbstractC10356br1) AbstractC13263th0.m34699T(c8224uF.f58306a, new C0088BK(c0154ck, null))).mo3410b(m29889Z);
        byte[] decode = str2 != null ? Base64.decode(str2, 0) : null;
        String str3 = (String) ((AbstractC10356br1) AbstractC13263th0.m34699T(c8224uF.f58306a, new C0088BK(new C0154CK(this, null), null))).mo3410b(AbstractC11188gw2.m29889Z(str.concat(":p")));
        byte[] decode2 = str3 != null ? Base64.decode(str3, 0) : null;
        String str4 = (String) ((AbstractC10356br1) AbstractC13263th0.m34699T(c8224uF.f58306a, new C0088BK(new C0154CK(this, null), null))).mo3410b(AbstractC11188gw2.m29889Z(str.concat(":c")));
        if (decode == null || decode2 == null || str4 == null) {
            return null;
        }
        return new C13783wr1(str4, decode, decode2);
    }

    /* renamed from: C */
    public InterfaceC12354o50 m3337C(Object... objArr) {
        Constructor m6680a;
        synchronized (((AtomicBoolean) this.f6091c)) {
            if (!((AtomicBoolean) this.f6091c).get()) {
                try {
                    m6680a = ((C1224SM) this.f6090b).m6680a();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.f6091c).set(true);
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
            m6680a = null;
        }
        if (m6680a == null) {
            return null;
        }
        try {
            return (InterfaceC12354o50) m6680a.newInstance(objArr);
        } catch (Exception e2) {
            throw new IllegalStateException("Unexpected error creating extractor", e2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: D */
    public InputMethodManager m3338D() {
        return (InputMethodManager) this.f6091c.getValue();
    }

    /* renamed from: E */
    public KeyListener m3339E(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C10251bA2) ((C13893xZ1) this.f6091c).f60442b).getClass();
        if (keyListener instanceof C1626YZ) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C1626YZ(keyListener);
    }

    /* renamed from: F */
    public Object mo3340F(KU0 ku0) {
        return (C13720wU1) this.f6091c;
    }

    /* renamed from: G */
    public Object m3341G(float f, float f2, Object obj, Object obj2, float f3, float f4, float f5) {
        KU0 ku0 = (KU0) this.f6090b;
        ku0.f7976a = f;
        ku0.f7977b = f2;
        ku0.f7981f = obj;
        ku0.f7982g = obj2;
        ku0.f7978c = f3;
        ku0.f7979d = f4;
        ku0.f7980e = f5;
        return mo3340F(ku0);
    }

    /* renamed from: H */
    public void mo1272H(AttributeSet attributeSet, int i) {
        switch (this.f6089a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f6090b;
                C12555pI1 m33194n = C12555pI1.m33194n(i, 0, absSeekBar.getContext(), attributeSet, f6088d);
                Drawable m33198i = m33194n.m33198i(0);
                if (m33198i != null) {
                    if (m33198i instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) m33198i;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable m3351R = m3351R(animationDrawable.getFrame(i2), true);
                            m3351R.setLevel(10000);
                            animationDrawable2.addFrame(m3351R, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        m33198i = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(m33198i);
                }
                Drawable m33198i2 = m33194n.m33198i(1);
                if (m33198i2 != null) {
                    absSeekBar.setProgressDrawable(m3351R(m33198i2, false));
                }
                m33194n.m33204p();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.f6090b).getContext().obtainStyledAttributes(attributeSet, AbstractC10535cw1.f42927i, i, 0);
                try {
                    boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    m3349P(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    /* renamed from: I */
    public C1427VZ m3342I(InputConnection inputConnection, EditorInfo editorInfo) {
        C13893xZ1 c13893xZ1 = (C13893xZ1) this.f6091c;
        if (inputConnection == null) {
            c13893xZ1.getClass();
            inputConnection = null;
        } else {
            C10251bA2 c10251bA2 = (C10251bA2) c13893xZ1.f60442b;
            c10251bA2.getClass();
            if (!(inputConnection instanceof C1427VZ)) {
                inputConnection = new C1427VZ((EditText) c10251bA2.f21691a, inputConnection, editorInfo);
            }
        }
        return (C1427VZ) inputConnection;
    }

    @Override // p000.InterfaceC1920ax
    /* renamed from: J */
    public C1718Zw mo3343J(C7576kx c7576kx) {
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        C13316ty2 c13316ty2 = (C13316ty2) this.f6090b;
        C1953bS c1953bS = (C1953bS) this.f6091c;
        ((TA1) c1953bS.m10653c().f9336c).getClass();
        EF1 m1050B = C90.m1050B(c13316ty2, c7576kx, C12340o01.f53693g);
        if (m1050B == null) {
            return null;
        }
        AbstractC10426cF1.m11011a(m1050B.f3257a).equals(c7576kx);
        return c1953bS.m10657g(m1050B);
    }

    /* renamed from: K */
    public void m3344K(String str) {
        C7812oU c7812oU;
        synchronized (this) {
            try {
                c7812oU = (C7812oU) ((HashMap) this.f6090b).get(str);
                H02.m2941p(c7812oU, "Argument must not be null");
                int i = c7812oU.f54024b;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + c7812oU.f54024b);
                }
                int i2 = i - 1;
                c7812oU.f54024b = i2;
                if (i2 == 0) {
                    C7812oU c7812oU2 = (C7812oU) ((HashMap) this.f6090b).remove(str);
                    if (!c7812oU2.equals(c7812oU)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + c7812oU + ", but actually removed: " + c7812oU2 + ", safeKey: " + str);
                    }
                    Q71 q71 = (Q71) this.f6091c;
                    synchronized (((ArrayDeque) q71.f12243a)) {
                        try {
                            if (((ArrayDeque) q71.f12243a).size() < 10) {
                                ((ArrayDeque) q71.f12243a).offer(c7812oU2);
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c7812oU.f54023a.unlock();
    }

    /* renamed from: L */
    public void m3345L(String str) {
        AbstractC13263th0.m34699T(((C8224uF) this.f6090b).f58306a, new C0088BK(new C0284EK(this, AbstractC11188gw2.m29889Z(str.concat(":u")), AbstractC11188gw2.m29889Z(str.concat(":p")), AbstractC11188gw2.m29889Z(str.concat(":c")), null), null));
    }

    /* renamed from: M */
    public void m3346M() {
        if (((C9612Ru0) this.f6091c) != null) {
            this.f6091c = null;
            ((AbstractC7442j0) this.f6090b).m31403y0(true);
        }
    }

    /* renamed from: N */
    public AbstractC0682KD m3347N(AbstractC13206tI0 abstractC13206tI0, C9449Ot1 c9449Ot1, InterfaceC12681q41 interfaceC12681q41) {
        AbstractC10379bz0.m10865q(c9449Ot1, "value");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        boolean booleanValue = T80.f14464P.mo5911d(c9449Ot1.f11207m).booleanValue();
        EnumC9395Nt1 enumC9395Nt1 = c9449Ot1.f11197c;
        switch (enumC9395Nt1 == null ? -1 : AbstractC0715Kd.f8082a[enumC9395Nt1.ordinal()]) {
            case 1:
                byte b = (byte) c9449Ot1.f11198d;
                return booleanValue ? new Ah2(b) : new C8395ws(b);
            case 2:
                return new C6463dw(Character.valueOf((char) c9449Ot1.f11198d));
            case 3:
                short s = (short) c9449Ot1.f11198d;
                return booleanValue ? new Ah2(s) : new ST1(s);
            case 4:
                int i = (int) c9449Ot1.f11198d;
                return booleanValue ? new Ah2(i) : new C9132Ix0(i);
            case 5:
                long j = c9449Ot1.f11198d;
                return booleanValue ? new Ah2(j) : new TT0(j);
            case 6:
                return new C8197tp(c9449Ot1.f11199e);
            case 7:
                return new C8197tp(c9449Ot1.f11200f);
            case 8:
                return new C8197tp(Boolean.valueOf(c9449Ot1.f11198d != 0));
            case 9:
                return new C13651w12(interfaceC12681q41.getString(c9449Ot1.f11201g));
            case 10:
                return new C11565jE0(AbstractC10369bv2.m10799u(interfaceC12681q41, c9449Ot1.f11202h), c9449Ot1.f11206l);
            case 11:
                return new B10(AbstractC10369bv2.m10799u(interfaceC12681q41, c9449Ot1.f11202h), AbstractC10369bv2.m10801w(interfaceC12681q41, c9449Ot1.f11203i));
            case 12:
                C9611Rt1 c9611Rt1 = c9449Ot1.f11204j;
                AbstractC10379bz0.m10864p(c9611Rt1, "getAnnotation(...)");
                return new C1241Sd((Object) m3355f(c9611Rt1, interfaceC12681q41));
            case 13:
                List list = c9449Ot1.f11205k;
                AbstractC10379bz0.m10864p(list, "getArrayElementList(...)");
                List<C9449Ot1> list2 = list;
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                for (C9449Ot1 c9449Ot12 : list2) {
                    KU1 m30009e = ((InterfaceC12998s11) this.f6090b).mo3720e().m30009e();
                    AbstractC10379bz0.m10862n(c9449Ot12);
                    arrayList.add(m3347N(m30009e, c9449Ot12, interfaceC12681q41));
                }
                return new C10327bh2(arrayList, abstractC13206tI0);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + c9449Ot1.f11197c + " (expected " + abstractC13206tI0 + ')').toString());
        }
    }

    /* renamed from: O */
    public void m3348O(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", 2);
            jSONObject.put("id", this.f6091c);
            jSONObject.put("result", obj);
            WD1 wd1 = (WD1) ((C9568Qz0) this.f6090b).f12838b;
            String jSONObject2 = jSONObject.toString();
            AbstractC10379bz0.m10864p(jSONObject2, "toString(...)");
            wd1.m7889c(jSONObject2);
        } catch (Exception e) {
            AbstractC13498v50.m35063i("Qz0", "Responding failed", e);
        }
    }

    /* renamed from: P */
    public void m3349P(boolean z) {
        C11035g00 c11035g00 = (C11035g00) ((C10251bA2) ((C13893xZ1) this.f6091c).f60442b).f21692b;
        if (c11035g00.f45333c != z) {
            if (c11035g00.f45332b != null) {
                C0972OZ m5261a = C0972OZ.m5261a();
                RunnableC10872f00 runnableC10872f00 = c11035g00.f45332b;
                m5261a.getClass();
                AbstractC12776qh2.m33656q(runnableC10872f00, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = m5261a.f10956a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    m5261a.f10957b.remove(runnableC10872f00);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            c11035g00.f45333c = z;
            if (z) {
                C11035g00.m29678a(c11035g00.f45331a, C0972OZ.m5261a().m5264c());
            }
        }
    }

    /* renamed from: Q */
    public void m3350Q(String str, C0323Ew c0323Ew) {
        AbstractC10379bz0.m10865q(str, "service");
        AbstractC10379bz0.m10865q(c0323Ew, "encryptionResult");
        AbstractC13263th0.m34699T(((C8224uF) this.f6090b).f58306a, new C0088BK(new C0413GK(this, AbstractC11188gw2.m29889Z(str.concat(":u")), c0323Ew, AbstractC11188gw2.m29889Z(str.concat(":p")), AbstractC11188gw2.m29889Z(str.concat(":c")), null), null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R */
    public Drawable m3351R(Drawable drawable, boolean z) {
        if (drawable instanceof Hv2) {
            ((Iv2) ((Hv2) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    drawableArr[i] = m3351R(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                    layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                    layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                    layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                    layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                    layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                    layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                    layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                    layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                    layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f6091c) == null) {
                    this.f6091c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    /* renamed from: S */
    public void m3352S(AbstractC13327u21 abstractC13327u21) {
        Object m5135g = ((O31) this.f6091c).m5135g(abstractC13327u21);
        if (m5135g != null) {
            if (!(m5135g instanceof E31)) {
                throw new ClassCastException();
            }
            E31 e31 = (E31) m5135g;
            Object[] objArr = e31.f3111a;
            if (e31.f3112b <= 0) {
                return;
            }
            AbstractC10379bz0.m10863o(objArr[0], "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
            throw new ClassCastException();
        }
    }

    @Override // p000.InterfaceC10027Zl1
    /* renamed from: a */
    public AbstractC8836Dk0 mo1967a(Uri uri, C1021PJ c1021pj) {
        AbstractC8836Dk0 mo1967a = ((InterfaceC10027Zl1) this.f6090b).mo1967a(uri, c1021pj);
        List list = (List) this.f6091c;
        return (list == null || list.isEmpty()) ? mo1967a : (AbstractC8836Dk0) mo1967a.mo1378a(list);
    }

    @Override // p000.InterfaceC1124Qn
    /* renamed from: b */
    public C1053Pn mo2986b(InterfaceC12520p50 interfaceC12520p50, long j) {
        long position = interfaceC12520p50.getPosition();
        int min = (int) Math.min(20000L, interfaceC12520p50.getLength() - position);
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.f6091c;
        parsableByteArray.reset(min);
        interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), min);
        int i = -1;
        int i2 = -1;
        long j2 = -9223372036854775807L;
        while (parsableByteArray.bytesLeft() >= 4) {
            if (C80.m1040H(parsableByteArray.getPosition(), parsableByteArray.getData()) != 442) {
                parsableByteArray.skipBytes(1);
            } else {
                parsableByteArray.skipBytes(4);
                long m29866c = C11184gv1.m29866c(parsableByteArray);
                if (m29866c != C1848C.TIME_UNSET) {
                    long adjustTsTimestamp = ((TimestampAdjuster) this.f6090b).adjustTsTimestamp(m29866c);
                    if (adjustTsTimestamp > j) {
                        return j2 == C1848C.TIME_UNSET ? new C1053Pn(-1, adjustTsTimestamp, position) : new C1053Pn(0, C1848C.TIME_UNSET, position + i2);
                    }
                    if (adjustTsTimestamp + 100000 > j) {
                        return new C1053Pn(0, C1848C.TIME_UNSET, position + parsableByteArray.getPosition());
                    }
                    j2 = adjustTsTimestamp;
                    i2 = parsableByteArray.getPosition();
                }
                int limit = parsableByteArray.limit();
                if (parsableByteArray.bytesLeft() >= 10) {
                    parsableByteArray.skipBytes(9);
                    int readUnsignedByte = parsableByteArray.readUnsignedByte() & 7;
                    if (parsableByteArray.bytesLeft() >= readUnsignedByte) {
                        parsableByteArray.skipBytes(readUnsignedByte);
                        if (parsableByteArray.bytesLeft() >= 4) {
                            if (C80.m1040H(parsableByteArray.getPosition(), parsableByteArray.getData()) == 443) {
                                parsableByteArray.skipBytes(4);
                                int readUnsignedShort = parsableByteArray.readUnsignedShort();
                                if (parsableByteArray.bytesLeft() < readUnsignedShort) {
                                    parsableByteArray.setPosition(limit);
                                } else {
                                    parsableByteArray.skipBytes(readUnsignedShort);
                                }
                            }
                            while (true) {
                                if (parsableByteArray.bytesLeft() < 4) {
                                    break;
                                }
                                int m1040H = C80.m1040H(parsableByteArray.getPosition(), parsableByteArray.getData());
                                if (m1040H == 442 || m1040H == 441 || (m1040H >>> 8) != 1) {
                                    break;
                                }
                                parsableByteArray.skipBytes(4);
                                if (parsableByteArray.bytesLeft() < 2) {
                                    parsableByteArray.setPosition(limit);
                                    break;
                                }
                                parsableByteArray.setPosition(Math.min(parsableByteArray.limit(), parsableByteArray.getPosition() + parsableByteArray.readUnsignedShort()));
                            }
                        } else {
                            parsableByteArray.setPosition(limit);
                        }
                    } else {
                        parsableByteArray.setPosition(limit);
                    }
                } else {
                    parsableByteArray.setPosition(limit);
                }
                i = parsableByteArray.getPosition();
            }
        }
        return j2 != C1848C.TIME_UNSET ? new C1053Pn(-2, j2, position + i) : C1053Pn.f11882d;
    }

    @Override // p000.InterfaceC1693ZZ
    /* renamed from: c */
    public boolean mo3353c(CharSequence charSequence, int i, int i2, C11306hh2 c11306hh2) {
        if ((c11306hh2.f46510c & 4) > 0) {
            return true;
        }
        if (((Jj2) this.f6090b) == null) {
            this.f6090b = new Jj2(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((W81) this.f6091c).getClass();
        ((Jj2) this.f6090b).setSpan(new C11469ih2(c11306hh2), i, i2, 33);
        return true;
    }

    @Override // p000.InterfaceC7855ou
    public void cancel() {
        if (((C6451dj) this.f6091c).compareAndSet(1, 1)) {
            return;
        }
        ((C8058rl) this.f6090b).invoke();
    }

    @Override // p000.InterfaceC1124Qn
    /* renamed from: d */
    public void mo3354d() {
        ((ParsableByteArray) this.f6091c).reset(Util.EMPTY_BYTE_ARRAY);
    }

    public boolean equals(Object obj) {
        switch (this.f6089a) {
            case 24:
                if (!(obj instanceof C11480il1)) {
                    return false;
                }
                C11480il1 c11480il1 = (C11480il1) obj;
                Object obj2 = c11480il1.f47299a;
                String str = (String) this.f6090b;
                if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
                    return false;
                }
                Object obj3 = c11480il1.f47300b;
                String str2 = (String) this.f6091c;
                return obj3 == str2 || (obj3 != null && obj3.equals(str2));
            default:
                return super.equals(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.Pair] */
    /* renamed from: f */
    public C0633Jd m3355f(C9611Rt1 c9611Rt1, InterfaceC12681q41 interfaceC12681q41) {
        Map map;
        AbstractC10379bz0.m10865q(c9611Rt1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        InterfaceC6464dx m33617K = AbstractC12776qh2.m33617K((InterfaceC12998s11) this.f6090b, AbstractC10369bv2.m10799u(interfaceC12681q41, c9611Rt1.f13429c), (C1320Ts) this.f6091c);
        if (c9611Rt1.f13430d.size() != 0 && !X10.m8104f(m33617K)) {
            int i = AbstractC0420GR.f4973a;
            if (AbstractC0420GR.m2611m(m33617K, EnumC7707mx.f52837e)) {
                Collection mo4958d = m33617K.mo4958d();
                AbstractC10379bz0.m10864p(mo4958d, "getConstructors(...)");
                C1652Yw c1652Yw = (C1652Yw) AbstractC8207tz.m34815k1(mo4958d);
                if (c1652Yw != null) {
                    List mo1413z = c1652Yw.mo1413z();
                    AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
                    List list = mo1413z;
                    int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(list, 10));
                    if (m29786e0 < 16) {
                        m29786e0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
                    for (Object obj : list) {
                        linkedHashMap.put(((Ml2) obj).getName(), obj);
                    }
                    List<C9503Pt1> list2 = c9611Rt1.f13430d;
                    AbstractC10379bz0.m10864p(list2, "getArgumentList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (C9503Pt1 c9503Pt1 : list2) {
                        AbstractC10379bz0.m10862n(c9503Pt1);
                        Ml2 ml2 = (Ml2) linkedHashMap.get(AbstractC10369bv2.m10801w(interfaceC12681q41, c9503Pt1.f11995c));
                        if (ml2 != null) {
                            C12352o41 m10801w = AbstractC10369bv2.m10801w(interfaceC12681q41, c9503Pt1.f11995c);
                            AbstractC13206tI0 type = ml2.getType();
                            AbstractC10379bz0.m10864p(type, "getType(...)");
                            C9449Ot1 c9449Ot1 = c9503Pt1.f11996d;
                            AbstractC10379bz0.m10864p(c9449Ot1, "getValue(...)");
                            AbstractC0682KD m3347N = m3347N(type, c9449Ot1, interfaceC12681q41);
                            r5 = m3373x(m3347N, type, c9449Ot1) ? m3347N : null;
                            if (r5 == null) {
                                String str = "Unexpected argument value: actual type " + c9449Ot1.f11197c + " != expected type " + type;
                                AbstractC10379bz0.m10865q(str, "message");
                                r5 = new Y10(str);
                            }
                            r5 = new Pair(m10801w, r5);
                        }
                        if (r5 != null) {
                            arrayList.add(r5);
                        }
                    }
                    map = AbstractC10949fW0.m29447t0(arrayList);
                    return new C0633Jd(m33617K.mo2810h(), map, IX1.f6443j9);
                }
            }
        }
        map = C13157t00.f57499a;
        return new C0633Jd(m33617K.mo2810h(), map, IX1.f6443j9);
    }

    /* renamed from: g */
    public void m3356g(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, Bundle bundle, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3356g(abstractComponentCallbacksC1822o, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentActivityCreated(abstractC1831x, abstractComponentCallbacksC1822o, bundle);
        }
    }

    @Override // p000.InterfaceC1693ZZ
    public Object getResult() {
        return (Jj2) this.f6090b;
    }

    /* renamed from: h */
    public void m3357h(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        FragmentActivity fragmentActivity = abstractC1831x.f21066w.f22651b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3357h(abstractComponentCallbacksC1822o, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentAttached(abstractC1831x, abstractComponentCallbacksC1822o, fragmentActivity);
        }
    }

    public int hashCode() {
        switch (this.f6089a) {
            case 24:
                String str = (String) this.f6090b;
                int hashCode = str == null ? 0 : str.hashCode();
                String str2 = (String) this.f6091c;
                return hashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    /* renamed from: i */
    public void m3358i(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, Bundle bundle, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3358i(abstractComponentCallbacksC1822o, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentCreated(abstractC1831x, abstractComponentCallbacksC1822o, bundle);
        }
    }

    /* renamed from: j */
    public void m3359j(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3359j(abstractComponentCallbacksC1822o, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentDestroyed(abstractC1831x, abstractComponentCallbacksC1822o);
        }
    }

    /* renamed from: k */
    public void m3360k(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3360k(abstractComponentCallbacksC1822o, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentDetached(abstractC1831x, abstractComponentCallbacksC1822o);
        }
    }

    /* renamed from: l */
    public void m3361l(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3361l(abstractComponentCallbacksC1822o, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentPaused(abstractC1831x, abstractComponentCallbacksC1822o);
        }
    }

    @Override // p000.J00
    /* renamed from: m */
    public boolean mo3362m(Object obj, File file, C8721Bg1 c8721Bg1) {
        return ((C8327vo) this.f6091c).mo3362m(new C0726Ko((InterfaceC0655Jo) this.f6090b, ((BitmapDrawable) ((JH1) obj).get()).getBitmap()), file, c8721Bg1);
    }

    /* renamed from: n */
    public void m3363n(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        FragmentActivity fragmentActivity = abstractC1831x.f21066w.f22651b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3363n(abstractComponentCallbacksC1822o, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentPreAttached(abstractC1831x, abstractComponentCallbacksC1822o, fragmentActivity);
        }
    }

    @Override // p000.InterfaceC10914fE1
    /* renamed from: o */
    public boolean mo3364o(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC13237tX1[] abstractC13237tX1Arr) {
        String str = ((Context) this.f6090b).getApplicationInfo().sourceDir;
        if (!new File(str).exists()) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Base apk does not exist: ", str, ". ");
            ((C6454dm) this.f6091c).m28892F(m4597n);
            throw new NoBaseApkException(m4597n.toString(), unsatisfiedLinkError);
        }
        AbstractC6925S.m30769z("soloader.recovery.CheckBaseApkExists", "Base apk exists: " + str);
        return false;
    }

    @Override // p000.SH1
    /* renamed from: p */
    public int mo3365p(C8721Bg1 c8721Bg1) {
        return 2;
    }

    /* renamed from: q */
    public void m3366q(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, Bundle bundle, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3366q(abstractComponentCallbacksC1822o, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentPreCreated(abstractC1831x, abstractComponentCallbacksC1822o, bundle);
        }
    }

    /* renamed from: r */
    public void m3367r(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3367r(abstractComponentCallbacksC1822o, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentResumed(abstractC1831x, abstractComponentCallbacksC1822o);
        }
    }

    /* renamed from: s */
    public void m3368s(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, Bundle bundle, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3368s(abstractComponentCallbacksC1822o, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentSaveInstanceState(abstractC1831x, abstractComponentCallbacksC1822o, bundle);
        }
    }

    /* renamed from: t */
    public void m3369t(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3369t(abstractComponentCallbacksC1822o, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentStarted(abstractC1831x, abstractComponentCallbacksC1822o);
        }
    }

    public String toString() {
        switch (this.f6089a) {
            case 24:
                StringBuilder sb = new StringBuilder("Pair{");
                sb.append(this.f6090b);
                sb.append(" ");
                sb.append(this.f6091c);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public void m3370u(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3370u(abstractComponentCallbacksC1822o, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentStopped(abstractC1831x, abstractComponentCallbacksC1822o);
        }
    }

    /* renamed from: v */
    public void m3371v(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, View view, Bundle bundle, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC10379bz0.m10865q(view, "v");
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3371v(abstractComponentCallbacksC1822o, view, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentViewCreated(abstractC1831x, abstractComponentCallbacksC1822o, view, bundle);
        }
    }

    /* renamed from: w */
    public void m3372w(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, boolean z) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, C6282f.f42590e);
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f6090b;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = abstractC1831x.f21068y;
        if (abstractComponentCallbacksC1822o2 != null) {
            AbstractC1831x parentFragmentManager = abstractComponentCallbacksC1822o2.getParentFragmentManager();
            AbstractC10379bz0.m10864p(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f21058o.m3372w(abstractComponentCallbacksC1822o, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f6091c).iterator();
        while (it.hasNext()) {
            C10640dd0 c10640dd0 = (C10640dd0) it.next();
            if (z) {
                c10640dd0.getClass();
            }
            c10640dd0.f43480a.onFragmentViewDestroyed(abstractC1831x, abstractComponentCallbacksC1822o);
        }
    }

    /* renamed from: x */
    public boolean m3373x(AbstractC0682KD abstractC0682KD, AbstractC13206tI0 abstractC13206tI0, C9449Ot1 c9449Ot1) {
        InterfaceC12998s11 interfaceC12998s11 = (InterfaceC12998s11) this.f6090b;
        EnumC9395Nt1 enumC9395Nt1 = c9449Ot1.f11197c;
        int i = enumC9395Nt1 == null ? -1 : AbstractC0715Kd.f8082a[enumC9395Nt1.ordinal()];
        if (i == 10) {
            InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
            InterfaceC6464dx interfaceC6464dx = mo1043c instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c : null;
            if (interfaceC6464dx != null) {
                C12352o41 c12352o41 = AbstractC11247hI0.f46208e;
                if (!AbstractC11247hI0.m30003b(interfaceC6464dx, FZ1.f4329Q)) {
                    return false;
                }
            }
            return true;
        }
        if (i != 13) {
            return AbstractC10379bz0.m10859k(abstractC0682KD.mo269a(interfaceC12998s11), abstractC13206tI0);
        }
        if (abstractC0682KD instanceof C7552ki) {
            C7552ki c7552ki = (C7552ki) abstractC0682KD;
            if (((List) c7552ki.f7786a).size() == c9449Ot1.f11205k.size()) {
                AbstractC13206tI0 m30011g = interfaceC12998s11.mo3720e().m30011g(abstractC13206tI0);
                if (m30011g != null) {
                    Collection collection = (Collection) c7552ki.f7786a;
                    AbstractC10379bz0.m10865q(collection, "<this>");
                    Iterable c8754Bx0 = new C8754Bx0(0, collection.size() - 1, 1);
                    if (!(c8754Bx0 instanceof Collection) || !((Collection) c8754Bx0).isEmpty()) {
                        C8700Ax0 it = c8754Bx0.iterator();
                        while (it.f700c) {
                            int nextInt = it.nextInt();
                            AbstractC0682KD abstractC0682KD2 = (AbstractC0682KD) ((List) c7552ki.f7786a).get(nextInt);
                            C9449Ot1 c9449Ot12 = (C9449Ot1) c9449Ot1.f11205k.get(nextInt);
                            AbstractC10379bz0.m10864p(c9449Ot12, "getArrayElement(...)");
                            if (!m3373x(abstractC0682KD2, m30011g, c9449Ot12)) {
                            }
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + abstractC0682KD).toString());
    }

    /* renamed from: y */
    public void m3374y(String str) {
        AbstractC10379bz0.m10865q(str, "error");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", 2);
            jSONObject.put("id", this.f6091c);
            jSONObject.put("error", str);
            WD1 wd1 = (WD1) ((C9568Qz0) this.f6090b).f12838b;
            String jSONObject2 = jSONObject.toString();
            AbstractC10379bz0.m10864p(jSONObject2, "toString(...)");
            wd1.m7889c(jSONObject2);
        } catch (Exception e) {
            AbstractC13498v50.m35063i("Qz0", "Responding with error failed", e);
        }
    }

    /* renamed from: z */
    public E11 m3375z(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        C13191tB1 c13191tB1 = new C13191tB1();
        c13191tB1.f57604a = new ArrayList();
        List<InterfaceC9699Tj1> list = (List) this.f6090b;
        for (InterfaceC9699Tj1 interfaceC9699Tj1 : list) {
            arrayList.addAll(interfaceC9699Tj1.mo7087e(reactApplicationContext));
            if (interfaceC9699Tj1 instanceof InterfaceC12047mB1) {
                c13191tB1.f57604a.add((InterfaceC12047mB1) interfaceC9699Tj1);
            }
        }
        arrayList.add(c13191tB1);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC9699Tj1) it.next()).mo7084b();
            arrayList2.addAll(Collections.EMPTY_LIST);
        }
        return new E11(arrayList2, arrayList);
    }

    public /* synthetic */ C9076Hw0(int i, boolean z) {
        this.f6089a = i;
    }

    public /* synthetic */ C9076Hw0(Object obj, int i) {
        this.f6089a = i;
        this.f6090b = obj;
    }

    public C9076Hw0(int i) {
        this.f6089a = i;
        switch (i) {
            case 21:
                this.f6090b = new KU0();
                this.f6091c = null;
                break;
            case 22:
            case 24:
            default:
                this.f6090b = new HashMap();
                this.f6091c = new Q71(13);
                break;
            case 23:
                this.f6090b = new AtomicReference();
                this.f6091c = new C1969bi(0);
                break;
            case 25:
                this.f6090b = new O31();
                this.f6091c = new O31();
                break;
        }
    }

    public C9076Hw0(C9695Th1 c9695Th1) {
        this.f6089a = 20;
        this.f6090b = new HashMap();
        this.f6091c = c9695Th1;
    }

    public C9076Hw0(Function1 function1) {
        this.f6089a = 9;
        this.f6090b = function1;
        this.f6091c = new ConcurrentHashMap();
    }

    public C9076Hw0(AbstractC11281hZ0 abstractC11281hZ0, C6454dm c6454dm) {
        this.f6089a = 22;
        AbstractC10379bz0.m10865q(c6454dm, "pooledByteStreams");
        this.f6090b = abstractC11281hZ0;
        this.f6091c = c6454dm;
    }

    public C9076Hw0(AbstractC1831x abstractC1831x) {
        this.f6089a = 15;
        this.f6090b = abstractC1831x;
        this.f6091c = new CopyOnWriteArrayList();
    }

    public C9076Hw0(InterfaceC12998s11 interfaceC12998s11, C1320Ts c1320Ts) {
        this.f6089a = 4;
        AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
        AbstractC10379bz0.m10865q(c1320Ts, "notFoundClasses");
        this.f6090b = interfaceC12998s11;
        this.f6091c = c1320Ts;
    }

    public C9076Hw0(C13720wU1 c13720wU1) {
        this.f6089a = 21;
        this.f6090b = new KU0();
        this.f6091c = c13720wU1;
    }

    public C9076Hw0(C8058rl c8058rl) {
        this.f6089a = 26;
        this.f6090b = c8058rl;
        this.f6091c = new C6451dj(0);
    }

    public C9076Hw0(EditText editText) {
        this.f6089a = 5;
        this.f6090b = editText;
        this.f6091c = new C13893xZ1(editText);
    }

    public C9076Hw0(ReactApplicationContext reactApplicationContext, C8224uF c8224uF) {
        this.f6089a = 10;
        this.f6090b = c8224uF;
        LG0.f8561a.getClass();
        Context applicationContext = reactApplicationContext.getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        this.f6091c = (InterfaceC1284TJ) LG0.f8563c.getValue(applicationContext, LG0.f8562b[0]);
    }

    public C9076Hw0(View view) {
        this.f6089a = 0;
        this.f6090b = view;
        this.f6091c = AbstractC13019s81.m34079V(OM0.f10863c, new C6552fG(this, 9));
    }

    public C9076Hw0(TimestampAdjuster timestampAdjuster) {
        this.f6089a = 28;
        this.f6090b = timestampAdjuster;
        this.f6091c = new ParsableByteArray();
    }

    public C9076Hw0(Context context) {
        this.f6089a = 7;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC0677K8.m4035k0(context, 2130969520, HW0.class.getCanonicalName()).data, AbstractC9615Rv1.f13497r);
        C10381bz2.m10888z(obtainStyledAttributes.getResourceId(4, 0), context);
        C10381bz2.m10888z(obtainStyledAttributes.getResourceId(2, 0), context);
        C10381bz2.m10888z(obtainStyledAttributes.getResourceId(3, 0), context);
        C10381bz2.m10888z(obtainStyledAttributes.getResourceId(5, 0), context);
        ColorStateList m8529k = AbstractC1609YI.m8529k(context, obtainStyledAttributes, 7);
        this.f6090b = C10381bz2.m10888z(obtainStyledAttributes.getResourceId(9, 0), context);
        C10381bz2.m10888z(obtainStyledAttributes.getResourceId(8, 0), context);
        this.f6091c = C10381bz2.m10888z(obtainStyledAttributes.getResourceId(10, 0), context);
        new Paint().setColor(m8529k.getDefaultColor());
        obtainStyledAttributes.recycle();
    }

    public C9076Hw0(C9568Qz0 c9568Qz0, Object obj) {
        this.f6089a = 18;
        AbstractC10379bz0.m10865q(obj, "id");
        this.f6090b = c9568Qz0;
        this.f6091c = obj;
    }

    public C9076Hw0(ArrayList arrayList, ArrayList arrayList2) {
        this.f6089a = 16;
        int size = arrayList.size();
        this.f6090b = new int[size];
        this.f6091c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.f6090b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.f6091c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public C9076Hw0(int i, int i2) {
        this.f6089a = 16;
        this.f6090b = new int[]{i, i2};
        this.f6091c = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
    }

    public C9076Hw0(int i, int i2, int i3) {
        this.f6089a = 16;
        this.f6090b = new int[]{i, i2, i3};
        this.f6091c = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 1.0f};
    }

    public C9076Hw0(C1224SM c1224sm) {
        this.f6089a = 11;
        this.f6090b = c1224sm;
        this.f6091c = new AtomicBoolean(false);
    }
}
