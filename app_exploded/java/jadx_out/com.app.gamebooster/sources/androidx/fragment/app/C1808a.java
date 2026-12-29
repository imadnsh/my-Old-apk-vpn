package androidx.fragment.app;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import p000.AbstractC10476cd0;
import p000.AbstractC13577vd0;
import p000.AbstractC13903xd0;
import p000.C13740wd0;
import p000.C14040yS0;
import p000.GD0;
import p000.InterfaceC11944ld0;

/* renamed from: androidx.fragment.app.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1808a extends AbstractC13903xd0 implements InterfaceC11944ld0 {

    /* renamed from: r */
    public final AbstractC1831x f20964r;

    /* renamed from: s */
    public boolean f20965s;

    /* renamed from: t */
    public int f20966t;

    public C1808a(AbstractC1831x abstractC1831x) {
        abstractC1831x.m9851J();
        AbstractC10476cd0 abstractC10476cd0 = abstractC1831x.f21066w;
        if (abstractC10476cd0 != null) {
            abstractC10476cd0.f22651b.getClassLoader();
        }
        this.f60475a = new ArrayList();
        this.f60482h = true;
        this.f60490p = false;
        this.f20966t = -1;
        this.f20964r = abstractC1831x;
    }

    @Override // p000.InterfaceC11944ld0
    /* renamed from: a */
    public final boolean mo9802a(ArrayList arrayList, ArrayList arrayList2) {
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f60481g) {
            return true;
        }
        this.f20964r.f21047d.add(this);
        return true;
    }

    @Override // p000.AbstractC13903xd0
    /* renamed from: c */
    public final void mo9803c(int i, AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, String str, int i2) {
        String str2 = abstractComponentCallbacksC1822o.mPreviousWho;
        if (str2 != null) {
            AbstractC13577vd0.m35179c(abstractComponentCallbacksC1822o, str2);
        }
        Class<?> cls = abstractComponentCallbacksC1822o.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = abstractComponentCallbacksC1822o.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(abstractComponentCallbacksC1822o);
                sb.append(": was ");
                throw new IllegalStateException(GD0.m2530l(abstractComponentCallbacksC1822o.mTag, " now ", sb, str));
            }
            abstractComponentCallbacksC1822o.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + abstractComponentCallbacksC1822o + " with tag " + str + " to container view with no id");
            }
            int i3 = abstractComponentCallbacksC1822o.mFragmentId;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + abstractComponentCallbacksC1822o + ": was " + abstractComponentCallbacksC1822o.mFragmentId + " now " + i);
            }
            abstractComponentCallbacksC1822o.mFragmentId = i;
            abstractComponentCallbacksC1822o.mContainerId = i;
        }
        m35812b(new C13740wd0(abstractComponentCallbacksC1822o, i2));
        abstractComponentCallbacksC1822o.mFragmentManager = this.f20964r;
    }

    /* renamed from: f */
    public final void m9804f(int i) {
        ArrayList arrayList = this.f60475a;
        if (this.f60481g) {
            if (AbstractC1831x.m9841M(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                C13740wd0 c13740wd0 = (C13740wd0) arrayList.get(i2);
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c13740wd0.f59827b;
                if (abstractComponentCallbacksC1822o != null) {
                    abstractComponentCallbacksC1822o.mBackStackNesting += i;
                    if (AbstractC1831x.m9841M(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + c13740wd0.f59827b + " to " + c13740wd0.f59827b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* renamed from: g */
    public final void m9805g() {
        ArrayList arrayList = this.f60475a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            C13740wd0 c13740wd0 = (C13740wd0) arrayList.get(size);
            if (c13740wd0.f59828c) {
                if (c13740wd0.f59826a == 8) {
                    c13740wd0.f59828c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = c13740wd0.f59827b.mContainerId;
                    c13740wd0.f59826a = 2;
                    c13740wd0.f59828c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        C13740wd0 c13740wd02 = (C13740wd0) arrayList.get(i2);
                        if (c13740wd02.f59828c && c13740wd02.f59827b.mContainerId == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* renamed from: h */
    public final int m9806h(boolean z, boolean z2) {
        if (this.f20965s) {
            throw new IllegalStateException("commit already called");
        }
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C14040yS0());
            m9808j("  ", printWriter, true);
            printWriter.close();
        }
        this.f20965s = true;
        boolean z3 = this.f60481g;
        AbstractC1831x abstractC1831x = this.f20964r;
        if (z3) {
            this.f20966t = abstractC1831x.f21054k.getAndIncrement();
        } else {
            this.f20966t = -1;
        }
        if (z2) {
            abstractC1831x.m9896x(this, z);
        }
        return this.f20966t;
    }

    /* renamed from: i */
    public final void m9807i() {
        if (this.f60481g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f60482h = false;
        this.f20964r.m9845A(this, true);
    }

    /* renamed from: j */
    public final void m9808j(String str, PrintWriter printWriter, boolean z) {
        String str2;
        ArrayList arrayList = this.f60475a;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f60483i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f20966t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f20965s);
            if (this.f60480f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f60480f));
            }
            if (this.f60476b != 0 || this.f60477c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f60476b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f60477c));
            }
            if (this.f60478d != 0 || this.f60479e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f60478d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f60479e));
            }
            if (this.f60484j != 0 || this.f60485k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f60484j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f60485k);
            }
            if (this.f60486l != 0 || this.f60487m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f60486l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f60487m);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C13740wd0 c13740wd0 = (C13740wd0) arrayList.get(i);
            switch (c13740wd0.f59826a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + c13740wd0.f59826a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(c13740wd0.f59827b);
            if (z) {
                if (c13740wd0.f59829d != 0 || c13740wd0.f59830e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c13740wd0.f59829d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c13740wd0.f59830e));
                }
                if (c13740wd0.f59831f != 0 || c13740wd0.f59832g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c13740wd0.f59831f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c13740wd0.f59832g));
                }
            }
        }
    }

    /* renamed from: k */
    public final C1808a m9809k(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        AbstractC1831x abstractC1831x = abstractComponentCallbacksC1822o.mFragmentManager;
        if (abstractC1831x == null || abstractC1831x == this.f20964r) {
            m35812b(new C13740wd0(abstractComponentCallbacksC1822o, 3));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + abstractComponentCallbacksC1822o.toString() + " is already attached to a FragmentManager.");
    }

    /* renamed from: l */
    public final C1808a m9810l(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        AbstractC1831x abstractC1831x = abstractComponentCallbacksC1822o.mFragmentManager;
        if (abstractC1831x == null || abstractC1831x == this.f20964r) {
            m35812b(new C13740wd0(abstractComponentCallbacksC1822o, 8));
            return this;
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + abstractComponentCallbacksC1822o.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f20966t >= 0) {
            sb.append(" #");
            sb.append(this.f20966t);
        }
        if (this.f60483i != null) {
            sb.append(" ");
            sb.append(this.f60483i);
        }
        sb.append("}");
        return sb.toString();
    }
}
