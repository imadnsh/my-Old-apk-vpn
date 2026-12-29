package org.apache.commons.p027io.comparator;

import com.ironsource.C5126m4;
import java.io.File;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
class ReverseComparator extends AbstractFileComparator implements Serializable {
    private static final long serialVersionUID = -4808255005272229056L;
    private final Comparator<File> delegate;

    public ReverseComparator(Comparator<File> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Delegate comparator is missing");
        }
        this.delegate = comparator;
    }

    @Override // org.apache.commons.p027io.comparator.AbstractFileComparator
    public String toString() {
        return super.toString() + C5126m4.j.f36037d + this.delegate.toString() + C5126m4.j.f36039e;
    }

    @Override // java.util.Comparator
    public int compare(File file, File file2) {
        return this.delegate.compare(file2, file);
    }
}
