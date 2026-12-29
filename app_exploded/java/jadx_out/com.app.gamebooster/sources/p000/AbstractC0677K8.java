package p000;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.safedk.android.internal.C5651d;
import com.safedk.android.utils.C5668j;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.AbstractC6855S1;
import io.sentry.InterfaceC7262p0;
import io.sentry.config.AbstractC7152a;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* renamed from: K8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0677K8 implements MV1 {

    /* renamed from: f */
    public static final C7894pV f7677f;

    /* renamed from: g */
    public static final C7894pV f7678g;

    /* renamed from: h */
    public static final C7894pV f7679h;

    /* renamed from: i */
    public static final C7894pV f7680i;

    /* renamed from: j */
    public static final C7894pV f7681j;

    /* renamed from: s */
    public static ChoreographerFrameCallbackC10501cl1 f7690s;

    /* renamed from: t */
    public static boolean f7691t;

    /* renamed from: u */
    public static boolean f7692u;

    /* renamed from: v */
    public static boolean f7693v;

    /* renamed from: a */
    public static final Type[] f7672a = new Type[0];

    /* renamed from: b */
    public static final String[] f7673b = {"com.noshufou.android.su", "com.noshufou.android.su.elite", "eu.chainfire.supersu", "com.koushikdutta.superuser", "com.thirdparty.superuser", "com.yellowes.su", "com.topjohnwu.magisk", "com.kingroot.kinguser", "com.kingo.root", "com.smedialink.oneclickroot", "com.zhiqupk.root.global", "com.alephzain.framaroot"};

    /* renamed from: c */
    public static final String[] f7674c = {"com.koushikdutta.rommanager", "com.koushikdutta.rommanager.license", "com.dimonvideo.luckypatcher", "com.chelpus.lackypatch", "com.ramdroid.appquarantine", "com.ramdroid.appquarantinepro", "com.android.vending.billing.InAppBillingService.COIN", "com.android.vending.billing.InAppBillingService.LUCK", "com.chelpus.luckypatcher", "com.blackmartalpha", "org.blackmart.market", "com.allinone.free", "com.repodroid.app", "org.creeplays.hack", "com.baseappfull.fwd", "com.zmapp", "com.dv.marketmod.installer", "org.mobilism.android", "com.android.wp.net.log", "com.android.camera.update", "cc.madkite.freedom", "com.solohsu.android.edxp.manager", "org.meowcat.edxposed.manager", "com.xmodgame", "com.cih.game_cih", "com.charles.lpoqasert", "catch_.me_.if_.you_.can_"};

    /* renamed from: d */
    public static final String[] f7675d = {"/data/local/", "/data/local/bin/", "/data/local/xbin/", "/sbin/", "/su/bin/", "/system/bin/", "/system/bin/.ext/", "/system/bin/failsafe/", "/system/sd/xbin/", "/system/usr/we-need-root/", "/system/xbin/", "/cache/", "/data/", "/dev/"};

    /* renamed from: e */
    public static final String[] f7676e = {"/system", "/system/bin", "/system/sbin", "/system/xbin", "/vendor/bin", "/sbin", "/etc"};

    /* renamed from: k */
    public static final C11361i00 f7682k = new C11361i00(false);

    /* renamed from: l */
    public static final C11361i00 f7683l = new C11361i00(true);

    /* renamed from: m */
    public static final C10084a91 f7684m = new C10084a91();

    /* renamed from: n */
    public static final Object f7685n = new Object();

    /* renamed from: o */
    public static final Object f7686o = new Object();

    /* renamed from: p */
    public static final Object f7687p = new Object();

    /* renamed from: q */
    public static final Object f7688q = new Object();

    /* renamed from: r */
    public static final Object f7689r = new Object();

    static {
        int i = 2;
        f7677f = new C7894pV("COMPLETING_ALREADY", i);
        f7678g = new C7894pV("COMPLETING_WAITING_CHILDREN", i);
        f7679h = new C7894pV("COMPLETING_RETRY", i);
        f7680i = new C7894pV("TOO_LATE_TO_CANCEL", i);
        f7681j = new C7894pV("SEALED", i);
    }

    /* renamed from: A */
    public static final float m4001A(int i, int i2, float[] fArr, float[] fArr2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    /* renamed from: A0 */
    public static C11952lf2 m4002A0(int i, int i2, InterfaceC0905NY interfaceC0905NY, int i3) {
        if ((i3 & 1) != 0) {
            i = C5651d.f40912a;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            interfaceC0905NY = AbstractC1037PY.f11647a;
        }
        return new C11952lf2(i, i2, interfaceC0905NY);
    }

    /* renamed from: B */
    public static boolean m4003B(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m4003B(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* renamed from: B0 */
    public static String m4004B0(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* renamed from: C */
    public static DM1 m4005C(DM1 dm1, CM1 cm1) {
        DM1 m4047u = m4047u(dm1, cm1);
        if (m4047u != null) {
            return m4047u;
        }
        if (m4046t(dm1, cm1)) {
            return dm1;
        }
        for (ViewParent container = dm1.getContainer(); container != null; container = container.getParent()) {
            if (container instanceof DM1) {
                DM1 dm12 = (DM1) container;
                if (m4046t(dm12, cm1)) {
                    return dm12;
                }
            }
        }
        return null;
    }

    /* renamed from: C0 */
    public static final Object m4006C0(Object obj) {
        InterfaceC13791wu0 interfaceC13791wu0;
        C13954xu0 c13954xu0 = obj instanceof C13954xu0 ? (C13954xu0) obj : null;
        return (c13954xu0 == null || (interfaceC13791wu0 = c13954xu0.f60733a) == null) ? obj : interfaceC13791wu0;
    }

    /* renamed from: D */
    public static final InterfaceC0481HG m4007D(InterfaceC0481HG interfaceC0481HG, InterfaceC0481HG interfaceC0481HG2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) interfaceC0481HG.fold(bool, new C0307Eg(29))).booleanValue();
        boolean booleanValue2 = ((Boolean) interfaceC0481HG2.fold(bool, new C0307Eg(29))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return interfaceC0481HG.plus(interfaceC0481HG2);
        }
        C0546IG c0546ig = new C0546IG(0, (byte) 0);
        C12505p00 c12505p00 = C12505p00.f54523a;
        InterfaceC0481HG interfaceC0481HG3 = (InterfaceC0481HG) interfaceC0481HG.fold(c12505p00, c0546ig);
        Object obj = interfaceC0481HG2;
        if (booleanValue2) {
            obj = interfaceC0481HG2.fold(c12505p00, new C0546IG(1, (byte) 0));
        }
        return interfaceC0481HG3.plus((InterfaceC0481HG) obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0056, code lost:
    
        if (r11 == r2) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: D0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m4008D0(p000.AbstractC9260Lg0 r9, android.content.Context r10, p000.AbstractC0017AF r11) {
        /*
            boolean r0 = r11 instanceof p000.C9368Ng0
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == 0) goto L13
            r0 = r11
            Ng0 r0 = (p000.C9368Ng0) r0
            int r2 = r0.f10377j
            r3 = r2 & r1
            if (r3 == 0) goto L13
            int r2 = r2 - r1
            r0.f10377j = r2
            goto L18
        L13:
            Ng0 r0 = new Ng0
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f10376i
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r0.f10377j
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L40
            if (r3 == r5) goto L38
            if (r3 != r4) goto L30
            java.util.Iterator r9 = r0.f10375h
            android.content.Context r10 = r0.f10374g
            Lg0 r3 = r0.f10373f
            p000.AbstractC13426uh0.m34954S(r11)
            goto L61
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            android.content.Context r10 = r0.f10374g
            Lg0 r9 = r0.f10373f
            p000.AbstractC13426uh0.m34954S(r11)
            goto L59
        L40:
            p000.AbstractC13426uh0.m34954S(r11)
            Vg0 r11 = new Vg0
            r11.<init>(r10)
            java.lang.Class r3 = r9.getClass()
            r0.f10373f = r9
            r0.f10374g = r10
            r0.f10377j = r5
            java.io.Serializable r11 = r11.m7726a(r3, r0)
            if (r11 != r2) goto L59
            goto L94
        L59:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r3 = r9
            r9 = r11
        L61:
            boolean r11 = r9.hasNext()
            Ti2 r6 = p000.Ti2.f14964a
            if (r11 == 0) goto L9d
            java.lang.Object r11 = r9.next()
            Lg r11 = (p000.C0784Lg) r11
            r0.f10373f = r3
            r0.f10374g = r10
            r0.f10375h = r9
            r0.f10377j = r4
            r3.getClass()
            boolean r7 = r11 instanceof p000.C0784Lg
            if (r7 == 0) goto L95
            int r11 = r11.f8804a
            r7 = 0
            if (r1 > r11) goto L87
            r8 = -1
            if (r11 >= r8) goto L87
            r7 = r5
        L87:
            if (r7 != 0) goto L95
            java.lang.Object r11 = p000.AbstractC9260Lg0.m4461d(r3, r10, r11, r0)
            TG r7 = p000.EnumC1281TG.f14601a
            if (r11 != r7) goto L92
            r6 = r11
        L92:
            if (r6 != r2) goto L61
        L94:
            return r2
        L95:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Invalid Glance ID"
            r9.<init>(r10)
            throw r9
        L9d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0677K8.m4008D0(Lg0, android.content.Context, AF):java.lang.Object");
    }

    /* renamed from: E0 */
    public static final Mi2 m4009E0(InterfaceC8489yF interfaceC8489yF, InterfaceC0481HG interfaceC0481HG, Object obj) {
        Mi2 mi2 = null;
        if ((interfaceC8489yF instanceof InterfaceC1345UG) && interfaceC0481HG.get(C8133su.f57325c) != null) {
            InterfaceC1345UG interfaceC1345UG = (InterfaceC1345UG) interfaceC8489yF;
            while (true) {
                if ((interfaceC1345UG instanceof C0294EU) || (interfaceC1345UG = interfaceC1345UG.getCallerFrame()) == null) {
                    break;
                }
                if (interfaceC1345UG instanceof Mi2) {
                    mi2 = (Mi2) interfaceC1345UG;
                    break;
                }
            }
            if (mi2 != null) {
                mi2.m4767m0(interfaceC0481HG, obj);
            }
        }
        return mi2;
    }

    /* renamed from: F */
    public static ArrayList m4010F(ArrayList arrayList, float f) {
        int i;
        int i2;
        int i3;
        C12645ps1[] c12645ps1Arr;
        int i4;
        int size = arrayList.size();
        C12645ps1[] c12645ps1Arr2 = new C12645ps1[size];
        for (int i5 = 0; i5 < size; i5++) {
            c12645ps1Arr2[i5] = new C12645ps1(null, null);
        }
        Float m4031i0 = m4031i0(((C1200Rz) arrayList.get(0)).f13565b, f);
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float floatValue = m4031i0 != null ? m4031i0.floatValue() : 0.0f;
        int size2 = arrayList.size();
        int i6 = 0;
        boolean z = false;
        while (true) {
            i = 1;
            if (i6 >= size2) {
                break;
            }
            C1200Rz c1200Rz = (C1200Rz) arrayList.get(i6);
            Float m4031i02 = m4031i0(c1200Rz.f13565b, f);
            if (m4031i02 == null) {
                m4031i02 = i6 == 0 ? Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : i6 == arrayList.size() - 1 ? Float.valueOf(1.0f) : null;
            }
            if (m4031i02 != null) {
                floatValue = Math.max(m4031i02.floatValue(), floatValue);
                c12645ps1Arr2[i6] = new C12645ps1(c1200Rz.f13564a, Float.valueOf(floatValue));
            } else {
                z = true;
            }
            i6++;
        }
        if (z) {
            int i7 = 0;
            for (int i8 = 1; i8 < size; i8++) {
                Float f3 = c12645ps1Arr2[i8].f55152b;
                Float f4 = c12645ps1Arr2[i7].f55152b;
                int i9 = i8 - i7;
                int i10 = i9 - 1;
                if (f3 != null && f4 != null && i10 > 0) {
                    float floatValue2 = (f3.floatValue() - f4.floatValue()) / i9;
                    if (1 <= i10) {
                        int i11 = 1;
                        while (true) {
                            int i12 = i7 + i11;
                            c12645ps1Arr2[i12] = new C12645ps1(((C1200Rz) arrayList.get(i12)).f13564a, Float.valueOf((i11 * floatValue2) + f4.floatValue()));
                            if (i11 == i10) {
                                break;
                            }
                            i11++;
                        }
                    }
                    i7 = i8;
                }
            }
        }
        ArrayList m32279Q0 = AbstractC7626li.m32279Q0(c12645ps1Arr2);
        int i13 = size - 1;
        int i14 = 1;
        int i15 = 0;
        while (i14 < i13) {
            if (c12645ps1Arr2[i14].f55151a == null && (i4 = i14 + i15) >= i) {
                int i16 = i4 - 1;
                Float f5 = ((C12645ps1) m32279Q0.get(i16)).f55152b;
                int i17 = i4 + 1;
                Float f6 = ((C12645ps1) m32279Q0.get(i17)).f55152b;
                Float f7 = ((C12645ps1) m32279Q0.get(i4)).f55152b;
                if (f5 != null && f6 != null && f7 != null) {
                    float floatValue3 = f7.floatValue() - f5.floatValue();
                    float floatValue4 = f6.floatValue() - f7.floatValue();
                    float floatValue5 = f6.floatValue() - f5.floatValue();
                    Integer num = ((C12645ps1) m32279Q0.get(i16)).f55151a;
                    Integer num2 = ((C12645ps1) m32279Q0.get(i17)).f55151a;
                    if (LV1.m4407u(floatValue3, floatValue4)) {
                        m32279Q0.remove(i4);
                        i15--;
                    } else if (LV1.m4407u(floatValue3, f2)) {
                        ((C12645ps1) m32279Q0.get(i4)).f55151a = num2;
                    } else if (LV1.m4407u(floatValue4, f2)) {
                        ((C12645ps1) m32279Q0.get(i4)).f55151a = num;
                    } else {
                        ArrayList arrayList2 = new ArrayList(9);
                        if (floatValue3 > floatValue4) {
                            int i18 = 0;
                            for (int i19 = 7; i18 < i19; i19 = 7) {
                                arrayList2.add(new C12645ps1(null, Float.valueOf((((i18 + 7.0f) / 13.0f) * floatValue3) + f5.floatValue())));
                                i18++;
                                i14 = i14;
                                i13 = i13;
                            }
                            i2 = i14;
                            i3 = i13;
                            arrayList2.add(new C12645ps1(null, Float.valueOf((0.33333334f * floatValue4) + f7.floatValue())));
                            arrayList2.add(new C12645ps1(null, Float.valueOf((floatValue4 * 0.6666667f) + f7.floatValue())));
                        } else {
                            i2 = i14;
                            i3 = i13;
                            arrayList2.add(new C12645ps1(null, Float.valueOf((0.33333334f * floatValue3) + f5.floatValue())));
                            arrayList2.add(new C12645ps1(null, Float.valueOf((0.6666667f * floatValue3) + f5.floatValue())));
                            for (int i20 = 0; i20 < 7; i20++) {
                                arrayList2.add(new C12645ps1(null, Float.valueOf(((i20 / 13.0f) * floatValue4) + f7.floatValue())));
                            }
                        }
                        double log = Math.log(0.5d) / ((float) Math.log(floatValue3 / floatValue5));
                        Iterator it = arrayList2.iterator();
                        AbstractC10379bz0.m10864p(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            AbstractC10379bz0.m10864p(next, "next(...)");
                            C12645ps1 c12645ps1 = (C12645ps1) next;
                            if (c12645ps1.f55152b != null) {
                                C12645ps1[] c12645ps1Arr3 = c12645ps1Arr2;
                                float pow = (float) Math.pow((r11.floatValue() - f5.floatValue()) / floatValue5, log);
                                if (Math.abs(pow) <= Float.MAX_VALUE && !Float.isNaN(pow) && num != null) {
                                    int intValue = num.intValue();
                                    if (num2 != null) {
                                        c12645ps1.f55151a = Integer.valueOf(AbstractC1459Vz.m7801b(pow, intValue, num2.intValue()));
                                    }
                                }
                                c12645ps1Arr2 = c12645ps1Arr3;
                            }
                        }
                        c12645ps1Arr = c12645ps1Arr2;
                        m32279Q0.remove(i4);
                        m32279Q0.addAll(i4, arrayList2);
                        i15 += 8;
                        i14 = i2 + 1;
                        c12645ps1Arr2 = c12645ps1Arr;
                        i13 = i3;
                        f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        i = 1;
                    }
                }
            }
            i2 = i14;
            i3 = i13;
            c12645ps1Arr = c12645ps1Arr2;
            i14 = i2 + 1;
            c12645ps1Arr2 = c12645ps1Arr;
            i13 = i3;
            f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            i = 1;
        }
        return m32279Q0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0168 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x020b  */
    /* JADX WARN: Type inference failed for: r7v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v27, types: [int] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m4011F0(android.content.Context r18, java.util.concurrent.Executor r19, p000.InterfaceC8853Ds1 r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0677K8.m4011F0(android.content.Context, java.util.concurrent.Executor, Ds1, boolean):void");
    }

    /* renamed from: G */
    public static Type m4012G(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m4012G(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m4012G(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: H */
    public static CallInvokerHolderImpl m4013H(ReactApplicationContext reactApplicationContext) {
        try {
            try {
                return (CallInvokerHolderImpl) reactApplicationContext.getClass().getMethod("getJSCallInvokerHolder", null).invoke(reactApplicationContext, null);
            } catch (Exception e) {
                throw new RuntimeException("Failed to get JSCallInvokerHolder", e);
            }
        } catch (Exception unused) {
            Object invoke = reactApplicationContext.getClass().getMethod("getCatalystInstance", null).invoke(reactApplicationContext, null);
            return (CallInvokerHolderImpl) invoke.getClass().getMethod("getJSCallInvokerHolder", null).invoke(invoke, null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: I */
    public static final Field m4014I(InterfaceC12711qF0 interfaceC12711qF0) {
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "<this>");
        AbstractC13852xF0 m30374c = AbstractC11481il2.m30374c(interfaceC12711qF0);
        if (m30374c != null) {
            return (Field) m30374c.f60244k.getValue();
        }
        return null;
    }

    /* renamed from: J */
    public static final Method m4015J(InterfaceC13198tE0 interfaceC13198tE0) {
        InterfaceC0059At mo7880m;
        AbstractC10379bz0.m10865q(interfaceC13198tE0, "<this>");
        WD0 m30372a = AbstractC11481il2.m30372a(interfaceC13198tE0);
        Member mo349b = (m30372a == null || (mo7880m = m30372a.mo7880m()) == null) ? null : mo7880m.mo349b();
        if (mo349b instanceof Method) {
            return (Method) mo349b;
        }
        return null;
    }

    /* renamed from: K */
    public static final C7770nu m4016K(InterfaceC8489yF interfaceC8489yF) {
        C7770nu c7770nu;
        C7770nu c7770nu2;
        if (!(interfaceC8489yF instanceof C0231DU)) {
            return new C7770nu(1, interfaceC8489yF);
        }
        C0231DU c0231du = (C0231DU) interfaceC8489yF;
        C7894pV c7894pV = AbstractC12602pe0.f54946c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0231DU.f2697h;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(c0231du);
            c7770nu = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c0231du, c7894pV);
                c7770nu2 = null;
                break;
            }
            if (obj instanceof C7770nu) {
                while (!atomicReferenceFieldUpdater.compareAndSet(c0231du, obj, c7894pV)) {
                    if (atomicReferenceFieldUpdater.get(c0231du) != obj) {
                        break;
                    }
                }
                c7770nu2 = (C7770nu) obj;
                break loop0;
            }
            if (obj != c7894pV && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c7770nu2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C7770nu.f53601g;
            Object obj2 = atomicReferenceFieldUpdater2.get(c7770nu2);
            if (!(obj2 instanceof C1212SA) || ((C1212SA) obj2).f13724d == null) {
                C7770nu.f53600f.set(c7770nu2, 536870911);
                atomicReferenceFieldUpdater2.set(c7770nu2, C1268T3.f14358a);
                c7770nu = c7770nu2;
            } else {
                c7770nu2.m32860n();
            }
            if (c7770nu != null) {
                return c7770nu;
            }
        }
        return new C7770nu(2, interfaceC8489yF);
    }

    /* renamed from: L */
    public static String[] m4017L() {
        ArrayList arrayList = new ArrayList(Arrays.asList(f7675d));
        String str = System.getenv(AndroidStaticDeviceInfoDataSource.ENVIRONMENT_VARIABLE_PATH);
        if (str == null || "".equals(str)) {
            return (String[]) arrayList.toArray(new String[0]);
        }
        String[] split = str.split(":");
        int length = split.length;
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            if (!str2.endsWith("/")) {
                str2 = str2.concat("/");
            }
            if (!arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: M */
    public static Class m4018M(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            AbstractC10075a61.m9203u(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m4018M(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m4018M(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* renamed from: N */
    public static final String m4019N(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29357j(AbstractC1010P8.f11356a);
        return ((Context) c6548fC.m29357j(AbstractC1010P8.f11357b)).getResources().getString(i);
    }

    /* renamed from: Q */
    public static C10531cv0 m4020Q(InterfaceC1758aY interfaceC1758aY) {
        EnumC10104aH1 enumC10104aH1 = EnumC10104aH1.f19924a;
        return new C10531cv0(interfaceC1758aY, 0);
    }

    /* renamed from: S */
    public static Typeface m4021S(Configuration configuration, Typeface typeface) {
        int i;
        int i2;
        int weight;
        int i3;
        Typeface create;
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        i = configuration.fontWeightAdjustment;
        if (i == Integer.MAX_VALUE) {
            return null;
        }
        i2 = configuration.fontWeightAdjustment;
        if (i2 == 0 || typeface == null) {
            return null;
        }
        weight = typeface.getWeight();
        i3 = configuration.fontWeightAdjustment;
        create = Typeface.create(typeface, C90.m1104q(i3 + weight, 1, 1000), typeface.isItalic());
        return create;
    }

    /* renamed from: T */
    public static final InterfaceC0481HG m4022T(InterfaceC1218SG interfaceC1218SG, InterfaceC0481HG interfaceC0481HG) {
        InterfaceC0481HG m4007D = m4007D(interfaceC1218SG.getCoroutineContext(), interfaceC0481HG, true);
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return (m4007D == c0027ap || m4007D.get(V81.f16064e) != null) ? m4007D : m4007D.plus(c0027ap);
    }

    /* renamed from: U */
    public static void m4023U(PackageInfo packageInfo, File file) {
        File file2 = new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(AbstractC7152a.m31041k(new FileOutputStream(file2), file2));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: d0 */
    public static final void m4024d0(float[] fArr, float[] fArr2) {
        float m4001A = m4001A(0, 0, fArr2, fArr);
        float m4001A2 = m4001A(0, 1, fArr2, fArr);
        float m4001A3 = m4001A(0, 2, fArr2, fArr);
        float m4001A4 = m4001A(0, 3, fArr2, fArr);
        float m4001A5 = m4001A(1, 0, fArr2, fArr);
        float m4001A6 = m4001A(1, 1, fArr2, fArr);
        float m4001A7 = m4001A(1, 2, fArr2, fArr);
        float m4001A8 = m4001A(1, 3, fArr2, fArr);
        float m4001A9 = m4001A(2, 0, fArr2, fArr);
        float m4001A10 = m4001A(2, 1, fArr2, fArr);
        float m4001A11 = m4001A(2, 2, fArr2, fArr);
        float m4001A12 = m4001A(2, 3, fArr2, fArr);
        float m4001A13 = m4001A(3, 0, fArr2, fArr);
        float m4001A14 = m4001A(3, 1, fArr2, fArr);
        float m4001A15 = m4001A(3, 2, fArr2, fArr);
        float m4001A16 = m4001A(3, 3, fArr2, fArr);
        fArr[0] = m4001A;
        fArr[1] = m4001A2;
        fArr[2] = m4001A3;
        fArr[3] = m4001A4;
        fArr[4] = m4001A5;
        fArr[5] = m4001A6;
        fArr[6] = m4001A7;
        fArr[7] = m4001A8;
        fArr[8] = m4001A9;
        fArr[9] = m4001A10;
        fArr[10] = m4001A11;
        fArr[11] = m4001A12;
        fArr[12] = m4001A13;
        fArr[13] = m4001A14;
        fArr[14] = m4001A15;
        fArr[15] = m4001A16;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m4025e0(p000.C8352wB r4, p000.AbstractC0017AF r5) {
        /*
            boolean r0 = r5 instanceof p000.C9314Mg0
            if (r0 == 0) goto L13
            r0 = r5
            Mg0 r0 = (p000.C9314Mg0) r0
            int r1 = r0.f9473g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9473g = r1
            goto L18
        L13:
            Mg0 r0 = new Mg0
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f9472f
            TG r1 = p000.EnumC1281TG.f14601a
            int r1 = r0.f9473g
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 == r2) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            p000.AbstractC13426uh0.m34954S(r5)
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        L34:
            p000.AbstractC13426uh0.m34954S(r5)
            HG r5 = r0.get$context()
            U81 r1 = p000.U81.f15234d
            FG r5 = r5.get(r1)
            Yg r5 = (p000.C1635Yg) r5
            if (r5 == 0) goto L4b
            r0.f9473g = r2
            r5.m8669a(r4, r0)
            return
        L4b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "provideContent requires a ContentReceiver and should only be called from GlanceAppWidget.provideGlance"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0677K8.m4025e0(wB, AF):void");
    }

    /* renamed from: f0 */
    public static TypedValue m4026f0(int i, Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x013c, code lost:
    
        if (r1 == null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x013e, code lost:
    
        r12.put(r1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0141, code lost:
    
        return r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013c A[EDGE_INSN: B:24:0x013c->B:25:0x013c BREAK  A[LOOP:0: B:2:0x0002->B:29:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[LOOP:0: B:2:0x0002->B:29:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [c] */
    /* JADX WARN: Type inference failed for: r11v4, types: [c] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.HashMap] */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Type m4027g0(java.lang.reflect.Type r9, java.lang.Class r10, java.lang.reflect.Type r11, java.util.HashMap r12) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0677K8.m4027g0(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type, java.util.HashMap):java.lang.reflect.Type");
    }

    /* renamed from: h */
    public static final void m4028h(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1257244356);
        if (i == 0 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            int i2 = C9820Vq0.f16504b;
            c6548fC.m29338Z(-1115894518);
            c6548fC.m29338Z(1886828752);
            if (!(c6548fC.f44765a instanceof C8453xh)) {
                AbstractC12937rh0.m33894B();
                throw null;
            }
            c6548fC.m29335W();
            int i3 = 0;
            if (c6548fC.f44762S) {
                c6548fC.m29359k(new C11972lm1(i3, 10));
            } else {
                c6548fC.m29364m0();
            }
            c6548fC.m29367p(true);
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C14061yb2(i);
        }
    }

    /* renamed from: h0 */
    public static boolean m4029h0(Context context, int i, boolean z) {
        TypedValue m4026f0 = m4026f0(i, context);
        return (m4026f0 == null || m4026f0.type != 18) ? z : m4026f0.data != 0;
    }

    /* renamed from: i */
    public static final long m4030i(int i) {
        long j = (i << 32) | (0 & 4294967295L);
        int i2 = LF0.f8533F;
        return j;
    }

    /* renamed from: i0 */
    public static Float m4031i0(C11257hN0 c11257hN0, float f) {
        if (c11257hN0 == null) {
            return null;
        }
        int ordinal = c11257hN0.f46239b.ordinal();
        if (ordinal == 0) {
            return Float.valueOf(AbstractC13263th0.m34703X(c11257hN0.m30050a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) / f);
        }
        if (ordinal == 1) {
            return Float.valueOf(c11257hN0.m30050a(1.0f));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: j */
    public static final void m4032j(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (((Number) arrayList.get(i2)).longValue() < j) {
                i++;
            }
        }
        if (i > 0) {
            int i3 = size - i;
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList.set(i4, arrayList.get(i4 + i));
            }
            AbstractC8207tz.m34793O0(i, arrayList);
        }
    }

    /* renamed from: j0 */
    public static TypedValue m4033j0(int i, View view) {
        return m4035k0(view.getContext(), i, view.getClass().getCanonicalName());
    }

    /* renamed from: k */
    public static final boolean m4034k(View view, View view2) {
        if (view2.equals(view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k0 */
    public static TypedValue m4035k0(Context context, int i, String str) {
        TypedValue m4026f0 = m4026f0(i, context);
        if (m4026f0 != null) {
            return m4026f0;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    /* renamed from: l */
    public static final long m4036l(ArrayList arrayList, long j, long j2) {
        Iterator it = arrayList.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        long j3 = -1;
        while (it.hasNext()) {
            Object next = it.next();
            AbstractC10379bz0.m10864p(next, "next(...)");
            long longValue = ((Number) next).longValue();
            if (j <= longValue && longValue < j2) {
                j3 = longValue;
            } else if (longValue >= j2) {
                break;
            }
        }
        return j3;
    }

    /* renamed from: m */
    public static final boolean m4037m(ArrayList arrayList, long j, long j2) {
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            long longValue = ((Number) it.next()).longValue();
            if (j <= longValue && longValue < j2) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n0 */
    public static void m4038n0(DM1 dm1, Activity activity) {
        Boolean bool;
        AbstractC10379bz0.m10865q(dm1, "screen");
        if (activity == null) {
            return;
        }
        DM1 m4005C = m4005C(dm1, CM1.f1820c);
        boolean booleanValue = (m4005C == null || (bool = m4005C.f2603E) == null) ? false : bool.booleanValue();
        Window window = activity.getWindow();
        UiThreadUtil.runOnUiThread(new RunnableC7710n(booleanValue, new Wt2(window, window.getDecorView()), 7));
    }

    /* renamed from: o */
    public static final void m4039o(Z62 z62, Context context, final boolean z, final String str, final long j) {
        if (C13512v92.m35088c(j) || str.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        final Context context2 = context;
        List list = (List) AbstractC13032sC2.f56801e.invoke(context2);
        if (list.isEmpty()) {
            return;
        }
        E31 e31 = z62.f19017a;
        E31 e312 = z62.f19017a;
        C12528p72 c12528p72 = C12528p72.f54596b;
        e31.m1768a(c12528p72);
        int size = list.size();
        int i = 0;
        while (i < size) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            e312.m1768a(new C11873l72(new C12153ms1(i), resolveInfo.loadLabel(packageManager).toString(), 0, new Function1() { // from class: ns1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    AbstractC13032sC2.f56802f.invoke(context2, resolveInfo, Boolean.valueOf(z), str, new C13512v92(j));
                    ((InterfaceC12691q72) obj).close();
                    return Ti2.f14964a;
                }
            }));
            i++;
            context2 = context;
        }
        e312.m1768a(c12528p72);
    }

    /* renamed from: p */
    public static final void m4040p(Resources.Theme theme, View view, TypedValue typedValue) {
        WindowInsetsController windowInsetsController;
        int i = (!theme.resolveAttribute(R.attr.windowLightStatusBar, typedValue, true) || typedValue.data == 0) ? 0 : 8;
        if (theme.resolveAttribute(R.attr.windowLightNavigationBar, typedValue, true) && typedValue.data != 0) {
            i |= 16;
        }
        windowInsetsController = view.getWindowInsetsController();
        AbstractC10379bz0.m10862n(windowInsetsController);
        windowInsetsController.setSystemBarsAppearance(i, 24);
    }

    /* renamed from: p0 */
    public static void m4041p0(DM1 dm1, Activity activity) {
        Boolean bool;
        AbstractC10379bz0.m10865q(dm1, "screen");
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        DM1 m4005C = m4005C(dm1, CM1.f1821d);
        if (!((m4005C == null || (bool = m4005C.f2604F) == null) ? false : bool.booleanValue())) {
            C14213zX1 c14213zX1 = new C14213zX1(window.getDecorView());
            int i = Build.VERSION.SDK_INT;
            (i >= 35 ? new Ut2(window, c14213zX1) : i >= 30 ? new Tt2(window, c14213zX1) : new Rt2(window, c14213zX1)).mo6494o(2);
        } else {
            C14213zX1 c14213zX12 = new C14213zX1(window.getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            Vt2 ut2 = i2 >= 35 ? new Ut2(window, c14213zX12) : i2 >= 30 ? new Tt2(window, c14213zX12) : new Rt2(window, c14213zX12);
            ut2.mo6489i(2);
            ut2.mo6493n();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [a] */
    /* renamed from: q */
    public static Type m4042q(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isArray()) {
                cls = new C1722a(m4042q(cls.getComponentType()));
            }
            return cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C1923b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new C1722a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new C1987c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: r */
    public static final void m4043r(WorkDatabase workDatabase, C8087sD c8087sD, Lu2 lu2) {
        int i;
        AbstractC10379bz0.m10865q(workDatabase, "workDatabase");
        AbstractC10379bz0.m10865q(c8087sD, C5668j.f41191c);
        ArrayList m7487V = Uv2.m7487V(lu2);
        int i2 = 0;
        while (true) {
            if (m7487V.isEmpty()) {
                if (i2 == 0) {
                    return;
                }
                WorkDatabase_Impl workDatabase_Impl = ((C13144sv2) workDatabase.workSpecDao()).f57366a;
                InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
                InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
                C13698wJ1 m35348e = C13698wJ1.m35348e(0, "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)");
                workDatabase_Impl.assertNotSuspendingTransaction();
                Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
                try {
                    int i3 = m34696Q.moveToFirst() ? m34696Q.getInt(0) : 0;
                    m34696Q.close();
                    if (mo31093w != null) {
                        mo31093w.mo31075e();
                    }
                    m35348e.release();
                    int i4 = c8087sD.f56817i;
                    if (i3 + i2 > i4) {
                        throw new IllegalArgumentException(AbstractC0804Lz.m4590g(i2, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.", GD0.m2533o(i4, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", i3, ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: ")));
                    }
                    return;
                } catch (Throwable th) {
                    m34696Q.close();
                    if (mo31093w != null) {
                        mo31093w.mo31075e();
                    }
                    m35348e.release();
                    throw th;
                }
            }
            List list = ((Lu2) AbstractC8539yz.m36250C0(m7487V)).f9019d;
            AbstractC10379bz0.m10864p(list, "current.work");
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i = 0;
            } else {
                Iterator it = list2.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((AbstractC12000lv2) it.next()).f51952b.f55196j.m33189a() && (i = i + 1) < 0) {
                        Uv2.m7521o0();
                        throw null;
                    }
                }
            }
            i2 += i;
        }
    }

    /* renamed from: s */
    public static void m4044s(Type type) {
        AbstractC10075a61.m9203u(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    /* renamed from: s0 */
    public static void m4045s0(DM1 dm1, Activity activity, ReactContext reactContext) {
        String str;
        AbstractC10379bz0.m10865q(dm1, "screen");
        if (activity == null || reactContext == null) {
            return;
        }
        DM1 m4005C = m4005C(dm1, CM1.f1819b);
        if (m4005C == null || (str = m4005C.getStatusBarStyle()) == null) {
            str = "light";
        }
        UiThreadUtil.runOnUiThread(new RunnableC1495WY(activity, str, 2));
    }

    /* renamed from: t */
    public static boolean m4046t(DM1 dm1, CM1 cm1) {
        int ordinal = cm1.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (dm1.f2604F == null) {
                            return false;
                        }
                    } else if (dm1.f2617p == null) {
                        return false;
                    }
                } else if (dm1.f2603E == null) {
                    return false;
                }
            } else if (dm1.getStatusBarStyle() == null) {
                return false;
            }
        } else if (dm1.getScreenOrientation() == null) {
            return false;
        }
        return true;
    }

    /* renamed from: u */
    public static DM1 m4047u(DM1 dm1, CM1 cm1) {
        SM1 fragmentWrapper;
        if (dm1 == null || (fragmentWrapper = dm1.getFragmentWrapper()) == null) {
            return null;
        }
        Iterator it = ((RM1) fragmentWrapper).f13061b.iterator();
        while (it.hasNext()) {
            DM1 topScreen = ((HM1) it.next()).getTopScreen();
            DM1 m4047u = m4047u(topScreen, cm1);
            if (m4047u != null) {
                return m4047u;
            }
            if (topScreen != null && m4046t(topScreen, cm1)) {
                return topScreen;
            }
        }
        return null;
    }

    /* renamed from: w0 */
    public static final boolean m4048w0(InterfaceC8578zZ interfaceC8578zZ) {
        if (interfaceC8578zZ instanceof C0170CZ) {
            return true;
        }
        if (!(interfaceC8578zZ instanceof AbstractC0565IZ)) {
            return false;
        }
        ArrayList arrayList = ((AbstractC0565IZ) interfaceC8578zZ).f6464b;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (m4048w0((InterfaceC8578zZ) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x0 */
    public static MY1 m4049x0(float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new MY1(1.0f, f, obj);
    }

    /* renamed from: y */
    public static final boolean m4050y(C11403iE1 c11403iE1, float f, float f2) {
        float f3 = c11403iE1.f47005a;
        if (f > c11403iE1.f47007c || f3 > f) {
            return false;
        }
        return f2 <= c11403iE1.f47008d && c11403iE1.f47006b <= f2;
    }

    /* renamed from: z0 */
    public static void m4051z0(DM1 dm1, Activity activity, ReactContext reactContext) {
        Integer screenOrientation;
        AbstractC10379bz0.m10865q(dm1, "screen");
        if (f7691t && activity != null) {
            DM1 m4005C = m4005C(dm1, CM1.f1818a);
            activity.setRequestedOrientation((m4005C == null || (screenOrientation = m4005C.getScreenOrientation()) == null) ? -1 : screenOrientation.intValue());
        }
        if (f7692u) {
            m4045s0(dm1, activity, reactContext);
            m4038n0(dm1, activity);
        }
        if (f7693v) {
            m4041p0(dm1, activity);
        }
    }

    /* renamed from: E */
    public abstract int mo4052E();

    /* renamed from: O */
    public abstract Context mo4053O();

    /* renamed from: P */
    public abstract float mo4054P(InterfaceC10781eT1 interfaceC10781eT1);

    /* renamed from: R */
    public boolean mo4055R() {
        return false;
    }

    /* renamed from: V */
    public void mo4056V(int i, CharSequence charSequence) {
    }

    /* renamed from: W */
    public void mo4057W() {
    }

    /* renamed from: X */
    public void mo4058X(C7493jo c7493jo) {
    }

    /* renamed from: Y */
    public abstract void mo4059Y();

    /* renamed from: Z */
    public void mo4060Z() {
    }

    /* renamed from: a0 */
    public abstract boolean mo4061a0(int i, KeyEvent keyEvent);

    /* renamed from: b0 */
    public boolean mo4062b0(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: c0 */
    public boolean mo4063c0() {
        return false;
    }

    @Override // p000.MV1
    /* renamed from: d */
    public float mo4064d(ViewGroup viewGroup, View view) {
        return view.getTranslationY();
    }

    /* renamed from: l0 */
    public abstract void mo4065l0(boolean z);

    /* renamed from: m0 */
    public abstract void mo4066m0(boolean z);

    /* renamed from: n */
    public abstract void mo1938n(InterfaceC7703mt interfaceC7703mt);

    /* renamed from: o0 */
    public abstract void mo4067o0(Drawable drawable);

    /* renamed from: q0 */
    public void mo2281q0(InterfaceC7703mt interfaceC7703mt, Collection collection) {
        AbstractC10379bz0.m10865q(interfaceC7703mt, "member");
        interfaceC7703mt.mo915j0(collection);
    }

    /* renamed from: r0 */
    public abstract void mo4068r0(boolean z);

    /* renamed from: t0 */
    public abstract void mo4069t0(CharSequence charSequence);

    /* renamed from: u0 */
    public abstract void mo4070u0(InterfaceC10781eT1 interfaceC10781eT1, float f);

    /* renamed from: v */
    public boolean mo4071v() {
        return false;
    }

    /* renamed from: v0 */
    public abstract void mo4072v0(CharSequence charSequence);

    /* renamed from: w */
    public abstract boolean mo4073w();

    /* renamed from: x */
    public abstract void mo1939x(InterfaceC7703mt interfaceC7703mt, InterfaceC7703mt interfaceC7703mt2);

    /* renamed from: y0 */
    public AbstractC0939O3 mo4074y0(C10251bA2 c10251bA2) {
        return null;
    }

    /* renamed from: z */
    public abstract void mo4075z(boolean z);
}
