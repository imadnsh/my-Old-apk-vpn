package p000;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: k02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11689k02 {

    /* renamed from: a */
    public int f50534a;

    /* renamed from: b */
    public InterfaceC0149CG f50535b;

    /* renamed from: c */
    public int[][] f50536c = new int[10][];

    /* renamed from: d */
    public InterfaceC0149CG[] f50537d = new InterfaceC0149CG[10];

    /* renamed from: b */
    public static C11689k02 m31832b(InterfaceC0149CG interfaceC0149CG) {
        C11689k02 c11689k02 = new C11689k02();
        c11689k02.m31833a(StateSet.WILD_CARD, interfaceC0149CG);
        return c11689k02;
    }

    /* renamed from: a */
    public final void m31833a(int[] iArr, InterfaceC0149CG interfaceC0149CG) {
        int i = this.f50534a;
        if (i == 0 || iArr.length == 0) {
            this.f50535b = interfaceC0149CG;
        }
        int[][] iArr2 = this.f50536c;
        if (i >= iArr2.length) {
            int i2 = i + 10;
            int[][] iArr3 = new int[i2][];
            System.arraycopy(iArr2, 0, iArr3, 0, i);
            this.f50536c = iArr3;
            InterfaceC0149CG[] interfaceC0149CGArr = new InterfaceC0149CG[i2];
            System.arraycopy(this.f50537d, 0, interfaceC0149CGArr, 0, i);
            this.f50537d = interfaceC0149CGArr;
        }
        int[][] iArr4 = this.f50536c;
        int i3 = this.f50534a;
        iArr4[i3] = iArr;
        this.f50537d[i3] = interfaceC0149CG;
        this.f50534a = i3 + 1;
    }

    /* renamed from: c */
    public final InterfaceC0149CG m31834c(int[] iArr) {
        int i;
        int[][] iArr2 = this.f50536c;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = -1;
            if (i3 >= this.f50534a) {
                i3 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                break;
            }
            i3++;
        }
        if (i3 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int[][] iArr4 = this.f50536c;
            while (true) {
                if (i2 >= this.f50534a) {
                    break;
                }
                if (StateSet.stateSetMatches(iArr4[i2], iArr3)) {
                    i = i2;
                    break;
                }
                i2++;
            }
            i3 = i;
        }
        return i3 < 0 ? this.f50535b : this.f50537d[i3];
    }

    /* renamed from: d */
    public final void m31835d(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = AbstractC9615Rv1.f13473F;
                TypedArray obtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                InterfaceC0149CG m1517h = DS1.m1517h(obtainAttributes, 5, new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                obtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != 2130968992) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i] = attributeNameResource;
                        i = i3;
                    }
                }
                m31833a(StateSet.trimStateSet(iArr2, i), m1517h);
            }
        }
    }
}
