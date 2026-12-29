package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: ch2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10490ch2 {

    /* renamed from: a */
    public static final AbstractC0000A f22711a;

    /* renamed from: b */
    public static final YU0 f22712b;

    /* renamed from: c */
    public static Paint f22713c;

    static {
        AbstractC13263th0.m34717h("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            f22711a = new C11143gh2(9);
        } else if (i >= 29) {
            f22711a = new C10980fh2(9);
        } else if (i >= 28) {
            f22711a = new C10817eh2();
        } else {
            f22711a = new C10654dh2();
        }
        f22712b = new YU0(16);
        f22713c = null;
        Trace.endSection();
    }

    /* renamed from: a */
    public static Typeface m11124a(Context context, InterfaceC10147ac0 interfaceC10147ac0, Resources resources, int i, String str, int i2, int i3, AbstractC13100sh0 abstractC13100sh0, boolean z) {
        Typeface mo14w0;
        Typeface build;
        Font.Builder fontVariationSettings;
        Font build2;
        FontFamily build3;
        int i4 = 28;
        int i5 = -3;
        if (interfaceC10147ac0 instanceof C10637dc0) {
            C10637dc0 c10637dc0 = (C10637dc0) interfaceC10147ac0;
            String str2 = c10637dc0.f43472d;
            mo14w0 = null;
            int i6 = 1;
            int i7 = 0;
            if (TextUtils.isEmpty(str2) || (build = m11126c(str2)) == null) {
                ArrayList arrayList = c10637dc0.f43469a;
                if (arrayList.size() == 1) {
                    build = m11126c(((C9681Tb0) arrayList.get(0)).f14832e);
                } else {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i8 = 0;
                        while (true) {
                            if (i8 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                                int i9 = 0;
                                while (true) {
                                    if (i9 >= arrayList.size()) {
                                        break;
                                    }
                                    C9681Tb0 c9681Tb0 = (C9681Tb0) arrayList.get(i9);
                                    if (i9 == arrayList.size() - 1 && TextUtils.isEmpty(c9681Tb0.f14833f)) {
                                        customFallbackBuilder.setSystemFallback(c9681Tb0.f14832e);
                                        break;
                                    }
                                    String str3 = c9681Tb0.f14832e;
                                    String str4 = c9681Tb0.f14833f;
                                    Font m11127d = m11127d(m11126c(str3));
                                    if (m11127d == null) {
                                        AbstractC6925S.m30769z("TypefaceCompat", "Unable identify the primary font for " + c9681Tb0.f14832e + ". Falling back to provider font.");
                                        break;
                                    }
                                    if (TextUtils.isEmpty(str4)) {
                                        try {
                                            BB1.m478o();
                                            BB1.m463D();
                                            fontVariationSettings = AbstractC9277Lo1.m4527h(m11127d).setFontVariationSettings(str4);
                                            build2 = fontVariationSettings.build();
                                            build3 = BB1.m473j(build2).build();
                                        } catch (IOException unused) {
                                            AbstractC6925S.m30751h("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                        }
                                    } else {
                                        build3 = BB1.m473j(m11127d).build();
                                    }
                                    if (customFallbackBuilder == null) {
                                        customFallbackBuilder = BB1.m468e(build3);
                                    } else {
                                        customFallbackBuilder.addCustomFallback(build3);
                                    }
                                    i9++;
                                }
                                build = customFallbackBuilder.build();
                            } else {
                                if (m11126c(((C9681Tb0) arrayList.get(i8)).f14832e) == null) {
                                    break;
                                }
                                i8++;
                            }
                        }
                    }
                    build = null;
                }
            }
            if (build != null) {
                if (abstractC13100sh0 != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC10383c01(i4, abstractC13100sh0, build));
                }
                f22712b.put(m11125b(resources, i, str, i2, i3), build);
                return build;
            }
            boolean z2 = !z ? abstractC13100sh0 != null : c10637dc0.f43471c != 0;
            int i10 = z ? c10637dc0.f43470b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            CY1 cy1 = new CY1();
            cy1.f2029a = abstractC13100sh0;
            ArrayList arrayList2 = c10637dc0.f43469a;
            ExecutorC2042co executorC2042co = new ExecutorC2042co(handler, 3);
            C9568Qz0 c9568Qz0 = new C9568Qz0(cy1, executorC2042co);
            int i11 = 27;
            if (!z2) {
                String m9015a = AbstractC10005Zb0.m9015a(i3, arrayList2);
                Typeface typeface = (Typeface) AbstractC10005Zb0.f19418a.get(m9015a);
                if (typeface != null) {
                    executorC2042co.execute(new RunnableC12605pf0(i11, cy1, typeface));
                    mo14w0 = typeface;
                } else {
                    C9897Xb0 c9897Xb0 = new C9897Xb0(c9568Qz0, i7);
                    synchronized (AbstractC10005Zb0.f19420c) {
                        try {
                            C10456cU1 c10456cU1 = AbstractC10005Zb0.f19421d;
                            ArrayList arrayList3 = (ArrayList) c10456cU1.get(m9015a);
                            if (arrayList3 != null) {
                                arrayList3.add(c9897Xb0);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(c9897Xb0);
                                c10456cU1.put(m9015a, arrayList4);
                                CallableC9843Wb0 callableC9843Wb0 = new CallableC9843Wb0(m9015a, context, arrayList2, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = AbstractC10005Zb0.f19419b;
                                C9897Xb0 c9897Xb02 = new C9897Xb0(m9015a, i6);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                RunnableC8478y4 runnableC8478y4 = new RunnableC8478y4();
                                runnableC8478y4.f60889b = callableC9843Wb0;
                                runnableC8478y4.f60890c = c9897Xb02;
                                runnableC8478y4.f60891d = handler2;
                                threadPoolExecutor.execute(runnableC8478y4);
                            }
                        } finally {
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                C9681Tb0 c9681Tb02 = (C9681Tb0) arrayList2.get(0);
                YU0 yu0 = AbstractC10005Zb0.f19418a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{c9681Tb02}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String m9015a2 = AbstractC10005Zb0.m9015a(i3, Collections.unmodifiableList(arrayList5));
                Typeface typeface2 = (Typeface) AbstractC10005Zb0.f19418a.get(m9015a2);
                if (typeface2 != null) {
                    executorC2042co.execute(new RunnableC12605pf0(i11, cy1, typeface2));
                    mo14w0 = typeface2;
                } else if (i10 == -1) {
                    Object[] objArr = {c9681Tb02};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    C9951Yb0 m9016b = AbstractC10005Zb0.m9016b(m9015a2, context, Collections.unmodifiableList(arrayList6), i3);
                    c9568Qz0.m6131A(m9016b);
                    mo14w0 = m9016b.f18693a;
                } else {
                    try {
                        try {
                            try {
                                C9951Yb0 c9951Yb0 = (C9951Yb0) AbstractC10005Zb0.f19419b.submit(new CallableC9843Wb0(m9015a2, context, c9681Tb02, i3, 0)).get(i10, TimeUnit.MILLISECONDS);
                                c9568Qz0.m6131A(c9951Yb0);
                                mo14w0 = c9951Yb0.f18693a;
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        } catch (TimeoutException unused2) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused3) {
                        ((ExecutorC2042co) c9568Qz0.f12838b).execute(new RunnableC8598zt((CY1) c9568Qz0.f12837a, i5, i7));
                    }
                }
            }
        } else {
            mo14w0 = f22711a.mo14w0(context, (C10310bc0) interfaceC10147ac0, resources, i3);
            if (abstractC13100sh0 != null) {
                if (mo14w0 != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC10383c01(i4, abstractC13100sh0, mo14w0));
                } else {
                    abstractC13100sh0.m34378s(-3);
                }
            }
        }
        if (mo14w0 != null) {
            f22712b.put(m11125b(resources, i, str, i2, i3), mo14w0);
        }
        return mo14w0;
    }

    /* renamed from: b */
    public static String m11125b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    /* renamed from: c */
    public static Typeface m11126c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create != null && !create.equals(create2)) {
                return create;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static Font m11127d(Typeface typeface) {
        PositionedGlyphs shapeTextRun;
        int glyphCount;
        Font font;
        if (f22713c == null) {
            f22713c = new Paint();
        }
        f22713c.setTextSize(10.0f);
        f22713c.setTypeface(typeface);
        shapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, f22713c);
        glyphCount = shapeTextRun.glyphCount();
        if (glyphCount == 0) {
            return null;
        }
        font = shapeTextRun.getFont(0);
        return font;
    }
}
