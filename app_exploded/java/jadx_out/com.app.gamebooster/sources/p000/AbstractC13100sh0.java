package p000;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Layout;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;
import com.app.gamebooster.SoftrouterService;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import com.safedk.android.internal.C5651d;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: sh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13100sh0 {

    /* renamed from: a */
    public static final PH1 f57138a = new PH1(new C0546IG(21, 0), new C13855xG1(2));

    /* renamed from: b */
    public static final C12278nf2 f57139b = new C12278nf2(new T72(11), new T72(28));

    /* renamed from: c */
    public static final C12278nf2 f57140c = new C12278nf2(new T72(12), new T72(13));

    /* renamed from: d */
    public static final C12278nf2 f57141d = new C12278nf2(new T72(14), new T72(15));

    /* renamed from: e */
    public static final C12278nf2 f57142e = new C12278nf2(new T72(16), new T72(17));

    /* renamed from: f */
    public static final C12278nf2 f57143f = new C12278nf2(new T72(18), new T72(19));

    /* renamed from: g */
    public static final C12278nf2 f57144g = new C12278nf2(new T72(20), new T72(21));

    /* renamed from: h */
    public static final C12278nf2 f57145h = new C12278nf2(new T72(22), new T72(23));

    /* renamed from: i */
    public static final C12278nf2 f57146i = new C12278nf2(new T72(24), new T72(25));

    /* renamed from: j */
    public static final C12278nf2 f57147j = new C12278nf2(new T72(26), new T72(27));

    /* renamed from: A */
    public static byte[] m34325A(int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(64);
        m34356d0(byteArrayOutputStream, i);
        m34356d0(byteArrayOutputStream, 256);
        m34356d0(byteArrayOutputStream, 1);
        m34356d0(byteArrayOutputStream, 0);
        m34356d0(byteArrayOutputStream, 0);
        m34356d0(byteArrayOutputStream, 0);
        for (String str : "app.net".split("\\.")) {
            byte[] bytes = str.getBytes(StandardCharsets.US_ASCII);
            if (bytes.length == 0 || bytes.length > 63) {
                throw new IllegalArgumentException("Invalid DNS label");
            }
            byteArrayOutputStream.write(bytes.length);
            byteArrayOutputStream.write(bytes, 0, bytes.length);
        }
        byteArrayOutputStream.write(0);
        m34356d0(byteArrayOutputStream, 1);
        m34356d0(byteArrayOutputStream, 1);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: B */
    public static final Integer m34326B(C10950fW1 c10950fW1, AbstractC0340FC abstractC0340FC, int i, int i2) {
        Integer m34326B;
        int[] iArr = c10950fW1.f45014b;
        while (true) {
            if (i >= i2) {
                return null;
            }
            int i3 = iArr[(i * 5) + 3] + i;
            if (c10950fW1.m29460j(i) && c10950fW1.m29459i(i) == 206 && AbstractC10379bz0.m10859k(c10950fW1.m29466p(i, iArr), AbstractC6613gC.f45432e)) {
                Object m29458h = c10950fW1.m29458h(i, 0);
                C13692wG1 c13692wG1 = m29458h instanceof C13692wG1 ? (C13692wG1) m29458h : null;
                Object obj = c13692wG1 != null ? c13692wG1.f59620a : null;
                C2000cC c2000cC = obj instanceof C2000cC ? (C2000cC) obj : null;
                if (c2000cC != null && c2000cC.f22311a.equals(abstractC0340FC)) {
                    return Integer.valueOf(i);
                }
            }
            if (c10950fW1.m29454d(i) && (m34326B = m34326B(c10950fW1, abstractC0340FC, i + 1, i3)) != null) {
                return Integer.valueOf(m34326B.intValue());
            }
            i = i3;
        }
    }

    /* renamed from: C */
    public static final int m34327C(int i) {
        if (i == 0 || i == 1) {
            return 0;
        }
        if (i == 3) {
            return 180;
        }
        if (i != 6) {
            return i != 8 ? 0 : 270;
        }
        return 90;
    }

    /* renamed from: D */
    public static final int m34328D(Cursor cursor, String str) {
        AbstractC10379bz0.m10865q(cursor, "c");
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        return -1;
    }

    /* renamed from: E */
    public static final int m34329E(Cursor cursor, String str) {
        String str2;
        AbstractC10379bz0.m10865q(cursor, "c");
        int m34328D = m34328D(cursor, str);
        if (m34328D >= 0) {
            return m34328D;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            AbstractC10379bz0.m10864p(columnNames, "c.columnNames");
            str2 = AbstractC7626li.m32268F0(columnNames, null, null, null, null, 63);
        } catch (Exception e) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e);
            str2 = "unknown";
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4812s("column '", str, "' does not exist. Available columns: ", str2));
    }

    /* renamed from: F */
    public static final int m34330F(S21 s21, long j, Bn2 bn2) {
        float mo856g = bn2 != null ? bn2.mo856g() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        int i = (int) (4294967295L & j);
        int m6610e = s21.m6610e(Float.intBitsToFloat(i));
        if (Float.intBitsToFloat(i) < s21.m6611f(m6610e) - mo856g || Float.intBitsToFloat(i) > s21.m6607b(m6610e) + mo856g) {
            return -1;
        }
        int i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) < (-mo856g) || Float.intBitsToFloat(i2) > s21.f13600d + mo856g) {
            return -1;
        }
        return m6610e;
    }

    /* renamed from: G */
    public static final int m34331G(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i || lineEnd == i) {
            if (lineStart == i) {
                if (z) {
                    return lineForOffset - 1;
                }
            } else if (!z) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    /* renamed from: H */
    public static final long m34332H(C10768eN0 c10768eN0, C11403iE1 c11403iE1, int i) {
        C12732qP1 c12732qP1 = C10381bz2.f22199k;
        C10901f92 m29106d = c10768eN0.m29106d();
        S21 s21 = m29106d != null ? m29106d.f44681a.f43866b : null;
        YI0 m29105c = c10768eN0.m29105c();
        return (s21 == null || m29105c == null) ? C13512v92.f58875b : s21.m6613h(c11403iE1.m30274i(m29105c.mo8558y(0L)), i, c12732qP1);
    }

    /* renamed from: I */
    public static WritableArray m34333I(boolean z, WritableMap[] writableMapArr) {
        WritableArray createArray = Arguments.createArray();
        AbstractC10379bz0.m10864p(createArray, "createArray(...)");
        for (WritableMap writableMap : writableMapArr) {
            if (writableMap != null) {
                if (z) {
                    writableMap = writableMap.copy();
                }
                createArray.pushMap(writableMap);
            }
        }
        return createArray;
    }

    /* renamed from: J */
    public static boolean m34334J(List list) {
        AbstractC10379bz0.m10865q(list, "latencies");
        if (list.size() < 3) {
            return false;
        }
        List list2 = list;
        double m34788J0 = AbstractC8207tz.m34788J0(list2);
        if (m34788J0 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return false;
        }
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(Math.pow(((Number) it.next()).doubleValue() - m34788J0, 2.0d)));
        }
        return ((Number) AbstractC8207tz.m34804Z0(list)).doubleValue() > (Math.sqrt(AbstractC8207tz.m34788J0(arrayList)) * 3.0d) + m34788J0;
    }

    /* renamed from: K */
    public static boolean m34335K(byte b) {
        return b > -65;
    }

    /* renamed from: L */
    public static final boolean m34336L(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    /* renamed from: M */
    public static final boolean m34337M(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    /* renamed from: N */
    public static final boolean m34338N(int i) {
        int type;
        return (!m34337M(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }

    /* renamed from: O */
    public static final InterfaceC11202h11 m34339O(InterfaceC11202h11 interfaceC11202h11, C1078Q9 c1078q9, C10768eN0 c10768eN0, C12694q82 c12694q82) {
        return interfaceC11202h11.then(new VM0(c1078q9, c10768eN0, c12694q82));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [byte[], java.io.Serializable] */
    /* renamed from: R */
    public static C0473H9 m34340R(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        if (parsableByteArray.limit() < 32) {
            return null;
        }
        parsableByteArray.setPosition(0);
        int bytesLeft = parsableByteArray.bytesLeft();
        int readInt = parsableByteArray.readInt();
        if (readInt != bytesLeft) {
            androidx.media3.common.util.Log.m10132w("PsshAtomUtil", "Advertised atom size (" + readInt + ") does not match buffer size: " + bytesLeft);
            return null;
        }
        int readInt2 = parsableByteArray.readInt();
        if (readInt2 != 1886614376) {
            GD0.m2535q(readInt2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int m7984s = AbstractC1506Wi.m7984s(parsableByteArray.readInt());
        if (m7984s > 1) {
            GD0.m2535q(m7984s, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(parsableByteArray.readLong(), parsableByteArray.readLong());
        if (m7984s == 1) {
            int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            UUID[] uuidArr = new UUID[readUnsignedIntToInt];
            for (int i = 0; i < readUnsignedIntToInt; i++) {
                uuidArr[i] = new UUID(parsableByteArray.readLong(), parsableByteArray.readLong());
            }
        }
        int readUnsignedIntToInt2 = parsableByteArray.readUnsignedIntToInt();
        int bytesLeft2 = parsableByteArray.bytesLeft();
        if (readUnsignedIntToInt2 == bytesLeft2) {
            ?? r2 = new byte[readUnsignedIntToInt2];
            parsableByteArray.readBytes(r2, 0, readUnsignedIntToInt2);
            return new C0473H9(uuid, m7984s, r2, 11);
        }
        androidx.media3.common.util.Log.m10132w("PsshAtomUtil", "Atom data size (" + readUnsignedIntToInt2 + ") does not match the bytes left: " + bytesLeft2);
        return null;
    }

    /* renamed from: S */
    public static byte[] m34341S(UUID uuid, byte[] bArr) {
        C0473H9 m34340R = m34340R(bArr);
        if (m34340R == null) {
            return null;
        }
        UUID uuid2 = (UUID) m34340R.f5504c;
        if (uuid.equals(uuid2)) {
            return (byte[]) m34340R.f5505d;
        }
        androidx.media3.common.util.Log.m10132w("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }

    /* renamed from: T */
    public static int m34342T(byte[] bArr, int i, int[] iArr) {
        m34344V(iArr[0] + 2 <= i);
        int m34352b0 = m34352b0(iArr[0], bArr);
        iArr[0] = iArr[0] + 2;
        return m34352b0;
    }

    /* renamed from: U */
    public static String m34343U(byte[] bArr, int i, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int i2 = iArr[0];
        HashSet hashSet = new HashSet();
        boolean z = false;
        for (int i3 = 0; i3 < 128; i3++) {
            m34344V(i2 < i);
            int i4 = bArr[i2];
            int i5 = i4 & 255;
            int i6 = i4 & 192;
            if (i6 == 192) {
                int i7 = i2 + 1;
                m34344V(i7 < i && hashSet.size() < 16);
                int i8 = ((i4 & 63) << 8) | (bArr[i7] & 255);
                m34344V(i8 < i && hashSet.add(Integer.valueOf(i8)));
                if (!z) {
                    iArr[0] = i2 + 2;
                }
                z = true;
                i2 = i8;
            } else {
                m34344V(i6 == 0);
                int i9 = i2 + 1;
                if (i5 == 0) {
                    if (!z) {
                        iArr[0] = i9;
                    }
                    return sb.toString().toLowerCase(Locale.ROOT);
                }
                m34344V(i5 <= 63 && i9 + i5 <= i && (sb.length() + i5) + 1 <= 255);
                if (sb.length() > 0) {
                    sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                }
                for (int i10 = 0; i10 < i5; i10++) {
                    int i11 = bArr[i9 + i10] & 255;
                    m34344V(i11 >= 33 && i11 <= 126);
                    sb.append((char) i11);
                }
                i2 = i9 + i5;
            }
        }
        throw new C6632gV(0);
    }

    /* renamed from: V */
    public static void m34344V(boolean z) {
        if (!z) {
            throw new C6632gV(0);
        }
    }

    /* renamed from: W */
    public static final void m34345W(RCTEventEmitter rCTEventEmitter, Fc2 fc2) {
        AbstractC10379bz0.m10865q(rCTEventEmitter, "rctEventEmitter");
        Gc2 gc2 = fc2.f4396b;
        R81.m6236m(gc2);
        WritableArray m34333I = m34333I(false, m34377z(fc2));
        MotionEvent motionEvent = fc2.f4395a;
        R81.m6236m(motionEvent);
        WritableArray createArray = Arguments.createArray();
        AbstractC10379bz0.m10864p(createArray, "createArray(...)");
        if (gc2 == Gc2.f5139e || gc2 == Gc2.f5140f) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 0; i < pointerCount; i++) {
                createArray.pushInt(i);
            }
        } else {
            if (gc2 != Gc2.f5137c && gc2 != Gc2.f5138d) {
                throw new RuntimeException("Unknown touch type: " + gc2);
            }
            createArray.pushInt(motionEvent.getActionIndex());
        }
        Gc2.f5136b.getClass();
        rCTEventEmitter.receiveTouches(gc2.f5142a, m34333I, createArray);
    }

    /* renamed from: X */
    public static void m34346X(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) SoftrouterService.class);
        intent.setAction("com.app.gamebooster.STOP");
        context.startService(intent);
    }

    /* renamed from: Y */
    public static final EnumC10549d10 m34347Y(C10645de2 c10645de2, Function1 function1, Object obj, InterfaceC1537XB interfaceC1537XB) {
        EnumC10549d10 enumC10549d10;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29334V(-422486745, c10645de2);
        if (c10645de2.m28851g()) {
            c6548fC.m29337Y(-212166497);
            c6548fC.m29367p(false);
            enumC10549d10 = ((Boolean) function1.invoke(obj)).booleanValue() ? EnumC10549d10.f42980b : ((Boolean) function1.invoke(c10645de2.m28847c())).booleanValue() ? EnumC10549d10.f42981c : EnumC10549d10.f42979a;
        } else {
            c6548fC.m29337Y(-211892364);
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = AbstractC11621je0.m31648I(Boolean.FALSE);
                c6548fC.m29358j0(m29325L);
            }
            V31 v31 = (V31) m29325L;
            if (((Boolean) function1.invoke(c10645de2.m28847c())).booleanValue()) {
                v31.setValue(Boolean.TRUE);
            }
            enumC10549d10 = ((Boolean) function1.invoke(obj)).booleanValue() ? EnumC10549d10.f42980b : ((Boolean) v31.getValue()).booleanValue() ? EnumC10549d10.f42981c : EnumC10549d10.f42979a;
            c6548fC.m29367p(false);
        }
        c6548fC.m29367p(false);
        return enumC10549d10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r3.equals("none") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r3.equals("repeat") == false) goto L33;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.Uv2 m34348Z(java.lang.String r3) {
        /*
            UL1 r0 = p000.UL1.f15346h
            UL1 r1 = p000.UL1.f15348j
            if (r3 == 0) goto L4f
            int r2 = r3.hashCode()
            switch(r2) {
                case -1881872635: goto L43;
                case -1364013995: goto L37;
                case -934531685: goto L2d;
                case 3387192: goto L24;
                case 94852023: goto L1a;
                case 951526612: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L4f
        Le:
            java.lang.String r0 = "contain"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L17
            goto L4f
        L17:
            UL1 r3 = p000.UL1.f15350l
            return r3
        L1a:
            java.lang.String r0 = "cover"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L23
            goto L4f
        L23:
            return r1
        L24:
            java.lang.String r2 = "none"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L36
            goto L4f
        L2d:
            java.lang.String r2 = "repeat"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L36
            goto L4f
        L36:
            return r0
        L37:
            java.lang.String r0 = "center"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L40
            goto L4f
        L40:
            UL1 r3 = p000.UL1.f15349k
            return r3
        L43:
            java.lang.String r0 = "stretch"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
            goto L4f
        L4c:
            UL1 r3 = p000.UL1.f15351m
            return r3
        L4f:
            if (r3 == 0) goto L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid resize mode: '"
            r0.<init>(r2)
            r0.append(r3)
            java.lang.String r3 = "'"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r0, r3)
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13100sh0.m34348Z(java.lang.String):Uv2");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v19, types: [wB] */
    /* renamed from: a */
    public static final void m34349a(C10645de2 c10645de2, Function1 function1, InterfaceC11202h11 interfaceC11202h11, C12342o10 c12342o10, P30 p30, Function2 function2, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C8352wB c8352wB2;
        int i3;
        int i4;
        C10645de2 c10645de22;
        C12342o10 c12342o102;
        C10808ee2 c10808ee2;
        Z81 z81;
        C10808ee2 c10808ee22;
        boolean z;
        boolean z2;
        C12278nf2 c12278nf2;
        Vd2 vd2;
        Vd2 vd22;
        Vd2 vd23;
        Vd2 vd24;
        P30 p302;
        C8352wB c8352wB3;
        C8352wB c8352wB4 = c8352wB;
        C9433Ol1 c9433Ol1 = c10645de2.f43504d;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1912839215);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(c10645de2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29349f(c12342o10) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29349f(p30) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29353h(function2) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i5 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i5 |= c6548fC.m29353h(c8352wB4) ? 8388608 : 4194304;
        }
        int i6 = i5;
        if (!c6548fC.m29327O(i6 & 1, (4793491 & i6) != 4793490)) {
            c6548fC.m29330R();
            c8352wB2 = c8352wB4;
        } else if (((Boolean) function1.invoke(c9433Ol1.getValue())).booleanValue() || ((Boolean) function1.invoke(c10645de2.m28847c())).booleanValue() || c10645de2.m28851g() || c10645de2.m28848d()) {
            c6548fC.m29337Y(-232413539);
            int i7 = i6 & 14;
            int i8 = i7 | 48;
            int i9 = i8 & 14;
            boolean z3 = ((i9 ^ 6) > 4 && c6548fC.m29349f(c10645de2)) || (i8 & 6) == 4;
            Object m29325L = c6548fC.m29325L();
            Z81 z812 = C1472WB.f16785a;
            if (z3 || m29325L == z812) {
                m29325L = c10645de2.m28847c();
                c6548fC.m29358j0(m29325L);
            }
            if (c10645de2.m28851g()) {
                m29325L = c10645de2.m28847c();
            }
            c6548fC.m29337Y(1844425648);
            EnumC10549d10 m34347Y = m34347Y(c10645de2, function1, m29325L, c6548fC);
            c6548fC.m29367p(false);
            Object value = c9433Ol1.getValue();
            c6548fC.m29337Y(1844425648);
            EnumC10549d10 m34347Y2 = m34347Y(c10645de2, function1, value, c6548fC);
            c6548fC.m29367p(false);
            int i10 = i9 | 3072;
            Object obj = AbstractC10971fe2.f45095a;
            int i11 = (i10 & 14) ^ 6;
            boolean z4 = (i11 > 4 && c6548fC.m29349f(c10645de2)) || (i10 & 6) == 4;
            Object m29325L2 = c6548fC.m29325L();
            if (z4 || m29325L2 == z812) {
                i3 = i10;
                i4 = i6;
                m29325L2 = new C10645de2(new C9568Qz0(m34347Y), c10645de2, AbstractC0804Lz.m4595l(c10645de2.f43503c, " > EnterExitTransition", new StringBuilder()));
                c6548fC.m29358j0(m29325L2);
            } else {
                i3 = i10;
                i4 = i6;
            }
            C10645de2 c10645de23 = (C10645de2) m29325L2;
            boolean m29349f = c6548fC.m29349f(c10645de23) | ((i11 > 4 && c6548fC.m29349f(c10645de2)) || (i3 & 6) == 4);
            Object m29325L3 = c6548fC.m29325L();
            if (m29349f || m29325L3 == z812) {
                m29325L3 = new UN1(8, c10645de2, c10645de23);
                c6548fC.m29358j0(m29325L3);
            }
            AbstractC9028Gz0.m2877e(c10645de23, (Function1) m29325L3, c6548fC);
            if (c10645de2.m28851g()) {
                c10645de23.m28854j(m34347Y, m34347Y2);
            } else {
                c10645de23.m28855k(m34347Y2);
                c10645de23.f43511k.setValue(Boolean.FALSE);
            }
            V31 m31653N = AbstractC11621je0.m31653N(function2, c6548fC);
            Object m28847c = c10645de23.m28847c();
            C9433Ol1 c9433Ol12 = c10645de23.f43504d;
            Object invoke = function2.invoke(m28847c, c9433Ol12.getValue());
            boolean m29349f2 = c6548fC.m29349f(c10645de23) | c6548fC.m29349f(m31653N);
            Object m29325L4 = c6548fC.m29325L();
            if (m29349f2 || m29325L4 == z812) {
                m29325L4 = new C0778Lc(c10645de23, m31653N, null);
                c6548fC.m29358j0(m29325L4);
            }
            V31 m31650K = AbstractC11621je0.m31650K(c6548fC, invoke, (Function2) m29325L4);
            Object m28847c2 = c10645de23.m28847c();
            EnumC10549d10 enumC10549d10 = EnumC10549d10.f42981c;
            if (m28847c2 == enumC10549d10 && c9433Ol12.getValue() == enumC10549d10 && ((Boolean) m31650K.getValue()).booleanValue()) {
                c6548fC.m29337Y(-272333293);
                c6548fC.m29367p(false);
                c8352wB3 = c8352wB;
                z2 = false;
            } else {
                c6548fC.m29337Y(-231383533);
                boolean z5 = i7 == 4;
                Object m29325L5 = c6548fC.m29325L();
                if (z5 || m29325L5 == z812) {
                    m29325L5 = new C1175Rc();
                    c6548fC.m29358j0(m29325L5);
                }
                C1175Rc c1175Rc = (C1175Rc) m29325L5;
                C12278nf2 c12278nf22 = AbstractC11527j10.f49708a;
                Object m29325L6 = c6548fC.m29325L();
                if (m29325L6 == z812) {
                    m29325L6 = C1081QC.f12299G;
                    c6548fC.m29358j0(m29325L6);
                }
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) m29325L6;
                boolean m29349f3 = c6548fC.m29349f(c10645de23);
                Object m29325L7 = c6548fC.m29325L();
                if (m29349f3 || m29325L7 == z812) {
                    m29325L7 = AbstractC11621je0.m31648I(c12342o10);
                    c6548fC.m29358j0(m29325L7);
                }
                V31 v31 = (V31) m29325L7;
                if (c10645de23.m28847c() == c9433Ol12.getValue() && c10645de23.m28847c() == EnumC10549d10.f42980b) {
                    if (c10645de23.m28851g()) {
                        v31.setValue(c12342o10);
                    } else {
                        v31.setValue(C12342o10.f53704b);
                    }
                } else if (c9433Ol12.getValue() == EnumC10549d10.f42980b) {
                    v31.setValue(((C12342o10) v31.getValue()).m32892a(c12342o10));
                }
                C12342o10 c12342o103 = (C12342o10) v31.getValue();
                boolean m29349f4 = c6548fC.m29349f(c10645de23);
                Object m29325L8 = c6548fC.m29325L();
                if (m29349f4 || m29325L8 == z812) {
                    m29325L8 = AbstractC11621je0.m31648I(p30);
                    c6548fC.m29358j0(m29325L8);
                }
                V31 v312 = (V31) m29325L8;
                if (c10645de23.m28847c() == c9433Ol12.getValue() && c10645de23.m28847c() == EnumC10549d10.f42980b) {
                    if (c10645de23.m28851g()) {
                        v312.setValue(p30);
                    } else {
                        v312.setValue(P30.f11320b);
                    }
                } else if (c9433Ol12.getValue() != EnumC10549d10.f42980b) {
                    v312.setValue(((P30) v312.getValue()).m5518a(p30));
                }
                P30 p303 = (P30) v312.getValue();
                C10808ee2 c10808ee23 = c12342o103.f53705a;
                C10808ee2 c10808ee24 = p303.f11322a;
                OV1 ov1 = c10808ee23.f44279b;
                C8068rv c8068rv = c10808ee23.f44280c;
                boolean z6 = (ov1 == null && c10808ee24.f44279b == null) ? false : true;
                boolean z7 = (c8068rv == null && c10808ee24.f44280c == null) ? false : true;
                C12278nf2 c12278nf23 = f57145h;
                if (z6) {
                    c6548fC.m29337Y(133792645);
                    Object m29325L9 = c6548fC.m29325L();
                    if (m29325L9 == z812) {
                        m29325L9 = "Built-in slide";
                        c6548fC.m29358j0("Built-in slide");
                    }
                    c10645de22 = c10645de23;
                    c12342o102 = c12342o103;
                    c10808ee22 = c10808ee23;
                    c10808ee2 = c10808ee24;
                    z81 = z812;
                    z = true;
                    z2 = false;
                    Vd2 m29498b = AbstractC10971fe2.m29498b(c10645de22, c12278nf23, (String) m29325L9, c6548fC, 384, 0);
                    c12278nf2 = c12278nf23;
                    c6548fC.m29367p(false);
                    vd2 = m29498b;
                } else {
                    c10645de22 = c10645de23;
                    c12342o102 = c12342o103;
                    c10808ee2 = c10808ee24;
                    z81 = z812;
                    c10808ee22 = c10808ee23;
                    z = true;
                    z2 = false;
                    c12278nf2 = c12278nf23;
                    c6548fC.m29337Y(133898448);
                    c6548fC.m29367p(false);
                    vd2 = null;
                }
                if (z7) {
                    c6548fC.m29337Y(133990239);
                    Object m29325L10 = c6548fC.m29325L();
                    if (m29325L10 == z81) {
                        m29325L10 = "Built-in shrink/expand";
                        c6548fC.m29358j0("Built-in shrink/expand");
                    }
                    Vd2 m29498b2 = AbstractC10971fe2.m29498b(c10645de22, f57146i, (String) m29325L10, c6548fC, 384, 0);
                    c6548fC.m29367p(z2);
                    vd22 = m29498b2;
                } else {
                    c6548fC.m29337Y(134101063);
                    c6548fC.m29367p(z2);
                    vd22 = null;
                }
                if (z7) {
                    c6548fC.m29337Y(134174689);
                    Object m29325L11 = c6548fC.m29325L();
                    if (m29325L11 == z81) {
                        m29325L11 = "Built-in InterruptionHandlingOffset";
                        c6548fC.m29358j0("Built-in InterruptionHandlingOffset");
                    }
                    Vd2 m29498b3 = AbstractC10971fe2.m29498b(c10645de22, c12278nf2, (String) m29325L11, c6548fC, 384, 0);
                    c6548fC.m29367p(z2);
                    vd23 = m29498b3;
                } else {
                    c6548fC.m29337Y(134345095);
                    c6548fC.m29367p(z2);
                    vd23 = null;
                }
                boolean z8 = !z7;
                float[] fArr = C1067Pz.f12088a;
                c6548fC.m29337Y(135150476);
                c6548fC.m29367p(z2);
                if ((c10808ee22.f44278a == null && c10808ee2.f44278a == null) ? z2 ? 1 : 0 : z) {
                    c6548fC.m29337Y(-703879421);
                    Object m29325L12 = c6548fC.m29325L();
                    if (m29325L12 == z81) {
                        m29325L12 = "Built-in alpha";
                        c6548fC.m29358j0("Built-in alpha");
                    }
                    vd24 = AbstractC10971fe2.m29498b(c10645de22, f57139b, (String) m29325L12, c6548fC, 384, 0);
                    c6548fC.m29367p(z2);
                } else {
                    c6548fC.m29337Y(-703709976);
                    c6548fC.m29367p(z2);
                    vd24 = null;
                }
                c6548fC.m29337Y(-703472888);
                c6548fC.m29367p(z2);
                c6548fC.m29337Y(-703222904);
                c6548fC.m29367p(z2);
                Vd2 vd25 = null;
                boolean m29353h = c6548fC.m29353h(vd24) | c6548fC.m29349f(c12342o102) | c6548fC.m29349f(p303) | c6548fC.m29353h(null) | c6548fC.m29349f(c10645de22) | c6548fC.m29353h(null);
                Object m29325L13 = c6548fC.m29325L();
                if (m29353h || m29325L13 == z81) {
                    p302 = p303;
                    m29325L13 = new C10875f10(vd24, vd25, c10645de22, c12342o102, p302, vd25);
                    c6548fC.m29358j0(m29325L13);
                } else {
                    p302 = p303;
                }
                C10875f10 c10875f10 = (C10875f10) m29325L13;
                boolean m29351g = c6548fC.m29351g(z8) | c6548fC.m29349f(interfaceC13254te0);
                Object m29325L14 = c6548fC.m29325L();
                if (m29351g || m29325L14 == z81) {
                    m29325L14 = new C11201h10(z8, interfaceC13254te0, z2 ? 1 : 0);
                    c6548fC.m29358j0(m29325L14);
                }
                C10713e11 c10713e11 = C10713e11.f43760a;
                InterfaceC11202h11 then = Cg2.m1307W(c10713e11, (Function1) m29325L14).then(new C10712e10(c10645de22, vd22, vd23, vd2, c12342o102, p302, interfaceC13254te0, c10875f10)).then(c10713e11);
                c6548fC.m29337Y(-7432681);
                c6548fC.m29367p(z2);
                InterfaceC11202h11 then2 = interfaceC11202h11.then(then.then(c10713e11));
                Object m29325L15 = c6548fC.m29325L();
                if (m29325L15 == z81) {
                    m29325L15 = new C8379wc(c1175Rc);
                    c6548fC.m29358j0(m29325L15);
                }
                C8379wc c8379wc = (C8379wc) m29325L15;
                int hashCode = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l = c6548fC.m29361l();
                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, then2);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc = C1276TB.f14533b;
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, c8379wc, C1276TB.f14537f);
                C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
                C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
                C90.m1070V(c6548fC, C1276TB.f14539h);
                C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
                ?? r7 = c8352wB;
                r7.invoke(c1175Rc, c6548fC, Integer.valueOf((i4 >> 18) & 112));
                c6548fC.m29367p(z);
                c6548fC.m29367p(z2);
                c8352wB3 = r7;
            }
            c6548fC.m29367p(z2);
            c8352wB2 = c8352wB3;
        } else {
            c6548fC.m29337Y(-272333293);
            c6548fC.m29367p(false);
            c8352wB2 = c8352wB4;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0632Jc(c10645de2, function1, interfaceC11202h11, c12342o10, p30, function2, c8352wB2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [RB, qD1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* renamed from: a0 */
    public static final ArrayList m34350a0(C10950fW1 c10950fW1, int i, Integer num) {
        ?? c12708qD1 = new C12708qD1(c10950fW1);
        int m29467q = c10950fW1.m29467q(i);
        C1009P7 m29451a = c10950fW1.m29451a(i);
        while (i >= 0) {
            c12708qD1.m6266d(c10950fW1.m29459i(i), c10950fW1.m29461k(i) ? c10950fW1.m29466p(i, c10950fW1.f45014b) : C1472WB.f16785a, c10950fW1.f45013a.m29794l(i), num);
            if (m29467q >= 0) {
                C1009P7 c1009p7 = m29451a;
                m29451a = c10950fW1.m29451a(m29467q);
                i = m29467q;
                m29467q = c10950fW1.m29467q(m29467q);
                num = c1009p7;
            } else {
                i = m29467q;
                num = m29451a;
            }
        }
        return c12708qD1.f12937a;
    }

    /* renamed from: b */
    public static final void m34351b(boolean z, InterfaceC11202h11 interfaceC11202h11, C12342o10 c12342o10, P30 p30, String str, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC11202h11 interfaceC11202h112;
        String str2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(234057107);
        int i2 = i | (c6548fC.m29351g(z) ? 32 : 16) | 384 | (c6548fC.m29349f(c12342o10) ? 2048 : 1024) | (c6548fC.m29349f(p30) ? 16384 : 8192) | 196608;
        if (c6548fC.m29327O(i2 & 1, (599185 & i2) != 599184)) {
            C10645de2 m29500d = AbstractC10971fe2.m29500d(Boolean.valueOf(z), "AnimatedVisibility", c6548fC, ((i2 >> 3) & 14) | 48);
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = C6734i3.f46816z;
                c6548fC.m29358j0(m29325L);
            }
            C10713e11 c10713e11 = C10713e11.f43760a;
            m34357e(m29500d, (Function1) m29325L, c10713e11, c12342o10, p30, c8352wB, c6548fC, (i2 & 57344) | (i2 & 7168) | 432 | 196608);
            interfaceC11202h112 = c10713e11;
            str2 = "AnimatedVisibility";
        } else {
            c6548fC.m29330R();
            interfaceC11202h112 = interfaceC11202h11;
            str2 = str;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0910Nc(z, interfaceC11202h112, c12342o10, p30, str2, c8352wB, i);
        }
    }

    /* renamed from: b0 */
    public static int m34352b0(int i, byte[] bArr) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x007d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34353c(boolean r16, p000.InterfaceC11202h11 r17, p000.C12342o10 r18, p000.P30 r19, java.lang.String r20, p000.C8352wB r21, p000.InterfaceC1537XB r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13100sh0.m34353c(boolean, h11, o10, P30, java.lang.String, wB, XB, int, int):void");
    }

    /* renamed from: c0 */
    public static final C11403iE1 m34354c0(YI0 yi0) {
        C11403iE1 m34719j = AbstractC13263th0.m34719j(yi0, true);
        long mo8556q = yi0.mo8556q(m34719j.m30269d());
        float f = m34719j.f47007c;
        float f2 = m34719j.f47008d;
        long mo8556q2 = yi0.mo8556q((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L));
        return new C11403iE1(Float.intBitsToFloat((int) (mo8556q >> 32)), Float.intBitsToFloat((int) (mo8556q & 4294967295L)), Float.intBitsToFloat((int) (mo8556q2 >> 32)), Float.intBitsToFloat((int) (mo8556q2 & 4294967295L)));
    }

    /* renamed from: d */
    public static final void m34355d(boolean z, InterfaceC11202h11 interfaceC11202h11, C12342o10 c12342o10, P30 p30, String str, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        InterfaceC11202h11 interfaceC11202h112;
        int i3;
        String str2;
        InterfaceC11202h11 interfaceC11202h113;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1799879339);
        int i4 = (c6548fC.m29351g(z) ? 32 : 16) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 384;
            interfaceC11202h112 = interfaceC11202h11;
        } else {
            interfaceC11202h112 = interfaceC11202h11;
            i3 = i4 | (c6548fC.m29349f(interfaceC11202h112) ? 256 : 128);
        }
        if ((i & 3072) == 0) {
            i3 |= c6548fC.m29349f(c12342o10) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c6548fC.m29349f(p30) ? 16384 : 8192;
        }
        int i6 = i3 | 196608;
        if (c6548fC.m29327O(i6 & 1, (599185 & i6) != 599184)) {
            InterfaceC11202h11 interfaceC11202h114 = i5 != 0 ? C10713e11.f43760a : interfaceC11202h112;
            str2 = "AnimatedVisibility";
            C10645de2 m29500d = AbstractC10971fe2.m29500d(Boolean.valueOf(z), "AnimatedVisibility", c6548fC, ((i6 >> 3) & 14) | 48);
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = C6734i3.f46787A;
                c6548fC.m29358j0(m29325L);
            }
            m34357e(m29500d, (Function1) m29325L, interfaceC11202h114, c12342o10, p30, c8352wB, c6548fC, (i6 & 57344) | (i6 & 896) | 48 | (i6 & 7168) | 196608);
            interfaceC11202h113 = interfaceC11202h114;
        } else {
            c6548fC.m29330R();
            str2 = str;
            interfaceC11202h113 = interfaceC11202h112;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0845Mc(z, interfaceC11202h113, c12342o10, p30, str2, c8352wB, i, i2, 1);
        }
    }

    /* renamed from: d0 */
    public static void m34356d0(ByteArrayOutputStream byteArrayOutputStream, int i) {
        byteArrayOutputStream.write((i >>> 8) & 255);
        byteArrayOutputStream.write(i & 255);
    }

    /* renamed from: e */
    public static final void m34357e(C10645de2 c10645de2, Function1 function1, InterfaceC11202h11 interfaceC11202h11, C12342o10 c12342o10, P30 p30, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C12342o10 c12342o102;
        P30 p302;
        C8352wB c8352wB2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1706321816);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(c10645de2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            c12342o102 = c12342o10;
            i2 |= c6548fC.m29349f(c12342o102) ? 2048 : 1024;
        } else {
            c12342o102 = c12342o10;
        }
        if ((i & 24576) == 0) {
            p302 = p30;
            i2 |= c6548fC.m29349f(p302) ? 16384 : 8192;
        } else {
            p302 = p30;
        }
        if ((i & 196608) == 0) {
            c8352wB2 = c8352wB;
            i2 |= c6548fC.m29353h(c8352wB2) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            c8352wB2 = c8352wB;
        }
        if (c6548fC.m29327O(i2 & 1, (74899 & i2) != 74898)) {
            int i3 = i2 & 112;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (z || m29325L == z81) {
                m29325L = new C0975Oc(function1, c10645de2);
                c6548fC.m29358j0(m29325L);
            }
            InterfaceC11202h11 m1067S = C90.m1067S(interfaceC11202h11, (InterfaceC9040He0) m29325L);
            Object m29325L2 = c6548fC.m29325L();
            if (m29325L2 == z81) {
                m29325L2 = C0039Ab.f328r;
                c6548fC.m29358j0(m29325L2);
            }
            m34349a(c10645de2, function1, m1067S, c12342o102, p302, (Function2) m29325L2, c8352wB2, c6548fC, 196608 | i4 | i3 | (i2 & 7168) | (57344 & i2) | ((i2 << 6) & 29360128));
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1041Pc(c10645de2, function1, interfaceC11202h11, c12342o10, p30, c8352wB, i);
        }
    }

    /* renamed from: f */
    public static final void m34358f(final InterfaceC11202h11 interfaceC11202h11, final float f, final String str, final String str2, final String str3, final String str4, final String str5, final boolean z, final long j, final int i, final String str6, final InterfaceC13254te0 interfaceC13254te0, final InterfaceC13254te0 interfaceC13254te02, final InterfaceC13254te0 interfaceC13254te03, InterfaceC1537XB interfaceC1537XB, final int i2) {
        C6548fC c6548fC;
        N30 n30;
        C0039Ab c0039Ab;
        C1081QC c1081qc;
        C6734i3 c6734i3;
        boolean z2;
        boolean z3;
        C1081QC c1081qc2;
        C1081QC c1081qc3;
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35925G0);
        AbstractC10379bz0.m10865q(str2, "message");
        AbstractC10379bz0.m10865q(str3, "confirmText");
        AbstractC10379bz0.m10865q(str4, "dismissText");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "onDismissRequest");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "onBack");
        AbstractC10379bz0.m10865q(interfaceC13254te03, "onConfirm");
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(38713284);
        int i3 = i2 | (c6548fC2.m29343c(f) ? 32 : 16) | (c6548fC2.m29349f(str) ? 256 : 128) | (c6548fC2.m29349f(str2) ? 2048 : 1024) | (c6548fC2.m29349f(str3) ? 16384 : 8192) | (c6548fC2.m29349f(str4) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6548fC2.m29349f(str5) ? 1048576 : 524288) | (c6548fC2.m29351g(z) ? 8388608 : 4194304) | (c6548fC2.m29347e(j) ? 67108864 : 33554432) | (c6548fC2.m29345d(3) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456);
        int i4 = (c6548fC2.m29345d(i) ? 4 : 2) | (c6548fC2.m29349f(str6) ? 32 : 16) | (c6548fC2.m29353h(interfaceC13254te0) ? 256 : 128) | (c6548fC2.m29353h(interfaceC13254te02) ? 2048 : 1024) | (c6548fC2.m29353h(interfaceC13254te03) ? 16384 : 8192);
        if (c6548fC2.m29327O(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 9363) == 9362) ? false : true)) {
            c6548fC2.m29332T();
            if ((i2 & 1) != 0 && !c6548fC2.m29376y()) {
                c6548fC2.m29330R();
            }
            c6548fC2.m29368q();
            float m29585q = C10987fk0.m29585q(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC2);
            C0250Dn c0250Dn = C14046yV0.f61191b;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, interfaceC11202h11);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc4 = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc4);
            } else {
                c6548fC2.m29364m0();
            }
            C0039Ab c0039Ab2 = C1276TB.f14537f;
            C90.m1074Z(c6548fC2, m10735d, c0039Ab2);
            C0039Ab c0039Ab3 = C1276TB.f14536e;
            C90.m1074Z(c6548fC2, m29361l, c0039Ab3);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab4 = C1276TB.f14538g;
            C90.m1064P(c6548fC2, valueOf, c0039Ab4);
            C6734i3 c6734i32 = C1276TB.f14539h;
            C90.m1070V(c6548fC2, c6734i32);
            C0039Ab c0039Ab5 = C1276TB.f14535d;
            C90.m1074Z(c6548fC2, m34941E, c0039Ab5);
            TA1 ta1 = TA1.f14520b;
            InterfaceC11202h11 m6960o = ta1.m6960o();
            long j2 = AbstractC11370i30.f46818a;
            InterfaceC11202h11 m2901z = AbstractC9028Gz0.m2901z(m6960o, C8604zz.m36408b(0.6f, j2), AbstractC6490eM.f44028d);
            boolean m29343c = c6548fC2.m29343c(m29585q);
            Object m29325L = c6548fC2.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29343c || m29325L == z81) {
                n30 = m10839V;
                m29325L = new C11859l30(m29585q, 0);
                c6548fC2.m29358j0(m29325L);
            } else {
                n30 = m10839V;
            }
            InterfaceC11202h11 m1307W = Cg2.m1307W(m2901z, (Function1) m29325L);
            boolean z4 = !z;
            int i5 = i4 & 896;
            boolean z5 = i5 == 256;
            Object m29325L2 = c6548fC2.m29325L();
            if (z5 || m29325L2 == z81) {
                m29325L2 = new C6730i(interfaceC13254te0, 1);
                c6548fC2.m29358j0(m29325L2);
            }
            AbstractC1977bq.m10732a(AbstractC13019s81.m34117r(m1307W, z4, null, null, (InterfaceC13254te0) m29325L2, 14), c6548fC2, 0);
            if (Build.VERSION.SDK_INT < 31) {
                c6548fC2.m29337Y(103043199);
                InterfaceC11202h11 m6960o2 = ta1.m6960o();
                boolean m29343c2 = c6548fC2.m29343c(m29585q);
                Object m29325L3 = c6548fC2.m29325L();
                if (m29343c2 || m29325L3 == z81) {
                    m29325L3 = new C11859l30(m29585q, 1);
                    c6548fC2.m29358j0(m29325L3);
                }
                c1081qc = c1081qc4;
                c6734i3 = c6734i32;
                c0039Ab = c0039Ab3;
                InterfaceC11202h11 m2900y = AbstractC9028Gz0.m2900y(Cg2.m1307W(m6960o2, (Function1) m29325L3), C1056Pq.m5715d(AbstractC1191Rq.Companion, Uv2.m7484S(new C8604zz(AbstractC14007yB2.m36028e(587202559)), new C8604zz(AbstractC14007yB2.m36028e(138954824)))), null, 6);
                boolean z6 = i5 == 256;
                Object m29325L4 = c6548fC2.m29325L();
                if (z6 || m29325L4 == z81) {
                    m29325L4 = new C6730i(interfaceC13254te0, 2);
                    c6548fC2.m29358j0(m29325L4);
                }
                z2 = z4;
                z3 = false;
                AbstractC1977bq.m10732a(AbstractC13019s81.m34117r(m2900y, z4, null, null, (InterfaceC13254te0) m29325L4, 14), c6548fC2, 0);
            } else {
                c0039Ab = c0039Ab3;
                c1081qc = c1081qc4;
                c6734i3 = c6734i32;
                z2 = z4;
                z3 = false;
                c6548fC2.m29337Y(100578916);
            }
            c6548fC2.m29367p(z3);
            C0250Dn c0250Dn2 = C14046yV0.f61195f;
            InterfaceC11202h11 m9437p = AbstractC1783b.m9437p(ta1.m6959e(c0250Dn2), C5651d.f40912a);
            boolean m29343c3 = c6548fC2.m29343c(m29585q);
            Object m29325L5 = c6548fC2.m29325L();
            if (m29343c3 || m29325L5 == z81) {
                m29325L5 = new C11859l30(m29585q, 2);
                c6548fC2.m29358j0(m29325L5);
            }
            InterfaceC11202h11 m1307W2 = Cg2.m1307W(m9437p, (Function1) m29325L5);
            C1056Pq c1056Pq = AbstractC1191Rq.Companion;
            InterfaceC11202h11 m2900y2 = AbstractC9028Gz0.m2900y(m1307W2, C1056Pq.m5715d(c1056Pq, Uv2.m7484S(new C8604zz(j2), new C8604zz(AbstractC11370i30.f46835r))), AbstractC12840r30.f55921f, 4);
            float f2 = AbstractC13492v30.f58824g;
            InterfaceC11202h11 m2910I = H02.m2910I(m2900y2, f2, f2);
            InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode2 = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC2, m2910I);
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c1081qc2 = c1081qc;
                c6548fC2.m29359k(c1081qc2);
            } else {
                c1081qc2 = c1081qc;
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m10735d2, c0039Ab2);
            C0039Ab c0039Ab6 = c0039Ab;
            C90.m1074Z(c6548fC2, m29361l2, c0039Ab6);
            C6734i3 c6734i33 = c6734i3;
            AbstractC8323vk.m35207r(hashCode2, c6548fC2, c0039Ab4, c6548fC2, c6734i33);
            C90.m1074Z(c6548fC2, m34941E2, c0039Ab5);
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e11, 1.0f);
            C0117Bn c0117Bn = C14046yV0.f61204o;
            V81 v81 = AbstractC0785Lh.f8811a;
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.m4472g(AbstractC13492v30.f58823f), c0117Bn, c6548fC2, 54);
            int hashCode3 = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l3 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(c6548fC2, m9425d);
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc2);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m8779a, c0039Ab2);
            C90.m1074Z(c6548fC2, m29361l3, c0039Ab6);
            AbstractC8323vk.m35207r(hashCode3, c6548fC2, c0039Ab4, c6548fC2, c6734i33);
            C90.m1074Z(c6548fC2, m34941E3, c0039Ab5);
            F92 m2119a = F92.m2119a(n30.f9849d, 0L, j, null, null, 0L, null, 0L, null, null, 16777213);
            long j3 = AbstractC11370i30.f46824g;
            C1081QC c1081qc5 = c1081qc2;
            N30 n302 = n30;
            V82.m7584b(str, AbstractC1783b.m9425d(c10713e11, 1.0f), j3, 0L, null, 0L, null, new J62(3), 0L, 0, false, 0, 0, m2119a, c6548fC2, ((i3 >> 6) & 14) | 432 | (i3 & 1879048192), 0, 65016);
            V82.m7584b(str6 == null ? z ? str5 : str2 : str6, AbstractC1783b.m9425d(c10713e11, 1.0f), j3, 0L, null, 0L, null, new J62(i), 0L, 0, false, 0, 0, F92.m2119a(n302.f9851f, 0L, AbstractC14007yB2.m36001E(14), null, null, 0L, null, 0L, null, null, 16777213), c6548fC2, ((i4 << 27) & 1879048192) | 432, 0, 65016);
            InterfaceC11202h11 m2913L = H02.m2913L(AbstractC1783b.m9425d(c10713e11, 1.0f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(AbstractC13492v30.f58822e), C14046yV0.f61201l, c6548fC2, 54);
            int hashCode4 = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l4 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E4 = AbstractC13426uh0.m34941E(c6548fC2, m2913L);
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c1081qc3 = c1081qc5;
                c6548fC2.m29359k(c1081qc3);
            } else {
                c1081qc3 = c1081qc5;
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m30281a, c0039Ab2);
            C90.m1074Z(c6548fC2, m29361l4, c0039Ab6);
            AbstractC8323vk.m35207r(hashCode4, c6548fC2, c0039Ab4, c6548fC2, c6734i33);
            C90.m1074Z(c6548fC2, m34941E4, c0039Ab5);
            SJ1 sj1 = AbstractC12840r30.f55922g;
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
            }
            float f3 = 48;
            InterfaceC11202h11 m6242s = R81.m6242s(AbstractC1783b.m9426e(new C10762eK0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f3), sj1);
            long j4 = C8604zz.f62150c;
            C13870xO0 m5714c = C1056Pq.m5714c(c1056Pq, Uv2.m7484S(new C8604zz(C8604zz.m36408b(0.1f, j4)), new C8604zz(AbstractC14007yB2.m36028e(95860406))));
            float f4 = AbstractC12840r30.f55918c;
            float f5 = 1;
            InterfaceC11202h11 m34117r = AbstractC13019s81.m34117r(AbstractC1676ZI.m8930i(AbstractC9028Gz0.m2900y(m6242s, m5714c, TJ1.m6991a(f4), 4), f5, C1056Pq.m5714c(c1056Pq, Uv2.m7484S(new C8604zz(C8604zz.m36408b(0.3f, j4)), new C8604zz(AbstractC14007yB2.m36028e(513382809)))), TJ1.m6991a(f4)), z2, null, null, interfaceC13254te02, 14);
            InterfaceC12255nX0 m10735d3 = AbstractC1977bq.m10735d(false, c0250Dn2);
            int hashCode5 = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l5 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E5 = AbstractC13426uh0.m34941E(c6548fC2, m34117r);
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc3);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m10735d3, c0039Ab2);
            C90.m1074Z(c6548fC2, m29361l5, c0039Ab6);
            AbstractC8323vk.m35207r(hashCode5, c6548fC2, c0039Ab4, c6548fC2, c6734i33);
            C90.m1074Z(c6548fC2, m34941E5, c0039Ab5);
            C1081QC c1081qc6 = c1081qc3;
            V82.m7584b(str4, null, j3, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, n302.f9853h, c6548fC2, ((i3 >> 15) & 14) | 384, 0, 65530);
            c6548fC = c6548fC2;
            c6548fC.m29367p(true);
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
            }
            InterfaceC11202h11 m34117r2 = AbstractC13019s81.m34117r(AbstractC1676ZI.m8930i(AbstractC9028Gz0.m2900y(R81.m6242s(AbstractC1783b.m9426e(new C10762eK0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f3), sj1), C1056Pq.m5712a(c1056Pq, Uv2.m7484S(new C8604zz(AbstractC14007yB2.m36029f(4293147966L)), new C8604zz(AbstractC14007yB2.m36029f(4286578749L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14), null, 6), f5, C1056Pq.m5712a(c1056Pq, Uv2.m7484S(new C8604zz(AbstractC14007yB2.m36028e(738183144)), new C8604zz(AbstractC14007yB2.m36028e(1173768369))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14), sj1), z2, null, null, interfaceC13254te03, 14);
            InterfaceC12255nX0 m10735d4 = AbstractC1977bq.m10735d(false, c0250Dn2);
            int hashCode6 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l6 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E6 = AbstractC13426uh0.m34941E(c6548fC, m34117r2);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc6);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d4, c0039Ab2);
            C90.m1074Z(c6548fC, m29361l6, c0039Ab6);
            AbstractC8323vk.m35207r(hashCode6, c6548fC, c0039Ab4, c6548fC, c6734i33);
            C90.m1074Z(c6548fC, m34941E6, c0039Ab5);
            V82.m7584b(z ? str5 : str3, null, j3, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, F92.m2119a(n302.f9849d, 0L, AbstractC14007yB2.m36001E(14), null, null, 0L, null, 0L, null, null, 16777213), c6548fC, 384, 0, 65530);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(f, str, str2, str3, str4, str5, z, j, i, str6, interfaceC13254te0, interfaceC13254te02, interfaceC13254te03, i2) { // from class: m30

                /* renamed from: b */
                public final /* synthetic */ float f52052b;

                /* renamed from: c */
                public final /* synthetic */ String f52053c;

                /* renamed from: d */
                public final /* synthetic */ String f52054d;

                /* renamed from: e */
                public final /* synthetic */ String f52055e;

                /* renamed from: f */
                public final /* synthetic */ String f52056f;

                /* renamed from: g */
                public final /* synthetic */ String f52057g;

                /* renamed from: h */
                public final /* synthetic */ boolean f52058h;

                /* renamed from: i */
                public final /* synthetic */ long f52059i;

                /* renamed from: j */
                public final /* synthetic */ int f52060j;

                /* renamed from: k */
                public final /* synthetic */ String f52061k;

                /* renamed from: l */
                public final /* synthetic */ InterfaceC13254te0 f52062l;

                /* renamed from: m */
                public final /* synthetic */ InterfaceC13254te0 f52063m;

                /* renamed from: n */
                public final /* synthetic */ InterfaceC13254te0 f52064n;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(7);
                    AbstractC13100sh0.m34358f(InterfaceC11202h11.this, this.f52052b, this.f52053c, this.f52054d, this.f52055e, this.f52056f, this.f52057g, this.f52058h, this.f52059i, this.f52060j, this.f52061k, this.f52062l, this.f52063m, this.f52064n, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: g */
    public static final boolean m34359g(C0902NV c0902nv, long j) {
        if (!c0902nv.getNode().isAttached()) {
            return false;
        }
        C8806Cw0 c8806Cw0 = (C8806Cw0) IK1.m3494s0(c0902nv).f20651G.f55489d;
        if (!c8806Cw0.mo8553k()) {
            return false;
        }
        long mo8551W = c8806Cw0.mo8551W(0L);
        float intBitsToFloat = Float.intBitsToFloat((int) (mo8551W >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (mo8551W & 4294967295L));
        long j2 = c0902nv.f10195c;
        float f = ((int) (j2 >> 32)) + intBitsToFloat;
        float f2 = ((int) (j2 & 4294967295L)) + intBitsToFloat2;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (intBitsToFloat > intBitsToFloat3 || intBitsToFloat3 > f) {
            return false;
        }
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return intBitsToFloat2 <= intBitsToFloat4 && intBitsToFloat4 <= f2;
    }

    /* renamed from: h */
    public static final int m34360h(C10768eN0 c10768eN0, long j, Bn2 bn2) {
        long mo8558y;
        int m34330F;
        C10901f92 m29106d = c10768eN0.m29106d();
        if (m29106d != null) {
            S21 s21 = m29106d.f44681a.f43866b;
            YI0 m29105c = c10768eN0.m29105c();
            if (m29105c != null && (m34330F = m34330F(s21, (mo8558y = m29105c.mo8558y(j)), bn2)) != -1) {
                return s21.m6612g(C13089sd1.m34276a(mo8558y, 1, (s21.m6607b(m34330F) + s21.m6611f(m34330F)) / 2.0f));
            }
        }
        return -1;
    }

    /* renamed from: i */
    public static final long m34361i(C10768eN0 c10768eN0, C11403iE1 c11403iE1, C11403iE1 c11403iE12, int i) {
        long m34332H = m34332H(c10768eN0, c11403iE1, i);
        if (C13512v92.m35088c(m34332H)) {
            return C13512v92.f58875b;
        }
        long m34332H2 = m34332H(c10768eN0, c11403iE12, i);
        if (C13512v92.m35088c(m34332H2)) {
            return C13512v92.f58875b;
        }
        int i2 = (int) (m34332H >> 32);
        int i3 = (int) (m34332H2 & 4294967295L);
        return AbstractC10369bv2.m10785g(Math.min(i2, i2), Math.max(i3, i3));
    }

    /* renamed from: j */
    public static final boolean m34362j(C10738e92 c10738e92, int i) {
        S21 s21 = c10738e92.f43866b;
        int m6609d = s21.m6609d(i);
        return i == c10738e92.m29016g(m6609d) || i == s21.m6608c(m6609d, false) ? c10738e92.m29017h(i) != c10738e92.m29010a(i) : c10738e92.m29010a(i) != c10738e92.m29010a(i - 1);
    }

    /* renamed from: k */
    public static final void m34363k(int i, String str) {
        AbstractC10379bz0.m10865q("TabsScreen [" + i + "] emits event: " + str, "message");
    }

    /* renamed from: l */
    public static final long m34364l(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }

    /* renamed from: m */
    public static void m34365m(C9741Ud1 c9741Ud1, XN0 xn0, Function1 function1) {
        AbstractC10379bz0.m10865q(c9741Ud1, "<this>");
        c9741Ud1.m7369a(xn0, new C8293vI(function1, 1));
    }

    /* renamed from: n */
    public static final InterfaceC11202h11 m34366n(InterfaceC11202h11 interfaceC11202h11, float f) {
        return f == 1.0f ? interfaceC11202h11 : Cg2.m1309Y(interfaceC11202h11, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 520187);
    }

    /* renamed from: o */
    public static final void m34367o(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 0 || mode2 == 0) {
            throw new IllegalStateException("A catalyst view must have an explicit width and height given to it. This should normally happen as part of the standard catalyst UI framework.");
        }
    }

    /* renamed from: p */
    public static final Object m34368p(InterfaceC0620JQ interfaceC0620JQ, InterfaceC13254te0 interfaceC13254te0, AbstractC0017AF abstractC0017AF) {
        Object obj;
        AbstractC11715k91 m3493r0;
        Object mo2799i0;
        C7954qN c7954qN;
        if (interfaceC0620JQ.getNode().isAttached()) {
            if (!interfaceC0620JQ.getNode().isAttached()) {
                AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
            }
            AbstractC11039g11 parent$ui = interfaceC0620JQ.getNode().getParent$ui();
            LayoutNode m3494s0 = IK1.m3494s0(interfaceC0620JQ);
            loop0: while (true) {
                obj = null;
                if (m3494s0 == null) {
                    break;
                }
                if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 524288) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 524288) != 0) {
                            AbstractC11039g11 abstractC11039g11 = parent$ui;
                            X31 x31 = null;
                            while (abstractC11039g11 != null) {
                                if (abstractC11039g11 instanceof InterfaceC8262uq) {
                                    obj = abstractC11039g11;
                                    break loop0;
                                }
                                if ((abstractC11039g11.getKindSet$ui() & 524288) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                    int i = 0;
                                    for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                        if ((abstractC11039g112.getKindSet$ui() & 524288) != 0) {
                                            i++;
                                            if (i == 1) {
                                                abstractC11039g11 = abstractC11039g112;
                                            } else {
                                                if (x31 == null) {
                                                    x31 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC11039g11 != null) {
                                                    x31.m8107b(abstractC11039g11);
                                                    abstractC11039g11 = null;
                                                }
                                                x31.m8107b(abstractC11039g112);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC11039g11 = IK1.m3465M(x31);
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                m3494s0 = m3494s0.m9509w();
                parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
            }
            InterfaceC8262uq interfaceC8262uq = (InterfaceC8262uq) obj;
            if (interfaceC8262uq != null && (mo2799i0 = interfaceC8262uq.mo2799i0((m3493r0 = IK1.m3493r0(interfaceC0620JQ)), new C6539f3(4, interfaceC13254te0, m3493r0), abstractC0017AF)) == EnumC1281TG.f14601a) {
                return mo2799i0;
            }
        }
        return Ti2.f14964a;
    }

    /* renamed from: q */
    public static byte[] m34369q(UUID uuid, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (bArr == null || bArr.length == 0) {
            allocate.putInt(0);
        } else {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [RB, qD1] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [P7] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    /* renamed from: r */
    public static final List m34370r(C11602jW1 c11602jW1, Integer num, int i, Integer num2) {
        int i2;
        int m31579s;
        E31 e31;
        if (c11602jW1.f50066w || c11602jW1.m31576p() == 0) {
            return C12994s00.f56619a;
        }
        ?? c12708qD1 = new C12708qD1(c11602jW1);
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = c11602jW1.f50065v;
            if (i2 < 0) {
                i2 = c11602jW1.m31545E(i, c11602jW1.f50045b);
            }
        }
        if (num == 0) {
            int m31554N = c11602jW1.f50052i - c11602jW1.m31554N(c11602jW1.m31578r(i), c11602jW1.f50045b);
            C12515p31 c12515p31 = c11602jW1.f50062s;
            num = Integer.valueOf(m31554N + ((c12515p31 == null || (e31 = (E31) c12515p31.m35548b(i)) == null) ? 0 : e31.f3112b));
        }
        int m31578r = c11602jW1.m31578r(i) * 5;
        int[] iArr = c11602jW1.f50045b;
        if (m31578r < iArr.length) {
            m31579s = c11602jW1.m31579s(i);
        } else {
            int m31545E = i2 >= 0 ? c11602jW1.m31545E(i2, iArr) : i2;
            m31579s = c11602jW1.m31579s(i2);
            int i3 = i2;
            i2 = m31545E;
            i = i3;
        }
        while (i >= 0) {
            c12708qD1.m6266d(m31579s, (c11602jW1.f50045b[(c11602jW1.m31578r(i) * 5) + 1] & C1848C.BUFFER_FLAG_LAST_SAMPLE) != 0 ? c11602jW1.m31580t(i) : C1472WB.f16785a, c11602jW1.m31555O(i), num);
            num = c11602jW1.m31563b(i);
            if (i2 >= 0) {
                int m31545E2 = c11602jW1.m31545E(i2, c11602jW1.f50045b);
                m31579s = c11602jW1.m31579s(i2);
                int i4 = i2;
                i2 = m31545E2;
                i = i4;
            } else {
                i = i2;
            }
        }
        return c12708qD1.f12937a;
    }

    /* renamed from: t */
    public static final void m34371t(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", i2, ", size: "));
        }
    }

    /* renamed from: u */
    public static final void m34372u(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", i2, ", size: "));
        }
    }

    /* renamed from: v */
    public static final void m34373v(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder m2533o = GD0.m2533o(i, "fromIndex: ", i2, ", toIndex: ", ", size: ");
            m2533o.append(i3);
            throw new IndexOutOfBoundsException(m2533o.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(GD0.m2524f(i, "fromIndex: ", i2, " > toIndex: "));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public static int m34374w(int i, byte[] bArr, int i2) {
        int i3;
        int i4;
        if (bArr == null || i < 12 || i > bArr.length || i > 512) {
            return 3;
        }
        int i5 = 0;
        if (m34352b0(0, bArr) != (i2 & 65535)) {
            return 2;
        }
        int m34352b0 = m34352b0(2, bArr);
        if ((32768 & m34352b0) == 0 || (m34352b0 & 512) != 0 || (m34352b0 & 15) != 0) {
            return 3;
        }
        int i6 = 4;
        int m34352b02 = m34352b0(4, bArr);
        char c = 6;
        int m34352b03 = m34352b0(6, bArr);
        int m34352b04 = m34352b0(8, bArr);
        int m34352b05 = m34352b0(10, bArr);
        boolean z = true;
        if (m34352b02 != 1 || m34352b03 == 0 || (i3 = m34352b04 + m34352b03 + m34352b05) > 64) {
            return 3;
        }
        try {
            int[] iArr = {12};
            if ("app.net".toLowerCase(Locale.ROOT).replaceFirst("\\.$", "").equals(m34343U(bArr, i, iArr)) && m34342T(bArr, i, iArr) == 1 && m34342T(bArr, i, iArr) == 1) {
                HashSet hashSet = new HashSet();
                HashMap hashMap = new HashMap();
                int i7 = 0;
                while (i7 < i3) {
                    String m34343U = m34343U(bArr, i, iArr);
                    int i8 = i5;
                    int m34342T = m34342T(bArr, i, iArr);
                    char c2 = c;
                    int m34342T2 = m34342T(bArr, i, iArr);
                    int i9 = i6;
                    m34344V(iArr[i8] + 6 <= i ? z : i8);
                    iArr[i8] = iArr[i8] + 4;
                    int m34342T3 = m34342T(bArr, i, iArr);
                    m34344V(iArr[i8] + m34342T3 <= i ? 1 : i8);
                    int i10 = iArr[i8] + m34342T3;
                    int[] iArr2 = iArr;
                    if (i7 < m34352b03 && m34342T2 == 1 && m34342T == 1) {
                        i4 = i9;
                        if (m34342T3 == i4) {
                            hashSet.add(m34343U);
                        }
                    } else {
                        i4 = i9;
                    }
                    if (i7 < m34352b03 && m34342T2 == 1 && m34342T == 5) {
                        int[] iArr3 = {iArr2[i8]};
                        String m34343U2 = m34343U(bArr, i, iArr3);
                        m34344V(iArr3[i8] == i10 ? 1 : i8);
                        hashMap.put(m34343U, m34343U2);
                    }
                    iArr2[i8] = i10;
                    i7++;
                    c = c2;
                    i6 = i4;
                    i5 = i8;
                    iArr = iArr2;
                    z = true;
                }
                String replaceFirst = "app.net".toLowerCase(Locale.ROOT).replaceFirst("\\.$", "");
                HashSet hashSet2 = new HashSet();
                for (int i11 = i5; i11 <= 16; i11++) {
                    if (!hashSet2.add(replaceFirst)) {
                        return 3;
                    }
                    if (hashSet.contains(replaceFirst)) {
                        return 1;
                    }
                    replaceFirst = (String) hashMap.get(replaceFirst);
                    if (replaceFirst == null) {
                        return 3;
                    }
                }
                return 3;
            }
            return 3;
        } catch (C6632gV unused) {
            return 3;
        }
    }

    /* renamed from: x */
    public static final V31 m34375x(InterfaceC9672Sx0 interfaceC9672Sx0, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            m29325L = AbstractC11621je0.m31648I(Boolean.FALSE);
            c6548fC.m29358j0(m29325L);
        }
        V31 v31 = (V31) m29325L;
        boolean z = (((i & 14) ^ 6) > 4 && c6548fC.m29349f(interfaceC9672Sx0)) || (i & 6) == 4;
        Object m29325L2 = c6548fC.m29325L();
        if (z || m29325L2 == z81) {
            m29325L2 = new C9408Oa0(interfaceC9672Sx0, v31, null);
            c6548fC.m29358j0(m29325L2);
        }
        AbstractC9028Gz0.m2883h(c6548fC, interfaceC9672Sx0, (Function2) m29325L2);
        return v31;
    }

    /* renamed from: y */
    public static InterfaceC10139aZ0 m34376y(Iterable iterable, String str) {
        ZY0 zy0;
        AbstractC10379bz0.m10865q(str, "debugName");
        C13887xW1 c13887xW1 = new C13887xW1();
        Iterator it = iterable.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            zy0 = ZY0.f19402b;
            if (!hasNext) {
                break;
            }
            InterfaceC10139aZ0 interfaceC10139aZ0 = (InterfaceC10139aZ0) it.next();
            if (interfaceC10139aZ0 != zy0) {
                if (interfaceC10139aZ0 instanceof C6725hv) {
                    AbstractC8539yz.m36253y0(c13887xW1, ((C6725hv) interfaceC10139aZ0).f46694c);
                } else {
                    c13887xW1.add(interfaceC10139aZ0);
                }
            }
        }
        int i = c13887xW1.f60421a;
        return i != 0 ? i != 1 ? new C6725hv(str, (InterfaceC10139aZ0[]) c13887xW1.toArray(new InterfaceC10139aZ0[0])) : (InterfaceC10139aZ0) c13887xW1.get(0) : zy0;
    }

    /* renamed from: z */
    public static WritableMap[] m34377z(Fc2 fc2) {
        MotionEvent motionEvent = fc2.f4395a;
        R81.m6236m(motionEvent);
        WritableMap[] writableMapArr = new WritableMap[motionEvent.getPointerCount()];
        float x = motionEvent.getX() - fc2.f4398d;
        float y = motionEvent.getY() - fc2.f4399e;
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            createMap.putDouble("pageX", AbstractC13263th0.m34702W(motionEvent.getX(i)));
            createMap.putDouble("pageY", AbstractC13263th0.m34702W(motionEvent.getY(i)));
            float x2 = motionEvent.getX(i) - x;
            float y2 = motionEvent.getY(i) - y;
            createMap.putDouble("locationX", AbstractC13263th0.m34702W(x2));
            createMap.putDouble("locationY", AbstractC13263th0.m34702W(y2));
            createMap.putInt("targetSurface", fc2.getSurfaceId());
            createMap.putInt("target", fc2.getViewTag());
            createMap.putDouble("timestamp", fc2.getTimestampMs());
            createMap.putDouble("identifier", motionEvent.getPointerId(i));
            writableMapArr[i] = createMap;
        }
        return writableMapArr;
    }

    /* renamed from: P */
    public abstract void mo5668P(int i);

    /* renamed from: Q */
    public abstract void mo5669Q(Typeface typeface);

    /* renamed from: s */
    public void m34378s(int i) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0042Ae(this, i, 11));
    }
}
