package p000;

import android.app.Activity;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Util;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.ReactContext;
import com.google.firebase.messaging.Constants;
import com.ironsource.C5087k6;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.p017a.AbstractC5514g;
import com.safedk.android.utils.C5672n;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: pY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC12586pY0 {

    /* renamed from: a */
    public static final C7894pV f54870a = new C7894pV("RESUME_TOKEN", 2);

    /* renamed from: b */
    public static final V81 f54871b = new V81(21);

    /* renamed from: c */
    public static final String[] f54872c = {"POST", AbstractC5514g.f38588f, "PATCH"};

    /* renamed from: d */
    public static final C14084yj1 f54873d = new C14084yj1(4);

    /* renamed from: e */
    public static final C9701Tk1 f54874e = new C9701Tk1(10);

    /* renamed from: A */
    public static final Object m33258A(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* renamed from: B */
    public static final long m33259B(C9765Up1 c9765Up1, boolean z) {
        long m34281f = C13089sd1.m34281f(c9765Up1.f15746c, c9765Up1.f15750g);
        if (z || !c9765Up1.m7424b()) {
            return m34281f;
        }
        return 0L;
    }

    /* renamed from: C */
    public static C11525j01 m33260C(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i = duplicate.getShort() & 65535;
        if (i > 100) {
            throw new IOException("Cannot read metadata.");
        }
        duplicate.position(duplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            duplicate.position(duplicate.position() + ((int) (j - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j2 = duplicate.getInt() & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = duplicate.getInt();
                long j3 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    duplicate.position((int) (j3 + j));
                    C11525j01 c11525j01 = new C11525j01();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    c11525j01.f4284d = duplicate;
                    c11525j01.f4281a = position;
                    int i6 = position - duplicate.getInt(position);
                    c11525j01.f4282b = i6;
                    c11525j01.f4283c = ((ByteBuffer) c11525j01.f4284d).getShort(i6);
                    return c11525j01;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* renamed from: D */
    public static C11300hf2 m33261D(C11300hf2 c11300hf2, String[] strArr, Map map) {
        int i = 0;
        if (c11300hf2 == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (C11300hf2) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C11300hf2 c11300hf22 = new C11300hf2();
                int length = strArr.length;
                while (i < length) {
                    c11300hf22.m30093a((C11300hf2) map.get(strArr[i]));
                    i++;
                }
                return c11300hf22;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                c11300hf2.m30093a((C11300hf2) map.get(strArr[0]));
                return c11300hf2;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    c11300hf2.m30093a((C11300hf2) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return c11300hf2;
    }

    /* renamed from: E */
    public static final InterfaceC11202h11 m33262E(InterfaceC11202h11 interfaceC11202h11, float f) {
        return f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? interfaceC11202h11 : Cg2.m1309Y(interfaceC11202h11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, null, 524031);
    }

    /* renamed from: F */
    public static final InterfaceC14014yF0 m33263F(C14084yj1 c14084yj1, InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(c14084yj1, "<this>");
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "type");
        InterfaceC14014yF0 m7235H = U51.m7235H(c14084yj1, interfaceC14176zF0, true);
        if (m7235H != null) {
            return m7235H;
        }
        XD0 m7481P = Uv2.m7481P(interfaceC14176zF0);
        AbstractC10379bz0.m10865q(m7481P, "<this>");
        Uv2.m7511j0(m7481P);
        throw null;
    }

    /* renamed from: G */
    public static final InterfaceC14014yF0 m33264G(XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "<this>");
        InterfaceC14014yF0 m10871w = AbstractC10379bz0.m10871w(xd0, new InterfaceC14014yF0[0]);
        return m10871w == null ? (InterfaceC14014yF0) AbstractC9985Yr1.f18854a.get(xd0) : m10871w;
    }

    /* renamed from: H */
    public static final ArrayList m33265H(C14084yj1 c14084yj1, List list, boolean z) {
        AbstractC10379bz0.m10865q(c14084yj1, "<this>");
        AbstractC10379bz0.m10865q(list, "typeArguments");
        if (z) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(m33263F(c14084yj1, (InterfaceC14176zF0) it.next()));
            }
            return arrayList;
        }
        List<InterfaceC14176zF0> list3 = list;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
        for (InterfaceC14176zF0 interfaceC14176zF0 : list3) {
            AbstractC10379bz0.m10865q(interfaceC14176zF0, "type");
            InterfaceC14014yF0 m7235H = U51.m7235H(c14084yj1, interfaceC14176zF0, false);
            if (m7235H == null) {
                return null;
            }
            arrayList2.add(m7235H);
        }
        return arrayList2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: I */
    public static String m33266I(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "Entry";
                }
                return null;
            case 104431:
                if (str.equals(C5626m.f40487w)) {
                    return "Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "Char";
                }
                return null;
            case 3327612:
                if (str.equals(Constants.LONG)) {
                    return "Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "Any";
                }
                return null;
            case 1195259493:
                if (str.equals(C5672n.f41225f)) {
                    return "String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "Companion";
                }
                return null;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m33267J(int r6, java.lang.Object r7, p000.C1533X7 r8, p000.C12432oc0 r9, int r10) {
        /*
            boolean r0 = r7 instanceof android.graphics.Typeface
            if (r0 != 0) goto L5
            return r7
        L5:
            r0 = r6 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L29
            oc0 r0 = r8.f17415b
            boolean r0 = p000.AbstractC10379bz0.m10859k(r0, r9)
            if (r0 != 0) goto L29
            oc0 r0 = p000.C12432oc0.f54094d
            int r3 = r9.compareTo(r0)
            if (r3 < 0) goto L29
            oc0 r3 = r8.f17415b
            int r3 = r3.f54099a
            int r0 = r0.f54099a
            int r0 = p000.AbstractC10379bz0.m10869u(r3, r0)
            if (r0 >= 0) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            r3 = 2
            r6 = r6 & r3
            if (r6 == 0) goto L36
            r8.getClass()
            if (r10 != 0) goto L34
            goto L36
        L34:
            r6 = r2
            goto L37
        L36:
            r6 = r1
        L37:
            if (r6 != 0) goto L3c
            if (r0 != 0) goto L3c
            return r7
        L3c:
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 28
            if (r4 >= r5) goto L5d
            if (r6 == 0) goto L48
            if (r10 != r2) goto L48
            r6 = r2
            goto L49
        L48:
            r6 = r1
        L49:
            if (r6 == 0) goto L4f
            if (r0 == 0) goto L4f
            r1 = 3
            goto L56
        L4f:
            if (r0 == 0) goto L53
            r1 = r2
            goto L56
        L53:
            if (r6 == 0) goto L56
            r1 = r3
        L56:
            android.graphics.Typeface r7 = (android.graphics.Typeface) r7
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r7, r1)
            return r6
        L5d:
            if (r0 == 0) goto L62
            int r9 = r9.f54099a
            goto L66
        L62:
            oc0 r9 = r8.f17415b
            int r9 = r9.f54099a
        L66:
            if (r6 == 0) goto L6c
            if (r10 != r2) goto L6f
            r1 = r2
            goto L6f
        L6c:
            r8.getClass()
        L6f:
            android.graphics.Typeface r7 = (android.graphics.Typeface) r7
            android.graphics.Typeface r6 = p000.AbstractC8953Fo1.m2395d(r7, r9, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC12586pY0.m33267J(int, java.lang.Object, X7, oc0, int):java.lang.Object");
    }

    /* renamed from: K */
    public static final C0621JR m33268K(AbstractC0939O3 abstractC0939O3) {
        AbstractC10379bz0.m10865q(abstractC0939O3, "<this>");
        C0621JR c0621jr = (C0621JR) AbstractC11717kA0.f50674d.get(abstractC0939O3);
        return c0621jr == null ? AbstractC0696KR.m4124f(abstractC0939O3) : c0621jr;
    }

    /* renamed from: L */
    public static void m33269L(Object obj) {
        if (obj instanceof Jv2) {
            throw ((Jv2) obj).f7519a;
        }
    }

    /* renamed from: M */
    public static Bundle m33270M(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(AbstractC12586pY0.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            AbstractC6925S.m30751h("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    /* renamed from: N */
    public static void m33271N(String str, String str2) {
        if (Log.isLoggable(str, 2)) {
            Log.v(str, str2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    /* renamed from: O */
    public static final int m33272O(boolean z, C13699wK0 c13699wK0, int i) {
        return z ? ((C13862xK0) c13699wK0.f59658m.get(i)).f60294p : ((C13862xK0) c13699wK0.f59658m.get(i)).f60295q;
    }

    /* renamed from: a */
    public static final C6495eR m33273a(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        InterfaceC10800ec0 m29491a = AbstractC10963fc0.m29491a(f);
        if (m29491a == null) {
            m29491a = new C13218tO0(f);
        }
        return new C6495eR(f2, f, m29491a);
    }

    /* renamed from: b */
    public static final long m33274b(float f, boolean z, boolean z2) {
        return (((z ? 1L : 0L) | (z2 ? 2L : 0L)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* renamed from: c */
    public static XB0 m33275c(Function1 function1) {
        C13027sB0 c13027sB0 = AbstractC13190tB0.f57600d;
        AbstractC10379bz0.m10865q(c13027sB0, Constants.MessagePayloadKeys.FROM);
        AbstractC10379bz0.m10865q(function1, "builderAction");
        CB0 cb0 = new CB0();
        EB0 eb0 = c13027sB0.f57601a;
        cb0.f1691a = eb0.f3191a;
        cb0.f1692b = eb0.f3195e;
        cb0.f1693c = eb0.f3192b;
        cb0.f1694d = eb0.f3194d;
        String str = eb0.f3196f;
        cb0.f1695e = str;
        cb0.f1696f = eb0.f3197g;
        cb0.f1697g = eb0.f3199i;
        cb0.f1698h = eb0.f3198h;
        cb0.f1699i = eb0.f3193c;
        cb0.f1700j = c13027sB0.f57602b;
        function1.invoke(cb0);
        if (cb0.f1694d) {
            if (!AbstractC10379bz0.m10859k(str, "    ")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (charAt != ' ' && charAt != '\t' && charAt != '\r' && charAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!AbstractC10379bz0.m10859k(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        EB0 eb02 = new EB0(cb0.f1691a, cb0.f1693c, cb0.f1699i, cb0.f1694d, cb0.f1692b, cb0.f1695e, cb0.f1696f, cb0.f1698h, cb0.f1697g);
        C14084yj1 c14084yj1 = cb0.f1700j;
        AbstractC10379bz0.m10865q(c14084yj1, "module");
        return new XB0(eb02, c14084yj1);
    }

    /* renamed from: d */
    public static final boolean m33276d(int i, KeyEvent keyEvent) {
        return ((int) (QF0.m5950D(keyEvent) >> 32)) == i;
    }

    /* renamed from: e */
    public static ArrayList m33277e(byte[] bArr) {
        long j = ((((bArr[11] & 255) << 8) | (bArr[10] & 255)) * C1848C.NANOS_PER_SECOND) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    /* renamed from: f */
    public static final boolean m33278f(C9765Up1 c9765Up1) {
        return (c9765Up1.m7424b() || c9765Up1.f15751h || !c9765Up1.f15747d) ? false : true;
    }

    /* renamed from: g */
    public static final boolean m33279g(C9765Up1 c9765Up1) {
        return !c9765Up1.f15751h && c9765Up1.f15747d;
    }

    /* renamed from: h */
    public static final boolean m33280h(C9765Up1 c9765Up1) {
        return (c9765Up1.m7424b() || !c9765Up1.f15751h || c9765Up1.f15747d) ? false : true;
    }

    /* renamed from: i */
    public static final boolean m33281i(C9765Up1 c9765Up1) {
        return c9765Up1.f15751h && !c9765Up1.f15747d;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: j */
    public static String m33282j(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "kotlin.Double.Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "kotlin.Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "kotlin.Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "kotlin.Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "kotlin.Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "kotlin.collections.Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "kotlin.collections.Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "kotlin.Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "kotlin.Byte.Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "kotlin.CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "kotlin.collections.Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "kotlin.Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "kotlin.Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "kotlin.Char.Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "kotlin.Long.Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "kotlin.collections.Map.Entry";
                }
                return null;
            case 104431:
                if (str.equals(C5626m.f40487w)) {
                    return "kotlin.Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "kotlin.Char";
                }
                return null;
            case 3327612:
                if (str.equals(com.adjust.sdk.Constants.LONG)) {
                    return "kotlin.Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "kotlin.collections.List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "kotlin.Short.Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "kotlin.Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "kotlin.Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "kotlin.Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "kotlin.Enum.Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "kotlin.Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "kotlin.Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "kotlin.Float.Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "kotlin.collections.Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "kotlin.collections.ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "kotlin.String.Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "kotlin.Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "kotlin.Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "kotlin.Any";
                }
                return null;
            case 1195259493:
                if (str.equals(C5672n.f41225f)) {
                    return "kotlin.String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "kotlin.collections.Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "kotlin.Boolean.Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "kotlin.Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "kotlin.Int.Companion";
                }
                return null;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* renamed from: k */
    public static EnumC8288vD m33283k(float f, float f2) {
        return f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? EnumC8288vD.f58901a : f <= 0.9f * f2 ? EnumC8288vD.f58905e : f <= 1.1f * f2 ? EnumC8288vD.f58904d : f <= f2 * 1.4f ? EnumC8288vD.f58903c : EnumC8288vD.f58902b;
    }

    /* renamed from: l */
    public static void m33284l(String str) {
        if (Log.isLoggable("SoLoader", 3)) {
            Log.d("SoLoader", str);
        }
    }

    /* renamed from: m */
    public static final File m33285m(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "<this>");
        AbstractC10379bz0.m10865q(str, C5087k6.c.f35393b);
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(str));
    }

    /* renamed from: n */
    public static final ViewGroup m33286n(ReactContext reactContext) {
        Window window;
        View decorView;
        View rootView;
        AbstractC10379bz0.m10865q(reactContext, "<this>");
        Activity currentActivity = reactContext.getCurrentActivity();
        if (currentActivity == null || (window = currentActivity.getWindow()) == null || (decorView = window.getDecorView()) == null || (rootView = decorView.getRootView()) == null) {
            return null;
        }
        return (ViewGroup) rootView.findViewById(2131361860);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Map] */
    /* renamed from: o */
    public static final String m33287o(InterfaceC9850We0 interfaceC9850We0) {
        C12352o41 c12352o41;
        InterfaceC7703mt m33288p = AbstractC11247hI0.m29992A(interfaceC9850We0) ? m33288p(interfaceC9850We0) : null;
        if (m33288p != null) {
            InterfaceC7703mt m3550k = AbstractC0557IR.m3550k(m33288p);
            if (m3550k instanceof InterfaceC14276zt1) {
                AbstractC11247hI0.m29992A(m3550k);
                InterfaceC7703mt m3541b = AbstractC0557IR.m3541b(AbstractC0557IR.m3550k(m3550k), C0506Hd.f5898n);
                if (m3541b != null && (c12352o41 = (C12352o41) AbstractC0318Er.f3763a.get(AbstractC0557IR.m3546g(m3541b))) != null) {
                    return c12352o41.m32911b();
                }
            } else if (m3550k instanceof AU1) {
                int i = AbstractC0188Cr.f2242l;
                LinkedHashMap linkedHashMap = AbstractC10628dY1.f43438i;
                String m9211y = AbstractC10075a61.m9211y((AU1) m3550k);
                C12352o41 c12352o412 = m9211y == null ? null : (C12352o41) linkedHashMap.get(m9211y);
                if (c12352o412 != null) {
                    return c12352o412.m32911b();
                }
            }
        }
        return null;
    }

    /* renamed from: p */
    public static final InterfaceC7703mt m33288p(InterfaceC7703mt interfaceC7703mt) {
        AbstractC10379bz0.m10865q(interfaceC7703mt, "<this>");
        if (!AbstractC10628dY1.f43439j.contains(interfaceC7703mt.getName()) && !AbstractC0318Er.f3766d.contains(AbstractC0557IR.m3550k(interfaceC7703mt).getName())) {
            return null;
        }
        if ((interfaceC7703mt instanceof InterfaceC14276zt1) || (interfaceC7703mt instanceof InterfaceC13300tt1)) {
            return AbstractC0557IR.m3541b(interfaceC7703mt, OF1.f10755n);
        }
        if (interfaceC7703mt instanceof AU1) {
            return AbstractC0557IR.m3541b(interfaceC7703mt, OF1.f10756o);
        }
        return null;
    }

    /* renamed from: q */
    public static final InterfaceC7703mt m33289q(InterfaceC7703mt interfaceC7703mt) {
        AbstractC10379bz0.m10865q(interfaceC7703mt, "<this>");
        InterfaceC7703mt m33288p = m33288p(interfaceC7703mt);
        if (m33288p != null) {
            return m33288p;
        }
        int i = AbstractC0254Dr.f2963l;
        C12352o41 name = interfaceC7703mt.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        if (AbstractC0254Dr.m1648b(name)) {
            return AbstractC0557IR.m3541b(interfaceC7703mt, OF1.f10757p);
        }
        return null;
    }

    /* renamed from: r */
    public static List m33290r() {
        return (List) D40.f2413b.getValue();
    }

    /* renamed from: s */
    public static long m33291s(byte b, byte b2) {
        int i;
        int i2 = b & 255;
        int i3 = b & 3;
        if (i3 != 0) {
            i = 2;
            if (i3 != 1 && i3 != 2) {
                i = b2 & 63;
            }
        } else {
            i = 1;
        }
        int i4 = i2 >> 3;
        return i * (i4 >= 16 ? UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL << r6 : i4 >= 12 ? 10000 << (i4 & 1) : (i4 & 3) == 3 ? 60000 : 10000 << r6);
    }

    /* renamed from: t */
    public static final int m33292t(ReactContext reactContext) {
        Window window;
        WindowManager.LayoutParams attributes;
        AbstractC10379bz0.m10865q(reactContext, "<this>");
        Activity currentActivity = reactContext.getCurrentActivity();
        if (currentActivity == null || (window = currentActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return 0;
        }
        return attributes.softInputMode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x014d, code lost:
    
        if (r6 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0154, code lost:
    
        return !p000.AbstractC11247hI0.m29992A(r13);
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m33293u(p000.InterfaceC6464dx r13, p000.InterfaceC7703mt r14) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC12586pY0.m33293u(dx, mt):boolean");
    }

    /* renamed from: v */
    public static boolean m33294v(Throwable th) {
        return Util.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    /* renamed from: w */
    public static boolean m33295w(Throwable th) {
        return Util.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }

    /* renamed from: x */
    public static final boolean m33296x(C9765Up1 c9765Up1, long j, long j2) {
        int i = c9765Up1.f15752i == 1 ? 1 : 0;
        long j3 = c9765Up1.f15746c;
        float intBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f = i;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f;
        float f2 = ((int) (j >> 32)) + intBitsToFloat3;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f;
        return (intBitsToFloat > f2) | (intBitsToFloat < (-intBitsToFloat3)) | (intBitsToFloat2 < (-intBitsToFloat4)) | (intBitsToFloat2 > ((int) (j & 4294967295L)) + intBitsToFloat4);
    }

    /* renamed from: y */
    public static final C6732i1 m33297y(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "array");
        return new C6732i1(objArr);
    }

    /* renamed from: z */
    public static final InterfaceC14014yF0 m33298z(XD0 xd0, ArrayList arrayList, InterfaceC13254te0 interfaceC13254te0) {
        InterfaceC14014yF0 c1372Uh;
        InterfaceC14014yF0 ze1;
        AbstractC10379bz0.m10865q(xd0, "<this>");
        JF1 jf1 = IF1.f6249a;
        if (xd0.equals(jf1.mo3768b(Collection.class)) || xd0.equals(jf1.mo3768b(List.class)) || xd0.equals(jf1.mo3768b(List.class)) || xd0.equals(jf1.mo3768b(ArrayList.class))) {
            c1372Uh = new C1372Uh((InterfaceC14014yF0) arrayList.get(0), 0);
        } else if (xd0.equals(jf1.mo3768b(HashSet.class))) {
            c1372Uh = new C1372Uh((InterfaceC14014yF0) arrayList.get(0), 1);
        } else if (xd0.equals(jf1.mo3768b(Set.class)) || xd0.equals(jf1.mo3768b(Set.class)) || xd0.equals(jf1.mo3768b(LinkedHashSet.class))) {
            c1372Uh = new C1372Uh((InterfaceC14014yF0) arrayList.get(0), 2);
        } else if (xd0.equals(jf1.mo3768b(HashMap.class))) {
            c1372Uh = new C8726Bj0((InterfaceC14014yF0) arrayList.get(0), (InterfaceC14014yF0) arrayList.get(1), 0);
        } else if (xd0.equals(jf1.mo3768b(Map.class)) || xd0.equals(jf1.mo3768b(Map.class)) || xd0.equals(jf1.mo3768b(LinkedHashMap.class))) {
            c1372Uh = new C8726Bj0((InterfaceC14014yF0) arrayList.get(0), (InterfaceC14014yF0) arrayList.get(1), 1);
        } else {
            if (xd0.equals(jf1.mo3768b(Map.Entry.class))) {
                InterfaceC14014yF0 interfaceC14014yF0 = (InterfaceC14014yF0) arrayList.get(0);
                InterfaceC14014yF0 interfaceC14014yF02 = (InterfaceC14014yF0) arrayList.get(1);
                AbstractC10379bz0.m10865q(interfaceC14014yF0, "keySerializer");
                AbstractC10379bz0.m10865q(interfaceC14014yF02, "valueSerializer");
                ze1 = new OV0(interfaceC14014yF0, interfaceC14014yF02, 0);
            } else if (xd0.equals(jf1.mo3768b(Pair.class))) {
                InterfaceC14014yF0 interfaceC14014yF03 = (InterfaceC14014yF0) arrayList.get(0);
                InterfaceC14014yF0 interfaceC14014yF04 = (InterfaceC14014yF0) arrayList.get(1);
                AbstractC10379bz0.m10865q(interfaceC14014yF03, "keySerializer");
                AbstractC10379bz0.m10865q(interfaceC14014yF04, "valueSerializer");
                ze1 = new OV0(interfaceC14014yF03, interfaceC14014yF04, 1);
            } else if (xd0.equals(jf1.mo3768b(Ue2.class))) {
                InterfaceC14014yF0 interfaceC14014yF05 = (InterfaceC14014yF0) arrayList.get(0);
                InterfaceC14014yF0 interfaceC14014yF06 = (InterfaceC14014yF0) arrayList.get(1);
                InterfaceC14014yF0 interfaceC14014yF07 = (InterfaceC14014yF0) arrayList.get(2);
                AbstractC10379bz0.m10865q(interfaceC14014yF05, "aSerializer");
                AbstractC10379bz0.m10865q(interfaceC14014yF06, "bSerializer");
                AbstractC10379bz0.m10865q(interfaceC14014yF07, "cSerializer");
                c1372Uh = new Ve2(interfaceC14014yF05, interfaceC14014yF06, interfaceC14014yF07);
            } else if (AbstractC13019s81.m34065H(xd0).isArray()) {
                Object invoke = interfaceC13254te0.invoke();
                AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                InterfaceC14014yF0 interfaceC14014yF08 = (InterfaceC14014yF0) arrayList.get(0);
                AbstractC10379bz0.m10865q(interfaceC14014yF08, "elementSerializer");
                ze1 = new ZE1((XD0) invoke, interfaceC14014yF08);
            } else {
                c1372Uh = null;
            }
            c1372Uh = ze1;
        }
        if (c1372Uh != null) {
            return c1372Uh;
        }
        InterfaceC14014yF0[] interfaceC14014yF0Arr = (InterfaceC14014yF0[]) arrayList.toArray(new InterfaceC14014yF0[0]);
        return AbstractC10379bz0.m10871w(xd0, (InterfaceC14014yF0[]) Arrays.copyOf(interfaceC14014yF0Arr, interfaceC14014yF0Arr.length));
    }
}
