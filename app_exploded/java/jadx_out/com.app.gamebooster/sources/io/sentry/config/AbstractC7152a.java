package io.sentry.config;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Process;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.core.view.ScrollingView;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.AbstractC6855S1;
import io.sentry.AbstractC6879Y1;
import io.sentry.AbstractC7429z2;
import io.sentry.C7167f;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7258o1;
import io.sentry.InterfaceC7262p0;
import io.sentry.InterfaceC7263p1;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.gestures.C6960a;
import io.sentry.android.core.internal.gestures.C6968i;
import io.sentry.android.replay.AbstractC7046F;
import io.sentry.android.replay.AbstractC7080s;
import io.sentry.android.replay.EnumC7091t;
import io.sentry.android.replay.ViewTreeObserverOnPreDrawListenerC7043C;
import io.sentry.android.replay.viewhierarchy.AbstractC7107b;
import io.sentry.android.replay.viewhierarchy.AbstractC7112g;
import io.sentry.android.replay.viewhierarchy.C7110e;
import io.sentry.clientreport.C7146a;
import io.sentry.instrumentation.file.C7204b;
import io.sentry.instrumentation.file.C7206d;
import io.sentry.instrumentation.file.C7207e;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.internal.gestures.C7215b;
import io.sentry.internal.gestures.EnumC7214a;
import io.sentry.protocol.C7274D;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7287f;
import io.sentry.protocol.C7302r;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7395k;
import io.sentry.util.AbstractC7399o;
import io.sentry.util.AbstractC7402r;
import io.sentry.vendor.AbstractC7410a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import java.util.SimpleTimeZone;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import org.apache.commons.p027io.FilenameUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC11715k91;
import p000.AbstractC13814x12;
import p000.AbstractC8323vk;
import p000.C11403iE1;
import p000.InterfaceC9159Jj1;

/* renamed from: io.sentry.config.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC7152a {

    /* renamed from: a */
    public static Boolean f48654a;

    /* renamed from: b */
    public static C7213c f48655b;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: A */
    public static final Window m31015A(View view) {
        Field field;
        AbstractC10379bz0.m10865q(view, "<this>");
        Object obj = AbstractC7046F.f48325a;
        View rootView = view.getRootView();
        AbstractC10379bz0.m10864p(rootView, "getRootView(...)");
        Class cls = (Class) AbstractC7046F.f48325a.getValue();
        if (cls == null || !cls.isInstance(rootView) || (field = (Field) AbstractC7046F.f48326b.getValue()) == null) {
            return null;
        }
        Object obj2 = field.get(rootView);
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type android.view.Window");
        return (Window) obj2;
    }

    /* renamed from: B */
    public static String m31016B(View view) {
        int id = view.getId();
        if (id != -1 && (((-16777216) & id) != 0 || (16777215 & id) == 0)) {
            Resources resources = view.getContext().getResources();
            if (resources == null) {
                return "";
            }
            try {
                return resources.getResourceEntryName(id);
            } catch (Resources.NotFoundException unused) {
            }
        }
        return null;
    }

    /* renamed from: D */
    public static String m31017D(Date date) {
        return m31018E(date.getTime());
    }

    /* renamed from: E */
    public static String m31018E(long j) {
        if (j < -12219292800000L) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(0, "UTC"));
            gregorianCalendar.setTimeInMillis(j);
            StringBuilder sb = new StringBuilder(24);
            m31022J(sb, gregorianCalendar.get(1), 4);
            sb.append('-');
            m31022J(sb, gregorianCalendar.get(2) + 1, 2);
            sb.append('-');
            m31022J(sb, gregorianCalendar.get(5), 2);
            sb.append('T');
            m31022J(sb, gregorianCalendar.get(11), 2);
            sb.append(':');
            m31022J(sb, gregorianCalendar.get(12), 2);
            sb.append(':');
            m31022J(sb, gregorianCalendar.get(13), 2);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            m31022J(sb, gregorianCalendar.get(14), 3);
            sb.append('Z');
            return sb.toString();
        }
        long m31050t = m31050t(j, 86400000L);
        int m31050t2 = (int) (j - (m31050t(j, 86400000L) * 86400000));
        long j2 = m31050t + 719468;
        long m31050t3 = m31050t(j2, 146097L);
        int i = (int) (j2 - (146097 * m31050t3));
        int i2 = (((i / 36524) + (i - (i / 1460))) - (i / 146096)) / 365;
        int i3 = (int) ((m31050t3 * 400) + i2);
        int i4 = i - (((i2 / 4) + (i2 * 365)) - (i2 / 100));
        int i5 = ((i4 * 5) + 2) / 153;
        int i6 = (i4 - (((i5 * 153) + 2) / 5)) + 1;
        int i7 = i5 < 10 ? i5 + 3 : i5 - 9;
        int[] iArr = {i3 + (i7 <= 2 ? 1 : 0), i7, i6};
        int i8 = m31050t2 / Constants.ONE_HOUR;
        int i9 = m31050t2 - (Constants.ONE_HOUR * i8);
        int i10 = i9 / 60000;
        int i11 = i9 - (60000 * i10);
        int i12 = i11 / 1000;
        StringBuilder sb2 = new StringBuilder(24);
        m31022J(sb2, iArr[0], 4);
        sb2.append('-');
        m31022J(sb2, iArr[1], 2);
        sb2.append('-');
        m31022J(sb2, iArr[2], 2);
        sb2.append('T');
        m31022J(sb2, i8, 2);
        sb2.append(':');
        m31022J(sb2, i10, 2);
        sb2.append(':');
        m31022J(sb2, i12, 2);
        sb2.append(FilenameUtils.EXTENSION_SEPARATOR);
        m31022J(sb2, i11 - (i12 * 1000), 3);
        sb2.append('Z');
        return sb2.toString();
    }

    /* renamed from: F */
    public static boolean m31019F(Context context) {
        AbstractC7386b.m31279t(context, "The application context is required.");
        return context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0;
    }

    /* renamed from: G */
    public static final boolean m31020G(EnumC7091t enumC7091t, EnumC7091t enumC7091t2) {
        AbstractC10379bz0.m10865q(enumC7091t, "<this>");
        AbstractC10379bz0.m10865q(enumC7091t2, "newState");
        switch (AbstractC7080s.f48460a[enumC7091t.ordinal()]) {
            case 1:
                return enumC7091t2 == EnumC7091t.STARTED || enumC7091t2 == EnumC7091t.CLOSED;
            case 2:
                return enumC7091t2 == EnumC7091t.PAUSED || enumC7091t2 == EnumC7091t.STOPPED || enumC7091t2 == EnumC7091t.CLOSED;
            case 3:
                return enumC7091t2 == EnumC7091t.PAUSED || enumC7091t2 == EnumC7091t.STOPPED || enumC7091t2 == EnumC7091t.CLOSED;
            case 4:
                return enumC7091t2 == EnumC7091t.RESUMED || enumC7091t2 == EnumC7091t.STOPPED || enumC7091t2 == EnumC7091t.CLOSED;
            case 5:
                return enumC7091t2 == EnumC7091t.STARTED || enumC7091t2 == EnumC7091t.CLOSED;
            case 6:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: I */
    public static boolean m31021I(LayoutNode layoutNode) {
        Boolean bool = f48654a;
        Boolean bool2 = Boolean.FALSE;
        if (AbstractC10379bz0.m10859k(bool, bool2)) {
            return layoutNode.getOuterCoordinator$ui().m31866c1();
        }
        if (AbstractC10379bz0.m10859k(bool, Boolean.TRUE)) {
            Method method = (Method) m31056z().f48806c;
            AbstractC10379bz0.m10862n(method);
            Object invoke = method.invoke(layoutNode, null);
            AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            return ((AbstractC11715k91) invoke).m31866c1();
        }
        if (bool != null) {
            throw new NoWhenBranchMatchedException();
        }
        try {
            boolean m31866c1 = layoutNode.getOuterCoordinator$ui().m31866c1();
            f48654a = bool2;
            return m31866c1;
        } catch (NoSuchMethodError unused) {
            f48654a = Boolean.TRUE;
            Method method2 = (Method) m31056z().f48806c;
            AbstractC10379bz0.m10862n(method2);
            Object invoke2 = method2.invoke(layoutNode, null);
            AbstractC10379bz0.m10863o(invoke2, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            return ((AbstractC11715k91) invoke2).m31866c1();
        }
    }

    /* renamed from: J */
    public static void m31022J(StringBuilder sb, int i, int i2) {
        if (i < 0) {
            sb.append('-');
            m31022J(sb, -i, i2);
            return;
        }
        String num = Integer.toString(i);
        for (int length = i2 - num.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(num);
    }

    /* renamed from: K */
    public static int m31023K(int i, int i2, String str) {
        if (i < 0 || i2 > str.length() || i >= i2) {
            throw new NumberFormatException(str);
        }
        int i3 = 0;
        for (int i4 = i; i4 < i2; i4++) {
            char charAt = str.charAt(i4);
            if (charAt < '0' || charAt > '9') {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i3 = ((i3 * 10) + charAt) - 48;
        }
        return i3;
    }

    /* renamed from: L */
    public static long m31024L(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        int i9;
        int i10;
        int i11;
        int i12;
        char charAt;
        int i13;
        int i14;
        int i15;
        int length = str.length();
        int m31023K = m31023K(0, 4, str);
        int i16 = m31034d(str, 4, '-') ? 5 : 4;
        int i17 = i16 + 2;
        int m31023K2 = m31023K(i16, i17, str);
        if (m31034d(str, i17, '-')) {
            i17 = i16 + 3;
        }
        int i18 = i17 + 2;
        int m31023K3 = m31023K(i17, i18, str);
        boolean z2 = true;
        if (!m31034d(str, i18, 'T')) {
            if (i18 == length) {
                return new GregorianCalendar(m31023K, m31023K2 - 1, m31023K3).getTimeInMillis();
            }
            char charAt2 = str.charAt(i18);
            if (charAt2 != 'Z' && charAt2 != '+' && charAt2 != '-') {
                throw new IllegalArgumentException("Invalid date separator");
            }
            char charAt3 = str.charAt(i18);
            if (charAt3 == 'Z') {
                i13 = i17 + 3;
                i15 = 0;
            } else {
                if (charAt3 != '+' && charAt3 != '-') {
                    throw new IllegalArgumentException("Invalid time zone indicator");
                }
                i3 = charAt3 == '+' ? 1 : -1;
                int i19 = i17 + 5;
                int m31023K4 = m31023K(i17 + 3, i19, str);
                if (m31034d(str, i19, ':')) {
                    i19 = i17 + 6;
                }
                int i20 = i19 + 2;
                if (length >= i20) {
                    i14 = m31023K(i19, i20, str);
                    i13 = i20;
                } else {
                    i13 = i19;
                    i14 = 0;
                }
                if (m31023K4 < 0 || m31023K4 > 23 || i14 < 0 || i14 > 59) {
                    throw new IllegalArgumentException("Invalid time zone");
                }
                i15 = i3 * ((int) ((i14 * 60000) + (m31023K4 * 3600000)));
                z2 = false;
            }
            if (!z2 && i13 != length) {
                throw new IllegalArgumentException("Invalid trailing characters");
            }
            if (m31023K < 1582 || (m31023K == 1582 && (m31023K2 < 10 || (m31023K2 == 10 && m31023K3 < 15)))) {
                return m31048r(m31023K, m31023K2, m31023K3, 0, 0, 0, 0, i15);
            }
            m31030R(m31023K, m31023K2, m31023K3);
            return m31047q(m31023K, m31023K2, m31023K3, 0, 0, 0, 0, i15);
        }
        m31030R(m31023K, m31023K2, m31023K3);
        int i21 = i17 + 5;
        int m31023K5 = m31023K(i17 + 3, i21, str);
        if (m31034d(str, i21, ':')) {
            i21 = i17 + 6;
        }
        int i22 = i21 + 2;
        int m31023K6 = m31023K(i21, i22, str);
        if (m31034d(str, i22, ':')) {
            i22 = i21 + 3;
        }
        if (length <= i22 || (charAt = str.charAt(i22)) == 'Z' || charAt == '+' || charAt == '-') {
            i = 0;
            i2 = 0;
        } else {
            int i23 = i22 + 2;
            i2 = m31023K(i22, i23, str);
            if (i2 > 59 && i2 < 63) {
                i2 = 59;
            }
            if (m31034d(str, i23, FilenameUtils.EXTENSION_SEPARATOR)) {
                int i24 = i22 + 3;
                int i25 = i24;
                while (true) {
                    if (i25 >= str.length()) {
                        i25 = str.length();
                        break;
                    }
                    char charAt4 = str.charAt(i25);
                    if (charAt4 < '0' || charAt4 > '9') {
                        break;
                    }
                    i25++;
                }
                if (i25 == i24) {
                    throw new IllegalArgumentException("Missing millisecond digits");
                }
                int min = Math.min(i25, i22 + 6);
                int m31023K7 = m31023K(i24, min, str);
                int i26 = min - i24;
                if (i26 == 1) {
                    m31023K7 *= 100;
                } else if (i26 == 2) {
                    m31023K7 *= 10;
                }
                i22 = i25;
                i = m31023K7;
            } else {
                i22 = i23;
                i = 0;
            }
        }
        if (m31023K5 < 0 || m31023K5 > 23 || m31023K6 < 0 || m31023K6 > 59 || i2 < 0 || i2 > 59 || i < 0 || i > 999) {
            throw new IllegalArgumentException("Invalid time");
        }
        if (length <= i22) {
            throw new IllegalArgumentException("No time zone indicator");
        }
        char charAt5 = str.charAt(i22);
        if (charAt5 == 'Z') {
            i4 = i22 + 1;
            i6 = m31023K5;
            i7 = i;
            z = true;
            i8 = 0;
        } else {
            if (charAt5 != '+' && charAt5 != '-') {
                throw new IllegalArgumentException("Invalid time zone indicator");
            }
            i3 = charAt5 == '+' ? 1 : -1;
            int i27 = i22 + 3;
            int m31023K8 = m31023K(i22 + 1, i27, str);
            if (m31034d(str, i27, ':')) {
                i27 = i22 + 4;
            }
            i4 = i27 + 2;
            if (length >= i4) {
                i5 = m31023K(i27, i4, str);
            } else {
                i4 = i27;
                i5 = 0;
            }
            if (m31023K8 < 0 || m31023K8 > 23 || i5 < 0 || i5 > 59) {
                throw new IllegalArgumentException("Invalid time zone");
            }
            long j = m31023K8 * 3600000;
            i6 = m31023K5;
            i7 = i;
            i8 = i3 * ((int) ((i5 * 60000) + j));
            z = false;
        }
        if (!z && i4 != length) {
            throw new IllegalArgumentException("Invalid trailing characters");
        }
        if (m31023K < 1582) {
            i9 = i7;
            i10 = m31023K2;
            i11 = m31023K3;
            i12 = i6;
        } else {
            if (m31023K != 1582 || (m31023K2 >= 10 && (m31023K2 != 10 || m31023K3 >= 15))) {
                return m31047q(m31023K, m31023K2, m31023K3, i6, m31023K6, i2, i7, i8);
            }
            i12 = i6;
            i9 = i7;
            i10 = m31023K2;
            i11 = m31023K3;
        }
        return m31048r(m31023K, i10, i11, i12, m31023K6, i2, i9, i8);
    }

    /* renamed from: M */
    public static byte[] m31025M(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr, 0, 1024);
                if (read == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: N */
    public static final void m31026N(View view, ViewTreeObserverOnPreDrawListenerC7043C viewTreeObserverOnPreDrawListenerC7043C) {
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC7043C);
        } catch (IllegalStateException unused) {
        }
    }

    /* renamed from: O */
    public static void m31027O(AbstractC6879Y1 abstractC6879Y1, InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        if (abstractC6879Y1.f47583a != null) {
            interfaceC7263p1.mo30639l("event_id").mo30647u(iLogger, abstractC6879Y1.f47583a);
        }
        interfaceC7263p1.mo30639l("contexts").mo30647u(iLogger, abstractC6879Y1.f47584b);
        if (abstractC6879Y1.f47585c != null) {
            interfaceC7263p1.mo30639l("sdk").mo30647u(iLogger, abstractC6879Y1.f47585c);
        }
        if (abstractC6879Y1.f47586d != null) {
            interfaceC7263p1.mo30639l("request").mo30647u(iLogger, abstractC6879Y1.f47586d);
        }
        AbstractMap abstractMap = abstractC6879Y1.f47587e;
        if (abstractMap != null && !abstractMap.isEmpty()) {
            interfaceC7263p1.mo30639l("tags").mo30647u(iLogger, abstractC6879Y1.f47587e);
        }
        if (abstractC6879Y1.f47588f != null) {
            interfaceC7263p1.mo30639l("release").mo30640n(abstractC6879Y1.f47588f);
        }
        if (abstractC6879Y1.f47589g != null) {
            interfaceC7263p1.mo30639l("environment").mo30640n(abstractC6879Y1.f47589g);
        }
        if (abstractC6879Y1.f47590h != null) {
            interfaceC7263p1.mo30639l("platform").mo30640n(abstractC6879Y1.f47590h);
        }
        if (abstractC6879Y1.f47591i != null) {
            interfaceC7263p1.mo30639l("user").mo30647u(iLogger, abstractC6879Y1.f47591i);
        }
        if (abstractC6879Y1.f47593k != null) {
            interfaceC7263p1.mo30639l("server_name").mo30640n(abstractC6879Y1.f47593k);
        }
        if (abstractC6879Y1.f47594l != null) {
            interfaceC7263p1.mo30639l("dist").mo30640n(abstractC6879Y1.f47594l);
        }
        List list = abstractC6879Y1.f47595m;
        if (list != null && !list.isEmpty()) {
            interfaceC7263p1.mo30639l("breadcrumbs").mo30647u(iLogger, abstractC6879Y1.f47595m);
        }
        if (abstractC6879Y1.f47596n != null) {
            interfaceC7263p1.mo30639l("debug_meta").mo30647u(iLogger, abstractC6879Y1.f47596n);
        }
        AbstractMap abstractMap2 = abstractC6879Y1.f47597o;
        if (abstractMap2 == null || abstractMap2.isEmpty()) {
            return;
        }
        interfaceC7263p1.mo30639l("extra").mo30647u(iLogger, abstractC6879Y1.f47597o);
    }

    /* renamed from: P */
    public static final Rect m31028P(C11403iE1 c11403iE1) {
        return new Rect((int) Math.floor(c11403iE1.f47005a), (int) Math.floor(c11403iE1.f47006b), (int) Math.ceil(c11403iE1.f47007c), (int) Math.ceil(c11403iE1.f47008d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q */
    public static final void m31029Q(View view, AbstractC7112g abstractC7112g, AbstractC7429z2 abstractC7429z2, ILogger iLogger, List list) {
        boolean equalsIgnoreCase;
        LayoutNode root;
        AbstractC10379bz0.m10865q(abstractC7429z2, "options");
        AbstractC10379bz0.m10865q(iLogger, "logger");
        if (view instanceof ViewGroup) {
            Object obj = AbstractC7107b.f48546a;
            int i = 0;
            if (AbstractC13814x12.m35631y0(view.getClass().getName(), "AndroidComposeView", false)) {
                try {
                    InterfaceC9159Jj1 interfaceC9159Jj1 = view instanceof InterfaceC9159Jj1 ? (InterfaceC9159Jj1) view : null;
                    if (interfaceC9159Jj1 != null && (root = interfaceC9159Jj1.getRoot()) != null) {
                        AbstractC7107b.m30951b(root, abstractC7112g, true, abstractC7429z2, iLogger);
                        return;
                    }
                } finally {
                    if (equalsIgnoreCase) {
                    }
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
            int childCount = viewGroup.getChildCount();
            while (i < childCount) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    viewGroup.indexOfChild(childAt);
                    AbstractC7112g m31051u = m31051u(childAt, abstractC7112g, abstractC7429z2);
                    arrayList.add(m31051u);
                    if (list != null && (m31051u instanceof C7110e) && m31051u.f48558e) {
                        list.add(m31051u);
                    }
                    m31029Q(childAt, m31051u, abstractC7429z2, iLogger, list);
                }
                i++;
            }
            abstractC7112g.f48560g = arrayList;
        }
    }

    /* renamed from: R */
    public static void m31030R(int i, int i2, int i3) {
        if (i >= 1 && i2 >= 1 && i2 <= 12 && i3 >= 1) {
            if (i3 <= (i2 != 2 ? (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) ? 30 : 31 : (i % 4 != 0 || (i % 100 == 0 && i % 400 != 0)) ? 28 : 29)) {
                return;
            }
        }
        throw new IllegalArgumentException("Invalid date");
    }

    /* renamed from: a */
    public static final void m31031a(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        AbstractC10379bz0.m10865q(onDrawListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().addOnDrawListener(onDrawListener);
        } catch (IllegalStateException unused) {
        }
    }

    /* renamed from: b */
    public static String m31032b(String str) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(new BigInteger("10".concat(str), 16).toByteArray());
            wrap.get();
            return String.format("%08x-%04x-%04x-%04x-%04x%08x", Integer.valueOf(wrap.order(ByteOrder.LITTLE_ENDIAN).getInt()), Short.valueOf(wrap.getShort()), Short.valueOf(wrap.getShort()), Short.valueOf(wrap.order(ByteOrder.BIG_ENDIAN).getShort()), Short.valueOf(wrap.getShort()), Integer.valueOf(wrap.getInt()));
        } catch (NumberFormatException | BufferUnderflowException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9 A[Catch: all -> 0x009d, TRY_ENTER, TryCatch #1 {all -> 0x009d, blocks: (B:23:0x004c, B:31:0x0099, B:33:0x00a9, B:41:0x00bf, B:42:0x00c2, B:25:0x0073, B:27:0x008f, B:38:0x009f), top: B:22:0x004c, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd A[RETURN] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap m31033c(android.app.Activity r9, io.sentry.ILogger r10, io.sentry.android.core.C6926T r11) {
        /*
            boolean r0 = r9.isFinishing()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto Ld5
            boolean r0 = r9.isDestroyed()
            if (r0 != 0) goto Ld5
            android.view.Window r9 = r9.getWindow()
            if (r9 != 0) goto L1e
            io.sentry.t2 r9 = io.sentry.EnumC7361t2.DEBUG
            java.lang.String r11 = "Activity window is null, not taking screenshot."
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.mo30505i(r9, r11, r0)
            return r1
        L1e:
            android.view.View r0 = r9.peekDecorView()
            if (r0 != 0) goto L2e
            io.sentry.t2 r9 = io.sentry.EnumC7361t2.DEBUG
            java.lang.String r11 = "DecorView is null, not taking screenshot."
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.mo30505i(r9, r11, r0)
            return r1
        L2e:
            android.view.View r0 = r0.getRootView()
            if (r0 != 0) goto L3e
            io.sentry.t2 r9 = io.sentry.EnumC7361t2.DEBUG
            java.lang.String r11 = "Root view is null, not taking screenshot."
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.mo30505i(r9, r11, r0)
            return r1
        L3e:
            int r3 = r0.getWidth()
            if (r3 <= 0) goto Lcb
            int r3 = r0.getHeight()
            if (r3 > 0) goto L4c
            goto Lcb
        L4c:
            int r3 = r0.getWidth()     // Catch: java.lang.Throwable -> L9d
            int r0 = r0.getHeight()     // Catch: java.lang.Throwable -> L9d
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> L9d
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r3, r0, r4)     // Catch: java.lang.Throwable -> L9d
            java.util.concurrent.CountDownLatch r3 = new java.util.concurrent.CountDownLatch     // Catch: java.lang.Throwable -> L9d
            r4 = 1
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L9d
            r11.getClass()     // Catch: java.lang.Throwable -> L9d
            android.os.HandlerThread r11 = new android.os.HandlerThread     // Catch: java.lang.Throwable -> L9d
            java.lang.String r5 = "SentryScreenshot"
            r11.<init>(r5)     // Catch: java.lang.Throwable -> L9d
            r11.start()     // Catch: java.lang.Throwable -> L9d
            java.util.concurrent.atomic.AtomicInteger r5 = new java.util.concurrent.atomic.AtomicInteger     // Catch: java.lang.Throwable -> L9d
            r6 = -1
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L9d
            android.os.Handler r6 = new android.os.Handler     // Catch: java.lang.Throwable -> L97
            android.os.Looper r7 = r11.getLooper()     // Catch: java.lang.Throwable -> L97
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L97
            io.sentry.android.core.internal.util.j r7 = new io.sentry.android.core.internal.util.j     // Catch: java.lang.Throwable -> L97
            r8 = 0
            r7.<init>(r8, r5, r3)     // Catch: java.lang.Throwable -> L97
            android.view.PixelCopy.request(r9, r0, r7, r6)     // Catch: java.lang.Throwable -> L97
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L97
            r6 = 1000(0x3e8, double:4.94E-321)
            boolean r9 = r3.await(r6, r9)     // Catch: java.lang.Throwable -> L97
            if (r9 == 0) goto L99
            int r9 = r5.get()     // Catch: java.lang.Throwable -> L97
            if (r9 != 0) goto L99
            r2 = r4
            goto L99
        L97:
            r9 = move-exception
            goto L9f
        L99:
            r11.quit()     // Catch: java.lang.Throwable -> L9d
            goto La7
        L9d:
            r9 = move-exception
            goto Lc3
        L9f:
            io.sentry.t2 r3 = io.sentry.EnumC7361t2.ERROR     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r4 = "Taking screenshot using PixelCopy failed."
            r10.mo30504f(r3, r4, r9)     // Catch: java.lang.Throwable -> Lbe
            goto L99
        La7:
            if (r2 != 0) goto Lbd
            io.sentry.t2 r9 = io.sentry.EnumC7361t2.WARNING     // Catch: java.lang.Throwable -> L9d
            java.lang.String r11 = "PixelCopy failed for screenshot capture (result=%d)."
            int r0 = r5.get()     // Catch: java.lang.Throwable -> L9d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L9d
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L9d
            r10.mo30505i(r9, r11, r0)     // Catch: java.lang.Throwable -> L9d
            return r1
        Lbd:
            return r0
        Lbe:
            r9 = move-exception
            r11.quit()     // Catch: java.lang.Throwable -> L9d
            throw r9     // Catch: java.lang.Throwable -> L9d
        Lc3:
            io.sentry.t2 r11 = io.sentry.EnumC7361t2.ERROR
            java.lang.String r0 = "Taking screenshot failed."
            r10.mo30504f(r11, r0, r9)
            return r1
        Lcb:
            io.sentry.t2 r9 = io.sentry.EnumC7361t2.DEBUG
            java.lang.String r11 = "View's width and height is zeroed, not taking screenshot."
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.mo30505i(r9, r11, r0)
            return r1
        Ld5:
            io.sentry.t2 r9 = io.sentry.EnumC7361t2.DEBUG
            java.lang.String r11 = "Activity isn't valid, not taking screenshot."
            java.lang.Object[] r0 = new java.lang.Object[r2]
            r10.mo30505i(r9, r11, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.config.AbstractC7152a.m31033c(android.app.Activity, io.sentry.ILogger, io.sentry.android.core.T):android.graphics.Bitmap");
    }

    /* renamed from: d */
    public static boolean m31034d(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    /* renamed from: e */
    public static final void m31035e(Canvas canvas, Paint paint, Rect rect, RectF rectF, Bitmap bitmap, int i, int i2, int i3, int i4, float f, float f2) {
        AbstractC10379bz0.m10865q(canvas, "destCanvas");
        AbstractC10379bz0.m10865q(paint, "destPaint");
        AbstractC10379bz0.m10865q(rect, "tmpSrc");
        AbstractC10379bz0.m10865q(rectF, "tmpDst");
        AbstractC10379bz0.m10865q(bitmap, "sourceBitmap");
        float f3 = (i - i3) * f;
        float f4 = (i2 - i4) * f2;
        rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        rectF.set(f3, f4, (bitmap.getWidth() * f) + f3, (bitmap.getHeight() * f2) + f4);
        canvas.drawBitmap(bitmap, rect, rectF, paint);
    }

    /* renamed from: f */
    public static byte[] m31036f(Bitmap bitmap, ILogger iLogger) {
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    bitmap.recycle();
                    if (byteArrayOutputStream.size() <= 0) {
                        iLogger.mo30505i(EnumC7361t2.DEBUG, "Screenshot is 0 bytes, not attaching the image.", new Object[0]);
                        byteArrayOutputStream.close();
                        return null;
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } catch (Throwable th) {
                iLogger.mo30504f(EnumC7361t2.ERROR, "Compressing bitmap failed.", th);
            }
        }
        return null;
    }

    /* renamed from: g */
    public static FileInputStream m31037g(FileInputStream fileInputStream, File file) {
        return AbstractC6855S1.m30601d().mo30560j().isTracingEnabled() ? new C7206d(C7206d.m31135c(fileInputStream, file)) : fileInputStream;
    }

    /* renamed from: h */
    public static FileInputStream m31038h(FileInputStream fileInputStream, FileDescriptor fileDescriptor) {
        if (!AbstractC6855S1.m30601d().mo30560j().isTracingEnabled()) {
            return fileInputStream;
        }
        InterfaceC7262p0 mo30562l = AbstractC7395k.f49425a ? AbstractC6855S1.m30601d().mo30562l() : AbstractC6855S1.m30601d().mo30553c();
        return new C7206d(new C7204b(null, mo30562l != null ? mo30562l.mo31079i("file.read") : null, fileInputStream, AbstractC6855S1.m30601d().mo30560j()), fileDescriptor);
    }

    /* renamed from: i */
    public static FileInputStream m31039i(FileInputStream fileInputStream, String str) {
        if (AbstractC6855S1.m30601d().mo30560j().isTracingEnabled()) {
            return new C7206d(C7206d.m31135c(fileInputStream, str != null ? new File(str) : null));
        }
        return fileInputStream;
    }

    /* renamed from: j */
    public static FileOutputStream m31040j(File file, FileOutputStream fileOutputStream, boolean z) {
        return AbstractC6855S1.m30601d().mo30560j().isTracingEnabled() ? new C7207e(C7207e.m31136c(file, fileOutputStream, z)) : fileOutputStream;
    }

    /* renamed from: k */
    public static FileOutputStream m31041k(FileOutputStream fileOutputStream, File file) {
        return AbstractC6855S1.m30601d().mo30560j().isTracingEnabled() ? new C7207e(C7207e.m31136c(file, fileOutputStream, false)) : fileOutputStream;
    }

    /* renamed from: l */
    public static FileOutputStream m31042l(FileOutputStream fileOutputStream, String str, boolean z) {
        if (AbstractC6855S1.m30601d().mo30560j().isTracingEnabled()) {
            return new C7207e(C7207e.m31136c(str != null ? new File(str) : null, fileOutputStream, z));
        }
        return fileOutputStream;
    }

    /* renamed from: m */
    public static boolean m31043m(AbstractC6879Y1 abstractC6879Y1, String str, InterfaceC7258o1 interfaceC7258o1, ILogger iLogger) {
        int i;
        int i2;
        int i3;
        i = 8;
        i2 = 2;
        i3 = 0;
        switch (str) {
            case "debug_meta":
                abstractC6879Y1.f47596n = (C7287f) interfaceC7258o1.mo30527B(iLogger, new C7146a(i));
                return true;
            case "server_name":
                abstractC6879Y1.f47593k = interfaceC7258o1.mo30530O();
                return true;
            case "contexts":
                abstractC6879Y1.f47584b.mo31168m(C7146a.m31001c(interfaceC7258o1, iLogger));
                return true;
            case "environment":
                abstractC6879Y1.f47589g = interfaceC7258o1.mo30530O();
                return true;
            case "breadcrumbs":
                abstractC6879Y1.f47595m = interfaceC7258o1.mo30536f0(iLogger, new C7167f(i3));
                return true;
            case "sdk":
                abstractC6879Y1.f47585c = (C7305u) interfaceC7258o1.mo30527B(iLogger, new C7146a(21));
                return true;
            case "dist":
                abstractC6879Y1.f47594l = interfaceC7258o1.mo30530O();
                return true;
            case "tags":
                abstractC6879Y1.f47587e = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                return true;
            case "user":
                abstractC6879Y1.f47591i = (C7279I) interfaceC7258o1.mo30527B(iLogger, new C7274D(i2));
                return true;
            case "extra":
                abstractC6879Y1.f47597o = AbstractC7386b.m31276q((Map) interfaceC7258o1.mo30534c0());
                return true;
            case "event_id":
                abstractC6879Y1.f47583a = (C7307w) interfaceC7258o1.mo30527B(iLogger, new C7146a(23));
                return true;
            case "release":
                abstractC6879Y1.f47588f = interfaceC7258o1.mo30530O();
                return true;
            case "request":
                abstractC6879Y1.f47586d = (C7302r) interfaceC7258o1.mo30527B(iLogger, new C7146a(19));
                return true;
            case "platform":
                abstractC6879Y1.f47590h = interfaceC7258o1.mo30530O();
                return true;
            default:
                return false;
        }
    }

    /* renamed from: n */
    public static BigDecimal m31044n(double d) {
        return BigDecimal.valueOf(d).setScale(6, RoundingMode.DOWN);
    }

    /* renamed from: o */
    public static byte[] m31045o(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = AbstractC7410a.f49452d;
        int i = (length / 3) * 4;
        int i2 = length % 3;
        if (i2 == 1) {
            i += 2;
        } else if (i2 == 2) {
            i += 3;
        }
        byte[] bArr3 = new byte[i];
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int i6 = i3 + 3;
            if (i6 > length) {
                break;
            }
            int i7 = (bArr[i3 + 2] & 255) | ((bArr[i3] & 255) << 16) | ((bArr[i3 + 1] & 255) << 8);
            bArr3[i4] = bArr2[(i7 >> 18) & 63];
            bArr3[i4 + 1] = bArr2[(i7 >> 12) & 63];
            bArr3[i4 + 2] = bArr2[(i7 >> 6) & 63];
            bArr3[i4 + 3] = bArr2[i7 & 63];
            int i8 = i4 + 4;
            i5--;
            if (i5 == 0) {
                i4 += 5;
                bArr3[i8] = 10;
                i5 = 19;
            } else {
                i4 = i8;
            }
            i3 = i6;
        }
        if (i3 == length - 1) {
            int i9 = (bArr[i3] & 255) << 4;
            bArr3[i4] = bArr2[(i9 >> 6) & 63];
            bArr3[i4 + 1] = bArr2[i9 & 63];
            return bArr3;
        }
        if (i3 == length - 2) {
            int i10 = ((bArr[i3 + 1] & 255) << 2) | ((bArr[i3] & 255) << 10);
            bArr3[i4] = bArr2[(i10 >> 12) & 63];
            bArr3[i4 + 1] = bArr2[(i10 >> 6) & 63];
            bArr3[i4 + 2] = bArr2[i10 & 63];
        }
        return bArr3;
    }

    /* renamed from: p */
    public static String m31046p(byte[] bArr) {
        try {
            return new String(m31045o(bArr), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: q */
    public static long m31047q(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        long j = i - (i2 <= 2 ? 1 : 0);
        long m31050t = m31050t(j, 400L);
        int i9 = (int) (j - (400 * m31050t));
        return (((i6 * 1000) + ((i5 * 60000) + ((i4 * 3600000) + ((((m31050t * 146097) + ((((i9 / 4) + (i9 * 365)) - (i9 / 100)) + ((((((i2 + (i2 > 2 ? -3 : 9)) * 153) + 2) / 5) + i3) - 1))) - 719468) * 86400000)))) + i7) - i8;
    }

    /* renamed from: r */
    public static long m31048r(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(i8, "GMT"));
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, i3);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, i7);
        return gregorianCalendar.getTimeInMillis();
    }

    /* renamed from: s */
    public static C7215b m31049s(SentryAndroidOptions sentryAndroidOptions, View view, float f, float f2, EnumC7214a enumC7214a) {
        String m31016B;
        C7215b c7215b;
        List<C6960a> gestureTargetLocators = sentryAndroidOptions.getGestureTargetLocators();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new C6968i(view, f, f2));
        C7215b c7215b2 = null;
        while (!arrayDeque.isEmpty()) {
            C6968i c6968i = (C6968i) arrayDeque.poll();
            View view2 = c6968i.f48008a;
            float f3 = c6968i.f48010c;
            float f4 = c6968i.f48009b;
            int width = view2.getWidth();
            int height = view2.getHeight();
            if (f4 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f4 <= width && f3 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f3 <= height) {
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int scrollX = viewGroup.getScrollX();
                    int scrollY = viewGroup.getScrollY();
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt != null) {
                            float left = (scrollX + f4) - childAt.getLeft();
                            float top = (scrollY + f3) - childAt.getTop();
                            Matrix matrix = childAt.getMatrix();
                            if (matrix != null && !matrix.isIdentity()) {
                                Matrix matrix2 = new Matrix();
                                if (matrix.invert(matrix2)) {
                                    float[] fArr = {left, top};
                                    matrix2.mapPoints(fArr);
                                    left = fArr[0];
                                    top = fArr[1];
                                }
                            }
                            arrayDeque.add(new C6968i(childAt, left, top));
                        }
                    }
                }
                for (int i2 = 0; i2 < gestureTargetLocators.size(); i2++) {
                    C6960a c6960a = gestureTargetLocators.get(i2);
                    c6960a.getClass();
                    EnumC7214a enumC7214a2 = EnumC7214a.CLICKABLE;
                    if (enumC7214a == enumC7214a2 && view2.isClickable() && view2.getVisibility() == 0) {
                        String m31016B2 = m31016B(view2);
                        if (m31016B2 != null) {
                            c7215b = new C7215b(view2, m31053w(view2), m31016B2);
                        }
                        c7215b = null;
                    } else {
                        if (enumC7214a == EnumC7214a.SCROLLABLE) {
                            if ((((!((Boolean) c6960a.f47976a.m31291a()).booleanValue() ? false : ScrollingView.class.isAssignableFrom(view2.getClass())) || AbsListView.class.isAssignableFrom(view2.getClass()) || ScrollView.class.isAssignableFrom(view2.getClass())) && view2.getVisibility() == 0) && (m31016B = m31016B(view2)) != null) {
                                c7215b = new C7215b(view2, m31053w(view2), m31016B);
                            }
                        }
                        c7215b = null;
                    }
                    if (c7215b != null) {
                        if (enumC7214a == enumC7214a2) {
                            c7215b2 = c7215b;
                        } else if (enumC7214a == EnumC7214a.SCROLLABLE) {
                            return c7215b;
                        }
                    }
                }
            }
        }
        return c7215b2;
    }

    /* renamed from: t */
    public static long m31050t(long j, long j2) {
        int i;
        long j3 = j / j2;
        return (j - (j2 * j3) != 0 && (i = ((int) ((j ^ j2) >> 63)) | 1) < 0) ? j3 + i : j3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0122, code lost:
    
        if ((r10 == null ? false : r9.getClass().getName().equals(r10)) != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a3, code lost:
    
        if (p000.AbstractC13814x12.m35631y0(r9, "sentry-unmask", false) == true) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00d8, code lost:
    
        if (p000.AbstractC13814x12.m35631y0(r11, "sentry-mask", false) == true) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0226  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.sentry.android.replay.viewhierarchy.AbstractC7112g m31051u(android.view.View r13, io.sentry.android.replay.viewhierarchy.AbstractC7112g r14, io.sentry.AbstractC7429z2 r15) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.config.AbstractC7152a.m31051u(android.view.View, io.sentry.android.replay.viewhierarchy.g, io.sentry.z2):io.sentry.android.replay.viewhierarchy.g");
    }

    /* renamed from: v */
    public static String m31052v() {
        byte[] bArr = new byte[16];
        AbstractC7399o.m31303a().m31299b(bArr);
        byte b = (byte) (bArr[6] & 15);
        bArr[6] = b;
        bArr[6] = (byte) (b | 64);
        byte b2 = (byte) (bArr[8] & 63);
        bArr[8] = b2;
        bArr[8] = (byte) (b2 | 128);
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < 8; i++) {
            j2 = (j2 << 8) | (bArr[i] & 255);
        }
        for (int i2 = 8; i2 < 16; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return AbstractC7402r.m31310b(new UUID(j2, j));
    }

    /* renamed from: w */
    public static String m31053w(KeyEvent.Callback callback) {
        if (callback == null) {
            return null;
        }
        String canonicalName = callback.getClass().getCanonicalName();
        return canonicalName != null ? canonicalName : callback.getClass().getSimpleName();
    }

    /* renamed from: x */
    public static Date m31054x(String str) {
        try {
            return new Date(m31024L(str));
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException(AbstractC8323vk.m35202m("timestamp is not ISO format ", str));
        }
    }

    /* renamed from: y */
    public static Date m31055y(String str) {
        try {
            return new Date(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException(AbstractC8323vk.m35202m("timestamp is not millis format ", str));
        }
    }

    /* renamed from: z */
    public static C7213c m31056z() {
        Method method;
        C7213c c7213c = f48655b;
        if (c7213c != null) {
            return c7213c;
        }
        Method method2 = null;
        try {
            method = LayoutNode.class.getDeclaredMethod("getChildren$ui_release", null);
            method.setAccessible(true);
        } catch (NoSuchMethodException unused) {
            method = null;
        }
        try {
            Method declaredMethod = LayoutNode.class.getDeclaredMethod("getOuterCoordinator$ui_release", null);
            declaredMethod.setAccessible(true);
            method2 = declaredMethod;
        } catch (NoSuchMethodException unused2) {
        }
        C7213c c7213c2 = new C7213c(method, method2);
        f48655b = c7213c2;
        return c7213c2;
    }

    /* renamed from: C */
    public abstract int mo31057C();

    /* renamed from: H */
    public abstract boolean mo31058H();
}
