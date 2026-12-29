package p000;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import com.oblador.keychain.exceptions.CryptoFailedException;
import com.speedchecker.android.sdk.VoIP.Rtp.RealtimeTransportProtocol$RtpException;
import java.lang.reflect.Method;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Provider;

/* renamed from: pI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12555pI1 implements InterfaceC11737kI1, InterfaceC13050sL1, C50, InterfaceC12866rB2 {

    /* renamed from: e */
    public static C12555pI1 f54704e;

    /* renamed from: a */
    public final /* synthetic */ int f54705a;

    /* renamed from: b */
    public Object f54706b;

    /* renamed from: c */
    public Object f54707c;

    /* renamed from: d */
    public Object f54708d;

    public /* synthetic */ C12555pI1(int i, boolean z) {
        this.f54705a = i;
    }

    /* renamed from: n */
    public static C12555pI1 m33194n(int i, int i2, Context context, AttributeSet attributeSet, int[] iArr) {
        return new C12555pI1(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    @Override // p000.InterfaceC11737kI1
    /* renamed from: a */
    public void mo31903a(C0259Dw c0259Dw, Throwable th) {
        this.f54706b = c0259Dw;
        this.f54708d = th;
    }

    @Override // p000.InterfaceC11737kI1
    /* renamed from: b */
    public void mo31904b(C0482HH c0482hh) {
        CryptoFailedException cryptoFailedException = new CryptoFailedException("Non-interactive decryption mode.");
        this.f54706b = null;
        this.f54708d = cryptoFailedException;
    }

    @Override // p000.InterfaceC11737kI1
    /* renamed from: c */
    public C0259Dw mo31905c() {
        return (C0259Dw) this.f54706b;
    }

    /* renamed from: d */
    public void m33195d() {
        switch (this.f54705a) {
            case 15:
                Bx2 bx2 = (Bx2) ((ArrayDeque) this.f54707c).poll();
                this.f54708d = bx2;
                if (bx2 != null) {
                    bx2.executeOnExecutor((ThreadPoolExecutor) this.f54706b, new Object[0]);
                    break;
                }
                break;
            default:
                AbstractAsyncTaskC12006lx2 abstractAsyncTaskC12006lx2 = (AbstractAsyncTaskC12006lx2) ((ArrayDeque) this.f54707c).poll();
                this.f54708d = abstractAsyncTaskC12006lx2;
                if (abstractAsyncTaskC12006lx2 != null) {
                    abstractAsyncTaskC12006lx2.executeOnExecutor((ThreadPoolExecutor) this.f54706b, new Object[0]);
                    break;
                }
                break;
        }
    }

    @Override // p000.InterfaceC11737kI1
    /* renamed from: e */
    public C0323Ew mo31906e() {
        return (C0323Ew) this.f54707c;
    }

    /* renamed from: f */
    public ColorStateList m33196f(int i) {
        int resourceId;
        ColorStateList m29040I;
        TypedArray typedArray = (TypedArray) this.f54707c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m29040I = AbstractC6490eM.m29040I(resourceId, (Context) this.f54706b)) == null) ? typedArray.getColorStateList(i) : m29040I;
    }

    @Override // p000.InterfaceC11737kI1
    /* renamed from: g */
    public void mo31907g(C0323Ew c0323Ew, Throwable th) {
        this.f54707c = c0323Ew;
        this.f54708d = th;
    }

    @Override // javax.inject.Provider
    public Object get() {
        switch (this.f54705a) {
            case 2:
                return new C10252bB0((Context) ((Provider) this.f54706b).get(), (H20) ((Provider) this.f54707c).get(), (C1441Vk) ((C9523Qc1) this.f54708d).get());
            case 5:
                long m8525g = AbstractC1609YI.m8525g();
                if (m8525g == AbstractC12100ma2.f52585a) {
                    return this.f54708d;
                }
                Y92 y92 = (Y92) ((AtomicReference) this.f54706b).get();
                int m8464a = y92.m8464a(m8525g);
                if (m8464a >= 0) {
                    return y92.f18317c[m8464a];
                }
                return null;
            default:
                return new C13908xe2(new C9695Th1(), new C9523Qc1(9), (InterfaceC11256hM1) ((O02) this.f54706b).get(), (C14250zk2) ((C0983Ok) this.f54707c).get(), (Xu2) ((RQ1) this.f54708d).get());
        }
    }

    @Override // p000.InterfaceC11737kI1
    public Throwable getError() {
        return (Throwable) this.f54708d;
    }

    /* renamed from: h */
    public Drawable m33197h(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f54707c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : AbstractC12602pe0.m33386y(resourceId, (Context) this.f54706b);
    }

    /* renamed from: i */
    public Drawable m33198i(int i) {
        int resourceId;
        Drawable m8182d;
        if (!((TypedArray) this.f54707c).hasValue(i) || (resourceId = ((TypedArray) this.f54707c).getResourceId(i, 0)) == 0) {
            return null;
        }
        C7972qf m33567a = C7972qf.m33567a();
        Context context = (Context) this.f54706b;
        synchronized (m33567a) {
            m8182d = m33567a.f55706a.m8182d(context, resourceId, true);
        }
        return m8182d;
    }

    /* renamed from: j */
    public Typeface m33199j(int i, int i2, C1044Pf c1044Pf) {
        int resourceId = ((TypedArray) this.f54707c).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.f54708d) == null) {
            this.f54708d = new TypedValue();
        }
        Context context = (Context) this.f54706b;
        TypedValue typedValue = (TypedValue) this.f54708d;
        ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
        if (context.isRestricted()) {
            return null;
        }
        return AbstractC10432cI1.m11020a(context, resourceId, typedValue, i2, c1044Pf, true, false);
    }

    /* renamed from: k */
    public EditText m33200k() {
        View findViewById = ((C8359wI) this.f54706b).findViewById(2131362507);
        if (findViewById instanceof EditText) {
            return (EditText) findViewById;
        }
        return null;
    }

    /* renamed from: l */
    public long m33201l() {
        byte[] bArr = (byte[]) this.f54706b;
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        return AbstractC13778wp2.m35513d(4, bArr, 7);
    }

    /* renamed from: m */
    public boolean m33202m() {
        if (((InterfaceC10548d02) this.f54706b).getValue() != this.f54708d) {
            return true;
        }
        C12555pI1 c12555pI1 = (C12555pI1) this.f54707c;
        return c12555pI1 != null && c12555pI1.m33202m();
    }

    /* renamed from: o */
    public void m33203o(EN0 en0) {
        TQ1 tq1 = (TQ1) this.f54708d;
        if (tq1 != null) {
            tq1.run();
        }
        TQ1 tq12 = new TQ1((ZN0) this.f54706b, en0);
        this.f54708d = tq12;
        ((Handler) this.f54707c).postAtFrontOfQueue(tq12);
    }

    /* renamed from: p */
    public void m33204p() {
        ((TypedArray) this.f54707c).recycle();
    }

    /* renamed from: q */
    public void m33205q(Object obj) {
        long m8525g = AbstractC1609YI.m8525g();
        if (m8525g == AbstractC12100ma2.f52585a) {
            this.f54708d = obj;
            return;
        }
        synchronized (this.f54707c) {
            Y92 y92 = (Y92) ((AtomicReference) this.f54706b).get();
            int m8464a = y92.m8464a(m8525g);
            if (m8464a < 0) {
                ((AtomicReference) this.f54706b).set(y92.m8465b(m8525g, obj));
            } else {
                y92.f18317c[m8464a] = obj;
            }
        }
    }

    /* renamed from: r */
    public void m33206r() {
        O31 o31 = (O31) this.f54706b;
        String str = (String) this.f54707c;
        List list = (List) o31.m5139k(str);
        if (list != null) {
            list.remove((InterfaceC13254te0) this.f54708d);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        o31.m5141m(str, list);
    }

    /* renamed from: s */
    public void m33207s(MenuItem menuItem, C12522p52 c12522p52) {
        AbstractC10568d71 abstractC10568d71;
        AbstractC10379bz0.m10865q(c12522p52, "tabsScreen");
        C11250hJ1 c11250hJ1 = (C11250hJ1) this.f54708d;
        c11250hJ1.getClass();
        if (!AbstractC10379bz0.m10859k(menuItem.getTitle(), c12522p52.getTabTitle())) {
            menuItem.setTitle(c12522p52.getTabTitle());
        }
        if (!AbstractC10379bz0.m10859k(menuItem.getIcon(), c12522p52.getIcon())) {
            menuItem.setIcon(c12522p52.getIcon());
        }
        C0858Mp c0858Mp = (C0858Mp) c11250hJ1.f46216b;
        Menu menu = c0858Mp.getMenu();
        C0656Jp c0656Jp = c0858Mp.f53764b;
        AbstractC10379bz0.m10864p(menu, "getMenu(...)");
        C6732i1 c6732i1 = new C6732i1(menu, 2);
        int i = 0;
        while (true) {
            if (!c6732i1.hasNext()) {
                i = -1;
                break;
            }
            Object next = c6732i1.next();
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            if (menuItem.equals(next)) {
                break;
            } else {
                i++;
            }
        }
        String badgeValue = c12522p52.getBadgeValue();
        if (badgeValue == null) {
            C0986Ol c0986Ol = (C0986Ol) c0656Jp.f46114v.get(i);
            if (c0986Ol != null) {
                C1122Ql c1122Ql = c0986Ol.f11107e;
                C1051Pl c1051Pl = c1122Ql.f12646a;
                Boolean bool = Boolean.FALSE;
                c1051Pl.f11853t = bool;
                c1122Ql.f12647b.f11853t = bool;
                c0986Ol.setVisible(false, false);
                return;
            }
            return;
        }
        Integer m1736w0 = E12.m1736w0(badgeValue);
        c0656Jp.getClass();
        if (i == -1) {
            throw new IllegalArgumentException(AbstractC8323vk.m35198i(i, " is not a valid view id"));
        }
        SparseArray sparseArray = c0656Jp.f46114v;
        C0986Ol c0986Ol2 = (C0986Ol) sparseArray.get(i);
        if (c0986Ol2 == null) {
            C0986Ol c0986Ol3 = new C0986Ol(c0656Jp.getContext(), null);
            sparseArray.put(i, c0986Ol3);
            c0986Ol2 = c0986Ol3;
        }
        C1122Ql c1122Ql2 = c0986Ol2.f11107e;
        if (i == -1) {
            throw new IllegalArgumentException(AbstractC8323vk.m35198i(i, " is not a valid view id"));
        }
        InterfaceC11057g71[] interfaceC11057g71Arr = c0656Jp.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    abstractC10568d71 = (AbstractC10568d71) interfaceC11057g71;
                    if (abstractC10568d71.getId() == i) {
                        break;
                    }
                }
            }
        }
        abstractC10568d71 = null;
        if (abstractC10568d71 != null) {
            abstractC10568d71.setBadge(c0986Ol2);
        }
        C1051Pl c1051Pl2 = c1122Ql2.f12646a;
        Boolean bool2 = Boolean.TRUE;
        c1051Pl2.f11853t = bool2;
        c1122Ql2.f12647b.f11853t = bool2;
        c0986Ol2.setVisible(true, false);
        boolean m6092a = c1122Ql2.m6092a();
        C1051Pl c1051Pl3 = c1122Ql2.f12647b;
        C1051Pl c1051Pl4 = c1122Ql2.f12646a;
        if (m6092a) {
            c1051Pl4.f11843j = null;
            c1051Pl3.f11843j = null;
            c0986Ol2.m5371h();
        }
        if (c1051Pl3.f11844k != -1) {
            c1051Pl4.f11844k = -1;
            c1051Pl3.f11844k = -1;
            if (!c1122Ql2.m6092a()) {
                c0986Ol2.m5371h();
            }
        }
        if (m1736w0 != null) {
            int max = Math.max(0, m1736w0.intValue());
            if (c1051Pl3.f11844k != max) {
                c1051Pl4.f11844k = max;
                c1051Pl3.f11844k = max;
                if (!c1122Ql2.m6092a()) {
                    c0986Ol2.m5371h();
                }
            }
        } else if (!badgeValue.equals("") && !TextUtils.equals(c1051Pl3.f11843j, badgeValue)) {
            c1051Pl4.f11843j = badgeValue;
            c1051Pl3.f11843j = badgeValue;
            c0986Ol2.m5371h();
        }
        Integer tabBarItemBadgeTextColor = c12522p52.getTabBarItemBadgeTextColor();
        int intValue = tabBarItemBadgeTextColor != null ? tabBarItemBadgeTextColor.intValue() : c11250hJ1.m30032l(2130968888);
        if (c0986Ol2.f11105c.f2447a.getColor() != intValue) {
            c1051Pl4.f11836c = Integer.valueOf(intValue);
            c1051Pl3.f11836c = Integer.valueOf(intValue);
            c0986Ol2.m5373j();
        }
        Integer tabBarItemBadgeBackgroundColor = c12522p52.getTabBarItemBadgeBackgroundColor();
        int intValue2 = tabBarItemBadgeBackgroundColor != null ? tabBarItemBadgeBackgroundColor.intValue() : c11250hJ1.m30032l(2130968882);
        c1051Pl4.f11835b = Integer.valueOf(intValue2);
        c1051Pl3.f11835b = Integer.valueOf(intValue2);
        ColorStateList valueOf = ColorStateList.valueOf(c1122Ql2.f12647b.f11835b.intValue());
        RW0 rw0 = c0986Ol2.f11104b;
        if (rw0.f13172b.f11615c != valueOf) {
            rw0.m6417q(valueOf);
            c0986Ol2.invalidateSelf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010e  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m33208t(p000.ViewOnLayoutChangeListenerC11541j52 r15) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12555pI1.m33208t(j52):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006c, code lost:
    
        if (r9 == 1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (r9 == 2) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        if (r9 == 3) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r9 == 4) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        r1 = "null";
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        r0.append(r1);
        r0.append(", getCsrcCount()=");
        r0.append(((byte[]) r12.f54706b)[0] & 15);
        r0.append(", getCsrcIdentifiersAsLong()=");
        r1 = (byte[]) r12.f54707c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a1, code lost:
    
        if (r1 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a4, code lost:
    
        if (r1.length <= 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a6, code lost:
    
        r6 = r1.length / 4;
        r7 = new long[r6];
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ab, code lost:
    
        if (r8 >= r6) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ad, code lost:
    
        r9 = r8 * 4;
        r11 = java.nio.ByteOrder.BIG_ENDIAN;
        r7[r8] = p000.AbstractC13778wp2.m35513d(r9, r1, r9 + 3);
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00be, code lost:
    
        r0.append(java.util.Arrays.toString(r7));
        r0.append(", hasPadding()=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d2, code lost:
    
        if ((((byte[]) r12.f54706b)[0] >> 5) != 1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d4, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d7, code lost:
    
        r0.append(r1);
        r0.append(", hasExtension()=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e6, code lost:
    
        if ((((byte[]) r12.f54706b)[0] >> 4) != 1) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e9, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ea, code lost:
    
        r0.append(r2);
        r0.append(", getSequnceNumber()=");
        r1 = (byte[]) r12.f54706b;
        r2 = java.nio.ByteOrder.BIG_ENDIAN;
        r0.append((int) p000.AbstractC13778wp2.m35513d(2, r1, 3));
        r0.append(", getTimestamp()=");
        r0.append(m33201l());
        r0.append(", getSsrc()=");
        r0.append(p000.AbstractC13778wp2.m35513d(8, (byte[]) r12.f54706b, 11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0125, code lost:
    
        return r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d6, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bc, code lost:
    
        r7 = new long[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007a, code lost:
    
        r1 = "UNKNOWN";
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x007d, code lost:
    
        r1 = "VER2";
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0080, code lost:
    
        r1 = "VER1";
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0083, code lost:
    
        r1 = "VER0";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12555pI1.toString():java.lang.String");
    }

    /* renamed from: u */
    public void m33209u() {
        Log.i("HsdpLoadingPanel", "try to hideLoading");
        View view = (View) this.f54708d;
        if (view == null) {
            return;
        }
        ((Activity) this.f54706b).runOnUiThread(new RunnableC11357hy2(11, this, view));
    }

    /* renamed from: v */
    public boolean m33210v() {
        return (((Activity) this.f54706b).getResources().getConfiguration().uiMode & 48) == 32;
    }

    @Override // p000.InterfaceC12866rB2
    public Object zza() {
        Object zza = ((InterfaceC12866rB2) this.f54706b).zza();
        return new ZB2((C12869rC2) zza, ((C7437iw) ((Dh2) this.f54708d).f2856a).f49648a);
    }

    public /* synthetic */ C12555pI1(Object obj, Object obj2, Object obj3, int i) {
        this.f54705a = i;
        this.f54706b = obj;
        this.f54707c = obj2;
        this.f54708d = obj3;
    }

    public C12555pI1(Activity activity) {
        this.f54705a = 17;
        this.f54708d = null;
        this.f54706b = activity;
        this.f54707c = (WindowManager) activity.getSystemService("window");
    }

    public C12555pI1(C8290vF c8290vF, C0858Mp c0858Mp, ArrayList arrayList) {
        this.f54705a = 6;
        this.f54706b = c0858Mp;
        this.f54707c = arrayList;
        this.f54708d = new C11250hJ1(c8290vF, c0858Mp);
    }

    public C12555pI1(AbstractServiceC10770eO0 abstractServiceC10770eO0) {
        this.f54705a = 4;
        this.f54706b = new ZN0(abstractServiceC10770eO0, true);
        this.f54707c = new Handler();
    }

    public C12555pI1(int i) {
        this.f54705a = i;
        switch (i) {
            case 11:
                this.f54706b = new WeakHashMap();
                this.f54707c = new WeakHashMap();
                this.f54708d = new WeakHashMap();
                break;
            case 12:
            case 14:
            default:
                this.f54706b = new AtomicReference(FB1.f4075d);
                this.f54707c = new Object();
                break;
            case 13:
                List list = Collections.EMPTY_LIST;
                this.f54706b = list;
                this.f54707c = list;
                break;
            case 15:
                this.f54707c = new ArrayDeque();
                this.f54708d = null;
                this.f54706b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                break;
            case 16:
                this.f54707c = new ArrayDeque();
                this.f54708d = null;
                this.f54706b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                break;
        }
    }

    public C12555pI1(byte[] bArr) {
        this.f54705a = 14;
        if (bArr != null && bArr.length >= 12) {
            try {
                byte[] bArr2 = new byte[12];
                this.f54706b = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, 12);
                byte[] bArr3 = (byte[]) this.f54706b;
                int length = bArr3.length;
                int i = bArr3[0] & 15;
                if (i > 0) {
                    int i2 = i * 4;
                    byte[] bArr4 = new byte[i2];
                    this.f54707c = bArr4;
                    System.arraycopy(bArr, length, bArr4, 0, i2);
                    length += i2;
                }
                if (bArr.length > length) {
                    int length2 = bArr.length - length;
                    byte[] bArr5 = new byte[length2];
                    this.f54708d = bArr5;
                    System.arraycopy(bArr, length, bArr5, 0, length2);
                    return;
                }
                return;
            } catch (Exception unused) {
                throw new RealtimeTransportProtocol$RtpException();
            }
        }
        throw new RealtimeTransportProtocol$RtpException();
    }

    public C12555pI1(Context context, TypedArray typedArray) {
        this.f54705a = 7;
        this.f54706b = context;
        this.f54707c = typedArray;
    }

    public C12555pI1(Context context, LocationManager locationManager) {
        this.f54705a = 9;
        this.f54708d = new W22();
        this.f54706b = context;
        this.f54707c = locationManager;
    }

    public C12555pI1(C8754Bx0 c8754Bx0, List[] listArr, Method method) {
        this.f54705a = 12;
        AbstractC10379bz0.m10865q(c8754Bx0, "argumentRange");
        this.f54706b = c8754Bx0;
        this.f54707c = listArr;
        this.f54708d = method;
    }

    public C12555pI1(InterfaceC12121mh2 interfaceC12121mh2, C12555pI1 c12555pI1) {
        this.f54705a = 10;
        this.f54706b = interfaceC12121mh2;
        this.f54707c = c12555pI1;
        this.f54708d = interfaceC12121mh2.getValue();
    }
}
