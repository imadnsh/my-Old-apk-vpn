package com.vungle.ads.internal;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.InvalidAdStateError;
import com.vungle.ads.NativeAd$adPlayCallback$1;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.network.C6171p;
import com.vungle.ads.internal.omsdk.C6187b;
import com.vungle.ads.internal.p022ui.C6338y;
import com.vungle.ads.internal.platform.C6199c;
import com.vungle.ads.internal.platform.InterfaceC6202f;
import com.vungle.ads.internal.presenter.C6204a;
import com.vungle.ads.internal.presenter.C6207b0;
import com.vungle.ads.internal.presenter.InterfaceC6209c0;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6352k;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6359r;
import com.vungle.ads.internal.util.C6362u;
import com.vungle.ads.nativead.NativeVideoOptions;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.C10987fk0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.D12;
import p000.E12;
import p000.OM0;
import p000.Ti2;
import p000.ViewOnTouchListenerC0438Gb;

/* renamed from: com.vungle.ads.internal.r1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6252r1 extends AbstractC6295u implements InterfaceC6209c0 {

    /* renamed from: A */
    public int f42501A;

    /* renamed from: B */
    public int f42502B;

    /* renamed from: C */
    public final AtomicInteger f42503C;

    /* renamed from: D */
    public final Lazy f42504D;

    /* renamed from: E */
    public C6338y f42505E;

    /* renamed from: F */
    public final View.OnTouchListener f42506F;

    /* renamed from: q */
    public final Lazy f42507q;

    /* renamed from: r */
    public final AtomicBoolean f42508r;

    /* renamed from: s */
    public final Lazy f42509s;

    /* renamed from: t */
    public C6207b0 f42510t;

    /* renamed from: u */
    public LinkedHashMap f42511u;

    /* renamed from: v */
    public Bitmap f42512v;

    /* renamed from: w */
    public Bitmap f42513w;

    /* renamed from: x */
    public final Lazy f42514x;

    /* renamed from: y */
    public final Lazy f42515y;

    /* renamed from: z */
    public float f42516z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6252r1(Context context) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        this.f42507q = AbstractC13019s81.m34078U(C5981l1.f41884a);
        this.f42508r = new AtomicBoolean(false);
        OM0 om0 = OM0.f10861a;
        this.f42509s = AbstractC13019s81.m34079V(om0, new C6184o1(context));
        this.f42514x = AbstractC13019s81.m34079V(om0, new C6194p1(context));
        this.f42515y = AbstractC13019s81.m34078U(new C5977k1(this));
        this.f42503C = new AtomicInteger(0);
        this.f42504D = AbstractC13019s81.m34078U(C6248q1.f42487a);
        this.f42506F = new ViewOnTouchListenerC0438Gb(this, 4);
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: a */
    public final boolean mo27623a(VungleAdSize vungleAdSize) {
        return true;
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: b */
    public final VungleAdSize mo27624b() {
        return null;
    }

    /* renamed from: c */
    public final void m28305c(ImageView imageView) {
        String str;
        LinkedHashMap linkedHashMap = this.f42511u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("MAIN_IMAGE")) == null) {
            str = "";
        }
        ((C6359r) this.f42515y.getValue()).m28555a(str, this.f42624m, new C5973j1(imageView));
    }

    /* renamed from: d */
    public final void m28306d(ImageView imageView) {
        if (imageView != null) {
            imageView.setImageBitmap(this.f42512v);
        }
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: j */
    public final InvalidAdStateError mo28307j() {
        if (this.f42613b == EnumC5949h.f41819c || m28404i()) {
            return null;
        }
        return new InvalidAdStateError(Sdk.SDKError.Reason.AD_NOT_LOADED, this.f42613b + " can not play native ad.");
    }

    /* renamed from: k */
    public final boolean m28308k() {
        if (this.f42512v != null) {
            return (m28318u() && this.f42513w == null) ? false : true;
        }
        return false;
    }

    /* renamed from: l */
    public final void m28309l() {
        C6338y c6338y = this.f42505E;
        if (c6338y != null) {
            ViewParent parent = c6338y.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(c6338y);
            }
        }
        this.f42505E = null;
        ((C5943f1) this.f42507q.getValue()).m27793a();
        C6207b0 c6207b0 = this.f42510t;
        if (c6207b0 != null) {
            c6207b0.f42398o.m27752b(c6207b0);
            C6187b c6187b = c6207b0.f42397n;
            if (c6187b != null) {
                AdSession adSession = c6187b.f42348b;
                if (adSession != null) {
                    adSession.finish();
                }
                c6187b.f42348b = null;
                c6187b.f42349c = null;
                c6187b.f42350d = null;
            }
            AlertDialog alertDialog = c6207b0.f42391h;
            if (alertDialog != null && alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            Long l = c6207b0.f42388e;
            if (l != null) {
                List m27948b = c6207b0.f42386c.m27948b("ad.close", String.valueOf(System.currentTimeMillis() - l.longValue()), String.valueOf(((C6199c) c6207b0.f42387d).m28209k()));
                if (m27948b != null) {
                    Iterator it = m27948b.iterator();
                    while (it.hasNext()) {
                        C6171p c6171p = new C6171p((String) it.next());
                        c6171p.f42317i = "ad.close";
                        c6171p.f42318j = c6207b0.m28231a();
                        c6207b0.m28237b().m28159a(c6171p.m28142a(), false);
                    }
                }
            }
            C6204a c6204a = c6207b0.f42389f;
            if (c6204a != null) {
                c6204a.m28227a("end", null, ((C6252r1) c6207b0.f42385b).m28313p());
            }
        }
    }

    /* renamed from: m */
    public final Double m28310m() {
        String str;
        LinkedHashMap linkedHashMap = this.f42511u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_RATING_VALUE")) == null) {
            return null;
        }
        return D12.m1439h0(str);
    }

    /* renamed from: n */
    public final String m28311n() {
        String str;
        LinkedHashMap linkedHashMap = this.f42511u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("MAIN_VIDEO")) == null) ? "" : str;
    }

    /* renamed from: o */
    public final String m28312o() {
        String str;
        LinkedHashMap linkedHashMap = this.f42511u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("ORIGINAL_VIDEO_URL")) == null) ? "" : str;
    }

    /* renamed from: p */
    public final String m28313p() {
        C6124w3 c6124w3 = this.f42615d;
        if (c6124w3 != null) {
            return c6124w3.f42219a;
        }
        return null;
    }

    /* renamed from: q */
    public final NativeVideoOptions m28314q() {
        return (NativeVideoOptions) this.f42504D.getValue();
    }

    /* renamed from: r */
    public final boolean m28315r() {
        return m28311n().length() > 0;
    }

    /* renamed from: s */
    public final boolean m28316s() {
        return m28315r();
    }

    /* renamed from: t */
    public final boolean m28317t() {
        boolean booleanValue;
        String str;
        Boolean m35627m1;
        if (!((C6199c) ((InterfaceC6202f) this.f42509s.getValue())).m28212n()) {
            Boolean startMuted = m28314q().getStartMuted();
            if (startMuted != null) {
                booleanValue = startMuted.booleanValue();
            } else {
                LinkedHashMap linkedHashMap = this.f42511u;
                booleanValue = (linkedHashMap == null || (str = (String) linkedHashMap.get("START_MUTED")) == null || (m35627m1 = AbstractC13814x12.m35627m1(str)) == null) ? true : m35627m1.booleanValue();
            }
            if (!booleanValue) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: u */
    public final boolean m28318u() {
        String str;
        LinkedHashMap linkedHashMap = this.f42511u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("VUNGLE_AI_LABEL_ICON_URL")) == null) {
            str = "";
        }
        return str.length() > 0;
    }

    /* renamed from: v */
    public final void m28319v() {
        String str;
        C6207b0 c6207b0 = this.f42510t;
        if (c6207b0 != null) {
            LinkedHashMap linkedHashMap = this.f42511u;
            if (linkedHashMap == null || (str = (String) linkedHashMap.get("VUNGLE_PRIVACY_URL")) == null) {
                str = "";
            }
            c6207b0.m28236a("openPrivacy", (String) null, str);
        }
    }

    /* renamed from: w */
    public final void m28320w() {
        String str;
        m28296a(8, (Map) null);
        C6207b0 c6207b0 = this.f42510t;
        if (c6207b0 != null) {
            LinkedHashMap linkedHashMap = this.f42511u;
            if (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_URL")) == null) {
                str = "";
            }
            c6207b0.m28236a("download", (String) null, str);
        }
    }

    /* renamed from: a */
    public final void m28301a(String str) {
        C6207b0 c6207b0 = this.f42510t;
        if (c6207b0 != null) {
            c6207b0.m28236a("tpat", "video.length", str);
        }
    }

    /* renamed from: b */
    public final void m28303b(ImageView imageView) {
        String str;
        LinkedHashMap linkedHashMap = this.f42511u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_ICON")) == null) {
            str = "";
        }
        ((C6359r) this.f42515y.getValue()).m28555a(str, this.f42624m, new C5973j1(imageView));
    }

    /* renamed from: a */
    public static final InterfaceC5931a m28292a(C6252r1 c6252r1) {
        return (InterfaceC5931a) c6252r1.f42514x.getValue();
    }

    /* renamed from: a */
    public static final boolean m28295a(C6252r1 c6252r1, View view, MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(c6252r1, "this$0");
        C6207b0 c6207b0 = c6252r1.f42510t;
        if (c6207b0 == null) {
            return false;
        }
        c6207b0.m28233a(motionEvent);
        return false;
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: a */
    public final boolean mo27796a(C6124w3 c6124w3) {
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        return c6124w3.m28054i();
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: b */
    public final void mo28304b(C6071m0 c6071m0) {
        Object m34972o;
        Bitmap bitmap;
        String str;
        Throwable m31478a;
        Integer m1736w0;
        Integer m1736w02;
        Integer m1736w03;
        String str2;
        Object m34972o2;
        Bitmap bitmap2;
        Object m34972o3;
        Object m34972o4;
        Object obj = Ti2.f14964a;
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
        LinkedHashMap m27965r = c6071m0.m27965r();
        this.f42511u = m27965r;
        String str3 = (String) m27965r.get("VUNGLE_PRIVACY_ICON_URL");
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (E12.m1735v0(str3, "file://", false)) {
            try {
                m34972o = AbstractC6352k.m28533a(AbstractC13814x12.m35606R0(str3, "file://"), m28400e());
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            bitmap = (Bitmap) m34972o;
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            try {
                byte[] decode = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAABQAAAAUCAYAAACNiR0NAAAAAXNSR0IArs4c6QAAAIRlWElmTU0AKgAAAAgABQESAAMAAAABAAEAAAEaAAUAAAABAAAASgEbAAUAAAABAAAAUgEoAAMAAAABAAIAAIdpAAQAAAABAAAAWgAAAAAAAABIAAAAAQAAAEgAAAABAAOgAQADAAAAAQABAACgAgAEAAAAAQAAABSgAwAEAAAAAQAAABQAAAAAQeed/gAAAAlwSFlzAAALEwAACxMBAJqcGAAAABxpRE9UAAAAAgAAAAAAAAAKAAAAKAAAAAoAAAAKAAAB9+x9rI0AAAHDSURBVDgRfJJLSwJhFIb7Af2G/kEEQVAEFdQigjYtWhW0CVq0CdpUIFKEYZhYylgpZSEThggWJhUmlJGSBRmB2hUbbyUyONPYePnyLWaQyGY4zOGc933O+fimru6PRyBCQ4EUej9LhSk2x9FMNHnLPKSukaOGHjR/WH9KaULqxaI4yvH8ZprJ+ML+x/AZfRm1K9xB4/COW929uo1Ajhp60EALj1gSx8CQB6DoMV3E10dsx5o+k22uzWBSNuv0iibt8kyjRotvdY4eNNDCAy8YMjAWiUckyHy7wYiASTdgsbqWvOcBRyiCQI4aetU6eF/u4vcy8Dn0GlV1Uhvfog7jqrJFZ3AueE6zGVYUSZFUB2r7ix4fNPMVLTzwgiEDQVd1UZvSZo65Qy8g+eIn4fMCyXF8GcHxH9/5ezKbtyvdHmnTmsDZ1hVK02e2vCeyPIAAY1NBzBPAypX36SaW0A9u00w4ldH2b2zBUxOIiZgMWOU3YXEkdc+aOfHylsOGJ2b/FfoYyrJcUdqyJhA3CRM2OaJ8AXrSeWCdcLp8dDCES8FG2BhAaQA8/wIBwobGIdqGoyEs4449gHanXYc4qgSE9jfwCwAA//+KFItXAAABtklEQVR9UUtLAmEU9Tf0N1oEQVBID6hVUcto07Jdm2jVJqSQoDCpFC20MgkLAu2BCEm0SBf2Qu2tkaGmpSnjzDjjODl9R/iizJrhcl/nHO69n0pFvuebl+hMl2ld07xg2Bzbc0fOYilth3nZv31x7XOch2d7Vqzu+WO/vn9twzbq3Eeef2ckxODMdJrWYuFEBFrVrypIilq10QyhgDP8EAvGM6JcUgRJVG5Poonk4ysDH/TeJQk+h7iKJ5xfgslI+mq2e9kOgKZlwWgYtDuyqTwvKbLCi4JChZFXyJ9J5jhggAUH20GDDqhiWd5pHt7yVAFkQnisd7obiuayjARRGGJMj953LLjQ+BIUZbkv6L1PT7Uumejak036xYlGnV7Xa7VZRnZcq8QQo4YeTgMsOOCKsjjwJYhA+ChpA65QarrNaAHw0OQL0IcACYbJDuaOfOgBAyw44P4Qo0lZKY9fem7jWAv3gmFNPAIMMa3jHMCCQ/l1fVEuDQlySWA5vgLD7fDSMMS0Th5KBLauSG2xUCiqOY5/ouRaj16hILTX8v7NGYZp4DhunOV5HxF8JfaGGDX0/iJ/Apualt8qeDHZAAAAAElFTkSuQmCC", 0);
                AbstractC10379bz0.m10864p(decode, "bytes");
                m34972o4 = AbstractC6352k.m28534a(decode, m28400e());
            } catch (Throwable th2) {
                m34972o4 = AbstractC13426uh0.m34972o(th2);
            }
            if (m34972o4 instanceof C11411iI1) {
                m34972o4 = null;
            }
            bitmap = (Bitmap) m34972o4;
        }
        this.f42512v = bitmap;
        if (m28318u()) {
            LinkedHashMap linkedHashMap = this.f42511u;
            if (linkedHashMap == null || (str2 = (String) linkedHashMap.get("VUNGLE_AI_LABEL_ICON_URL")) == null) {
                str2 = "";
            }
            if (E12.m1735v0(str2, "file://", false)) {
                try {
                    m34972o2 = AbstractC6352k.m28533a(AbstractC13814x12.m35606R0(str2, "file://"), m28400e());
                } catch (Throwable th3) {
                    m34972o2 = AbstractC13426uh0.m34972o(th3);
                }
                if (m34972o2 instanceof C11411iI1) {
                    m34972o2 = null;
                }
                bitmap2 = (Bitmap) m34972o2;
            } else {
                bitmap2 = null;
            }
            if (bitmap2 == null) {
                try {
                    byte[] decode2 = Base64.decode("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", 0);
                    AbstractC10379bz0.m10864p(decode2, "bytes");
                    m34972o3 = AbstractC6352k.m28534a(decode2, m28400e());
                } catch (Throwable th4) {
                    m34972o3 = AbstractC13426uh0.m34972o(th4);
                }
                bitmap2 = (Bitmap) (m34972o3 instanceof C11411iI1 ? null : m34972o3);
            }
            this.f42513w = bitmap2;
        }
        if (m28315r()) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                Context m28399d = m28399d();
                Uri parse = Uri.parse(m28311n());
                AbstractC10379bz0.m10864p(parse, "parse(this)");
                mediaMetadataRetriever.setDataSource(m28399d, parse);
                String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
                int intValue = (extractMetadata == null || (m1736w03 = E12.m1736w0(extractMetadata)) == null) ? 0 : m1736w03.intValue();
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                int intValue2 = (extractMetadata2 == null || (m1736w02 = E12.m1736w0(extractMetadata2)) == null) ? 0 : m1736w02.intValue();
                if (intValue > 0 && intValue2 > 0) {
                    this.f42516z = intValue / intValue2;
                    String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                    int intValue3 = (extractMetadata3 == null || (m1736w0 = E12.m1736w0(extractMetadata3)) == null) ? 0 : m1736w0.intValue();
                    boolean z = intValue3 == 90 || intValue3 == 270;
                    this.f42501A = z ? intValue2 : intValue;
                    if (!z) {
                        intValue = intValue2;
                    }
                    this.f42502B = intValue;
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (Throwable th5) {
                    obj = AbstractC13426uh0.m34972o(th5);
                }
                m31478a = C11574jI1.m31478a(obj);
                if (m31478a == null) {
                    return;
                }
            } catch (Throwable th6) {
                try {
                    boolean z2 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28588b("NativeAd", "Failed to retrieve video metadata: " + th6.getLocalizedMessage());
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable th7) {
                        obj = AbstractC13426uh0.m34972o(th7);
                    }
                    m31478a = C11574jI1.m31478a(obj);
                    if (m31478a == null) {
                        return;
                    }
                } finally {
                }
            }
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAdInternal", "Failed to release metadata retriever", m31478a);
            return;
        }
        C6359r c6359r = (C6359r) this.f42515y.getValue();
        LinkedHashMap linkedHashMap2 = this.f42511u;
        if (linkedHashMap2 != null && (str = (String) linkedHashMap2.get("MAIN_IMAGE")) != null) {
            str4 = str;
        }
        C6142n1 c6142n1 = new C6142n1(this);
        c6359r.getClass();
        C6359r.m28552a(str4, c6142n1);
    }

    /* renamed from: a */
    public final void m28300a(ImageView imageView) {
        imageView.setImageBitmap(this.f42513w);
    }

    /* renamed from: a */
    public final void m28296a(int i, Map map) {
        C6207b0 c6207b0 = this.f42510t;
        if (c6207b0 != null) {
            c6207b0.m28232a(i, map);
        }
    }

    /* renamed from: a */
    public static void m28294a(C6252r1 c6252r1, String str) {
        c6252r1.getClass();
        AbstractC10379bz0.m10865q(str, "event");
        C6207b0 c6207b0 = c6252r1.f42510t;
        if (c6207b0 != null) {
            c6207b0.m28236a("tpat", str, (String) null);
        }
    }

    /* renamed from: a */
    public final void m28299a(ViewGroup viewGroup, String str) {
        AbstractC10379bz0.m10865q(viewGroup, "rootView");
        if (str == null) {
            return;
        }
        if (this.f42505E == null) {
            Context context = viewGroup.getContext();
            AbstractC10379bz0.m10864p(context, "rootView.context");
            this.f42505E = new C6338y(context, str);
        }
        C6338y c6338y = this.f42505E;
        if (c6338y == null || AbstractC10379bz0.m10859k(c6338y.getParent(), viewGroup)) {
            return;
        }
        ViewParent parent = c6338y.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(c6338y);
        }
        viewGroup.addView(c6338y);
        c6338y.bringToFront();
    }

    /* renamed from: a */
    public final void m28298a(View view, NativeAd$adPlayCallback$1 nativeAd$adPlayCallback$1) {
        String str;
        AbstractC10379bz0.m10865q(view, "rootView");
        C6071m0 m28397c = m28397c();
        if (m28397c == null) {
            VungleError logError$vungle_ads_release = new AdNotLoadedCantPlay("Ad is null").setLogEntry$vungle_ads_release(m28400e()).logError$vungle_ads_release();
            if (nativeAd$adPlayCallback$1 != null) {
                nativeAd$adPlayCallback$1.onFailure(logError$vungle_ads_release);
                return;
            }
            return;
        }
        if (this.f42510t == null) {
            C6207b0 c6207b0 = new C6207b0(m28399d(), this, m28397c, (InterfaceC6202f) this.f42509s.getValue());
            this.f42510t = c6207b0;
            c6207b0.m28235a(new C6204a(nativeAd$adPlayCallback$1, m28401f()));
        }
        C6207b0 c6207b02 = this.f42510t;
        if (c6207b02 != null) {
            LinkedHashMap linkedHashMap = this.f42511u;
            if (linkedHashMap == null || (str = (String) linkedHashMap.get("OM_SDK_DATA")) == null) {
                str = "";
            }
            c6207b02.m28234a(view, str);
        }
        ((C5943f1) this.f42507q.getValue()).m27795a(view, new C6002m1(this));
        C6207b0 c6207b03 = this.f42510t;
        if (c6207b03 != null) {
            c6207b03.m28238c();
        }
    }

    /* renamed from: a */
    public final void m28297a(View view) {
        AbstractC10379bz0.m10865q(view, "mediaView");
        int incrementAndGet = this.f42503C.incrementAndGet();
        float f = view.getResources().getDisplayMetrics().density;
        Float valueOf = Float.valueOf(f);
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            valueOf = null;
        }
        float floatValue = valueOf != null ? valueOf.floatValue() : 1.0f;
        boolean isAttachedToWindow = view.isAttachedToWindow();
        int m29576l0 = isAttachedToWindow ? C10987fk0.m29576l0(view.getWidth() / floatValue) : 0;
        int m29576l02 = isAttachedToWindow ? C10987fk0.m29576l0(view.getHeight() / floatValue) : 0;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        Sdk.SDKMetric.SDKMetricType sDKMetricType = Sdk.SDKMetric.SDKMetricType.NATIVE_AD_CREATIVE_SIZE;
        C6362u m28400e = m28400e();
        StringBuilder m17298a = AbstractC3251l.m17298a("CreativeSize=");
        m17298a.append(this.f42501A);
        m17298a.append('x');
        m17298a.append(this.f42502B);
        m17298a.append(",PubMediaViewSize=");
        m17298a.append(m29576l0);
        m17298a.append('x');
        m17298a.append(m29576l02);
        m17298a.append(",Display=");
        m17298a.append(incrementAndGet);
        analyticsClient.m27575c(sDKMetricType, 0L, m28400e, m17298a.toString());
    }

    /* renamed from: b */
    public final void m28302b(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C6071m0 m28397c = m28397c();
        if (m28397c == null || !m28397c.m27971x()) {
            return;
        }
        view.setOnTouchListener(this.f42506F);
    }
}
