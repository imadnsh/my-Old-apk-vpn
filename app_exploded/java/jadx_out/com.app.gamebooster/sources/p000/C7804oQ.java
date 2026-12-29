package p000;

import android.content.Context;
import android.media.AudioManager;
import android.media.Spatializer;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: oQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7804oQ extends AbstractC10623dW0 {

    /* renamed from: j */
    public static final AbstractC8883Eg1 f53974j = new C0604JA(new C8579za(5));

    /* renamed from: c */
    public final Object f53975c;

    /* renamed from: d */
    public final Context f53976d;

    /* renamed from: e */
    public final C1207S5 f53977e;

    /* renamed from: f */
    public final boolean f53978f;

    /* renamed from: g */
    public C6693hQ f53979g;

    /* renamed from: h */
    public final C7469jQ f53980h;

    /* renamed from: i */
    public AudioAttributes f53981i;

    public C7804oQ(Context context) {
        Spatializer spatializer;
        C1207S5 c1207s5 = new C1207S5();
        String str = C6693hQ.f46267j;
        C6693hQ c6693hQ = new C6693hQ(new C6627gQ(context));
        this.f53975c = new Object();
        C7469jQ c7469jQ = null;
        this.f53976d = context != null ? context.getApplicationContext() : null;
        this.f53977e = c1207s5;
        this.f53979g = c6693hQ;
        this.f53981i = AudioAttributes.DEFAULT;
        boolean z = context != null && Util.isTv(context);
        this.f53978f = z;
        if (!z && context != null && Util.SDK_INT >= 32) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                spatializer = audioManager.getSpatializer();
                c7469jQ = new C7469jQ(spatializer);
            }
            this.f53980h = c7469jQ;
        }
        if (this.f53979g.f46288e && context == null) {
            Log.m10132w("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    /* renamed from: b */
    public static void m32984b(Vc2 vc2, C6693hQ c6693hQ, HashMap hashMap) {
        TrackSelectionOverride trackSelectionOverride;
        for (int i = 0; i < vc2.f16375a; i++) {
            TrackSelectionOverride trackSelectionOverride2 = (TrackSelectionOverride) c6693hQ.overrides.get(vc2.m7690a(i));
            if (trackSelectionOverride2 != null && ((trackSelectionOverride = (TrackSelectionOverride) hashMap.get(Integer.valueOf(trackSelectionOverride2.getType()))) == null || (trackSelectionOverride.trackIndices.isEmpty() && !trackSelectionOverride2.trackIndices.isEmpty()))) {
                hashMap.put(Integer.valueOf(trackSelectionOverride2.getType()), trackSelectionOverride2);
            }
        }
    }

    /* renamed from: c */
    public static int m32985c(Format format, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(format.language)) {
            return 4;
        }
        String m32986f = m32986f(str);
        String m32986f2 = m32986f(format.language);
        if (m32986f2 == null || m32986f == null) {
            return (z && m32986f2 == null) ? 1 : 0;
        }
        if (m32986f2.startsWith(m32986f) || m32986f.startsWith(m32986f2)) {
            return 3;
        }
        return Util.splitAtFirst(m32986f2, "-")[0].equals(Util.splitAtFirst(m32986f, "-")[0]) ? 2 : 0;
    }

    /* renamed from: f */
    public static String m32986f(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C1848C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    /* renamed from: g */
    public static boolean m32987g(C6693hQ c6693hQ, int i, Format format) {
        if ((i & 3584) == 0) {
            return false;
        }
        TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences = c6693hQ.audioOffloadPreferences;
        if (audioOffloadPreferences.isSpeedChangeSupportRequired && (i & 2048) == 0) {
            return false;
        }
        if (audioOffloadPreferences.isGaplessSupportRequired) {
            boolean z = (format.encoderDelay == 0 && format.encoderPadding == 0) ? false : true;
            boolean z2 = (i & 1024) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public static Pair m32988h(int i, C10459cW0 c10459cW0, int[][][] iArr, InterfaceC7606lQ interfaceC7606lQ, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        C10459cW0 c10459cW02 = c10459cW0;
        ArrayList arrayList = new ArrayList();
        int i3 = c10459cW02.f22559a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == c10459cW02.f22560b[i4]) {
                Vc2 vc2 = c10459cW02.f22561c[i4];
                for (int i5 = 0; i5 < vc2.f16375a; i5++) {
                    TrackGroup m7690a = vc2.m7690a(i5);
                    C11081gG1 mo10649a = interfaceC7606lQ.mo10649a(i4, m7690a, iArr[i4][i5]);
                    boolean[] zArr = new boolean[m7690a.length];
                    int i6 = 0;
                    while (i6 < m7690a.length) {
                        AbstractC7674mQ abstractC7674mQ = (AbstractC7674mQ) mo10649a.get(i6);
                        int mo28815a = abstractC7674mQ.mo28815a();
                        if (zArr[i6] || mo28815a == 0) {
                            i2 = i3;
                        } else {
                            if (mo28815a == 1) {
                                randomAccess = AbstractC12315ns0.m32846u(abstractC7674mQ);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(abstractC7674mQ);
                                int i7 = i6 + 1;
                                while (i7 < m7690a.length) {
                                    AbstractC7674mQ abstractC7674mQ2 = (AbstractC7674mQ) mo10649a.get(i7);
                                    int i8 = i3;
                                    if (abstractC7674mQ2.mo28815a() == 2 && abstractC7674mQ.mo28816b(abstractC7674mQ2)) {
                                        arrayList2.add(abstractC7674mQ2);
                                        zArr[i7] = true;
                                    }
                                    i7++;
                                    i3 = i8;
                                }
                                randomAccess = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccess);
                        }
                        i6++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            c10459cW02 = c10459cW0;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            iArr2[i9] = ((AbstractC7674mQ) list.get(i9)).f52463c;
        }
        AbstractC7674mQ abstractC7674mQ3 = (AbstractC7674mQ) list.get(0);
        return Pair.create(new C10394c40(0, abstractC7674mQ3.f52462b, iArr2), Integer.valueOf(abstractC7674mQ3.f52461a));
    }

    @Override // p000.AbstractC10968fd2
    /* renamed from: a */
    public final void mo29493a(AudioAttributes audioAttributes) {
        boolean equals;
        synchronized (this.f53975c) {
            equals = this.f53981i.equals(audioAttributes);
            this.f53981i = audioAttributes;
        }
        if (equals) {
            return;
        }
        m32990e();
    }

    /* renamed from: d */
    public final C6693hQ m32989d() {
        C6693hQ c6693hQ;
        synchronized (this.f53975c) {
            c6693hQ = this.f53979g;
        }
        return c6693hQ;
    }

    /* renamed from: e */
    public final void m32990e() {
        boolean z;
        InterfaceC10805ed2 interfaceC10805ed2;
        C7469jQ c7469jQ;
        synchronized (this.f53975c) {
            try {
                z = this.f53979g.f46288e && !this.f53978f && Util.SDK_INT >= 32 && (c7469jQ = this.f53980h) != null && c7469jQ.f49989b;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (interfaceC10805ed2 = this.f45084a) == null) {
            return;
        }
        interfaceC10805ed2.onTrackSelectionsInvalidated();
    }

    /* renamed from: i */
    public final void m32991i(C6693hQ c6693hQ) {
        boolean equals;
        Assertions.checkNotNull(c6693hQ);
        synchronized (this.f53975c) {
            equals = this.f53979g.equals(c6693hQ);
            this.f53979g = c6693hQ;
        }
        if (equals) {
            return;
        }
        if (c6693hQ.f46288e && this.f53976d == null) {
            Log.m10132w("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        InterfaceC10805ed2 interfaceC10805ed2 = this.f45084a;
        if (interfaceC10805ed2 != null) {
            interfaceC10805ed2.onTrackSelectionsInvalidated();
        }
    }
}
