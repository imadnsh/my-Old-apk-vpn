package com.facebook.yoga;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import p000.AbstractC0804Lz;
import p000.AbstractC9327Mm1;
import p000.DC1;
import p000.EC1;
import p000.EnumC10372bw2;
import p000.InterfaceC10209aw2;
import p000.InterfaceC7613lV;
import p000.Yv2;
import p000.Zv2;

@InterfaceC7613lV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class YogaNodeJNIBase implements Cloneable {

    /* renamed from: a */
    public YogaNodeJNIBase f26893a;

    @InterfaceC7613lV
    private float[] arr;

    /* renamed from: b */
    public Yv2 f26894b;

    /* renamed from: c */
    public ArrayList f26895c;

    /* renamed from: d */
    public InterfaceC10209aw2 f26896d;

    /* renamed from: e */
    public DC1 f26897e;

    /* renamed from: f */
    public long f26898f;

    /* renamed from: g */
    public boolean f26899g;

    @InterfaceC7613lV
    private int mLayoutDirection;

    public YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.f26899g = true;
        if (j == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f26898f = j;
    }

    /* renamed from: k */
    public static YogaValue m16291k(long j) {
        int i;
        float intBitsToFloat = Float.intBitsToFloat((int) j);
        int i2 = (int) (j >> 32);
        switch (i2) {
            case 0:
                i = 1;
                break;
            case 1:
                i = 2;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 5;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 7;
                break;
            default:
                throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i2, "Unknown enum value: "));
        }
        return new YogaValue(intBitsToFloat, i);
    }

    @InterfaceC7613lV
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i) {
        ArrayList arrayList = this.f26895c;
        if (arrayList == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        arrayList.remove(i);
        this.f26895c.add(i, yogaNodeJNIBase);
        yogaNodeJNIBase.f26893a = this;
        return yogaNodeJNIBase.f26898f;
    }

    /* renamed from: a */
    public final Zv2 m16292a() {
        float[] fArr = this.arr;
        int i = fArr != null ? (int) fArr[5] : this.mLayoutDirection;
        if (i == 0) {
            return Zv2.f19704a;
        }
        if (i == 1) {
            return Zv2.f19705b;
        }
        if (i == 2) {
            return Zv2.f19706c;
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Unknown enum value: "));
    }

    /* renamed from: b */
    public final float m16293b() {
        float[] fArr = this.arr;
        return fArr != null ? fArr[2] : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @InterfaceC7613lV
    public final float baseline(float f, float f2) {
        EC1 ec1 = this.f26897e.f2523a;
        SpannableStringBuilder spannableStringBuilder = ec1.f3225a0;
        if (spannableStringBuilder == null) {
            throw new IllegalStateException("Spannable element has not been prepared in onBeforeLayout");
        }
        Layout m1840K = ec1.m1840K(spannableStringBuilder, f, EnumC10372bw2.f22165b);
        return m1840K.getLineBaseline(m1840K.getLineCount() - 1);
    }

    /* renamed from: c */
    public final float m16294c(int i) {
        float[] fArr = this.arr;
        if (fArr == null) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        int i2 = (int) fArr[0];
        if ((i2 & 2) != 2) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        int i3 = (i2 & 1) != 1 ? 4 : 0;
        int i4 = 10 - i3;
        int m4582A = AbstractC0804Lz.m4582A(i);
        if (m4582A == 0) {
            return this.arr[i4];
        }
        if (m4582A == 1) {
            return this.arr[11 - i3];
        }
        if (m4582A == 2) {
            return this.arr[12 - i3];
        }
        if (m4582A == 3) {
            return this.arr[13 - i3];
        }
        Zv2 zv2 = Zv2.f19706c;
        if (m4582A == 4) {
            return m16292a() == zv2 ? this.arr[12 - i3] : this.arr[i4];
        }
        if (m4582A == 5) {
            return m16292a() == zv2 ? this.arr[i4] : this.arr[12 - i3];
        }
        throw new IllegalArgumentException("Cannot get layout paddings of multi-edge shorthands");
    }

    /* renamed from: d */
    public final float m16295d() {
        float[] fArr = this.arr;
        return fArr != null ? fArr[1] : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: e */
    public final float m16296e() {
        float[] fArr = this.arr;
        return fArr != null ? fArr[3] : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: f */
    public final float m16297f() {
        float[] fArr = this.arr;
        return fArr != null ? fArr[4] : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: g */
    public final boolean m16298g() {
        float[] fArr = this.arr;
        return fArr != null ? (((int) fArr[0]) & 16) == 16 : this.f26899g;
    }

    /* renamed from: h */
    public final void m16299h() {
        float[] fArr = this.arr;
        if (fArr != null) {
            fArr[0] = ((int) fArr[0]) & (-17);
        }
        this.f26899g = false;
    }

    /* renamed from: i */
    public final void m16300i(int i) {
        ArrayList arrayList = this.f26895c;
        if (arrayList == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.remove(i);
        yogaNodeJNIBase.f26893a = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.f26898f, yogaNodeJNIBase.f26898f);
    }

    /* renamed from: j */
    public final void m16301j() {
        this.f26896d = null;
        this.f26897e = null;
        this.arr = null;
        this.f26899g = true;
        this.mLayoutDirection = 0;
        YogaNative.jni_YGNodeResetJNI(this.f26898f);
    }

    @InterfaceC7613lV
    public final long measure(float f, int i, float f2, int i2) {
        InterfaceC10209aw2 interfaceC10209aw2 = this.f26896d;
        if (interfaceC10209aw2 != null) {
            return interfaceC10209aw2.mo118g(this, f, EnumC10372bw2.m10807a(i), f2, EnumC10372bw2.m10807a(i2));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }
}
