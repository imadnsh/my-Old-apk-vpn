package p000;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import com.google.android.play.core.review.ReviewException;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HU1 implements InterfaceC14145z32, InterfaceC10610dP1, InterfaceC10519cr0, JI1 {

    /* renamed from: a */
    public Object f5806a;

    /* renamed from: b */
    public Object f5807b;

    public HU1(C10910fC2 c10910fC2) {
        this.f5807b = new Handler(Looper.getMainLooper());
        this.f5806a = c10910fC2;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // p000.InterfaceC10610dP1
    /* renamed from: a */
    public int mo3198a(int i) {
        CharSequence charSequence = (CharSequence) this.f5806a;
        do {
            i = ((C1774aj) this.f5807b).m9344v(i);
            if (i == -1 || i == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // p000.InterfaceC10610dP1
    /* renamed from: b */
    public int mo3199b(int i) {
        do {
            i = ((C1774aj) this.f5807b).m9345w(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f5806a).charAt(i)));
        return i;
    }

    @Override // p000.InterfaceC14145z32
    /* renamed from: c */
    public String mo3200c() {
        return (String) this.f5806a;
    }

    @Override // p000.InterfaceC10519cr0
    /* renamed from: d */
    public InterfaceC1458Vy mo3201d(F00 f00, int i, InterfaceC9345Mv1 interfaceC9345Mv1, C10192ar0 c10192ar0) {
        AbstractC10379bz0.m10865q(f00, "encodedImage");
        AbstractC10379bz0.m10865q(c10192ar0, "options");
        try {
            String str = f00.f3903k;
            if (str == null) {
                throw new IllegalStateException("No source in encoded image");
            }
            int m3208k = m3208k(str);
            Resources resources = (Resources) this.f5806a;
            ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
            Drawable drawable = resources.getDrawable(m3208k, null);
            if (drawable == null) {
                return null;
            }
            C0157CN c0157cn = new C0157CN();
            c0157cn.f1823d = drawable;
            return c0157cn;
        } catch (Throwable th) {
            AbstractC13498v50.m35063i("XmlFormatDecoder", "Cannot decode xml", th);
            return null;
        }
    }

    @Override // p000.InterfaceC10610dP1
    /* renamed from: e */
    public int mo3202e(int i) {
        do {
            i = ((C1774aj) this.f5807b).m9344v(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f5806a).charAt(i - 1)));
        return i;
    }

    @Override // p000.InterfaceC10610dP1
    /* renamed from: f */
    public int mo3203f(int i) {
        do {
            i = ((C1774aj) this.f5807b).m9345w(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f5806a).charAt(i - 1)));
        return i;
    }

    @Override // p000.InterfaceC14145z32
    /* renamed from: g */
    public void mo3204g(InterfaceC13983y32 interfaceC13983y32) {
        AbstractC10369bv2.m10789k(interfaceC13983y32, (Object[]) this.f5807b);
    }

    /* renamed from: h */
    public View m3205h(int i, int i2, int i3, int i4) {
        C8314vc c8314vc = (C8314vc) this.f5807b;
        InterfaceC11650jn2 interfaceC11650jn2 = (InterfaceC11650jn2) this.f5806a;
        int mo31777j = interfaceC11650jn2.mo31777j();
        int mo31773H = interfaceC11650jn2.mo31773H();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View mo31774L = interfaceC11650jn2.mo31774L(i);
            int mo31776g = interfaceC11650jn2.mo31776g(mo31774L);
            int mo31775M = interfaceC11650jn2.mo31775M(mo31774L);
            c8314vc.f59195b = mo31777j;
            c8314vc.f59196c = mo31773H;
            c8314vc.f59197d = mo31776g;
            c8314vc.f59198e = mo31775M;
            if (i3 != 0) {
                c8314vc.f59194a = i3;
                if (c8314vc.m35172a()) {
                    return mo31774L;
                }
            }
            if (i4 != 0) {
                c8314vc.f59194a = i4;
                if (c8314vc.m35172a()) {
                    view = mo31774L;
                }
            }
            i += i5;
        }
        return view;
    }

    /* renamed from: i */
    public AbstractC11967lk2 m3206i(OA0 oa0) {
        AbstractC11967lk2 m7501e0;
        KU1 ku1 = oa0.f10711f;
        return (ku1 == null || (m7501e0 = Uv2.m7501e0(ku1)) == null) ? (T10) ((C13497v42) this.f5806a).getValue() : m7501e0;
    }

    /* renamed from: j */
    public AbstractC13206tI0 m3207j(Eg2 eg2, OA0 oa0) {
        AbstractC10379bz0.m10865q(eg2, "typeParameter");
        AbstractC10379bz0.m10865q(oa0, ReactProgressBarViewManager.PROP_ATTR);
        return (AbstractC13206tI0) ((C13061sR0) this.f5807b).invoke(new Hg2(eg2, oa0));
    }

    /* renamed from: k */
    public int m3208k(String str) {
        Integer m1736w0;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f5807b;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            Uri parse = Uri.parse(str);
            AbstractC10379bz0.m10864p(parse, "parse(...)");
            if (!"res".equals(Ck2.m1380b(parse)) && !"android.resource".equals(Ck2.m1380b(parse))) {
                throw new IllegalStateException(("Unsupported uri " + parse).toString());
            }
            List<String> pathSegments = parse.getPathSegments();
            AbstractC10379bz0.m10864p(pathSegments, "getPathSegments(...)");
            String str2 = (String) AbstractC8207tz.m34806b1(pathSegments);
            if (str2 == null || (m1736w0 = E12.m1736w0(str2)) == null) {
                throw new IllegalStateException(("Unable to read resource ID from " + parse.getPath()).toString());
            }
            concurrentHashMap.put(str, m1736w0);
            obj = m1736w0;
        }
        return ((Number) obj).intValue();
    }

    /* renamed from: l */
    public boolean m3209l(View view) {
        C8314vc c8314vc = (C8314vc) this.f5807b;
        InterfaceC11650jn2 interfaceC11650jn2 = (InterfaceC11650jn2) this.f5806a;
        int mo31777j = interfaceC11650jn2.mo31777j();
        int mo31773H = interfaceC11650jn2.mo31773H();
        int mo31776g = interfaceC11650jn2.mo31776g(view);
        int mo31775M = interfaceC11650jn2.mo31775M(view);
        c8314vc.f59195b = mo31777j;
        c8314vc.f59196c = mo31773H;
        c8314vc.f59197d = mo31776g;
        c8314vc.f59198e = mo31775M;
        c8314vc.f59194a = 24579;
        return c8314vc.m35172a();
    }

    /* renamed from: m */
    public Task m3210m(Activity activity, II1 ii1) {
        C11559jB2 c11559jB2 = (C11559jB2) ii1;
        if (c11559jB2.f49863b) {
            return Tasks.forResult(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", c11559jB2.f49862a);
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        intent.putExtra("result_receiver", new JB2((Handler) this.f5807b, taskCompletionSource));
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
        return taskCompletionSource.getTask();
    }

    /* renamed from: n */
    public Task m3211n() {
        C10910fC2 c10910fC2 = (C10910fC2) this.f5806a;
        String str = c10910fC2.f44818b;
        C12538pB0 c12538pB0 = C10910fC2.f44816c;
        c12538pB0.m33171c("requestInAppReview (%s)", str);
        C13358uC2 c13358uC2 = c10910fC2.f44817a;
        if (c13358uC2 != null) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            c13358uC2.m34856a().post(new C11562jC2(c13358uC2, taskCompletionSource, taskCompletionSource, new VB2(c10910fC2, taskCompletionSource, taskCompletionSource)));
            return taskCompletionSource.getTask();
        }
        Object[] objArr = new Object[0];
        if (Log.isLoggable("PlayCore", 6)) {
            AbstractC6925S.m30751h("PlayCore", C12538pB0.m33168e(c12538pB0.f54630a, "Play Store app is either not installed or not the official version", objArr));
        }
        Locale locale = Locale.getDefault();
        HashMap hashMap = AbstractC11722kB2.f50682a;
        return Tasks.forException(new ReviewException(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, !hashMap.containsKey(-1) ? "" : AbstractC13186t92.m34592j((String) hashMap.get(-1), " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#", (String) AbstractC11722kB2.f50683b.get(-1), ")")))));
    }

    /* renamed from: o */
    public C10126aS1 m3212o(Qg2 qg2, List list, OA0 oa0) {
        AbstractC11967lk2 abstractC11967lk2;
        C10126aS1 c10126aS1 = new C10126aS1();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) it.next();
            InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
            if (mo1043c instanceof InterfaceC6464dx) {
                Set set = oa0.f10710e;
                AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
                if (mo6344v0 instanceof W80) {
                    W80 w80 = (W80) mo6344v0;
                    KU1 ku1 = w80.f16748b;
                    if (!ku1.mo362r0().getParameters().isEmpty() && ku1.mo362r0().mo1043c() != null) {
                        List parameters = ku1.mo362r0().getParameters();
                        AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
                        List<Eg2> list2 = parameters;
                        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                        for (Eg2 eg2 : list2) {
                            Ig2 ig2 = (Ig2) AbstractC8207tz.m34798T0(eg2.getIndex(), abstractC13206tI0.mo360l0());
                            boolean z = set != null && set.contains(eg2);
                            if (ig2 != null && !z) {
                                Og2 m6078f = qg2.m6078f();
                                AbstractC13206tI0 mo3231b = ig2.mo3231b();
                                AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
                                if (m6078f.mo2026d(mo3231b) != null) {
                                    arrayList.add(ig2);
                                }
                            }
                            ig2 = new IZ1(eg2);
                            arrayList.add(ig2);
                        }
                        ku1 = AbstractC12776qh2.m33646k0(ku1, arrayList, null, 2);
                    }
                    KU1 ku12 = w80.f16749c;
                    if (!ku12.mo362r0().getParameters().isEmpty() && ku12.mo362r0().mo1043c() != null) {
                        List parameters2 = ku12.mo362r0().getParameters();
                        AbstractC10379bz0.m10864p(parameters2, "getParameters(...)");
                        List<Eg2> list3 = parameters2;
                        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
                        for (Eg2 eg22 : list3) {
                            Ig2 ig22 = (Ig2) AbstractC8207tz.m34798T0(eg22.getIndex(), abstractC13206tI0.mo360l0());
                            boolean z2 = set != null && set.contains(eg22);
                            if (ig22 != null && !z2) {
                                Og2 m6078f2 = qg2.m6078f();
                                AbstractC13206tI0 mo3231b2 = ig22.mo3231b();
                                AbstractC10379bz0.m10864p(mo3231b2, "getType(...)");
                                if (m6078f2.mo2026d(mo3231b2) != null) {
                                    arrayList2.add(ig22);
                                }
                            }
                            ig22 = new IZ1(eg22);
                            arrayList2.add(ig22);
                        }
                        ku12 = AbstractC12776qh2.m33646k0(ku12, arrayList2, null, 2);
                    }
                    abstractC11967lk2 = AbstractC11621je0.m31696y(ku1, ku12);
                } else {
                    if (!(mo6344v0 instanceof KU1)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    KU1 ku13 = (KU1) mo6344v0;
                    if (ku13.mo362r0().getParameters().isEmpty() || ku13.mo362r0().mo1043c() == null) {
                        abstractC11967lk2 = ku13;
                    } else {
                        List parameters3 = ku13.mo362r0().getParameters();
                        AbstractC10379bz0.m10864p(parameters3, "getParameters(...)");
                        List<Eg2> list4 = parameters3;
                        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(list4, 10));
                        for (Eg2 eg23 : list4) {
                            Ig2 ig23 = (Ig2) AbstractC8207tz.m34798T0(eg23.getIndex(), abstractC13206tI0.mo360l0());
                            boolean z3 = set != null && set.contains(eg23);
                            if (ig23 != null && !z3) {
                                Og2 m6078f3 = qg2.m6078f();
                                AbstractC13206tI0 mo3231b3 = ig23.mo3231b();
                                AbstractC10379bz0.m10864p(mo3231b3, "getType(...)");
                                if (m6078f3.mo2026d(mo3231b3) != null) {
                                    arrayList3.add(ig23);
                                }
                            }
                            ig23 = new IZ1(eg23);
                            arrayList3.add(ig23);
                        }
                        abstractC11967lk2 = AbstractC12776qh2.m33646k0(ku13, arrayList3, null, 2);
                    }
                }
                c10126aS1.add(qg2.m6079g(AbstractC11188gw2.m29875H(abstractC11967lk2, mo6344v0), Rl2.f13335e));
            } else if (mo1043c instanceof Eg2) {
                Set set2 = oa0.f10710e;
                if (set2 == null || !set2.contains(mo1043c)) {
                    List upperBounds = ((Eg2) mo1043c).getUpperBounds();
                    AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
                    c10126aS1.addAll(m3212o(qg2, upperBounds, oa0));
                } else {
                    c10126aS1.add(m3206i(oa0));
                }
            }
        }
        return AbstractC13019s81.m34104k(c10126aS1);
    }

    public HU1(C9695Th1 c9695Th1) {
        C14038yR0 c14038yR0 = new C14038yR0("Type parameter upper bound erasure results");
        this.f5806a = AbstractC13019s81.m34078U(new C13541vM1(this, 5));
        this.f5807b = c14038yR0.m36093b(new J72(this, 1));
    }

    public HU1(String str, Object[] objArr) {
        AbstractC10379bz0.m10865q(str, "query");
        this.f5806a = str;
        this.f5807b = objArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HU1(String str) {
        this(str, (Object[]) null);
        AbstractC10379bz0.m10865q(str, "query");
    }

    public HU1(CharSequence charSequence, C1774aj c1774aj) {
        this.f5806a = charSequence;
        this.f5807b = c1774aj;
    }

    public HU1(InterfaceC11650jn2 interfaceC11650jn2) {
        this.f5806a = interfaceC11650jn2;
        C8314vc c8314vc = new C8314vc();
        c8314vc.f59194a = 0;
        this.f5807b = c8314vc;
    }
}
