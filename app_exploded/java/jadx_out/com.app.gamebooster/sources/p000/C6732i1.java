package p000;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.common.mapbuffer.WritableMapBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: i1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C6732i1 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f46766a;

    /* renamed from: b */
    public int f46767b;

    /* renamed from: c */
    public final Object f46768c;

    public /* synthetic */ C6732i1(Object obj, int i) {
        this.f46766a = i;
        this.f46768c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f46766a) {
            case 0:
                if (this.f46767b < ((AbstractC7581l1) this.f46768c).size()) {
                }
                break;
            case 1:
                if (this.f46767b < ((Object[]) this.f46768c).length) {
                }
                break;
            case 2:
                if (this.f46767b < ((Menu) this.f46768c).size()) {
                }
                break;
            case 3:
                if (this.f46767b < ((List) this.f46768c).size()) {
                }
                break;
            case 4:
                if (this.f46767b > 0) {
                }
                break;
            case 5:
                if (this.f46767b < ((InterfaceC10975fg0) this.f46768c).getLength()) {
                }
                break;
            case 6:
                if (this.f46767b < ((byte[]) this.f46768c).length) {
                }
                break;
            case 7:
                if (this.f46767b < ((int[]) this.f46768c).length) {
                }
                break;
            case 8:
                if (this.f46767b < ((long[]) this.f46768c).length) {
                }
                break;
            case 9:
                if (this.f46767b < ((short[]) this.f46768c).length) {
                }
                break;
            case 10:
                if (this.f46767b < ((ViewGroup) this.f46768c).getChildCount()) {
                }
                break;
            default:
                if (this.f46767b < ((WritableMapBuffer) this.f46768c).f26764a.size()) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f46766a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                AbstractC7581l1 abstractC7581l1 = (AbstractC7581l1) this.f46768c;
                int i = this.f46767b;
                this.f46767b = i + 1;
                return abstractC7581l1.get(i);
            case 1:
                try {
                    Object[] objArr = (Object[]) this.f46768c;
                    int i2 = this.f46767b;
                    this.f46767b = i2 + 1;
                    return objArr[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.f46767b--;
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                Menu menu = (Menu) this.f46768c;
                int i3 = this.f46767b;
                this.f46767b = i3 + 1;
                MenuItem item = menu.getItem(i3);
                if (item != null) {
                    return item;
                }
                throw new IndexOutOfBoundsException();
            case 3:
                List list = (List) this.f46768c;
                int i4 = this.f46767b;
                this.f46767b = i4 + 1;
                return new ModuleHolder((NativeModule) list.get(i4));
            case 4:
                C13160t10 c13160t10 = (C13160t10) this.f46768c;
                int i5 = c13160t10.f5286c;
                int i6 = this.f46767b;
                this.f46767b = i6 - 1;
                return c13160t10.f5288e[i5 - i6];
            case 5:
                InterfaceC10975fg0 interfaceC10975fg0 = (InterfaceC10975fg0) this.f46768c;
                int i7 = this.f46767b;
                this.f46767b = i7 + 1;
                return interfaceC10975fg0.get(i7);
            case 6:
                int i8 = this.f46767b;
                byte[] bArr = (byte[]) this.f46768c;
                if (i8 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f46767b));
                }
                this.f46767b = i8 + 1;
                return new C13591vh2(bArr[i8]);
            case 7:
                int i9 = this.f46767b;
                int[] iArr = (int[]) this.f46768c;
                if (i9 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f46767b));
                }
                this.f46767b = i9 + 1;
                return new C10983fi2(iArr[i9]);
            case 8:
                int i10 = this.f46767b;
                long[] jArr = (long[]) this.f46768c;
                if (i10 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f46767b));
                }
                this.f46767b = i10 + 1;
                return new C11798ki2(jArr[i10]);
            case 9:
                int i11 = this.f46767b;
                short[] sArr = (short[]) this.f46768c;
                if (i11 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f46767b));
                }
                this.f46767b = i11 + 1;
                return new C12779qi2(sArr[i11]);
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.f46768c;
                int i12 = this.f46767b;
                this.f46767b = i12 + 1;
                View childAt = viewGroup.getChildAt(i12);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            default:
                WritableMapBuffer writableMapBuffer = (WritableMapBuffer) this.f46768c;
                int i13 = this.f46767b;
                this.f46767b = i13 + 1;
                return new Pv2(writableMapBuffer, i13);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f46766a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                Menu menu = (Menu) this.f46768c;
                int i = this.f46767b - 1;
                this.f46767b = i;
                MenuItem item = menu.getItem(i);
                if (item == null) {
                    throw new IndexOutOfBoundsException();
                }
                menu.removeItem(item.getItemId());
                return;
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 6:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 7:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 8:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 9:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 10:
                ViewGroup viewGroup = (ViewGroup) this.f46768c;
                int i2 = this.f46767b - 1;
                this.f46767b = i2;
                viewGroup.removeViewAt(i2);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C6732i1(InterfaceC10975fg0 interfaceC10975fg0) {
        this.f46766a = 5;
        AbstractC10379bz0.m10865q(interfaceC10975fg0, "typedArray");
        this.f46768c = interfaceC10975fg0;
    }

    public C6732i1(Object[] objArr) {
        this.f46766a = 1;
        AbstractC10379bz0.m10865q(objArr, "array");
        this.f46768c = objArr;
    }

    public C6732i1(C13160t10 c13160t10) {
        this.f46766a = 4;
        this.f46768c = c13160t10;
        this.f46767b = c13160t10.f5286c;
    }
}
