package p000;

import com.ironsource.C3565P8;
import com.ironsource.C3597R5;
import io.sentry.config.AbstractC7152a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.p023io.FileAlreadyExistsException;
import kotlin.p023io.FileSystemException;
import kotlin.p023io.NoSuchFileException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class F70 extends Cg2 {
    /* renamed from: A0 */
    public static final void m2102A0(FileOutputStream fileOutputStream, String str, Charset charset) {
        AbstractC10379bz0.m10865q(fileOutputStream, "<this>");
        AbstractC10379bz0.m10865q(str, "text");
        AbstractC10379bz0.m10865q(charset, C3597R5.f29670N);
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder newEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder onUnmappableCharacter = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer allocate = CharBuffer.allocate(8192);
        AbstractC10379bz0.m10862n(onUnmappableCharacter);
        ByteBuffer allocate2 = ByteBuffer.allocate(8192 * ((int) Math.ceil(onUnmappableCharacter.maxBytesPerChar())));
        AbstractC10379bz0.m10864p(allocate2, "allocate(...)");
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int min = Math.min(8192 - i2, str.length() - i);
            int i3 = i + min;
            char[] array = allocate.array();
            AbstractC10379bz0.m10864p(array, "array(...)");
            str.getChars(i, i3, array, i2);
            allocate.limit(min + i2);
            i2 = 1;
            if (!onUnmappableCharacter.encode(allocate, allocate2, i3 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            fileOutputStream.write(allocate2.array(), 0, allocate2.position());
            if (allocate.position() != allocate.limit()) {
                allocate.put(0, allocate.get());
            } else {
                i2 = 0;
            }
            allocate.clear();
            allocate2.clear();
            i = i3;
        }
    }

    /* renamed from: t0 */
    public static void m2103t0(C3565P8 c3565p8, File file) {
        AbstractC10379bz0.m10865q(file, "target");
        if (!c3565p8.exists()) {
            throw new NoSuchFileException(c3565p8, null, "The source file doesn't exist.");
        }
        if (file.exists() && !file.delete()) {
            throw new FileAlreadyExistsException(c3565p8, file, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (c3565p8.isDirectory()) {
            if (!file.mkdirs()) {
                throw new FileSystemException(c3565p8, file, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream m31037g = AbstractC7152a.m31037g(new FileInputStream(c3565p8), c3565p8);
        try {
            FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file), file);
            try {
                FB1.m2148T(m31037g, m31041k, 8192);
                m31041k.close();
                m31037g.close();
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: u0 */
    public static byte[] m2104u0(File file) {
        FileInputStream m4802i = AbstractC9327Mm1.m4802i(file, file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArr = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int read = m4802i.read(bArr, i3, i2);
                if (read < 0) {
                    break;
                }
                i2 -= read;
                i3 += read;
            }
            if (i2 > 0) {
                bArr = Arrays.copyOf(bArr, i3);
                AbstractC10379bz0.m10864p(bArr, "copyOf(...)");
            } else {
                int read2 = m4802i.read();
                if (read2 != -1) {
                    N40 n40 = new N40(8193);
                    n40.write(read2);
                    FB1.m2148T(m4802i, n40, 8192);
                    int size = n40.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] m4888e = n40.m4888e();
                    bArr = Arrays.copyOf(bArr, size);
                    AbstractC10379bz0.m10864p(bArr, "copyOf(...)");
                    AbstractC7626li.m32287f0(i, 0, n40.size(), m4888e, bArr);
                }
            }
            m4802i.close();
            return bArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8978Ga2.m2713q(m4802i, th);
                throw th2;
            }
        }
    }

    /* renamed from: v0 */
    public static ArrayList m2105v0(File file) {
        Charset charset = AbstractC6595fw.f45310a;
        AbstractC10379bz0.m10865q(charset, C3597R5.f29670N);
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(AbstractC9327Mm1.m4802i(file, file), charset));
        try {
            Iterator it = ((C1082QD) Uv2.m7482Q(bufferedReader)).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                AbstractC10379bz0.m10865q(str, "it");
                arrayList.add(str);
            }
            bufferedReader.close();
            return arrayList;
        } finally {
        }
    }

    /* renamed from: w0 */
    public static String m2106w0(File file) {
        Charset charset = AbstractC6595fw.f45310a;
        AbstractC10379bz0.m10865q(charset, C3597R5.f29670N);
        InputStreamReader inputStreamReader = new InputStreamReader(AbstractC9327Mm1.m4802i(file, file), charset);
        try {
            String m7497c0 = Uv2.m7497c0(inputStreamReader);
            inputStreamReader.close();
            return m7497c0;
        } finally {
        }
    }

    /* renamed from: x0 */
    public static File m2107x0(File file) {
        File file2 = new File("webviewCache");
        String path = file2.getPath();
        AbstractC10379bz0.m10864p(path, "getPath(...)");
        if (Cg2.m1303S(path) > 0) {
            return file2;
        }
        String file3 = file.toString();
        AbstractC10379bz0.m10864p(file3, "toString(...)");
        if (file3.length() != 0) {
            char c = File.separatorChar;
            if (!AbstractC13814x12.m35592D0(file3, c)) {
                return new File(file3 + c + file2);
            }
        }
        return new File(file3 + file2);
    }

    /* renamed from: y0 */
    public static void m2108y0(File file, byte[] bArr) {
        FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file), file);
        try {
            m31041k.write(bArr);
            m31041k.close();
        } finally {
        }
    }

    /* renamed from: z0 */
    public static void m2109z0(File file, String str, Charset charset) {
        AbstractC10379bz0.m10865q(file, "<this>");
        AbstractC10379bz0.m10865q(str, "text");
        AbstractC10379bz0.m10865q(charset, C3597R5.f29670N);
        FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file), file);
        try {
            m2102A0(m31041k, str, charset);
            m31041k.close();
        } finally {
        }
    }
}
