package p000;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.recyclerview.widget.AbstractC1898j;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: np1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12307np1 extends FrameLayout {

    /* renamed from: A0 */
    public static final float[] f53464A0;

    /* renamed from: A */
    public final View f53465A;

    /* renamed from: B */
    public final View f53466B;

    /* renamed from: C */
    public final TextView f53467C;

    /* renamed from: D */
    public final TextView f53468D;

    /* renamed from: E */
    public final InterfaceC9140Ja2 f53469E;

    /* renamed from: F */
    public final StringBuilder f53470F;

    /* renamed from: G */
    public final Formatter f53471G;

    /* renamed from: H */
    public final Timeline.Period f53472H;

    /* renamed from: I */
    public final Timeline.Window f53473I;

    /* renamed from: J */
    public final RunnableC12416oV0 f53474J;

    /* renamed from: K */
    public final Drawable f53475K;

    /* renamed from: L */
    public final Drawable f53476L;

    /* renamed from: M */
    public final Drawable f53477M;

    /* renamed from: N */
    public final Drawable f53478N;

    /* renamed from: O */
    public final Drawable f53479O;

    /* renamed from: P */
    public final String f53480P;

    /* renamed from: Q */
    public final String f53481Q;

    /* renamed from: R */
    public final String f53482R;

    /* renamed from: S */
    public final Drawable f53483S;

    /* renamed from: T */
    public final Drawable f53484T;

    /* renamed from: U */
    public final float f53485U;

    /* renamed from: V */
    public final float f53486V;

    /* renamed from: W */
    public final String f53487W;

    /* renamed from: a */
    public final C13125sp1 f53488a;

    /* renamed from: a0 */
    public final String f53489a0;

    /* renamed from: b */
    public final Resources f53490b;

    /* renamed from: b0 */
    public final Drawable f53491b0;

    /* renamed from: c */
    public final ViewOnClickListenerC10187ap1 f53492c;

    /* renamed from: c0 */
    public final Drawable f53493c0;

    /* renamed from: d */
    public final CopyOnWriteArrayList f53494d;

    /* renamed from: d0 */
    public final String f53495d0;

    /* renamed from: e */
    public final RecyclerView f53496e;

    /* renamed from: e0 */
    public final String f53497e0;

    /* renamed from: f */
    public final C11166gp1 f53498f;

    /* renamed from: f0 */
    public final Drawable f53499f0;

    /* renamed from: g */
    public final C10677dp1 f53500g;

    /* renamed from: g0 */
    public final Drawable f53501g0;

    /* renamed from: h */
    public final C11492ip1 f53502h;

    /* renamed from: h0 */
    public final String f53503h0;

    /* renamed from: i */
    public final C10033Zo1 f53504i;

    /* renamed from: i0 */
    public final String f53505i0;

    /* renamed from: j */
    public final C1750aQ f53506j;

    /* renamed from: j0 */
    public Player f53507j0;

    /* renamed from: k */
    public final PopupWindow f53508k;

    /* renamed from: k0 */
    public InterfaceC10350bp1 f53509k0;

    /* renamed from: l */
    public final int f53510l;

    /* renamed from: l0 */
    public boolean f53511l0;

    /* renamed from: m */
    public final ImageView f53512m;

    /* renamed from: m0 */
    public boolean f53513m0;

    /* renamed from: n */
    public final ImageView f53514n;

    /* renamed from: n0 */
    public boolean f53515n0;

    /* renamed from: o */
    public final ImageView f53516o;

    /* renamed from: o0 */
    public boolean f53517o0;

    /* renamed from: p */
    public final View f53518p;

    /* renamed from: p0 */
    public boolean f53519p0;

    /* renamed from: q */
    public final View f53520q;

    /* renamed from: q0 */
    public boolean f53521q0;

    /* renamed from: r */
    public final TextView f53522r;

    /* renamed from: r0 */
    public int f53523r0;

    /* renamed from: s */
    public final TextView f53524s;

    /* renamed from: s0 */
    public int f53525s0;

    /* renamed from: t */
    public final ImageView f53526t;

    /* renamed from: t0 */
    public int f53527t0;

    /* renamed from: u */
    public final ImageView f53528u;

    /* renamed from: u0 */
    public long[] f53529u0;

    /* renamed from: v */
    public final ImageView f53530v;

    /* renamed from: v0 */
    public boolean[] f53531v0;

    /* renamed from: w */
    public final ImageView f53532w;

    /* renamed from: w0 */
    public final long[] f53533w0;

    /* renamed from: x */
    public final ImageView f53534x;

    /* renamed from: x0 */
    public final boolean[] f53535x0;

    /* renamed from: y */
    public final ImageView f53536y;

    /* renamed from: y0 */
    public long f53537y0;

    /* renamed from: z */
    public final View f53538z;

    /* renamed from: z0 */
    public boolean f53539z0;

    static {
        MediaLibraryInfo.registerModule("media3.ui");
        f53464A0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public C12307np1(Context context, AttributeSet attributeSet) {
        super(context, null, 0);
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z8;
        boolean z9;
        int i14;
        boolean z10;
        ImageView imageView;
        int i15;
        int i16;
        int i17;
        ImageView imageView2;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        ImageView imageView3;
        boolean z15;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        ViewOnClickListenerC10187ap1 viewOnClickListenerC10187ap1;
        int i24;
        Typeface m11020a;
        boolean z16;
        this.f53517o0 = true;
        this.f53523r0 = 5000;
        this.f53527t0 = 0;
        this.f53525s0 = 200;
        int i25 = 2131558748;
        int i26 = 2131231025;
        int i27 = 2131231024;
        int i28 = 2131231035;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC10047Zv1.f19702c, 0, 0);
            try {
                i25 = obtainStyledAttributes.getResourceId(6, 2131558748);
                i26 = obtainStyledAttributes.getResourceId(12, 2131231025);
                i27 = obtainStyledAttributes.getResourceId(11, 2131231024);
                int resourceId = obtainStyledAttributes.getResourceId(10, 2131231021);
                int resourceId2 = obtainStyledAttributes.getResourceId(7, 2131231034);
                int resourceId3 = obtainStyledAttributes.getResourceId(15, 2131231026);
                i28 = obtainStyledAttributes.getResourceId(20, 2131231035);
                int resourceId4 = obtainStyledAttributes.getResourceId(9, 2131231020);
                int resourceId5 = obtainStyledAttributes.getResourceId(8, 2131231019);
                int resourceId6 = obtainStyledAttributes.getResourceId(17, 2131231028);
                int resourceId7 = obtainStyledAttributes.getResourceId(18, 2131231029);
                i = obtainStyledAttributes.getResourceId(16, 2131231027);
                i2 = obtainStyledAttributes.getResourceId(35, 2131231033);
                i3 = obtainStyledAttributes.getResourceId(34, 2131231032);
                i4 = obtainStyledAttributes.getResourceId(37, 2131231038);
                i5 = obtainStyledAttributes.getResourceId(36, 2131231037);
                int resourceId8 = obtainStyledAttributes.getResourceId(41, 2131231039);
                this.f53523r0 = obtainStyledAttributes.getInt(32, this.f53523r0);
                this.f53527t0 = obtainStyledAttributes.getInt(19, this.f53527t0);
                z3 = obtainStyledAttributes.getBoolean(29, true);
                z4 = obtainStyledAttributes.getBoolean(26, true);
                z5 = obtainStyledAttributes.getBoolean(28, true);
                z6 = obtainStyledAttributes.getBoolean(27, true);
                z2 = obtainStyledAttributes.getBoolean(30, false);
                i6 = resourceId5;
                boolean z17 = obtainStyledAttributes.getBoolean(31, false);
                boolean z18 = obtainStyledAttributes.getBoolean(33, false);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(38, this.f53525s0));
                boolean z19 = obtainStyledAttributes.getBoolean(2, true);
                obtainStyledAttributes.recycle();
                z7 = z19;
                i8 = resourceId;
                i9 = resourceId2;
                i12 = resourceId3;
                i11 = resourceId6;
                i10 = resourceId8;
                i7 = resourceId4;
                i13 = resourceId7;
                z = z17;
                z8 = z18;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i = 2131231027;
            i2 = 2131231033;
            i3 = 2131231032;
            i4 = 2131231038;
            i5 = 2131231037;
            i6 = 2131231019;
            i7 = 2131231020;
            i8 = 2131231021;
            i9 = 2131231034;
            z = false;
            z2 = false;
            z3 = true;
            z4 = true;
            z5 = true;
            z6 = true;
            z7 = true;
            i10 = 2131231039;
            i11 = 2131231028;
            i12 = 2131231026;
            i13 = 2131231029;
            z8 = false;
        }
        int i29 = i28;
        int i30 = i;
        int i31 = i2;
        LayoutInflater.from(context).inflate(i25, this);
        setDescendantFocusability(262144);
        ViewOnClickListenerC10187ap1 viewOnClickListenerC10187ap12 = new ViewOnClickListenerC10187ap1(this);
        this.f53492c = viewOnClickListenerC10187ap12;
        this.f53494d = new CopyOnWriteArrayList();
        this.f53472H = new Timeline.Period();
        this.f53473I = new Timeline.Window();
        StringBuilder sb = new StringBuilder();
        this.f53470F = sb;
        int i32 = i26;
        int i33 = i27;
        this.f53471G = new Formatter(sb, Locale.getDefault());
        this.f53529u0 = new long[0];
        this.f53531v0 = new boolean[0];
        this.f53533w0 = new long[0];
        this.f53535x0 = new boolean[0];
        this.f53474J = new RunnableC12416oV0(this, 20);
        this.f53467C = (TextView) findViewById(2131362165);
        this.f53468D = (TextView) findViewById(2131362185);
        ImageView imageView4 = (ImageView) findViewById(2131362197);
        this.f53532w = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(viewOnClickListenerC10187ap12);
        }
        ImageView imageView5 = (ImageView) findViewById(2131362171);
        this.f53534x = imageView5;
        ViewOnClickListenerC7924pv viewOnClickListenerC7924pv = new ViewOnClickListenerC7924pv(this, 12);
        if (imageView5 != null) {
            imageView5.setVisibility(8);
            imageView5.setOnClickListener(viewOnClickListenerC7924pv);
        }
        ImageView imageView6 = (ImageView) findViewById(2131362176);
        this.f53536y = imageView6;
        ViewOnClickListenerC7924pv viewOnClickListenerC7924pv2 = new ViewOnClickListenerC7924pv(this, 12);
        if (imageView6 != null) {
            imageView6.setVisibility(8);
            imageView6.setOnClickListener(viewOnClickListenerC7924pv2);
        }
        View findViewById = findViewById(2131362192);
        this.f53538z = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(viewOnClickListenerC10187ap12);
        }
        View findViewById2 = findViewById(2131362184);
        this.f53465A = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(viewOnClickListenerC10187ap12);
        }
        View findViewById3 = findViewById(2131362155);
        this.f53466B = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(viewOnClickListenerC10187ap12);
        }
        InterfaceC9140Ja2 interfaceC9140Ja2 = (InterfaceC9140Ja2) findViewById(2131362187);
        View findViewById4 = findViewById(2131362188);
        if (interfaceC9140Ja2 != null) {
            this.f53469E = interfaceC9140Ja2;
        } else if (findViewById4 != null) {
            C1616YP c1616yp = new C1616YP(context, attributeSet);
            c1616yp.setId(2131362187);
            c1616yp.setLayoutParams(findViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById4.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById4);
            viewGroup.removeView(findViewById4);
            viewGroup.addView(c1616yp, indexOfChild);
            this.f53469E = c1616yp;
        } else {
            this.f53469E = null;
        }
        InterfaceC9140Ja2 interfaceC9140Ja22 = this.f53469E;
        if (interfaceC9140Ja22 != null) {
            Assertions.checkNotNull(viewOnClickListenerC10187ap12);
            ((C1616YP) interfaceC9140Ja22).f18559x.add(viewOnClickListenerC10187ap12);
        }
        Resources resources = context.getResources();
        this.f53490b = resources;
        ImageView imageView7 = (ImageView) findViewById(2131362183);
        this.f53516o = imageView7;
        if (imageView7 != null) {
            imageView7.setOnClickListener(viewOnClickListenerC10187ap12);
        }
        ImageView imageView8 = (ImageView) findViewById(2131362186);
        this.f53512m = imageView8;
        if (imageView8 != null) {
            imageView8.setImageDrawable(Util.getDrawable(context, resources, i12));
            imageView8.setOnClickListener(viewOnClickListenerC10187ap12);
        }
        ImageView imageView9 = (ImageView) findViewById(2131362177);
        this.f53514n = imageView9;
        if (imageView9 != null) {
            imageView9.setImageDrawable(Util.getDrawable(context, resources, i8));
            imageView9.setOnClickListener(viewOnClickListenerC10187ap12);
        }
        ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
        if (context.isRestricted()) {
            int i34 = i7;
            z9 = z2;
            i14 = i34;
            imageView = imageView9;
            imageView3 = imageView8;
            z15 = z;
            z10 = z8;
            i15 = i31;
            i16 = i32;
            i17 = i3;
            i23 = i33;
            imageView2 = imageView4;
            z11 = z3;
            z12 = z4;
            z13 = z5;
            z14 = z6;
            m11020a = null;
            i18 = i11;
            i19 = i13;
            i20 = i30;
            i21 = i4;
            i22 = i5;
            i24 = i6;
            viewOnClickListenerC10187ap1 = viewOnClickListenerC10187ap12;
        } else {
            int i35 = i7;
            z9 = z2;
            i14 = i35;
            z10 = z8;
            imageView = imageView9;
            i15 = i31;
            i16 = i32;
            i17 = i3;
            imageView2 = imageView4;
            z11 = z3;
            z12 = z4;
            z13 = z5;
            z14 = z6;
            imageView3 = imageView8;
            z15 = z;
            i18 = i11;
            i19 = i13;
            i20 = i30;
            i21 = i4;
            i22 = i5;
            i23 = i33;
            viewOnClickListenerC10187ap1 = viewOnClickListenerC10187ap12;
            i24 = i6;
            m11020a = AbstractC10432cI1.m11020a(context, 2131296256, new TypedValue(), 0, null, false, false);
        }
        ImageView imageView10 = (ImageView) findViewById(2131362190);
        TextView textView = (TextView) findViewById(2131362191);
        if (imageView10 != null) {
            imageView10.setImageDrawable(Util.getDrawable(context, resources, i29));
            this.f53520q = imageView10;
            this.f53524s = null;
        } else if (textView != null) {
            textView.setTypeface(m11020a);
            this.f53524s = textView;
            this.f53520q = textView;
        } else {
            this.f53524s = null;
            this.f53520q = null;
        }
        View view = this.f53520q;
        if (view != null) {
            view.setOnClickListener(viewOnClickListenerC10187ap1);
        }
        ImageView imageView11 = (ImageView) findViewById(2131362169);
        TextView textView2 = (TextView) findViewById(2131362170);
        if (imageView11 != null) {
            imageView11.setImageDrawable(Util.getDrawable(context, resources, i9));
            this.f53518p = imageView11;
            this.f53522r = null;
        } else if (textView2 != null) {
            textView2.setTypeface(m11020a);
            this.f53522r = textView2;
            this.f53518p = textView2;
        } else {
            this.f53522r = null;
            this.f53518p = null;
        }
        View view2 = this.f53518p;
        if (view2 != null) {
            view2.setOnClickListener(viewOnClickListenerC10187ap1);
        }
        ImageView imageView12 = (ImageView) findViewById(2131362189);
        this.f53526t = imageView12;
        if (imageView12 != null) {
            imageView12.setOnClickListener(viewOnClickListenerC10187ap1);
        }
        ImageView imageView13 = (ImageView) findViewById(2131362194);
        this.f53528u = imageView13;
        if (imageView13 != null) {
            imageView13.setOnClickListener(viewOnClickListenerC10187ap1);
        }
        this.f53485U = resources.getInteger(2131427339) / 100.0f;
        this.f53486V = resources.getInteger(2131427338) / 100.0f;
        ImageView imageView14 = (ImageView) findViewById(2131362202);
        this.f53530v = imageView14;
        if (imageView14 != null) {
            imageView14.setImageDrawable(Util.getDrawable(context, resources, i10));
            m32826k(imageView14, false);
        }
        C13125sp1 c13125sp1 = new C13125sp1(this);
        this.f53488a = c13125sp1;
        c13125sp1.f57237C = z7;
        C11166gp1 c11166gp1 = new C11166gp1(this, new String[]{resources.getString(2131951827), resources.getString(2131951860)}, new Drawable[]{Util.getDrawable(context, resources, 2131231036), Util.getDrawable(context, resources, 2131231016)});
        this.f53498f = c11166gp1;
        this.f53510l = resources.getDimensionPixelSize(2131165358);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(2131558750, (ViewGroup) null);
        this.f53496e = recyclerView;
        recyclerView.setAdapter(c11166gp1);
        getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        this.f53508k = popupWindow;
        if (Util.SDK_INT < 23) {
            z16 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z16 = false;
        }
        popupWindow.setOnDismissListener(viewOnClickListenerC10187ap1);
        this.f53539z0 = true;
        this.f53506j = new C1750aQ(getResources());
        this.f53491b0 = Util.getDrawable(context, resources, i21);
        this.f53493c0 = Util.getDrawable(context, resources, i22);
        this.f53495d0 = resources.getString(2131951816);
        this.f53497e0 = resources.getString(2131951815);
        this.f53502h = new C11492ip1(this);
        this.f53504i = new C10033Zo1(this);
        this.f53500g = new C10677dp1(this, resources.getStringArray(2130903045), f53464A0);
        this.f53475K = Util.getDrawable(context, resources, i16);
        this.f53476L = Util.getDrawable(context, resources, i23);
        this.f53499f0 = Util.getDrawable(context, resources, i14);
        this.f53501g0 = Util.getDrawable(context, resources, i24);
        this.f53477M = Util.getDrawable(context, resources, i18);
        this.f53478N = Util.getDrawable(context, resources, i19);
        this.f53479O = Util.getDrawable(context, resources, i20);
        this.f53483S = Util.getDrawable(context, resources, i15);
        this.f53484T = Util.getDrawable(context, resources, i17);
        this.f53503h0 = resources.getString(2131951820);
        this.f53505i0 = resources.getString(2131951819);
        this.f53480P = resources.getString(2131951830);
        this.f53481Q = resources.getString(2131951831);
        this.f53482R = resources.getString(2131951829);
        this.f53487W = resources.getString(2131951837);
        this.f53489a0 = resources.getString(2131951836);
        c13125sp1.m34435h((ViewGroup) findViewById(2131362157), true);
        c13125sp1.m34435h(this.f53518p, z12);
        c13125sp1.m34435h(this.f53520q, z11);
        c13125sp1.m34435h(imageView3, z13);
        c13125sp1.m34435h(imageView, z14);
        c13125sp1.m34435h(imageView13, z9);
        c13125sp1.m34435h(imageView2, z15);
        c13125sp1.m34435h(imageView14, z10);
        c13125sp1.m34435h(imageView12, this.f53527t0 != 0 ? true : z16);
        addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0586Iu(this, 4));
    }

    /* renamed from: a */
    public static void m32816a(C12307np1 c12307np1) {
        String str = c12307np1.f53505i0;
        Drawable drawable = c12307np1.f53501g0;
        String str2 = c12307np1.f53503h0;
        Drawable drawable2 = c12307np1.f53499f0;
        if (c12307np1.f53509k0 == null) {
            return;
        }
        boolean z = c12307np1.f53511l0;
        c12307np1.f53511l0 = !z;
        ImageView imageView = c12307np1.f53534x;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            } else {
                imageView.setImageDrawable(drawable2);
                imageView.setContentDescription(str2);
            }
        }
        ImageView imageView2 = c12307np1.f53536y;
        boolean z2 = c12307np1.f53511l0;
        if (imageView2 == null) {
            return;
        }
        if (z2) {
            imageView2.setImageDrawable(drawable2);
            imageView2.setContentDescription(str2);
        } else {
            imageView2.setImageDrawable(drawable);
            imageView2.setContentDescription(str);
        }
    }

    /* renamed from: c */
    public static boolean m32818c(Player player, Timeline.Window window) {
        Timeline currentTimeline;
        int windowCount;
        if (!player.isCommandAvailable(17) || (windowCount = (currentTimeline = player.getCurrentTimeline()).getWindowCount()) <= 1 || windowCount > 100) {
            return false;
        }
        for (int i = 0; i < windowCount; i++) {
            if (currentTimeline.getWindow(i, window).durationUs == C1848C.TIME_UNSET) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
        Player player = this.f53507j0;
        if (player == null || !player.isCommandAvailable(13)) {
            return;
        }
        Player player2 = this.f53507j0;
        player2.setPlaybackParameters(player2.getPlaybackParameters().withSpeed(f));
    }

    /* renamed from: d */
    public final boolean m32819d(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        Player player = this.f53507j0;
        if (player == null) {
            return false;
        }
        if (keyCode != 90 && keyCode != 89 && keyCode != 85 && keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 87 && keyCode != 88) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (player.getPlaybackState() == 4 || !player.isCommandAvailable(12)) {
                return true;
            }
            player.seekForward();
            return true;
        }
        if (keyCode == 89 && player.isCommandAvailable(11)) {
            player.seekBack();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            Util.handlePlayPauseButtonAction(player, this.f53517o0);
            return true;
        }
        if (keyCode == 87) {
            if (!player.isCommandAvailable(9)) {
                return true;
            }
            player.seekToNext();
            return true;
        }
        if (keyCode == 88) {
            if (!player.isCommandAvailable(7)) {
                return true;
            }
            player.seekToPrevious();
            return true;
        }
        if (keyCode == 126) {
            Util.handlePlayButtonAction(player);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        Util.handlePauseButtonAction(player);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m32819d(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: e */
    public final void m32820e(AbstractC1898j abstractC1898j, View view) {
        this.f53496e.setAdapter(abstractC1898j);
        m32832q();
        this.f53539z0 = false;
        PopupWindow popupWindow = this.f53508k;
        popupWindow.dismiss();
        this.f53539z0 = true;
        int width = getWidth() - popupWindow.getWidth();
        int i = this.f53510l;
        popupWindow.showAsDropDown(view, width - i, (-popupWindow.getHeight()) - i);
    }

    /* renamed from: f */
    public final C11081gG1 m32821f(Tracks tracks, int i) {
        Cg2.m1353y(4, "initialCapacity");
        Object[] objArr = new Object[4];
        AbstractC12315ns0 groups = tracks.getGroups();
        int i2 = 0;
        for (int i3 = 0; i3 < groups.size(); i3++) {
            Tracks.Group group = (Tracks.Group) groups.get(i3);
            if (group.getType() == i) {
                for (int i4 = 0; i4 < group.length; i4++) {
                    if (group.isTrackSupported(i4)) {
                        Format trackFormat = group.getTrackFormat(i4);
                        if ((trackFormat.selectionFlags & 2) == 0) {
                            C11655jp1 c11655jp1 = new C11655jp1(tracks, i3, i4, this.f53506j.m9266c(trackFormat));
                            int i5 = i2 + 1;
                            if (objArr.length < i5) {
                                objArr = Arrays.copyOf(objArr, AbstractC10848es0.m29207e(objArr.length, i5));
                            }
                            objArr[i2] = c11655jp1;
                            i2 = i5;
                        }
                    }
                }
            }
        }
        return AbstractC12315ns0.m32840m(i2, objArr);
    }

    /* renamed from: g */
    public final void m32822g() {
        C13125sp1 c13125sp1 = this.f53488a;
        int i = c13125sp1.f57263z;
        if (i == 3 || i == 2) {
            return;
        }
        c13125sp1.m34433f();
        if (!c13125sp1.f57237C) {
            c13125sp1.m34436i(2);
        } else if (c13125sp1.f57263z == 1) {
            c13125sp1.f57250m.start();
        } else {
            c13125sp1.f57251n.start();
        }
    }

    public Player getPlayer() {
        return this.f53507j0;
    }

    public int getRepeatToggleModes() {
        return this.f53527t0;
    }

    public boolean getShowShuffleButton() {
        return this.f53488a.m34431b(this.f53528u);
    }

    public boolean getShowSubtitleButton() {
        return this.f53488a.m34431b(this.f53532w);
    }

    public int getShowTimeoutMs() {
        return this.f53523r0;
    }

    public boolean getShowVrButton() {
        return this.f53488a.m34431b(this.f53530v);
    }

    /* renamed from: h */
    public final boolean m32823h() {
        C13125sp1 c13125sp1 = this.f53488a;
        return c13125sp1.f57263z == 0 && c13125sp1.f57238a.m32824i();
    }

    /* renamed from: i */
    public final boolean m32824i() {
        return getVisibility() == 0;
    }

    /* renamed from: j */
    public final void m32825j() {
        m32828m();
        m32827l();
        m32831p();
        m32833r();
        m32835t();
        m32829n();
        m32834s();
    }

    /* renamed from: k */
    public final void m32826k(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.f53485U : this.f53486V);
    }

    /* renamed from: l */
    public final void m32827l() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (m32824i() && this.f53513m0) {
            Player player = this.f53507j0;
            if (player != null) {
                z = (this.f53515n0 && m32818c(player, this.f53473I)) ? player.isCommandAvailable(10) : player.isCommandAvailable(5);
                z3 = player.isCommandAvailable(7);
                z4 = player.isCommandAvailable(11);
                z5 = player.isCommandAvailable(12);
                z2 = player.isCommandAvailable(9);
            } else {
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
            }
            Resources resources = this.f53490b;
            View view = this.f53520q;
            if (z4) {
                Player player2 = this.f53507j0;
                int seekBackIncrement = (int) ((player2 != null ? player2.getSeekBackIncrement() : C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS) / 1000);
                TextView textView = this.f53524s;
                if (textView != null) {
                    textView.setText(String.valueOf(seekBackIncrement));
                }
                if (view != null) {
                    view.setContentDescription(resources.getQuantityString(2131820549, seekBackIncrement, Integer.valueOf(seekBackIncrement)));
                }
            }
            View view2 = this.f53518p;
            if (z5) {
                Player player3 = this.f53507j0;
                int seekForwardIncrement = (int) ((player3 != null ? player3.getSeekForwardIncrement() : C1848C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) / 1000);
                TextView textView2 = this.f53522r;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(seekForwardIncrement));
                }
                if (view2 != null) {
                    view2.setContentDescription(resources.getQuantityString(2131820548, seekForwardIncrement, Integer.valueOf(seekForwardIncrement)));
                }
            }
            m32826k(this.f53512m, z3);
            m32826k(view, z4);
            m32826k(view2, z5);
            m32826k(this.f53514n, z2);
            InterfaceC9140Ja2 interfaceC9140Ja2 = this.f53469E;
            if (interfaceC9140Ja2 != null) {
                ((C1616YP) interfaceC9140Ja2).setEnabled(z);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r4.f53507j0.getCurrentTimeline().isEmpty() == false) goto L26;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m32828m() {
        /*
            r4 = this;
            boolean r0 = r4.m32824i()
            if (r0 == 0) goto L59
            boolean r0 = r4.f53513m0
            if (r0 != 0) goto Lb
            goto L59
        Lb:
            android.widget.ImageView r0 = r4.f53516o
            if (r0 == 0) goto L59
            androidx.media3.common.Player r1 = r4.f53507j0
            boolean r2 = r4.f53517o0
            boolean r1 = androidx.media3.common.util.Util.shouldShowPlayButton(r1, r2)
            if (r1 == 0) goto L1c
            android.graphics.drawable.Drawable r2 = r4.f53475K
            goto L1e
        L1c:
            android.graphics.drawable.Drawable r2 = r4.f53476L
        L1e:
            if (r1 == 0) goto L24
            r1 = 2131951826(0x7f1300d2, float:1.9540077E38)
            goto L27
        L24:
            r1 = 2131951825(0x7f1300d1, float:1.9540075E38)
        L27:
            r0.setImageDrawable(r2)
            android.content.res.Resources r2 = r4.f53490b
            java.lang.String r1 = r2.getString(r1)
            r0.setContentDescription(r1)
            androidx.media3.common.Player r1 = r4.f53507j0
            if (r1 == 0) goto L55
            r2 = 1
            boolean r1 = r1.isCommandAvailable(r2)
            if (r1 == 0) goto L55
            androidx.media3.common.Player r1 = r4.f53507j0
            r3 = 17
            boolean r1 = r1.isCommandAvailable(r3)
            if (r1 == 0) goto L56
            androidx.media3.common.Player r1 = r4.f53507j0
            androidx.media3.common.Timeline r1 = r1.getCurrentTimeline()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L55
            goto L56
        L55:
            r2 = 0
        L56:
            r4.m32826k(r0, r2)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12307np1.m32828m():void");
    }

    /* renamed from: n */
    public final void m32829n() {
        C10677dp1 c10677dp1;
        Player player = this.f53507j0;
        if (player == null) {
            return;
        }
        float f = player.getPlaybackParameters().speed;
        float f2 = Float.MAX_VALUE;
        int i = 0;
        int i2 = 0;
        while (true) {
            c10677dp1 = this.f53500g;
            float[] fArr = c10677dp1.f43649j;
            if (i >= fArr.length) {
                break;
            }
            float abs = Math.abs(f - fArr[i]);
            if (abs < f2) {
                i2 = i;
                f2 = abs;
            }
            i++;
        }
        c10677dp1.f43650k = i2;
        String str = c10677dp1.f43648i[i2];
        C11166gp1 c11166gp1 = this.f53498f;
        c11166gp1.f45855j[0] = str;
        m32826k(this.f53538z, c11166gp1.m29843a(1) || c11166gp1.m29843a(0));
    }

    /* renamed from: o */
    public final void m32830o() {
        long j;
        long j2;
        if (m32824i() && this.f53513m0) {
            Player player = this.f53507j0;
            if (player == null || !player.isCommandAvailable(16)) {
                j = 0;
                j2 = 0;
            } else {
                j = player.getContentPosition() + this.f53537y0;
                j2 = player.getContentBufferedPosition() + this.f53537y0;
            }
            TextView textView = this.f53468D;
            if (textView != null && !this.f53521q0) {
                textView.setText(Util.getStringForTime(this.f53470F, this.f53471G, j));
            }
            InterfaceC9140Ja2 interfaceC9140Ja2 = this.f53469E;
            if (interfaceC9140Ja2 != null) {
                C1616YP c1616yp = (C1616YP) interfaceC9140Ja2;
                c1616yp.setPosition(j);
                c1616yp.setBufferedPosition(j2);
            }
            RunnableC12416oV0 runnableC12416oV0 = this.f53474J;
            removeCallbacks(runnableC12416oV0);
            int playbackState = player == null ? 1 : player.getPlaybackState();
            if (player != null && player.isPlaying()) {
                long min = Math.min(interfaceC9140Ja2 != null ? ((C1616YP) interfaceC9140Ja2).getPreferredUpdateDelay() : 1000L, 1000 - (j % 1000));
                float f = player.getPlaybackParameters().speed;
                postDelayed(runnableC12416oV0, Util.constrainValue(f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (long) (min / f) : 1000L, this.f53525s0, 1000L));
            } else {
                if (playbackState == 4 || playbackState == 1) {
                    return;
                }
                postDelayed(runnableC12416oV0, 1000L);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C13125sp1 c13125sp1 = this.f53488a;
        c13125sp1.f57238a.addOnLayoutChangeListener(c13125sp1.f57261x);
        this.f53513m0 = true;
        if (m32823h()) {
            c13125sp1.m34434g();
        }
        m32825j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C13125sp1 c13125sp1 = this.f53488a;
        c13125sp1.f57238a.removeOnLayoutChangeListener(c13125sp1.f57261x);
        this.f53513m0 = false;
        removeCallbacks(this.f53474J);
        c13125sp1.m34433f();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f53488a.f57239b;
        if (view != null) {
            view.layout(0, 0, i3 - i, i4 - i2);
        }
    }

    /* renamed from: p */
    public final void m32831p() {
        ImageView imageView;
        if (m32824i() && this.f53513m0 && (imageView = this.f53526t) != null) {
            if (this.f53527t0 == 0) {
                m32826k(imageView, false);
                return;
            }
            Player player = this.f53507j0;
            String str = this.f53480P;
            Drawable drawable = this.f53477M;
            if (player == null || !player.isCommandAvailable(15)) {
                m32826k(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            m32826k(imageView, true);
            int repeatMode = player.getRepeatMode();
            if (repeatMode == 0) {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            } else if (repeatMode == 1) {
                imageView.setImageDrawable(this.f53478N);
                imageView.setContentDescription(this.f53481Q);
            } else {
                if (repeatMode != 2) {
                    return;
                }
                imageView.setImageDrawable(this.f53479O);
                imageView.setContentDescription(this.f53482R);
            }
        }
    }

    /* renamed from: q */
    public final void m32832q() {
        RecyclerView recyclerView = this.f53496e;
        recyclerView.measure(0, 0);
        int width = getWidth();
        int i = this.f53510l;
        int min = Math.min(recyclerView.getMeasuredWidth(), width - (i * 2));
        PopupWindow popupWindow = this.f53508k;
        popupWindow.setWidth(min);
        popupWindow.setHeight(Math.min(getHeight() - (i * 2), recyclerView.getMeasuredHeight()));
    }

    /* renamed from: r */
    public final void m32833r() {
        ImageView imageView;
        if (m32824i() && this.f53513m0 && (imageView = this.f53528u) != null) {
            Player player = this.f53507j0;
            if (!this.f53488a.m34431b(imageView)) {
                m32826k(imageView, false);
                return;
            }
            String str = this.f53489a0;
            Drawable drawable = this.f53484T;
            if (player == null || !player.isCommandAvailable(14)) {
                m32826k(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            m32826k(imageView, true);
            if (player.getShuffleModeEnabled()) {
                drawable = this.f53483S;
            }
            imageView.setImageDrawable(drawable);
            if (player.getShuffleModeEnabled()) {
                str = this.f53487W;
            }
            imageView.setContentDescription(str);
        }
    }

    /* renamed from: s */
    public final void m32834s() {
        long j;
        int i;
        Player player = this.f53507j0;
        if (player == null) {
            return;
        }
        boolean z = this.f53515n0;
        Timeline.Window window = this.f53473I;
        boolean z2 = true;
        this.f53519p0 = z && m32818c(player, window);
        long j2 = 0;
        this.f53537y0 = 0L;
        Timeline currentTimeline = player.isCommandAvailable(17) ? player.getCurrentTimeline() : Timeline.EMPTY;
        boolean isEmpty = currentTimeline.isEmpty();
        long j3 = C1848C.TIME_UNSET;
        if (isEmpty) {
            if (player.isCommandAvailable(16)) {
                long contentDuration = player.getContentDuration();
                if (contentDuration != C1848C.TIME_UNSET) {
                    j = Util.msToUs(contentDuration);
                    i = 0;
                }
            }
            j = 0;
            i = 0;
        } else {
            int currentMediaItemIndex = player.getCurrentMediaItemIndex();
            boolean z3 = this.f53519p0;
            int i2 = z3 ? 0 : currentMediaItemIndex;
            int windowCount = z3 ? currentTimeline.getWindowCount() - 1 : currentMediaItemIndex;
            long j4 = 0;
            i = 0;
            while (true) {
                if (i2 > windowCount) {
                    break;
                }
                boolean z4 = z2;
                long j5 = j2;
                if (i2 == currentMediaItemIndex) {
                    this.f53537y0 = Util.usToMs(j4);
                }
                currentTimeline.getWindow(i2, window);
                if (window.durationUs == j3) {
                    Assertions.checkState(this.f53519p0 ^ z4);
                    break;
                }
                int i3 = window.firstPeriodIndex;
                while (i3 <= window.lastPeriodIndex) {
                    Timeline.Period period = this.f53472H;
                    currentTimeline.getPeriod(i3, period);
                    int removedAdGroupCount = period.getRemovedAdGroupCount();
                    long j6 = j3;
                    int adGroupCount = period.getAdGroupCount();
                    while (removedAdGroupCount < adGroupCount) {
                        long adGroupTimeUs = period.getAdGroupTimeUs(removedAdGroupCount);
                        int i4 = i3;
                        if (adGroupTimeUs == Long.MIN_VALUE) {
                            long j7 = period.durationUs;
                            if (j7 == j6) {
                                removedAdGroupCount++;
                                i3 = i4;
                            } else {
                                adGroupTimeUs = j7;
                            }
                        }
                        long positionInWindowUs = period.getPositionInWindowUs() + adGroupTimeUs;
                        if (positionInWindowUs >= j5) {
                            long[] jArr = this.f53529u0;
                            if (i == jArr.length) {
                                int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                this.f53529u0 = Arrays.copyOf(jArr, length);
                                this.f53531v0 = Arrays.copyOf(this.f53531v0, length);
                            }
                            this.f53529u0[i] = Util.usToMs(positionInWindowUs + j4);
                            this.f53531v0[i] = period.hasPlayedAdGroup(removedAdGroupCount);
                            i++;
                        }
                        removedAdGroupCount++;
                        i3 = i4;
                    }
                    i3++;
                    j3 = j6;
                }
                j4 += window.durationUs;
                i2++;
                j2 = j5;
                z2 = true;
            }
            j = j4;
        }
        long usToMs = Util.usToMs(j);
        TextView textView = this.f53467C;
        if (textView != null) {
            textView.setText(Util.getStringForTime(this.f53470F, this.f53471G, usToMs));
        }
        InterfaceC9140Ja2 interfaceC9140Ja2 = this.f53469E;
        if (interfaceC9140Ja2 != null) {
            ((C1616YP) interfaceC9140Ja2).setDuration(usToMs);
            long[] jArr2 = this.f53533w0;
            int length2 = jArr2.length;
            int i5 = i + length2;
            long[] jArr3 = this.f53529u0;
            if (i5 > jArr3.length) {
                this.f53529u0 = Arrays.copyOf(jArr3, i5);
                this.f53531v0 = Arrays.copyOf(this.f53531v0, i5);
            }
            System.arraycopy(jArr2, 0, this.f53529u0, i, length2);
            System.arraycopy(this.f53535x0, 0, this.f53531v0, i, length2);
            long[] jArr4 = this.f53529u0;
            boolean[] zArr = this.f53531v0;
            C1616YP c1616yp = (C1616YP) interfaceC9140Ja2;
            c1616yp.getClass();
            Assertions.checkArgument(i5 == 0 || !(jArr4 == null || zArr == null));
            c1616yp.f18533M = i5;
            c1616yp.f18534N = jArr4;
            c1616yp.f18535O = zArr;
            c1616yp.m8604e();
        }
        m32830o();
    }

    public void setAnimationEnabled(boolean z) {
        this.f53488a.f57237C = z;
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(InterfaceC10350bp1 interfaceC10350bp1) {
        this.f53509k0 = interfaceC10350bp1;
        boolean z = interfaceC10350bp1 != null;
        ImageView imageView = this.f53534x;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        boolean z2 = interfaceC10350bp1 != null;
        ImageView imageView2 = this.f53536y;
        if (imageView2 == null) {
            return;
        }
        if (z2) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public void setPlayer(Player player) {
        Assertions.checkState(Looper.myLooper() == Looper.getMainLooper());
        Assertions.checkArgument(player == null || player.getApplicationLooper() == Looper.getMainLooper());
        Player player2 = this.f53507j0;
        if (player2 == player) {
            return;
        }
        ViewOnClickListenerC10187ap1 viewOnClickListenerC10187ap1 = this.f53492c;
        if (player2 != null) {
            player2.removeListener(viewOnClickListenerC10187ap1);
        }
        this.f53507j0 = player;
        if (player != null) {
            player.addListener(viewOnClickListenerC10187ap1);
        }
        m32825j();
    }

    public void setProgressUpdateListener(InterfaceC10840ep1 interfaceC10840ep1) {
    }

    public void setRepeatToggleModes(int i) {
        this.f53527t0 = i;
        Player player = this.f53507j0;
        if (player != null && player.isCommandAvailable(15)) {
            int repeatMode = this.f53507j0.getRepeatMode();
            if (i == 0 && repeatMode != 0) {
                this.f53507j0.setRepeatMode(0);
            } else if (i == 1 && repeatMode == 2) {
                this.f53507j0.setRepeatMode(1);
            } else if (i == 2 && repeatMode == 1) {
                this.f53507j0.setRepeatMode(2);
            }
        }
        this.f53488a.m34435h(this.f53526t, i != 0);
        m32831p();
    }

    public void setShowFastForwardButton(boolean z) {
        this.f53488a.m34435h(this.f53518p, z);
        m32827l();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.f53515n0 = z;
        m32834s();
    }

    public void setShowNextButton(boolean z) {
        this.f53488a.m34435h(this.f53514n, z);
        m32827l();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.f53517o0 = z;
        m32828m();
    }

    public void setShowPreviousButton(boolean z) {
        this.f53488a.m34435h(this.f53512m, z);
        m32827l();
    }

    public void setShowRewindButton(boolean z) {
        this.f53488a.m34435h(this.f53520q, z);
        m32827l();
    }

    public void setShowShuffleButton(boolean z) {
        this.f53488a.m34435h(this.f53528u, z);
        m32833r();
    }

    public void setShowSubtitleButton(boolean z) {
        this.f53488a.m34435h(this.f53532w, z);
    }

    public void setShowTimeoutMs(int i) {
        this.f53523r0 = i;
        if (m32823h()) {
            this.f53488a.m34434g();
        }
    }

    public void setShowVrButton(boolean z) {
        this.f53488a.m34435h(this.f53530v, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f53525s0 = Util.constrainValue(i, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f53530v;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            m32826k(imageView, onClickListener != null);
        }
    }

    /* renamed from: t */
    public final void m32835t() {
        C11492ip1 c11492ip1 = this.f53502h;
        c11492ip1.getClass();
        List list = Collections.EMPTY_LIST;
        c11492ip1.f51857i = list;
        C10033Zo1 c10033Zo1 = this.f53504i;
        c10033Zo1.getClass();
        c10033Zo1.f51857i = list;
        Player player = this.f53507j0;
        ImageView imageView = this.f53532w;
        if (player != null && player.isCommandAvailable(30) && this.f53507j0.isCommandAvailable(29)) {
            Tracks currentTracks = this.f53507j0.getCurrentTracks();
            C11081gG1 m32821f = m32821f(currentTracks, 1);
            c10033Zo1.f51857i = m32821f;
            C12307np1 c12307np1 = c10033Zo1.f19599k;
            Player player2 = c12307np1.f53507j0;
            C11166gp1 c11166gp1 = c12307np1.f53498f;
            TrackSelectionParameters trackSelectionParameters = ((Player) Assertions.checkNotNull(player2)).getTrackSelectionParameters();
            if (!m32821f.isEmpty()) {
                if (c10033Zo1.m9065d(trackSelectionParameters)) {
                    int i = 0;
                    while (true) {
                        if (i >= m32821f.f45493d) {
                            break;
                        }
                        C11655jp1 c11655jp1 = (C11655jp1) m32821f.get(i);
                        if (c11655jp1.f50383a.isTrackSelected(c11655jp1.f50384b)) {
                            c11166gp1.f45855j[1] = c11655jp1.f50385c;
                            break;
                        }
                        i++;
                    }
                } else {
                    c11166gp1.f45855j[1] = c12307np1.getResources().getString(2131951858);
                }
            } else {
                c11166gp1.f45855j[1] = c12307np1.getResources().getString(2131951859);
            }
            if (this.f53488a.m34431b(imageView)) {
                c11492ip1.m31333d(m32821f(currentTracks, 3));
            } else {
                c11492ip1.m31333d(C11081gG1.f45491e);
            }
        }
        m32826k(imageView, c11492ip1.getItemCount() > 0);
        C11166gp1 c11166gp12 = this.f53498f;
        m32826k(this.f53538z, c11166gp12.m29843a(1) || c11166gp12.m29843a(0));
    }
}
