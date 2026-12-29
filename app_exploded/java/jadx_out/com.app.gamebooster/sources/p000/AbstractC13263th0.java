package p000;

import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.DragEvent;
import android.view.View;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.runtime.tooling.DiagnosticComposeException;
import androidx.media3.common.C1848C;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DispatchException;

/* renamed from: th0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13263th0 {

    /* renamed from: a */
    public static final Object f57915a = new Object();

    /* renamed from: b */
    public static final C6432dR f57916b = new C6432dR(1.0f, 1.0f);

    /* renamed from: c */
    public static final Object f57917c = new Object();

    /* renamed from: d */
    public static final PH1 f57918d = new PH1(new ML1(23), new NL1(4));

    /* renamed from: e */
    public static final PH1 f57919e = new PH1(new ML1(24), new NL1(5));

    /* renamed from: f */
    public static final PH1 f57920f = new PH1(new ML1(25), new NL1(6));

    /* renamed from: g */
    public static final PH1 f57921g = new PH1(new ML1(26), new NL1(7));

    /* renamed from: h */
    public static final PH1 f57922h = new PH1(new ML1(27), new NL1(8));

    /* renamed from: i */
    public static final int[] f57923i = new int[2];

    /* renamed from: j */
    public static int f57924j = 5;

    /* renamed from: k */
    public static long f57925k;

    /* renamed from: l */
    public static Method f57926l;

    /* renamed from: m */
    public static Method f57927m;

    /* renamed from: n */
    public static Method f57928n;

    /* renamed from: o */
    public static Method f57929o;

    /* renamed from: A */
    public static final long m34681A(Ow2 ow2) {
        DragEvent dragEvent = (DragEvent) ow2.f11278a;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L);
    }

    /* renamed from: B */
    public static String m34682B() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String methodName = stackTrace[2].getMethodName();
        String className = stackTrace[2].getClassName();
        int lineNumber = stackTrace[2].getLineNumber();
        return className.substring(className.lastIndexOf(46) + 1) + ": " + methodName + "() [" + lineNumber + "] - ";
    }

    /* renamed from: C */
    public static void m34683C(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = ((InvocationTargetException) exc).getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw cause;
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    /* renamed from: D */
    public static boolean m34684D(Comparator comparator, Collection collection) {
        Object obj;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            obj = ((SortedSet) collection).comparator();
            if (obj == null) {
                obj = X61.f17411b;
            }
        } else {
            if (!(collection instanceof EX1)) {
                return false;
            }
            obj = ((AbstractC14110ys0) ((EX1) collection)).f61460d;
        }
        return comparator.equals(obj);
    }

    /* renamed from: E */
    public static boolean m34685E(int i, Rect rect, Rect rect2) {
        if (i == 17) {
            int i2 = rect.right;
            int i3 = rect2.right;
            return (i2 > i3 || rect.left >= i3) && rect.left > rect2.left;
        }
        if (i == 33) {
            int i4 = rect.bottom;
            int i5 = rect2.bottom;
            return (i4 > i5 || rect.top >= i5) && rect.top > rect2.top;
        }
        if (i == 66) {
            int i6 = rect.left;
            int i7 = rect2.left;
            return (i6 < i7 || rect.right <= i7) && rect.right < rect2.right;
        }
        if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        return (i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom;
    }

    /* renamed from: F */
    public static final boolean m34686F() {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC0572Ig.m3633k();
        }
        try {
            if (f57926l == null) {
                f57925k = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f57926l = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            Method method = f57926l;
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Object invoke = method.invoke(null, Long.valueOf(f57925k));
            AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) invoke).booleanValue();
        } catch (Exception e) {
            m34683C("isTagEnabled", e);
            return false;
        }
    }

    /* renamed from: G */
    public static C14217zZ1 m34687G(InterfaceC1218SG interfaceC1218SG, InterfaceC0481HG interfaceC0481HG, EnumC1408VG enumC1408VG, Function2 function2, int i) {
        if ((i & 1) != 0) {
            interfaceC0481HG = C12505p00.f54523a;
        }
        if ((i & 2) != 0) {
            enumC1408VG = EnumC1408VG.f16167a;
        }
        InterfaceC0481HG m4022T = AbstractC0677K8.m4022T(interfaceC1218SG, interfaceC0481HG);
        C14217zZ1 fm0 = enumC1408VG == EnumC1408VG.f16168b ? new FM0(m4022T, function2) : new C14217zZ1(m4022T, true);
        fm0.m33463i0(enumC1408VG, fm0, function2);
        return fm0;
    }

    /* renamed from: H */
    public static final PH1 m34688H(Function2 function2, Function1 function1) {
        C13057sP0 c13057sP0 = new C13057sP0(function2, 0);
        AbstractC10379bz0.m10863o(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        Cg2.m1340p(1, function1);
        return new PH1(c13057sP0, function1);
    }

    /* renamed from: I */
    public static int m34689I(int i, Rect rect, Rect rect2) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.right;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.bottom;
        } else if (i == 66) {
            i2 = rect2.left;
            i3 = rect.right;
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i2 = rect2.top;
            i3 = rect.bottom;
        }
        return Math.max(0, i2 - i3);
    }

    /* renamed from: J */
    public static int m34690J(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    /* renamed from: K */
    public static final void m34691K(ReactApplicationContext reactApplicationContext, int i, String str, Throwable th) {
        if (reactApplicationContext != null) {
            WritableArray createArray = Arguments.createArray();
            AbstractC10379bz0.m10864p(createArray, "createArray(...)");
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray);
            readableArrayBuilder.add(i);
            readableArrayBuilder.add(str);
            if (AbstractC10379bz0.m10859k(th != null ? th.getClass() : null, SocketTimeoutException.class)) {
                readableArrayBuilder.add(true);
            }
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", createArray);
        }
    }

    /* renamed from: L */
    public static final void m34692L(ReactApplicationContext reactApplicationContext, int i) {
        if (reactApplicationContext != null) {
            WritableArray createArray = Arguments.createArray();
            AbstractC10379bz0.m10864p(createArray, "createArray(...)");
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray);
            readableArrayBuilder.add(i);
            readableArrayBuilder.addNull();
            reactApplicationContext.emitDeviceEvent("didCompleteNetworkResponse", createArray);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r5 != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
    
        if (r5 == null) goto L24;
     */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m34693N(android.content.Context r5, java.lang.String r6) {
        /*
            java.lang.Object r0 = p000.AbstractC13263th0.f57915a
            monitor-enter(r0)
            java.lang.String r1 = ""
            boolean r1 = r6.equals(r1)     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            java.lang.String r6 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r5.deleteFile(r6)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r5 = move-exception
            goto L60
        L14:
            java.lang.String r1 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r2 = 0
            java.io.FileOutputStream r5 = r5.openFileOutput(r1, r2)     // Catch: java.lang.Throwable -> L12 java.io.FileNotFoundException -> L57
            org.xmlpull.v1.XmlSerializer r1 = android.util.Xml.newSerializer()     // Catch: java.lang.Throwable -> L12
            r2 = 0
            r1.setOutput(r5, r2)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "UTF-8"
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r1.startDocument(r3, r4)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "locales"
            r1.startTag(r2, r3)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = "application_locales"
            r1.attribute(r2, r3, r6)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r6 = "locales"
            r1.endTag(r2, r6)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r1.endDocument()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r5 == 0) goto L4f
        L3e:
            r5.close()     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L4f
            goto L4f
        L42:
            r6 = move-exception
            goto L51
        L44:
            r6 = move-exception
            java.lang.String r1 = "AppLocalesStorageHelper"
            java.lang.String r2 = "Storing App Locales : Failed to persist app-locales in storage "
            io.sentry.android.core.AbstractC6925S.m30742A(r1, r2, r6)     // Catch: java.lang.Throwable -> L42
            if (r5 == 0) goto L4f
            goto L3e
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            goto L5f
        L51:
            if (r5 == 0) goto L56
            r5.close()     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L56
        L56:
            throw r6     // Catch: java.lang.Throwable -> L12
        L57:
            java.lang.String r5 = "AppLocalesStorageHelper"
            java.lang.String r6 = "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing "
            io.sentry.android.core.AbstractC6925S.m30769z(r5, r6)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
        L5f:
            return
        L60:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13263th0.m34693N(android.content.Context, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: O */
    public static final boolean m34694O(C11612jb0 c11612jb0, C1991c3 c1991c3) {
        C11612jb0[] c11612jb0Arr = new C11612jb0[16];
        if (!c11612jb0.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitChildren called on an unattached node");
        }
        X31 x31 = new X31(new AbstractC11039g11[16]);
        AbstractC11039g11 child$ui = c11612jb0.getNode().getChild$ui();
        if (child$ui == null) {
            IK1.m3463K(x31, c11612jb0.getNode());
        } else {
            x31.m8107b(child$ui);
        }
        int i = 0;
        while (true) {
            int i2 = x31.f17380c;
            if (i2 == 0) {
                break;
            }
            AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) x31.m8116l(i2 - 1);
            if ((abstractC11039g11.getAggregateChildKindSet$ui() & 1024) == 0) {
                IK1.m3463K(x31, abstractC11039g11);
            } else {
                while (true) {
                    if (abstractC11039g11 == null) {
                        break;
                    }
                    if ((abstractC11039g11.getKindSet$ui() & 1024) != 0) {
                        X31 x312 = null;
                        while (abstractC11039g11 != null) {
                            if (abstractC11039g11 instanceof C11612jb0) {
                                C11612jb0 c11612jb02 = (C11612jb0) abstractC11039g11;
                                int i3 = i + 1;
                                if (c11612jb0Arr.length < i3) {
                                    int length = c11612jb0Arr.length;
                                    ?? r10 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(c11612jb0Arr, 0, r10, 0, length);
                                    c11612jb0Arr = r10;
                                }
                                c11612jb0Arr[i] = c11612jb02;
                                i = i3;
                            } else if ((abstractC11039g11.getKindSet$ui() & 1024) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                int i4 = 0;
                                for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                    if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            abstractC11039g11 = abstractC11039g112;
                                        } else {
                                            if (x312 == null) {
                                                x312 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC11039g11 != null) {
                                                x312.m8107b(abstractC11039g11);
                                                abstractC11039g11 = null;
                                            }
                                            x312.m8107b(abstractC11039g112);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            abstractC11039g11 = IK1.m3465M(x312);
                        }
                    } else {
                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                    }
                }
            }
        }
        AbstractC7626li.m32274L0(c11612jb0Arr, C12101mb0.f52589b, 0, i);
        int i5 = i - 1;
        if (i5 < c11612jb0Arr.length) {
            while (i5 >= 0) {
                C11612jb0 c11612jb03 = c11612jb0Arr[i5];
                if (AbstractC10216az0.m10526v(c11612jb03) && m34712d(c11612jb03, c1991c3)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: P */
    public static final boolean m34695P(C11612jb0 c11612jb0, C1991c3 c1991c3) {
        C11612jb0[] c11612jb0Arr = new C11612jb0[16];
        if (!c11612jb0.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitChildren called on an unattached node");
        }
        X31 x31 = new X31(new AbstractC11039g11[16]);
        AbstractC11039g11 child$ui = c11612jb0.getNode().getChild$ui();
        if (child$ui == null) {
            IK1.m3463K(x31, c11612jb0.getNode());
        } else {
            x31.m8107b(child$ui);
        }
        int i = 0;
        while (true) {
            int i2 = x31.f17380c;
            if (i2 == 0) {
                break;
            }
            AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) x31.m8116l(i2 - 1);
            if ((abstractC11039g11.getAggregateChildKindSet$ui() & 1024) == 0) {
                IK1.m3463K(x31, abstractC11039g11);
            } else {
                while (true) {
                    if (abstractC11039g11 == null) {
                        break;
                    }
                    if ((abstractC11039g11.getKindSet$ui() & 1024) != 0) {
                        X31 x312 = null;
                        while (abstractC11039g11 != null) {
                            if (abstractC11039g11 instanceof C11612jb0) {
                                C11612jb0 c11612jb02 = (C11612jb0) abstractC11039g11;
                                int i3 = i + 1;
                                if (c11612jb0Arr.length < i3) {
                                    int length = c11612jb0Arr.length;
                                    ?? r10 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(c11612jb0Arr, 0, r10, 0, length);
                                    c11612jb0Arr = r10;
                                }
                                c11612jb0Arr[i] = c11612jb02;
                                i = i3;
                            } else if ((abstractC11039g11.getKindSet$ui() & 1024) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                int i4 = 0;
                                for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                    if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            abstractC11039g11 = abstractC11039g112;
                                        } else {
                                            if (x312 == null) {
                                                x312 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC11039g11 != null) {
                                                x312.m8107b(abstractC11039g11);
                                                abstractC11039g11 = null;
                                            }
                                            x312.m8107b(abstractC11039g112);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            abstractC11039g11 = IK1.m3465M(x312);
                        }
                    } else {
                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                    }
                }
            }
        }
        AbstractC7626li.m32274L0(c11612jb0Arr, C12101mb0.f52589b, 0, i);
        for (int i5 = 0; i5 < i; i5++) {
            C11612jb0 c11612jb03 = c11612jb0Arr[i5];
            if (AbstractC10216az0.m10526v(c11612jb03) && m34730w(c11612jb03, c1991c3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Q */
    public static final Cursor m34696Q(AbstractC13372uJ1 abstractC13372uJ1, C13698wJ1 c13698wJ1, boolean z) {
        AbstractC10379bz0.m10865q(abstractC13372uJ1, "db");
        Cursor query = abstractC13372uJ1.query(c13698wJ1, (CancellationSignal) null);
        if (z && (query instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) query;
            int count = abstractWindowedCursor.getCount();
            if ((abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) {
                AbstractC10379bz0.m10865q(query, "c");
                try {
                    MatrixCursor matrixCursor = new MatrixCursor(query.getColumnNames(), query.getCount());
                    while (query.moveToNext()) {
                        Object[] objArr = new Object[query.getColumnCount()];
                        int columnCount = query.getColumnCount();
                        for (int i = 0; i < columnCount; i++) {
                            int type = query.getType(i);
                            if (type == 0) {
                                objArr[i] = null;
                            } else if (type == 1) {
                                objArr[i] = Long.valueOf(query.getLong(i));
                            } else if (type == 2) {
                                objArr[i] = Double.valueOf(query.getDouble(i));
                            } else if (type == 3) {
                                objArr[i] = query.getString(i);
                            } else {
                                if (type != 4) {
                                    throw new IllegalStateException();
                                }
                                objArr[i] = query.getBlob(i);
                            }
                        }
                        matrixCursor.addRow(objArr);
                    }
                    query.close();
                    return matrixCursor;
                } finally {
                }
            }
        }
        return query;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r2 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x002e, code lost:
    
        if (r5 != 4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x003b, code lost:
    
        if (r3.getName().equals("locales") == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003d, code lost:
    
        r1 = r3.getAttributeValue(null, "application_locales");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0053, code lost:
    
        if (r2 == null) goto L31;
     */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m34697R(android.content.Context r8) {
        /*
            java.lang.Object r0 = p000.AbstractC13263th0.f57915a
            monitor-enter(r0)
            java.lang.String r1 = ""
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            java.io.FileInputStream r2 = r8.openFileInput(r2)     // Catch: java.lang.Throwable -> L4a java.io.FileNotFoundException -> L6a
            org.xmlpull.v1.XmlPullParser r3 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            java.lang.String r4 = "UTF-8"
            r3.setInput(r2, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            int r4 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
        L18:
            int r5 = r3.next()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            r6 = 1
            if (r5 == r6) goto L44
            r6 = 3
            if (r5 != r6) goto L2b
            int r7 = r3.getDepth()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            if (r7 <= r4) goto L44
            goto L2b
        L29:
            r8 = move-exception
            goto L64
        L2b:
            if (r5 == r6) goto L18
            r6 = 4
            if (r5 != r6) goto L31
            goto L18
        L31:
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            java.lang.String r6 = "locales"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
            if (r5 == 0) goto L18
            java.lang.String r4 = "application_locales"
            r5 = 0
            java.lang.String r1 = r3.getAttributeValue(r5, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L4c
        L44:
            if (r2 == 0) goto L56
        L46:
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L56
            goto L56
        L4a:
            r8 = move-exception
            goto L6c
        L4c:
            java.lang.String r3 = "AppLocalesStorageHelper"
            java.lang.String r4 = "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            io.sentry.android.core.AbstractC6925S.m30769z(r3, r4)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L56
            goto L46
        L56:
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            if (r2 != 0) goto L5d
            goto L62
        L5d:
            java.lang.String r2 = "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"
            r8.deleteFile(r2)     // Catch: java.lang.Throwable -> L4a
        L62:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L64:
            if (r2 == 0) goto L69
            r2.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L69
        L69:
            throw r8     // Catch: java.lang.Throwable -> L4a
        L6a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            return r1
        L6c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13263th0.m34697R(android.content.Context):java.lang.String");
    }

    /* renamed from: S */
    public static final C7824og m34698S(String str, C7791oD c7791oD, InterfaceC8790Co0 interfaceC8790Co0) {
        String m32327c;
        AbstractC10379bz0.m10865q(c7791oD, "configModel");
        Map map = c7791oD.f12146c;
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "preferencesService");
        boolean z = true;
        if (str != null) {
            if (map.containsKey(RemoteConfigConstants.RequestFieldKey.APP_ID) && AbstractC10379bz0.m10859k(c7791oD.getAppId(), str)) {
                z = false;
            }
            return new C7824og(str, z, false);
        }
        if (map.containsKey(RemoteConfigConstants.RequestFieldKey.APP_ID)) {
            return new C7824og(c7791oD.getAppId(), false, false);
        }
        m32327c = ((C11987lr1) interfaceC8790Co0).m32327c("OneSignal", "GT_APP_ID", null);
        return m32327c != null ? new C7824og(m32327c, true, false) : new C7824og(null, false, true);
    }

    /* renamed from: T */
    public static final Object m34699T(InterfaceC0481HG interfaceC0481HG, Function2 function2) {
        AbstractC13815x20 abstractC13815x20;
        InterfaceC0481HG m4007D;
        long mo35300o0;
        Thread currentThread = Thread.currentThread();
        InterfaceC0409GG interfaceC0409GG = V81.f16064e;
        InterfaceC0083BF interfaceC0083BF = (InterfaceC0083BF) interfaceC0481HG.get(interfaceC0409GG);
        C12505p00 c12505p00 = C12505p00.f54523a;
        if (interfaceC0083BF == null) {
            abstractC13815x20 = X92.m8152a();
            m4007D = AbstractC0677K8.m4007D(c12505p00, interfaceC0481HG.plus(abstractC13815x20), true);
            C0027AP c0027ap = AbstractC0624JU.f7176a;
            if (m4007D != c0027ap && m4007D.get(interfaceC0409GG) == null) {
                m4007D = m4007D.plus(c0027ap);
            }
        } else {
            if (interfaceC0083BF instanceof AbstractC13815x20) {
            }
            abstractC13815x20 = (AbstractC13815x20) X92.f17489a.get();
            m4007D = AbstractC0677K8.m4007D(c12505p00, interfaceC0481HG, true);
            C0027AP c0027ap2 = AbstractC0624JU.f7176a;
            if (m4007D != c0027ap2 && m4007D.get(interfaceC0409GG) == null) {
                m4007D = m4007D.plus(c0027ap2);
            }
        }
        C1643Yo c1643Yo = new C1643Yo(m4007D, currentThread, abstractC13815x20);
        c1643Yo.m33463i0(EnumC1408VG.f16167a, c1643Yo, function2);
        AbstractC13815x20 abstractC13815x202 = c1643Yo.f18823e;
        if (abstractC13815x202 != null) {
            int i = AbstractC13815x20.f60071e;
            abstractC13815x202.m35637n0(false);
        }
        while (true) {
            if (abstractC13815x202 != null) {
                try {
                    mo35300o0 = abstractC13815x202.mo35300o0();
                } catch (Throwable th) {
                    if (abstractC13815x202 != null) {
                        int i2 = AbstractC13815x20.f60071e;
                        abstractC13815x202.m35635k0(false);
                    }
                    throw th;
                }
            } else {
                mo35300o0 = Long.MAX_VALUE;
            }
            if (c1643Yo.m32621R()) {
                break;
            }
            LockSupport.parkNanos(c1643Yo, mo35300o0);
            if (Thread.interrupted()) {
                c1643Yo.m32634t(new InterruptedException());
            }
        }
        if (abstractC13815x202 != null) {
            int i3 = AbstractC13815x20.f60071e;
            abstractC13815x202.m35635k0(false);
        }
        Object m4006C0 = AbstractC0677K8.m4006C0(C12209nB0.f53001a.get(c1643Yo));
        C1339UA c1339ua = m4006C0 instanceof C1339UA ? (C1339UA) m4006C0 : null;
        if (c1339ua == null) {
            return m4006C0;
        }
        throw c1339ua.f15266a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c7 A[EDGE_INSN: B:151:0x01c7->B:132:0x01c7 BREAK  A[LOOP:5: B:91:0x014c->B:146:0x014c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014e  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, java.lang.Object[]] */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m34701V(p000.C11612jb0 r12, p000.C11612jb0 r13, int r14, p000.C1991c3 r15) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13263th0.m34701V(jb0, jb0, int, c3):boolean");
    }

    /* renamed from: W */
    public static final float m34702W(float f) {
        if (Float.isNaN(f)) {
            return Float.NaN;
        }
        return f / AbstractC1676ZI.m8901A().density;
    }

    /* renamed from: X */
    public static final float m34703X(float f) {
        if (Float.isNaN(f)) {
            return Float.NaN;
        }
        return TypedValue.applyDimension(1, f, AbstractC1676ZI.m8901A());
    }

    /* renamed from: Y */
    public static final float m34704Y(float f, float f2) {
        if (Float.isNaN(f)) {
            return Float.NaN;
        }
        DisplayMetrics m8901A = AbstractC1676ZI.m8901A();
        float applyDimension = TypedValue.applyDimension(2, f, m8901A);
        return f2 >= 1.0f ? Math.min(applyDimension, f * m8901A.density * f2) : applyDimension;
    }

    /* renamed from: Z */
    public static String m34705Z(String str) {
        String str2 = str.length() <= 127 ? str : null;
        if (str2 != null) {
            return str2;
        }
        String substring = str.substring(0, 127);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    /* renamed from: a */
    public static final void m34706a(InterfaceC13254te0 interfaceC13254te0, C8352wB c8352wB, InterfaceC11202h11 interfaceC11202h11, Function2 function2, Function2 function22, Function2 function23, AS1 as1, long j, long j2, long j3, long j4, float f, C0164CT c0164ct, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC;
        float f2;
        long j5;
        long j6;
        long j7;
        long j8;
        C0164CT c0164ct2;
        AS1 as12;
        InterfaceC11202h11 interfaceC11202h112;
        int i2;
        InterfaceC11202h11 interfaceC11202h113;
        float f3;
        C0164CT c0164ct3;
        long j9;
        long j10;
        long j11;
        AS1 as13;
        long j12;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-2081346864);
        int i3 = i | (c6548fC2.m29353h(interfaceC13254te0) ? 4 : 2) | 384 | (c6548fC2.m29353h(function2) ? 2048 : 1024) | 24576 | (c6548fC2.m29353h(function22) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6548fC2.m29353h(function23) ? 1048576 : 524288) | 306184192;
        if ((306783379 & i3) == 306783378 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            interfaceC11202h113 = interfaceC11202h11;
            as13 = as1;
            j12 = j;
            j11 = j2;
            j10 = j3;
            j9 = j4;
            f3 = f;
            c0164ct3 = c0164ct;
        } else {
            c6548fC2.m29332T();
            if ((i & 1) == 0 || c6548fC2.m29376y()) {
                float f4 = AbstractC1075Q6.f12236a;
                AS1 m29776a = AbstractC11107gT1.m29776a(c6548fC2, AbstractC0230DT.f2690a);
                long m4876c = AbstractC0868Mz.m4876c(c6548fC2, 38);
                long m4876c2 = AbstractC0868Mz.m4876c(c6548fC2, AbstractC0230DT.f2695f);
                long m4876c3 = AbstractC0868Mz.m4876c(c6548fC2, AbstractC0230DT.f2691b);
                long m4876c4 = AbstractC0868Mz.m4876c(c6548fC2, AbstractC0230DT.f2693d);
                c6548fC = c6548fC2;
                f2 = AbstractC1075Q6.f12236a;
                j5 = m4876c;
                j6 = m4876c2;
                j7 = m4876c3;
                j8 = m4876c4;
                c0164ct2 = new C0164CT(7);
                as12 = m29776a;
                interfaceC11202h112 = C10713e11.f43760a;
                i2 = i3 & (-2143289345);
            } else {
                c6548fC2.m29330R();
                i2 = i3 & (-2143289345);
                interfaceC11202h112 = interfaceC11202h11;
                as12 = as1;
                j5 = j;
                j6 = j2;
                j7 = j3;
                j8 = j4;
                f2 = f;
                c0164ct2 = c0164ct;
                c6548fC = c6548fC2;
            }
            c6548fC.m29368q();
            AbstractC6411d7.m28728c(interfaceC13254te0, c8352wB, interfaceC11202h112, function2, function22, function23, as12, j5, j6, j7, j8, f2, c0164ct2, c6548fC, i2 & 2147483646, 3456);
            interfaceC11202h113 = interfaceC11202h112;
            f3 = f2;
            c0164ct3 = c0164ct2;
            c6548fC2 = c6548fC;
            j9 = j8;
            j10 = j7;
            j11 = j6;
            as13 = as12;
            j12 = j5;
        }
        ND1 m29369r = c6548fC2.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1468W7(interfaceC13254te0, c8352wB, interfaceC11202h113, function2, function22, function23, as13, j12, j11, j10, j9, f3, c0164ct3, i);
        }
    }

    /* renamed from: a0 */
    public static final boolean m34707a0(Throwable th, InterfaceC13254te0 interfaceC13254te0) {
        List m32282a0;
        Object invoke;
        AbstractC10379bz0.m10865q(th, "<this>");
        Integer num = AbstractC8866Dz0.f3047a;
        DiagnosticComposeException diagnosticComposeException = null;
        if (num == null || num.intValue() >= 19) {
            Throwable[] suppressed = th.getSuppressed();
            AbstractC10379bz0.m10864p(suppressed, "getSuppressed(...)");
            m32282a0 = AbstractC7626li.m32282a0(suppressed);
        } else {
            Method method = AbstractC13285to1.f58009b;
            m32282a0 = (method == null || (invoke = method.invoke(th, null)) == null) ? C12994s00.f56619a : AbstractC7626li.m32282a0((Throwable[]) invoke);
        }
        int size = m32282a0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            if (((Throwable) m32282a0.get(i)) instanceof DiagnosticComposeException) {
                return false;
            }
        }
        try {
            C1080QB c1080qb = (C1080QB) interfaceC13254te0.invoke();
            if (c1080qb != null && !c1080qb.f12288a.isEmpty()) {
                z = true;
            }
            if (z) {
                AbstractC10379bz0.m10862n(c1080qb);
                diagnosticComposeException = new DiagnosticComposeException(c1080qb);
            }
        } catch (Throwable th2) {
            diagnosticComposeException = th2;
        }
        if (diagnosticComposeException != null) {
            C90.m1089h(th, diagnosticComposeException);
        }
        return z;
    }

    /* renamed from: b */
    public static final void m34708b(final boolean z, InterfaceC1537XB interfaceC1537XB, final int i) {
        int i2;
        boolean z2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1116159973);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29351g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 3) != 2)) {
            long j = z ? AbstractC11370i30.f46824g : AbstractC11370i30.f46822e;
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9433l = AbstractC1783b.m9433l(c10713e11, 24);
            C0250Dn c0250Dn = C14046yV0.f61195f;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m9433l);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m10735d, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            if (z) {
                c6548fC.m29337Y(1774179678);
                SJ1 sj1 = TJ1.f14627a;
                InterfaceC11202h11 m8929h = AbstractC1676ZI.m8929h(AbstractC1783b.m9433l(c10713e11, 22), (float) 1.5d, j, sj1);
                InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, c0250Dn);
                int hashCode2 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m8929h);
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m10735d2, c0039Ab);
                C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
                AbstractC8323vk.m35207r(hashCode2, c6548fC, c0039Ab3, c6548fC, c6734i3);
                C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
                AbstractC1977bq.m10732a(AbstractC9028Gz0.m2901z(R81.m6242s(AbstractC1783b.m9433l(c10713e11, 13), sj1), AbstractC11370i30.f46824g, AbstractC6490eM.f44028d), c6548fC, 0);
                c6548fC.m29367p(true);
                c6548fC.m29367p(false);
                z2 = true;
            } else {
                c6548fC.m29337Y(1774626326);
                InterfaceC11202h11 m8929h2 = AbstractC1676ZI.m8929h(AbstractC1783b.m9433l(c10713e11, 20), (float) 1.5d, j, TJ1.f14627a);
                InterfaceC12255nX0 m10735d3 = AbstractC1977bq.m10735d(false, c0250Dn);
                int hashCode3 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l3 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(c6548fC, m8929h2);
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m10735d3, c0039Ab);
                C90.m1074Z(c6548fC, m29361l3, c0039Ab2);
                AbstractC8323vk.m35207r(hashCode3, c6548fC, c0039Ab3, c6548fC, c6734i3);
                C90.m1074Z(c6548fC, m34941E3, c0039Ab4);
                z2 = true;
                c6548fC.m29367p(true);
                c6548fC.m29367p(false);
            }
            c6548fC.m29367p(z2);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: q30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int m1345r0 = Cg2.m1345r0(i | 1);
                    AbstractC13263th0.m34708b(z, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: b0 */
    public static void m34709b0(String str) {
        if (f57924j > 4) {
            Log.v("RootBeer", m34682B() + String.valueOf(str));
        }
    }

    /* renamed from: c */
    public static C8301vQ m34710c(InterfaceC1218SG interfaceC1218SG, Function2 function2) {
        EnumC1408VG enumC1408VG = EnumC1408VG.f16167a;
        InterfaceC0481HG m4022T = AbstractC0677K8.m4022T(interfaceC1218SG, C12505p00.f54523a);
        EnumC1408VG enumC1408VG2 = EnumC1408VG.f16167a;
        C8301vQ c8301vQ = new C8301vQ(m4022T, true);
        c8301vQ.m33463i0(enumC1408VG, c8301vQ, function2);
        return c8301vQ;
    }

    /* renamed from: c0 */
    public static final Object m34711c0(InterfaceC0481HG interfaceC0481HG, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        Object m4006C0;
        InterfaceC0481HG interfaceC0481HG2 = interfaceC8489yF.get$context();
        InterfaceC0481HG plus = !((Boolean) interfaceC0481HG.fold(Boolean.FALSE, new C0307Eg(29))).booleanValue() ? interfaceC0481HG2.plus(interfaceC0481HG) : AbstractC0677K8.m4007D(interfaceC0481HG2, interfaceC0481HG, false);
        AbstractC13426uh0.m34977v(plus);
        if (plus == interfaceC0481HG2) {
            C13215tM1 c13215tM1 = new C13215tM1(interfaceC8489yF, plus);
            m4006C0 = AbstractC6490eM.m29079o0(c13215tM1, true, c13215tM1, function2);
        } else {
            V81 v81 = V81.f16064e;
            if (AbstractC10379bz0.m10859k(plus.get(v81), interfaceC0481HG2.get(v81))) {
                Mi2 mi2 = new Mi2(interfaceC8489yF, plus);
                InterfaceC0481HG interfaceC0481HG3 = mi2.f55247c;
                Object m3118V = AbstractC0492HP.m3118V(interfaceC0481HG3, null);
                try {
                    Object m29079o0 = AbstractC6490eM.m29079o0(mi2, true, mi2, function2);
                    AbstractC0492HP.m3111O(interfaceC0481HG3, m3118V);
                    m4006C0 = m29079o0;
                } catch (Throwable th) {
                    AbstractC0492HP.m3111O(interfaceC0481HG3, m3118V);
                    throw th;
                }
            } else {
                C0294EU c0294eu = new C0294EU(interfaceC8489yF, plus);
                try {
                    AbstractC12602pe0.m33343R(AbstractC10369bv2.m10803y(AbstractC10369bv2.m10795q(c0294eu, c0294eu, function2)), Ti2.f14964a);
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0294EU.f3417e;
                    while (true) {
                        int i = atomicIntegerFieldUpdater.get(c0294eu);
                        if (i != 0) {
                            if (i != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            m4006C0 = AbstractC0677K8.m4006C0(C12209nB0.f53001a.get(c0294eu));
                            if (m4006C0 instanceof C1339UA) {
                                throw ((C1339UA) m4006C0).f15266a;
                            }
                        } else if (atomicIntegerFieldUpdater.compareAndSet(c0294eu, 0, 1)) {
                            m4006C0 = EnumC1281TG.f14601a;
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof DispatchException) {
                        th = ((DispatchException) th).f51160a;
                    }
                    c0294eu.resumeWith(AbstractC13426uh0.m34972o(th));
                    throw th;
                }
            }
        }
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m4006C0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c A[RETURN] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m34712d(p000.C11612jb0 r7, p000.C1991c3 r8) {
        /*
            eb0 r0 = r7.m31632w0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L89
            r1 = 3
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L37
            if (r0 == r3) goto L89
            if (r0 != r1) goto L31
            boolean r0 = m34694O(r7, r8)
            if (r0 != 0) goto L7d
            Xa0 r0 = r7.m31629t0()
            boolean r0 = r0.f17740a
            if (r0 == 0) goto L2d
            java.lang.Object r7 = r8.invoke(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L2e
        L2d:
            r7 = r2
        L2e:
            if (r7 == 0) goto L7c
            goto L7d
        L31:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L37:
            jb0 r0 = p000.AbstractC10216az0.m10518n(r7)
            java.lang.String r5 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto L83
            eb0 r6 = r0.m31632w0()
            int r6 = r6.ordinal()
            if (r6 == 0) goto L7e
            if (r6 == r4) goto L5b
            if (r6 == r3) goto L7e
            if (r6 == r1) goto L55
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L55:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r5)
            throw r7
        L5b:
            boolean r1 = m34712d(r0, r8)
            if (r1 != 0) goto L7d
            boolean r7 = m34731x(r7, r0, r3, r8)
            if (r7 != 0) goto L7d
            Xa0 r7 = r0.m31629t0()
            boolean r7 = r7.f17740a
            if (r7 == 0) goto L7c
            java.lang.Object r7 = r8.invoke(r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L7c
            goto L7d
        L7c:
            return r2
        L7d:
            return r4
        L7e:
            boolean r7 = m34731x(r7, r0, r3, r8)
            return r7
        L83:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r5)
            throw r7
        L89:
            boolean r7 = m34694O(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13263th0.m34712d(jb0, c3):boolean");
    }

    /* renamed from: d0 */
    public static final Object m34713d0(InterfaceC0481HG interfaceC0481HG, Object obj, Object obj2, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        Object invoke;
        Object m3118V = AbstractC0492HP.m3118V(interfaceC0481HG, obj2);
        try {
            C10303bZ1 c10303bZ1 = new C10303bZ1(interfaceC8489yF, interfaceC0481HG);
            if (function2 == null) {
                invoke = AbstractC10369bv2.m10778Q(function2, obj, c10303bZ1);
            } else {
                Cg2.m1340p(2, function2);
                invoke = function2.invoke(obj, c10303bZ1);
            }
            AbstractC0492HP.m3111O(interfaceC0481HG, m3118V);
            if (invoke == EnumC1281TG.f14601a) {
                AbstractC10379bz0.m10865q(interfaceC8489yF, "frame");
            }
            return invoke;
        } catch (Throwable th) {
            AbstractC0492HP.m3111O(interfaceC0481HG, m3118V);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if (r9.bottom <= r11.top) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r8 == 17) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r8 != 66) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        r10 = m34689I(r8, r9, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r8 == 17) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r8 == 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r8 == 66) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r8 != 130) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r8 = r11.bottom;
        r9 = r9.bottom;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r10 >= java.lang.Math.max(1, r8 - r9)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        r8 = r11.right;
        r9 = r9.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
    
        r8 = r9.top;
        r9 = r11.top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        r8 = r9.left;
        r9 = r11.left;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0032, code lost:
    
        if (r9.right <= r11.left) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0039, code lost:
    
        if (r9.top >= r11.bottom) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0040, code lost:
    
        if (r9.left >= r11.right) goto L24;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m34714e(int r8, android.graphics.Rect r9, android.graphics.Rect r10, android.graphics.Rect r11) {
        /*
            boolean r0 = m34715f(r8, r9, r10)
            boolean r1 = m34715f(r8, r9, r11)
            if (r1 != 0) goto L75
            if (r0 != 0) goto Le
            goto L75
        Le:
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r2 = 33
            r3 = 66
            r4 = 17
            r5 = 1
            if (r8 == r4) goto L3c
            if (r8 == r2) goto L35
            if (r8 == r3) goto L2e
            if (r8 != r1) goto L28
            int r6 = r9.bottom
            int r7 = r11.top
            if (r6 > r7) goto L74
            goto L42
        L28:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r0)
            throw r8
        L2e:
            int r6 = r9.right
            int r7 = r11.left
            if (r6 > r7) goto L74
            goto L42
        L35:
            int r6 = r9.top
            int r7 = r11.bottom
            if (r6 < r7) goto L74
            goto L42
        L3c:
            int r6 = r9.left
            int r7 = r11.right
            if (r6 < r7) goto L74
        L42:
            if (r8 == r4) goto L74
            if (r8 != r3) goto L47
            goto L74
        L47:
            int r10 = m34689I(r8, r9, r10)
            if (r8 == r4) goto L69
            if (r8 == r2) goto L64
            if (r8 == r3) goto L5f
            if (r8 != r1) goto L59
            int r8 = r11.bottom
            int r9 = r9.bottom
        L57:
            int r8 = r8 - r9
            goto L6e
        L59:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r0)
            throw r8
        L5f:
            int r8 = r11.right
            int r9 = r9.right
            goto L57
        L64:
            int r8 = r9.top
            int r9 = r11.top
            goto L57
        L69:
            int r8 = r9.left
            int r9 = r11.left
            goto L57
        L6e:
            int r8 = java.lang.Math.max(r5, r8)
            if (r10 >= r8) goto L75
        L74:
            return r5
        L75:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13263th0.m34714e(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    /* renamed from: f */
    public static boolean m34715f(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* renamed from: g */
    public static final void m34716g(String str, int i) {
        AbstractC10379bz0.m10865q(str, "methodName");
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0572Ig.m3623a(m34705Z(str), i);
            return;
        }
        String m34705Z = m34705Z(str);
        try {
            if (f57927m == null) {
                f57927m = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            Method method = f57927m;
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            method.invoke(null, Long.valueOf(f57925k), m34705Z, Integer.valueOf(i));
        } catch (Exception e) {
            m34683C("asyncTraceBegin", e);
        }
    }

    /* renamed from: h */
    public static final void m34717h(String str) {
        AbstractC10379bz0.m10865q(str, "label");
        Trace.beginSection(m34705Z(str));
    }

    /* renamed from: i */
    public static final C11403iE1 m34718i(YI0 yi0) {
        YI0 mo8550T = yi0.mo8550T();
        return mo8550T != null ? mo8550T.mo8546C(yi0, true) : new C11403iE1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (yi0.mo8555o() >> 32), (int) (yi0.mo8555o() & 4294967295L));
    }

    /* renamed from: j */
    public static final C11403iE1 m34719j(YI0 yi0, boolean z) {
        YI0 m34729v = m34729v(yi0);
        float mo8555o = (int) (m34729v.mo8555o() >> 32);
        float mo8555o2 = (int) (m34729v.mo8555o() & 4294967295L);
        C11403iE1 mo8546C = m34729v.mo8546C(yi0, z);
        float f = mo8546C.f47008d;
        float f2 = mo8546C.f47007c;
        float f3 = mo8546C.f47006b;
        float f4 = mo8546C.f47005a;
        if (z) {
            if (f4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f4 = 0.0f;
            }
            if (f4 > mo8555o) {
                f4 = mo8555o;
            }
        }
        if (z) {
            if (f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f3 = 0.0f;
            }
            if (f3 > mo8555o2) {
                f3 = mo8555o2;
            }
        }
        if (z) {
            if (f2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f2 = 0.0f;
            }
            if (f2 <= mo8555o) {
                mo8555o = f2;
            }
            f2 = mo8555o;
        }
        if (z) {
            if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f = 0.0f;
            }
            if (f <= mo8555o2) {
                mo8555o2 = f;
            }
            f = mo8555o2;
        }
        if (f4 == f2 || f3 == f) {
            return C11403iE1.f47004e;
        }
        long mo8547F = m34729v.mo8547F((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
        long mo8547F2 = m34729v.mo8547F((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
        long mo8547F3 = m34729v.mo8547F((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
        long mo8547F4 = m34729v.mo8547F((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
        float intBitsToFloat = Float.intBitsToFloat((int) (mo8547F >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (mo8547F2 >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (mo8547F4 >> 32));
        float intBitsToFloat4 = Float.intBitsToFloat((int) (mo8547F3 >> 32));
        float min = Math.min(intBitsToFloat, Math.min(intBitsToFloat2, Math.min(intBitsToFloat3, intBitsToFloat4)));
        float max = Math.max(intBitsToFloat, Math.max(intBitsToFloat2, Math.max(intBitsToFloat3, intBitsToFloat4)));
        float intBitsToFloat5 = Float.intBitsToFloat((int) (mo8547F & 4294967295L));
        float intBitsToFloat6 = Float.intBitsToFloat((int) (mo8547F2 & 4294967295L));
        float intBitsToFloat7 = Float.intBitsToFloat((int) (mo8547F4 & 4294967295L));
        float intBitsToFloat8 = Float.intBitsToFloat((int) (mo8547F3 & 4294967295L));
        return new C11403iE1(min, Math.min(intBitsToFloat5, Math.min(intBitsToFloat6, Math.min(intBitsToFloat7, intBitsToFloat8))), max, Math.max(intBitsToFloat5, Math.max(intBitsToFloat6, Math.max(intBitsToFloat7, intBitsToFloat8))));
    }

    /* renamed from: l */
    public static Uri m34721l(Context context, String str) {
        VH1 vh1 = VH1.f16183a;
        Locale locale = Locale.ROOT;
        E12.m1732s0(AbstractC8432xM.m35723i(locale, "ROOT", str, locale, "toLowerCase(...)"), "-", "_");
        int m7619a = vh1.m7619a(context, str, "drawable");
        if (m7619a != 0) {
            return Uri.parse("res:/" + m7619a);
        }
        int m7619a2 = vh1.m7619a(context, str, "raw");
        if (m7619a2 == 0) {
            return E12.m1735v0(str, "asset:/", false) ? Uri.parse("file:///android_asset/".concat(AbstractC13814x12.m35606R0(str, "asset:/"))) : Uri.parse("file:///android_asset/".concat(str));
        }
        return Uri.parse("res:/" + m7619a2);
    }

    /* renamed from: m */
    public static final void m34722m(C14178zG0 c14178zG0, Rect rect) {
        AbstractC10379bz0.m10865q(rect, "rect");
        if (c14178zG0.isAttachedToWindow()) {
            rect.set(0, 0, c14178zG0.getWidth(), c14178zG0.getHeight());
            int[] iArr = f57923i;
            c14178zG0.getLocationInWindow(iArr);
            rect.offset(iArr[0], iArr[1]);
        }
    }

    /* renamed from: o */
    public static final void m34723o(C10479ce0 c10479ce0) {
        XO0 m7534x = Uv2.m7534x();
        Cursor mo11076V = c10479ce0.mo11076V("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (mo11076V.moveToNext()) {
            try {
                m7534x.add(mo11076V.getString(0));
            } finally {
            }
        }
        mo11076V.close();
        ListIterator listIterator = Uv2.m7518n(m7534x).listIterator(0);
        while (true) {
            C11476ik0 c11476ik0 = (C11476ik0) listIterator;
            if (!c11476ik0.hasNext()) {
                return;
            }
            String str = (String) c11476ik0.next();
            AbstractC10379bz0.m10864p(str, "triggerName");
            if (E12.m1735v0(str, "room_fts_content_sync_", false)) {
                c10479ce0.mo11082m("DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    /* renamed from: p */
    public static void m34724p(Serializable serializable) {
        if (f57924j > 0) {
            AbstractC6925S.m30751h("RootBeer", m34682B() + String.valueOf(serializable));
            AbstractC6925S.m30751h("QLog", m34682B() + String.valueOf(serializable));
        }
    }

    /* renamed from: r */
    public static final void m34725r(String str, int i) {
        AbstractC10379bz0.m10865q(str, "methodName");
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0572Ig.m3630h(m34705Z(str), i);
            return;
        }
        String m34705Z = m34705Z(str);
        try {
            if (f57928n == null) {
                f57928n = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            Method method = f57928n;
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            method.invoke(null, Long.valueOf(f57925k), m34705Z, Integer.valueOf(i));
        } catch (Exception e) {
            m34683C("asyncTraceEnd", e);
        }
    }

    /* renamed from: s */
    public static final void m34726s() {
        Trace.endSection();
    }

    /* renamed from: t */
    public static final int m34727t(int i, Object obj) {
        return (i * 31) + (obj != null ? obj.hashCode() : 0);
    }

    /* renamed from: u */
    public static final ArrayList m34728u(C1080QB c1080qb) {
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = c1080qb.f12288a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            C1213SB c1213sb = (C1213SB) list.get(i);
            if (!AbstractC7626li.m32284c0(iArr, c1213sb.f13731a)) {
                if (c1213sb.f13731a == 100) {
                    int i3 = i + 2;
                    if (i3 < size && ((C1213SB) list.get(i3)).f13731a == 1000) {
                        break;
                    }
                    AbstractC8539yz.m36251D0(arrayList);
                } else {
                    arrayList.add(c1213sb);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    /* renamed from: v */
    public static final YI0 m34729v(YI0 yi0) {
        YI0 yi02;
        YI0 mo8550T = yi0.mo8550T();
        while (true) {
            YI0 yi03 = mo8550T;
            yi02 = yi0;
            yi0 = yi03;
            if (yi0 == null) {
                break;
            }
            mo8550T = yi0.mo8550T();
        }
        AbstractC11715k91 abstractC11715k91 = yi02 instanceof AbstractC11715k91 ? (AbstractC11715k91) yi02 : null;
        if (abstractC11715k91 == null) {
            return yi02;
        }
        AbstractC11715k91 abstractC11715k912 = abstractC11715k91.f50655q;
        while (true) {
            AbstractC11715k91 abstractC11715k913 = abstractC11715k912;
            AbstractC11715k91 abstractC11715k914 = abstractC11715k91;
            abstractC11715k91 = abstractC11715k913;
            if (abstractC11715k91 == null) {
                return abstractC11715k914;
            }
            abstractC11715k912 = abstractC11715k91.f50655q;
        }
    }

    /* renamed from: w */
    public static final boolean m34730w(C11612jb0 c11612jb0, C1991c3 c1991c3) {
        int ordinal = c11612jb0.m31632w0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C11612jb0 m10518n = AbstractC10216az0.m10518n(c11612jb0);
                if (m10518n != null) {
                    return m34730w(m10518n, c1991c3) || m34731x(c11612jb0, m10518n, 1, c1991c3);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return c11612jb0.m31629t0().f17740a ? ((Boolean) c1991c3.invoke(c11612jb0)).booleanValue() : m34695P(c11612jb0, c1991c3);
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return m34695P(c11612jb0, c1991c3);
    }

    /* renamed from: x */
    public static final boolean m34731x(C11612jb0 c11612jb0, C11612jb0 c11612jb02, int i, C1991c3 c1991c3) {
        if (m34701V(c11612jb0, c11612jb02, i, c1991c3)) {
            return true;
        }
        Boolean bool = (Boolean) AbstractC14007yB2.m36021Y(c11612jb0, i, new C0285EL(((C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner()).m7678f(), c11612jb0, c11612jb02, i, c1991c3, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: y */
    public static final int m34732y(float f, EnumC10372bw2 enumC10372bw2) {
        int ordinal = enumC10372bw2.ordinal();
        return ordinal != 1 ? ordinal != 2 ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec((int) f, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec((int) f, 1073741824);
    }

    /* renamed from: z */
    public static final Object m34733z(KP1 kp1, XP1 xp1) {
        Object m5135g = kp1.f7900a.m5135g(xp1);
        if (m5135g == null) {
            return null;
        }
        return m5135g;
    }

    /* renamed from: M */
    public abstract int mo7096M(int i, byte[] bArr, int i2);

    /* renamed from: n */
    public abstract String mo7097n(int i, byte[] bArr, int i2);

    /* renamed from: q */
    public abstract int mo7098q(String str, byte[] bArr, int i, int i2);
}
