package org.apache.commons.p027io;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.ironsource.C5126m4;
import java.io.File;
import java.io.IOException;
import p000.AbstractC0804Lz;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class FileDeleteStrategy {
    private final String name;
    public static final FileDeleteStrategy NORMAL = new FileDeleteStrategy(ReactProgressBarViewManager.DEFAULT_STYLE);
    public static final FileDeleteStrategy FORCE = new ForceFileDeleteStrategy();

    public static class ForceFileDeleteStrategy extends FileDeleteStrategy {
        public ForceFileDeleteStrategy() {
            super("Force");
        }

        @Override // org.apache.commons.p027io.FileDeleteStrategy
        public boolean doDelete(File file) throws IOException {
            FileUtils.forceDelete(file);
            return true;
        }
    }

    public FileDeleteStrategy(String str) {
        this.name = str;
    }

    public void delete(File file) throws IOException {
        if (file.exists() && !doDelete(file)) {
            throw new IOException(AbstractC8432xM.m35718d(file, "Deletion failed: "));
        }
    }

    public boolean deleteQuietly(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        try {
            return doDelete(file);
        } catch (IOException unused) {
            return false;
        }
    }

    public boolean doDelete(File file) throws IOException {
        return file.delete();
    }

    public String toString() {
        return AbstractC0804Lz.m4595l(this.name, C5126m4.j.f36039e, new StringBuilder("FileDeleteStrategy["));
    }
}
