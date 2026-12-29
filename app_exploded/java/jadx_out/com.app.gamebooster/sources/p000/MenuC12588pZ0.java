package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: pZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MenuC12588pZ0 implements Menu {

    /* renamed from: y */
    public static final int[] f54885y = {1, 4, 5, 3, 2, 0};

    /* renamed from: a */
    public final Context f54886a;

    /* renamed from: b */
    public final Resources f54887b;

    /* renamed from: c */
    public boolean f54888c;

    /* renamed from: d */
    public final boolean f54889d;

    /* renamed from: e */
    public InterfaceC12259nZ0 f54890e;

    /* renamed from: f */
    public final ArrayList f54891f;

    /* renamed from: g */
    public final ArrayList f54892g;

    /* renamed from: h */
    public boolean f54893h;

    /* renamed from: i */
    public final ArrayList f54894i;

    /* renamed from: j */
    public final ArrayList f54895j;

    /* renamed from: k */
    public boolean f54896k;

    /* renamed from: m */
    public CharSequence f54898m;

    /* renamed from: n */
    public Drawable f54899n;

    /* renamed from: o */
    public View f54900o;

    /* renamed from: v */
    public C13566vZ0 f54907v;

    /* renamed from: x */
    public boolean f54909x;

    /* renamed from: l */
    public int f54897l = 0;

    /* renamed from: p */
    public boolean f54901p = false;

    /* renamed from: q */
    public boolean f54902q = false;

    /* renamed from: r */
    public boolean f54903r = false;

    /* renamed from: s */
    public boolean f54904s = false;

    /* renamed from: t */
    public final ArrayList f54905t = new ArrayList();

    /* renamed from: u */
    public final CopyOnWriteArrayList f54906u = new CopyOnWriteArrayList();

    /* renamed from: w */
    public boolean f54908w = false;

    public MenuC12588pZ0(Context context) {
        boolean z;
        boolean z2 = false;
        this.f54886a = context;
        Resources resources = context.getResources();
        this.f54887b = resources;
        this.f54891f = new ArrayList();
        this.f54892g = new ArrayList();
        this.f54893h = true;
        this.f54894i = new ArrayList();
        this.f54895j = new ArrayList();
        this.f54896k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                z = AbstractC7595lF.m32184t(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                z = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (z) {
                z2 = true;
            }
        }
        this.f54889d = z2;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* renamed from: a */
    public C13566vZ0 mo28999a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i6 = (f54885y[i5] << 16) | (65535 & i3);
        C13566vZ0 c13566vZ0 = new C13566vZ0(this, i, i2, i3, i6, charSequence, this.f54897l);
        ArrayList arrayList = this.f54891f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i4 = 0;
                break;
            }
            if (((C13566vZ0) arrayList.get(size)).f59118d <= i6) {
                i4 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i4, c13566vZ0);
        m33305p(true);
        return c13566vZ0;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return mo28999a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f54886a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            C13566vZ0 mo28999a = mo28999a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            mo28999a.setIcon(resolveInfo.loadIcon(packageManager));
            mo28999a.f59121g = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = mo28999a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* renamed from: b */
    public final void m33299b(IZ0 iz0, Context context) {
        this.f54906u.add(new WeakReference(iz0));
        iz0.mo212k(context, this);
        this.f54896k = true;
    }

    /* renamed from: c */
    public final void m33300c(boolean z) {
        if (this.f54904s) {
            return;
        }
        this.f54904s = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f54906u;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            IZ0 iz0 = (IZ0) weakReference.get();
            if (iz0 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                iz0.mo1910c(this, z);
            }
        }
        this.f54904s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        C13566vZ0 c13566vZ0 = this.f54907v;
        if (c13566vZ0 != null) {
            mo6896d(c13566vZ0);
        }
        this.f54891f.clear();
        m33305p(true);
    }

    public final void clearHeader() {
        this.f54899n = null;
        this.f54898m = null;
        this.f54900o = null;
        m33305p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m33300c(true);
    }

    /* renamed from: d */
    public boolean mo6896d(C13566vZ0 c13566vZ0) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f54906u;
        boolean z = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f54907v == c13566vZ0) {
            m33312w();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                IZ0 iz0 = (IZ0) weakReference.get();
                if (iz0 == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z = iz0.mo210d(c13566vZ0);
                    if (z) {
                        break;
                    }
                }
            }
            m33311v();
            if (z) {
                this.f54907v = null;
            }
        }
        return z;
    }

    /* renamed from: e */
    public boolean mo6897e(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        InterfaceC12259nZ0 interfaceC12259nZ0 = this.f54890e;
        return interfaceC12259nZ0 != null && interfaceC12259nZ0.mo1245i(menuC12588pZ0, menuItem);
    }

    /* renamed from: f */
    public boolean mo6898f(C13566vZ0 c13566vZ0) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f54906u;
        boolean z = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m33312w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            IZ0 iz0 = (IZ0) weakReference.get();
            if (iz0 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z = iz0.mo211j(c13566vZ0);
                if (z) {
                    break;
                }
            }
        }
        m33311v();
        if (z) {
            this.f54907v = c13566vZ0;
        }
        return z;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem findItem;
        ArrayList arrayList = this.f54891f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C13566vZ0 c13566vZ0 = (C13566vZ0) arrayList.get(i2);
            if (c13566vZ0.f59115a == i) {
                return c13566vZ0;
            }
            if (c13566vZ0.hasSubMenu() && (findItem = c13566vZ0.f59129o.findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final C13566vZ0 m33301g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.f54905t;
        arrayList.clear();
        m33302h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C13566vZ0) arrayList.get(0);
        }
        boolean mo6902n = mo6902n();
        for (int i2 = 0; i2 < size; i2++) {
            C13566vZ0 c13566vZ0 = (C13566vZ0) arrayList.get(i2);
            char c = mo6902n ? c13566vZ0.f59124j : c13566vZ0.f59122h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (mo6902n && c == '\b' && i == 67))) {
                return c13566vZ0;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f54891f.get(i);
    }

    /* renamed from: h */
    public final void m33302h(List list, int i, KeyEvent keyEvent) {
        boolean mo6902n = mo6902n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList = this.f54891f;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                C13566vZ0 c13566vZ0 = (C13566vZ0) arrayList.get(i2);
                if (c13566vZ0.hasSubMenu()) {
                    c13566vZ0.f59129o.m33302h(list, i, keyEvent);
                }
                char c = mo6902n ? c13566vZ0.f59124j : c13566vZ0.f59122h;
                if ((modifiers & 69647) == ((mo6902n ? c13566vZ0.f59125k : c13566vZ0.f59123i) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (mo6902n && c == '\b' && i == 67)) && c13566vZ0.isEnabled()) {
                        list.add(c13566vZ0);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f54909x) {
            return true;
        }
        ArrayList arrayList = this.f54891f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((C13566vZ0) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final void m33303i() {
        ArrayList m33304l = m33304l();
        if (this.f54896k) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f54906u;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                IZ0 iz0 = (IZ0) weakReference.get();
                if (iz0 == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z |= iz0.mo1915i();
                }
            }
            ArrayList arrayList = this.f54894i;
            ArrayList arrayList2 = this.f54895j;
            if (z) {
                arrayList.clear();
                arrayList2.clear();
                int size = m33304l.size();
                for (int i = 0; i < size; i++) {
                    C13566vZ0 c13566vZ0 = (C13566vZ0) m33304l.get(i);
                    if ((c13566vZ0.f59138x & 32) == 32) {
                        arrayList.add(c13566vZ0);
                    } else {
                        arrayList2.add(c13566vZ0);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m33304l());
            }
            this.f54896k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m33301g(i, keyEvent) != null;
    }

    /* renamed from: j */
    public String mo6899j() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: k */
    public MenuC12588pZ0 mo6900k() {
        return this;
    }

    /* renamed from: l */
    public final ArrayList m33304l() {
        boolean z = this.f54893h;
        ArrayList arrayList = this.f54892g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f54891f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            C13566vZ0 c13566vZ0 = (C13566vZ0) arrayList2.get(i);
            if (c13566vZ0.isVisible()) {
                arrayList.add(c13566vZ0);
            }
        }
        this.f54893h = false;
        this.f54896k = true;
        return arrayList;
    }

    /* renamed from: m */
    public boolean mo6901m() {
        return this.f54908w;
    }

    /* renamed from: n */
    public boolean mo6902n() {
        return this.f54888c;
    }

    /* renamed from: o */
    public boolean mo6903o() {
        return this.f54889d;
    }

    /* renamed from: p */
    public void m33305p(boolean z) {
        if (this.f54901p) {
            this.f54902q = true;
            if (z) {
                this.f54903r = true;
                return;
            }
            return;
        }
        if (z) {
            this.f54893h = true;
            this.f54896k = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f54906u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m33312w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            IZ0 iz0 = (IZ0) weakReference.get();
            if (iz0 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                iz0.mo1914h(z);
            }
        }
        m33311v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return m33306q(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        C13566vZ0 m33301g = m33301g(i, keyEvent);
        boolean m33306q = m33301g != null ? m33306q(m33301g, null, i2) : false;
        if ((i2 & 2) != 0) {
            m33300c(true);
        }
        return m33306q;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m33306q(android.view.MenuItem r7, p000.IZ0 r8, int r9) {
        /*
            r6 = this;
            vZ0 r7 = (p000.C13566vZ0) r7
            r0 = 0
            if (r7 == 0) goto Ld2
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto Ld
            goto Ld2
        Ld:
            pZ0 r1 = r7.f59128n
            android.view.MenuItem$OnMenuItemClickListener r2 = r7.f59130p
            r3 = 1
            if (r2 == 0) goto L1c
            boolean r2 = r2.onMenuItemClick(r7)
            if (r2 == 0) goto L1c
        L1a:
            r1 = r3
            goto L43
        L1c:
            boolean r2 = r1.mo6897e(r1, r7)
            if (r2 == 0) goto L23
            goto L1a
        L23:
            android.content.Intent r2 = r7.f59121g
            if (r2 == 0) goto L35
            android.content.Context r1 = r1.f54886a     // Catch: android.content.ActivityNotFoundException -> L2d
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(r1, r2)     // Catch: android.content.ActivityNotFoundException -> L2d
            goto L1a
        L2d:
            r1 = move-exception
            java.lang.String r2 = "MenuItemImpl"
            java.lang.String r4 = "Can't find activity to handle intent; ignoring"
            io.sentry.android.core.AbstractC6925S.m30752i(r2, r4, r1)
        L35:
            wZ0 r1 = r7.f59112A
            if (r1 == 0) goto L42
            android.view.ActionProvider r1 = r1.f59776b
            boolean r1 = r1.onPerformDefaultAction()
            if (r1 == 0) goto L42
            goto L1a
        L42:
            r1 = r0
        L43:
            wZ0 r2 = r7.f59112A
            if (r2 == 0) goto L51
            android.view.ActionProvider r4 = r2.f59776b
            boolean r4 = r4.hasSubMenu()
            if (r4 == 0) goto L51
            r4 = r3
            goto L52
        L51:
            r4 = r0
        L52:
            boolean r5 = r7.m35145e()
            if (r5 == 0) goto L64
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto Ld1
            r6.m33300c(r3)
            goto Ld1
        L64:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L75
            if (r4 == 0) goto L6d
            goto L75
        L6d:
            r7 = r9 & 1
            if (r7 != 0) goto Ld1
            r6.m33300c(r3)
            goto Ld1
        L75:
            r9 = r9 & 4
            if (r9 != 0) goto L7c
            r6.m33300c(r0)
        L7c:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L90
            T12 r9 = new T12
            android.content.Context r5 = r6.f54886a
            r9.<init>(r5, r6, r7)
            r7.f59129o = r9
            java.lang.CharSequence r5 = r7.f59119e
            r9.setHeaderTitle(r5)
        L90:
            T12 r7 = r7.f59129o
            if (r4 == 0) goto L99
            android.view.ActionProvider r9 = r2.f59776b
            r9.onPrepareSubMenu(r7)
        L99:
            java.util.concurrent.CopyOnWriteArrayList r9 = r6.f54906u
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto La2
            goto Lcb
        La2:
            if (r8 == 0) goto La8
            boolean r0 = r8.mo1909b(r7)
        La8:
            java.util.Iterator r8 = r9.iterator()
        Lac:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Lcb
            java.lang.Object r2 = r8.next()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r4 = r2.get()
            IZ0 r4 = (p000.IZ0) r4
            if (r4 != 0) goto Lc4
            r9.remove(r2)
            goto Lac
        Lc4:
            if (r0 != 0) goto Lac
            boolean r0 = r4.mo1909b(r7)
            goto Lac
        Lcb:
            r1 = r1 | r0
            if (r1 != 0) goto Ld1
            r6.m33300c(r3)
        Ld1:
            return r1
        Ld2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.MenuC12588pZ0.m33306q(android.view.MenuItem, IZ0, int):boolean");
    }

    /* renamed from: r */
    public final void m33307r(IZ0 iz0) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f54906u;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            IZ0 iz02 = (IZ0) weakReference.get();
            if (iz02 == null || iz02 == iz0) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f54891f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((C13566vZ0) arrayList.get(i3)).f59116b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((C13566vZ0) arrayList.get(i3)).f59116b != i) {
                    break;
                }
                if (i3 >= 0) {
                    ArrayList arrayList2 = this.f54891f;
                    if (i3 < arrayList2.size()) {
                        arrayList2.remove(i3);
                    }
                }
                i2 = i4;
            }
            m33305p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f54891f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((C13566vZ0) arrayList.get(i2)).f59115a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            ArrayList arrayList2 = this.f54891f;
            if (i2 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i2);
            m33305p(true);
        }
    }

    /* renamed from: s */
    public final void m33308s(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo6899j());
        int size = this.f54891f.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((T12) item.getSubMenu()).m33308s(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (findItem = findItem(i2)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f54891f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C13566vZ0 c13566vZ0 = (C13566vZ0) arrayList.get(i2);
            if (c13566vZ0.f59116b == i) {
                c13566vZ0.f59138x = (c13566vZ0.f59138x & (-5)) | (z2 ? 4 : 0);
                c13566vZ0.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f54908w = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f54891f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C13566vZ0 c13566vZ0 = (C13566vZ0) arrayList.get(i2);
            if (c13566vZ0.f59116b == i) {
                c13566vZ0.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f54891f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C13566vZ0 c13566vZ0 = (C13566vZ0) arrayList.get(i2);
            if (c13566vZ0.f59116b == i) {
                int i3 = c13566vZ0.f59138x;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                c13566vZ0.f59138x = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            m33305p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f54888c = z;
        m33305p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f54891f.size();
    }

    /* renamed from: t */
    public final void m33309t(Bundle bundle) {
        int size = this.f54891f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((T12) item.getSubMenu()).m33309t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo6899j(), sparseArray);
        }
    }

    /* renamed from: u */
    public final void m33310u(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.f54900o = view;
            this.f54898m = null;
            this.f54899n = null;
        } else {
            if (i > 0) {
                this.f54898m = this.f54887b.getText(i);
            } else if (charSequence != null) {
                this.f54898m = charSequence;
            }
            if (i2 > 0) {
                this.f54899n = this.f54886a.getDrawable(i2);
            } else if (drawable != null) {
                this.f54899n = drawable;
            }
            this.f54900o = null;
        }
        m33305p(false);
    }

    /* renamed from: v */
    public final void m33311v() {
        this.f54901p = false;
        if (this.f54902q) {
            this.f54902q = false;
            m33305p(this.f54903r);
        }
    }

    /* renamed from: w */
    public final void m33312w() {
        if (this.f54901p) {
            return;
        }
        this.f54901p = true;
        this.f54902q = false;
        this.f54903r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return mo28999a(0, 0, 0, this.f54887b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f54887b.getString(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return mo28999a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C13566vZ0 mo28999a = mo28999a(i, i2, i3, charSequence);
        T12 t12 = new T12(this.f54886a, this, mo28999a);
        mo28999a.f59129o = t12;
        t12.setHeaderTitle(mo28999a.f59119e);
        return t12;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return mo28999a(i, i2, i3, this.f54887b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f54887b.getString(i4));
    }
}
