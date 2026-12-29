package p000;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5609l;
import com.speedchecker.android.sdk.Models.Config.Debug;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.apache.commons.net.bsd.RCommandClient;
import org.apache.commons.net.bsd.RLoginClient;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.telnet.TelnetCommand;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* renamed from: d30, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10555d30 {

    /* renamed from: D */
    public static final String[] f43001D;

    /* renamed from: E */
    public static final int[] f43002E;

    /* renamed from: F */
    public static final byte[] f43003F;

    /* renamed from: G */
    public static final C10065a30 f43004G;

    /* renamed from: H */
    public static final C10065a30[][] f43005H;

    /* renamed from: I */
    public static final C10065a30[] f43006I;

    /* renamed from: J */
    public static final HashMap[] f43007J;

    /* renamed from: K */
    public static final HashMap[] f43008K;

    /* renamed from: L */
    public static final HashSet f43009L;

    /* renamed from: M */
    public static final HashMap f43010M;

    /* renamed from: N */
    public static final Charset f43011N;

    /* renamed from: O */
    public static final byte[] f43012O;

    /* renamed from: P */
    public static final byte[] f43013P;

    /* renamed from: a */
    public final FileDescriptor f43029a;

    /* renamed from: b */
    public final AssetManager.AssetInputStream f43030b;

    /* renamed from: c */
    public int f43031c;

    /* renamed from: d */
    public final HashMap[] f43032d;

    /* renamed from: e */
    public final HashSet f43033e;

    /* renamed from: f */
    public ByteOrder f43034f;

    /* renamed from: g */
    public boolean f43035g;

    /* renamed from: h */
    public int f43036h;

    /* renamed from: i */
    public int f43037i;

    /* renamed from: j */
    public int f43038j;

    /* renamed from: k */
    public int f43039k;

    /* renamed from: l */
    public static final boolean f43014l = Log.isLoggable("ExifInterface", 3);

    /* renamed from: m */
    public static final List f43015m = Arrays.asList(1, 6, 3, 8);

    /* renamed from: n */
    public static final List f43016n = Arrays.asList(2, 7, 4, 5);

    /* renamed from: o */
    public static final int[] f43017o = {8, 8, 8};

    /* renamed from: p */
    public static final int[] f43018p = {8};

    /* renamed from: q */
    public static final byte[] f43019q = {-1, -40, -1};

    /* renamed from: r */
    public static final byte[] f43020r = {102, 116, 121, 112};

    /* renamed from: s */
    public static final byte[] f43021s = {109, 105, 102, 49};

    /* renamed from: t */
    public static final byte[] f43022t = {104, 101, 105, 99};

    /* renamed from: u */
    public static final byte[] f43023u = {79, 76, 89, 77, 80, 0};

    /* renamed from: v */
    public static final byte[] f43024v = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: w */
    public static final byte[] f43025w = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: x */
    public static final byte[] f43026x = {101, 88, 73, 102};

    /* renamed from: y */
    public static final byte[] f43027y = {73, 72, 68, 82};

    /* renamed from: z */
    public static final byte[] f43028z = {73, 69, 78, 68};

    /* renamed from: A */
    public static final byte[] f42998A = {82, 73, 70, 70};

    /* renamed from: B */
    public static final byte[] f42999B = {87, 69, 66, 80};

    /* renamed from: C */
    public static final byte[] f43000C = {69, 88, 73, 70};

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f43001D = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f43002E = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f43003F = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        C10065a30[] c10065a30Arr = {new C10065a30("NewSubfileType", TelnetCommand.DONT, 4), new C10065a30("SubfileType", 255, 4), new C10065a30("ImageWidth", 256, 3, 4), new C10065a30("ImageLength", FTPReply.PATHNAME_CREATED, 3, 4), new C10065a30("BitsPerSample", 258, 3), new C10065a30("Compression", 259, 3), new C10065a30("PhotometricInterpretation", 262, 3), new C10065a30("ImageDescription", 270, 2), new C10065a30("Make", 271, 2), new C10065a30("Model", 272, 2), new C10065a30("StripOffsets", 273, 3, 4), new C10065a30("Orientation", 274, 3), new C10065a30("SamplesPerPixel", 277, 3), new C10065a30("RowsPerStrip", 278, 3, 4), new C10065a30("StripByteCounts", 279, 3, 4), new C10065a30("XResolution", 282, 5), new C10065a30("YResolution", 283, 5), new C10065a30("PlanarConfiguration", 284, 3), new C10065a30("ResolutionUnit", C5609l.f39864g, 3), new C10065a30("TransferFunction", Sdk.SDKError.Reason.MRAID_ERROR_VALUE, 3), new C10065a30("Software", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2), new C10065a30("DateTime", 306, 2), new C10065a30("Artist", Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2), new C10065a30("WhitePoint", Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5), new C10065a30("PrimaryChromaticities", Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5), new C10065a30("SubIFDPointer", 330, 4), new C10065a30("JPEGInterchangeFormat", RLoginClient.DEFAULT_PORT, 4), new C10065a30("JPEGInterchangeFormatLength", RCommandClient.DEFAULT_PORT, 4), new C10065a30("YCbCrCoefficients", 529, 5), new C10065a30("YCbCrSubSampling", 530, 3), new C10065a30("YCbCrPositioning", 531, 3), new C10065a30("ReferenceBlackWhite", FTPReply.NEED_ACCOUNT_FOR_STORING_FILES, 5), new C10065a30("Copyright", 33432, 2), new C10065a30("ExifIFDPointer", 34665, 4), new C10065a30("GPSInfoIFDPointer", 34853, 4), new C10065a30("SensorTopBorder", 4, 4), new C10065a30("SensorLeftBorder", 5, 4), new C10065a30("SensorBottomBorder", 6, 4), new C10065a30("SensorRightBorder", 7, 4), new C10065a30("ISO", 23, 3), new C10065a30("JpgFromRaw", 46, 7), new C10065a30("Xmp", 700, 1)};
        C10065a30[] c10065a30Arr2 = {new C10065a30("ExposureTime", 33434, 5), new C10065a30("FNumber", 33437, 5), new C10065a30("ExposureProgram", 34850, 3), new C10065a30("SpectralSensitivity", 34852, 2), new C10065a30("PhotographicSensitivity", 34855, 3), new C10065a30("OECF", 34856, 7), new C10065a30("SensitivityType", 34864, 3), new C10065a30("StandardOutputSensitivity", 34865, 4), new C10065a30("RecommendedExposureIndex", 34866, 4), new C10065a30("ISOSpeed", 34867, 4), new C10065a30("ISOSpeedLatitudeyyy", 34868, 4), new C10065a30("ISOSpeedLatitudezzz", 34869, 4), new C10065a30("ExifVersion", 36864, 2), new C10065a30("DateTimeOriginal", 36867, 2), new C10065a30("DateTimeDigitized", 36868, 2), new C10065a30("OffsetTime", 36880, 2), new C10065a30("OffsetTimeOriginal", 36881, 2), new C10065a30("OffsetTimeDigitized", 36882, 2), new C10065a30("ComponentsConfiguration", 37121, 7), new C10065a30("CompressedBitsPerPixel", 37122, 5), new C10065a30("ShutterSpeedValue", 37377, 10), new C10065a30("ApertureValue", 37378, 5), new C10065a30("BrightnessValue", 37379, 10), new C10065a30("ExposureBiasValue", 37380, 10), new C10065a30("MaxApertureValue", 37381, 5), new C10065a30("SubjectDistance", 37382, 5), new C10065a30("MeteringMode", 37383, 3), new C10065a30("LightSource", 37384, 3), new C10065a30("Flash", 37385, 3), new C10065a30("FocalLength", 37386, 5), new C10065a30("SubjectArea", 37396, 3), new C10065a30("MakerNote", 37500, 7), new C10065a30("UserComment", 37510, 7), new C10065a30("SubSecTime", 37520, 2), new C10065a30("SubSecTimeOriginal", 37521, 2), new C10065a30("SubSecTimeDigitized", 37522, 2), new C10065a30("FlashpixVersion", 40960, 7), new C10065a30("ColorSpace", 40961, 3), new C10065a30("PixelXDimension", 40962, 3, 4), new C10065a30("PixelYDimension", 40963, 3, 4), new C10065a30("RelatedSoundFile", 40964, 2), new C10065a30("InteroperabilityIFDPointer", 40965, 4), new C10065a30("FlashEnergy", 41483, 5), new C10065a30("SpatialFrequencyResponse", 41484, 7), new C10065a30("FocalPlaneXResolution", 41486, 5), new C10065a30("FocalPlaneYResolution", 41487, 5), new C10065a30("FocalPlaneResolutionUnit", 41488, 3), new C10065a30("SubjectLocation", 41492, 3), new C10065a30("ExposureIndex", 41493, 5), new C10065a30("SensingMethod", 41495, 3), new C10065a30("FileSource", 41728, 7), new C10065a30("SceneType", 41729, 7), new C10065a30("CFAPattern", 41730, 7), new C10065a30("CustomRendered", 41985, 3), new C10065a30("ExposureMode", 41986, 3), new C10065a30("WhiteBalance", 41987, 3), new C10065a30("DigitalZoomRatio", 41988, 5), new C10065a30("FocalLengthIn35mmFilm", 41989, 3), new C10065a30("SceneCaptureType", 41990, 3), new C10065a30("GainControl", 41991, 3), new C10065a30("Contrast", 41992, 3), new C10065a30("Saturation", 41993, 3), new C10065a30("Sharpness", 41994, 3), new C10065a30("DeviceSettingDescription", 41995, 7), new C10065a30("SubjectDistanceRange", 41996, 3), new C10065a30("ImageUniqueID", 42016, 2), new C10065a30("CameraOwnerName", 42032, 2), new C10065a30("BodySerialNumber", 42033, 2), new C10065a30("LensSpecification", 42034, 5), new C10065a30("LensMake", 42035, 2), new C10065a30("LensModel", 42036, 2), new C10065a30("Gamma", 42240, 5), new C10065a30("DNGVersion", 50706, 1), new C10065a30("DefaultCropSize", 50720, 3, 4)};
        C10065a30[] c10065a30Arr3 = {new C10065a30("GPSVersionID", 0, 1), new C10065a30("GPSLatitudeRef", 1, 2), new C10065a30("GPSLatitude", 2, 5, 10), new C10065a30("GPSLongitudeRef", 3, 2), new C10065a30("GPSLongitude", 4, 5, 10), new C10065a30("GPSAltitudeRef", 5, 1), new C10065a30("GPSAltitude", 6, 5), new C10065a30("GPSTimeStamp", 7, 5), new C10065a30("GPSSatellites", 8, 2), new C10065a30("GPSStatus", 9, 2), new C10065a30("GPSMeasureMode", 10, 2), new C10065a30("GPSDOP", 11, 5), new C10065a30("GPSSpeedRef", 12, 2), new C10065a30("GPSSpeed", 13, 5), new C10065a30("GPSTrackRef", 14, 2), new C10065a30("GPSTrack", 15, 5), new C10065a30("GPSImgDirectionRef", 16, 2), new C10065a30("GPSImgDirection", 17, 5), new C10065a30("GPSMapDatum", 18, 2), new C10065a30("GPSDestLatitudeRef", 19, 2), new C10065a30("GPSDestLatitude", 20, 5), new C10065a30("GPSDestLongitudeRef", 21, 2), new C10065a30("GPSDestLongitude", 22, 5), new C10065a30("GPSDestBearingRef", 23, 2), new C10065a30("GPSDestBearing", 24, 5), new C10065a30("GPSDestDistanceRef", 25, 2), new C10065a30("GPSDestDistance", 26, 5), new C10065a30("GPSProcessingMethod", 27, 7), new C10065a30("GPSAreaInformation", 28, 7), new C10065a30("GPSDateStamp", 29, 2), new C10065a30("GPSDifferential", 30, 3), new C10065a30("GPSHPositioningError", 31, 5)};
        C10065a30[] c10065a30Arr4 = {new C10065a30("InteroperabilityIndex", 1, 2)};
        C10065a30[] c10065a30Arr5 = {new C10065a30("NewSubfileType", TelnetCommand.DONT, 4), new C10065a30("SubfileType", 255, 4), new C10065a30("ThumbnailImageWidth", 256, 3, 4), new C10065a30("ThumbnailImageLength", FTPReply.PATHNAME_CREATED, 3, 4), new C10065a30("BitsPerSample", 258, 3), new C10065a30("Compression", 259, 3), new C10065a30("PhotometricInterpretation", 262, 3), new C10065a30("ImageDescription", 270, 2), new C10065a30("Make", 271, 2), new C10065a30("Model", 272, 2), new C10065a30("StripOffsets", 273, 3, 4), new C10065a30("ThumbnailOrientation", 274, 3), new C10065a30("SamplesPerPixel", 277, 3), new C10065a30("RowsPerStrip", 278, 3, 4), new C10065a30("StripByteCounts", 279, 3, 4), new C10065a30("XResolution", 282, 5), new C10065a30("YResolution", 283, 5), new C10065a30("PlanarConfiguration", 284, 3), new C10065a30("ResolutionUnit", C5609l.f39864g, 3), new C10065a30("TransferFunction", Sdk.SDKError.Reason.MRAID_ERROR_VALUE, 3), new C10065a30("Software", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 2), new C10065a30("DateTime", 306, 2), new C10065a30("Artist", Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, 2), new C10065a30("WhitePoint", Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, 5), new C10065a30("PrimaryChromaticities", Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 5), new C10065a30("SubIFDPointer", 330, 4), new C10065a30("JPEGInterchangeFormat", RLoginClient.DEFAULT_PORT, 4), new C10065a30("JPEGInterchangeFormatLength", RCommandClient.DEFAULT_PORT, 4), new C10065a30("YCbCrCoefficients", 529, 5), new C10065a30("YCbCrSubSampling", 530, 3), new C10065a30("YCbCrPositioning", 531, 3), new C10065a30("ReferenceBlackWhite", FTPReply.NEED_ACCOUNT_FOR_STORING_FILES, 5), new C10065a30("Copyright", 33432, 2), new C10065a30("ExifIFDPointer", 34665, 4), new C10065a30("GPSInfoIFDPointer", 34853, 4), new C10065a30("DNGVersion", 50706, 1), new C10065a30("DefaultCropSize", 50720, 3, 4)};
        f43004G = new C10065a30("StripOffsets", 273, 3);
        f43005H = new C10065a30[][]{c10065a30Arr, c10065a30Arr2, c10065a30Arr3, c10065a30Arr4, c10065a30Arr5, c10065a30Arr, new C10065a30[]{new C10065a30("ThumbnailImage", 256, 7), new C10065a30("CameraSettingsIFDPointer", 8224, 4), new C10065a30("ImageProcessingIFDPointer", 8256, 4)}, new C10065a30[]{new C10065a30("PreviewImageStart", FTPReply.PATHNAME_CREATED, 4), new C10065a30("PreviewImageLength", 258, 4)}, new C10065a30[]{new C10065a30("AspectFrame", 4371, 3)}, new C10065a30[]{new C10065a30("ColorSpace", 55, 3)}};
        f43006I = new C10065a30[]{new C10065a30("SubIFDPointer", 330, 4), new C10065a30("ExifIFDPointer", 34665, 4), new C10065a30("GPSInfoIFDPointer", 34853, 4), new C10065a30("InteroperabilityIFDPointer", 40965, 4), new C10065a30("CameraSettingsIFDPointer", 8224, 1), new C10065a30("ImageProcessingIFDPointer", 8256, 1)};
        f43007J = new HashMap[10];
        f43008K = new HashMap[10];
        f43009L = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f43010M = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        f43011N = forName;
        f43012O = "Exif\u0000\u0000".getBytes(forName);
        f43013P = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C10065a30[][] c10065a30Arr6 = f43005H;
            if (i >= c10065a30Arr6.length) {
                HashMap hashMap = f43010M;
                C10065a30[] c10065a30Arr7 = f43006I;
                hashMap.put(Integer.valueOf(c10065a30Arr7[0].f19784a), 5);
                hashMap.put(Integer.valueOf(c10065a30Arr7[1].f19784a), 1);
                hashMap.put(Integer.valueOf(c10065a30Arr7[2].f19784a), 2);
                hashMap.put(Integer.valueOf(c10065a30Arr7[3].f19784a), 3);
                hashMap.put(Integer.valueOf(c10065a30Arr7[4].f19784a), 7);
                hashMap.put(Integer.valueOf(c10065a30Arr7[5].f19784a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f43007J[i] = new HashMap();
            f43008K[i] = new HashMap();
            for (C10065a30 c10065a30 : c10065a30Arr6[i]) {
                f43007J[i].put(Integer.valueOf(c10065a30.f19784a), c10065a30);
                f43008K[i].put(c10065a30.f19785b, c10065a30);
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ed A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8 A[Catch: all -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x005e, blocks: (B:6:0x004f, B:8:0x0052, B:10:0x0067, B:16:0x0084, B:18:0x008f, B:19:0x00a5, B:28:0x0096, B:31:0x009e, B:32:0x00a2, B:33:0x00af, B:35:0x00b8, B:37:0x00be, B:39:0x00c4, B:41:0x00ca, B:51:0x00d8), top: B:5:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C10555d30(java.io.InputStream r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10555d30.<init>(java.io.InputStream):void");
    }

    /* renamed from: r */
    public static ByteOrder m28656r(Y20 y20) {
        short readShort = y20.readShort();
        boolean z = f43014l;
        if (readShort == 18761) {
            if (z) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            if (z) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    /* renamed from: a */
    public final void m28657a() {
        String m28658b = m28658b("DateTimeOriginal");
        HashMap[] hashMapArr = this.f43032d;
        if (m28658b != null && m28658b("DateTime") == null) {
            HashMap hashMap = hashMapArr[0];
            byte[] bytes = m28658b.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(f43011N);
            hashMap.put("DateTime", new Z20(2, bytes, bytes.length));
        }
        if (m28658b("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", Z20.m8792a(0L, this.f43034f));
        }
        if (m28658b("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", Z20.m8792a(0L, this.f43034f));
        }
        if (m28658b("Orientation") == null) {
            hashMapArr[0].put("Orientation", Z20.m8792a(0L, this.f43034f));
        }
        if (m28658b("LightSource") == null) {
            hashMapArr[1].put("LightSource", Z20.m8792a(0L, this.f43034f));
        }
    }

    /* renamed from: b */
    public final String m28658b(String str) {
        Z20 m28660d = m28660d(str);
        if (m28660d != null) {
            int i = m28660d.f18960a;
            if (!f43009L.contains(str)) {
                return m28660d.m8797f(this.f43034f);
            }
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    AbstractC6925S.m30769z("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                C10228b30[] c10228b30Arr = (C10228b30[]) m28660d.m8798g(this.f43034f);
                if (c10228b30Arr == null || c10228b30Arr.length != 3) {
                    AbstractC6925S.m30769z("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(c10228b30Arr));
                    return null;
                }
                C10228b30 c10228b30 = c10228b30Arr[0];
                Integer valueOf = Integer.valueOf((int) (c10228b30.f21638a / c10228b30.f21639b));
                C10228b30 c10228b302 = c10228b30Arr[1];
                Integer valueOf2 = Integer.valueOf((int) (c10228b302.f21638a / c10228b302.f21639b));
                C10228b30 c10228b303 = c10228b30Arr[2];
                return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (c10228b303.f21638a / c10228b303.f21639b)));
            }
            try {
                return Double.toString(m28660d.m8795d(this.f43034f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* renamed from: c */
    public final int m28659c() {
        Z20 m28660d = m28660d("Orientation");
        if (m28660d == null) {
            return 1;
        }
        try {
            return m28660d.m8796e(this.f43034f);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    /* renamed from: d */
    public final Z20 m28660d(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (f43014l) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < f43005H.length; i++) {
            Z20 z20 = (Z20) this.f43032d[i].get(str);
            if (z20 != null) {
                return z20;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m28661e(C10391c30 c10391c30) {
        String str;
        String str2;
        String str3;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                AbstractC11044g30.m29685a(mediaMetadataRetriever, new X20(c10391c30));
                String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                if (Debug.UNIQUE_ID_YES_MODE.equals(extractMetadata3)) {
                    str = mediaMetadataRetriever.extractMetadata(29);
                    str2 = mediaMetadataRetriever.extractMetadata(30);
                    str3 = mediaMetadataRetriever.extractMetadata(31);
                } else if (Debug.UNIQUE_ID_YES_MODE.equals(extractMetadata4)) {
                    str = mediaMetadataRetriever.extractMetadata(18);
                    str2 = mediaMetadataRetriever.extractMetadata(19);
                    str3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                HashMap[] hashMapArr = this.f43032d;
                if (str != null) {
                    hashMapArr[0].put("ImageWidth", Z20.m8794c(Integer.parseInt(str), this.f43034f));
                }
                if (str2 != null) {
                    hashMapArr[0].put("ImageLength", Z20.m8794c(Integer.parseInt(str2), this.f43034f));
                }
                if (str3 != null) {
                    int parseInt = Integer.parseInt(str3);
                    hashMapArr[0].put("Orientation", Z20.m8794c(parseInt != 90 ? parseInt != 180 ? parseInt != 270 ? 1 : 8 : 3 : 6, this.f43034f));
                }
                if (extractMetadata != null && extractMetadata2 != null) {
                    int parseInt2 = Integer.parseInt(extractMetadata);
                    int parseInt3 = Integer.parseInt(extractMetadata2);
                    if (parseInt3 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    c10391c30.m10940e(parseInt2);
                    byte[] bArr = new byte[6];
                    if (c10391c30.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i = parseInt2 + 6;
                    int i2 = parseInt3 - 6;
                    if (!Arrays.equals(bArr, f43012O)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i2];
                    if (c10391c30.read(bArr2) != i2) {
                        throw new IOException("Can't read exif");
                    }
                    this.f43036h = i;
                    m28674s(0, bArr2);
                }
                if (f43014l) {
                    Log.d("ExifInterface", "Heif meta: " + str + "x" + str2 + ", rotation " + str3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a2, code lost:
    
        r23.f18213b = r22.f43034f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a6, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac A[FALL_THROUGH] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m28662f(p000.Y20 r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10555d30.m28662f(Y20, int, int):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:14|15|16|17|18|19|(16:107|(2:109|110)(1:153)|112|113|(1:115)|116|(3:119|120|(4:125|(3:130|(1:132)(2:140|(1:142))|(3:135|136|137))(2:127|128)|129|121))|118|22|23|24|25|26|(1:92)(1:30)|31|(1:33)(8:35|36|37|38|39|(1:41)(1:77)|42|(1:44)(3:45|(2:46|(2:48|(2:51|52)(1:50))(2:75|76))|(1:54)(4:55|(2:56|(2:58|(1:61)(1:60))(3:66|67|(2:68|(1:74)(2:70|(1:73)(1:72)))))|62|(1:64)(1:65)))))|21|22|23|24|25|26|(1:28)|92|31|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x00fc, code lost:
    
        if (r5 != null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x00fe, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0101, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x00fa, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00f7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x00f8, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0061, code lost:
    
        if (r9 < 16) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x00cf, code lost:
    
        if (r8 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0102, code lost:
    
        if (r2 != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0104, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0107, code lost:
    
        r0 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00f4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00f5, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0143 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0146  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m28663g(java.io.BufferedInputStream r18) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10555d30.m28663g(java.io.BufferedInputStream):int");
    }

    /* renamed from: h */
    public final void m28664h(C10391c30 c10391c30) {
        int i;
        int i2;
        m28667k(c10391c30);
        HashMap[] hashMapArr = this.f43032d;
        Z20 z20 = (Z20) hashMapArr[1].get("MakerNote");
        if (z20 != null) {
            C10391c30 c10391c302 = new C10391c30(z20.f18963d);
            c10391c302.f18213b = this.f43034f;
            byte[] bArr = f43023u;
            byte[] bArr2 = new byte[bArr.length];
            c10391c302.readFully(bArr2);
            c10391c302.m10940e(0L);
            byte[] bArr3 = f43024v;
            byte[] bArr4 = new byte[bArr3.length];
            c10391c302.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c10391c302.m10940e(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c10391c302.m10940e(12L);
            }
            m28675t(c10391c302, 6);
            Z20 z202 = (Z20) hashMapArr[7].get("PreviewImageStart");
            Z20 z203 = (Z20) hashMapArr[7].get("PreviewImageLength");
            if (z202 != null && z203 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", z202);
                hashMapArr[5].put("JPEGInterchangeFormatLength", z203);
            }
            Z20 z204 = (Z20) hashMapArr[8].get("AspectFrame");
            if (z204 != null) {
                int[] iArr = (int[]) z204.m8798g(this.f43034f);
                if (iArr == null || iArr.length != 4) {
                    AbstractC6925S.m30769z("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                Z20 m8794c = Z20.m8794c(i5, this.f43034f);
                Z20 m8794c2 = Z20.m8794c(i6, this.f43034f);
                hashMapArr[0].put("ImageWidth", m8794c);
                hashMapArr[0].put("ImageLength", m8794c2);
            }
        }
    }

    /* renamed from: i */
    public final void m28665i(Y20 y20) {
        if (f43014l) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + y20);
        }
        y20.f18213b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f43025w;
        y20.m8380c(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int readInt = y20.readInt();
                byte[] bArr2 = new byte[4];
                if (y20.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i = length + 8;
                if (i == 16 && !Arrays.equals(bArr2, f43027y)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f43028z)) {
                    return;
                }
                if (Arrays.equals(bArr2, f43026x)) {
                    byte[] bArr3 = new byte[readInt];
                    if (y20.read(bArr3) != readInt) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + AbstractC12602pe0.m33363g(bArr2));
                    }
                    int readInt2 = y20.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == readInt2) {
                        this.f43036h = i;
                        m28674s(0, bArr3);
                        m28680y();
                        m28677v(new Y20(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                }
                int i2 = readInt + 4;
                y20.m8380c(i2);
                length = i + i2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    /* renamed from: j */
    public final void m28666j(Y20 y20) {
        boolean z = f43014l;
        if (z) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + y20);
        }
        y20.m8380c(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        y20.read(bArr);
        y20.read(bArr2);
        y20.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        y20.m8380c(i - y20.f18214c);
        y20.read(bArr4);
        m28662f(new Y20(bArr4), i, 5);
        y20.m8380c(i3 - y20.f18214c);
        y20.f18213b = ByteOrder.BIG_ENDIAN;
        int readInt = y20.readInt();
        if (z) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i4 = 0; i4 < readInt; i4++) {
            int readUnsignedShort = y20.readUnsignedShort();
            int readUnsignedShort2 = y20.readUnsignedShort();
            if (readUnsignedShort == f43004G.f19784a) {
                short readShort = y20.readShort();
                short readShort2 = y20.readShort();
                Z20 m8794c = Z20.m8794c(readShort, this.f43034f);
                Z20 m8794c2 = Z20.m8794c(readShort2, this.f43034f);
                HashMap[] hashMapArr = this.f43032d;
                hashMapArr[0].put("ImageLength", m8794c);
                hashMapArr[0].put("ImageWidth", m8794c2);
                if (z) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            y20.m8380c(readUnsignedShort2);
        }
    }

    /* renamed from: k */
    public final void m28667k(C10391c30 c10391c30) {
        m28672p(c10391c30);
        m28675t(c10391c30, 0);
        m28679x(c10391c30, 0);
        m28679x(c10391c30, 5);
        m28679x(c10391c30, 4);
        m28680y();
        if (this.f43031c == 8) {
            HashMap[] hashMapArr = this.f43032d;
            Z20 z20 = (Z20) hashMapArr[1].get("MakerNote");
            if (z20 != null) {
                C10391c30 c10391c302 = new C10391c30(z20.f18963d);
                c10391c302.f18213b = this.f43034f;
                c10391c302.m8380c(6);
                m28675t(c10391c302, 9);
                Z20 z202 = (Z20) hashMapArr[9].get("ColorSpace");
                if (z202 != null) {
                    hashMapArr[1].put("ColorSpace", z202);
                }
            }
        }
    }

    /* renamed from: l */
    public final void m28668l(C10391c30 c10391c30) {
        if (f43014l) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + c10391c30);
        }
        m28667k(c10391c30);
        HashMap[] hashMapArr = this.f43032d;
        Z20 z20 = (Z20) hashMapArr[0].get("JpgFromRaw");
        if (z20 != null) {
            m28662f(new Y20(z20.f18963d), (int) z20.f18962c, 5);
        }
        Z20 z202 = (Z20) hashMapArr[0].get("ISO");
        Z20 z203 = (Z20) hashMapArr[1].get("PhotographicSensitivity");
        if (z202 == null || z203 != null) {
            return;
        }
        hashMapArr[1].put("PhotographicSensitivity", z202);
    }

    /* renamed from: m */
    public final void m28669m(Y20 y20) {
        if (f43014l) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + y20);
        }
        y20.f18213b = ByteOrder.LITTLE_ENDIAN;
        y20.m8380c(f42998A.length);
        int readInt = y20.readInt() + 8;
        byte[] bArr = f42999B;
        y20.m8380c(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (y20.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int readInt2 = y20.readInt();
                int i = length + 8;
                if (Arrays.equals(f43000C, bArr2)) {
                    byte[] bArr3 = new byte[readInt2];
                    if (y20.read(bArr3) == readInt2) {
                        this.f43036h = i;
                        m28674s(0, bArr3);
                        m28677v(new Y20(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + AbstractC12602pe0.m33363g(bArr2));
                    }
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                length = i + readInt2;
                if (length == readInt) {
                    return;
                }
                if (length > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                y20.m8380c(readInt2);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    /* renamed from: n */
    public final void m28670n(Y20 y20, HashMap hashMap) {
        Z20 z20 = (Z20) hashMap.get("JPEGInterchangeFormat");
        Z20 z202 = (Z20) hashMap.get("JPEGInterchangeFormatLength");
        if (z20 == null || z202 == null) {
            return;
        }
        int m8796e = z20.m8796e(this.f43034f);
        int m8796e2 = z202.m8796e(this.f43034f);
        if (this.f43031c == 7) {
            m8796e += this.f43037i;
        }
        if (m8796e > 0 && m8796e2 > 0 && this.f43030b == null && this.f43029a == null) {
            y20.skip(m8796e);
            y20.read(new byte[m8796e2]);
        }
        if (f43014l) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + m8796e + ", length: " + m8796e2);
        }
    }

    /* renamed from: o */
    public final boolean m28671o(HashMap hashMap) {
        Z20 z20 = (Z20) hashMap.get("ImageLength");
        Z20 z202 = (Z20) hashMap.get("ImageWidth");
        if (z20 == null || z202 == null) {
            return false;
        }
        return z20.m8796e(this.f43034f) <= 512 && z202.m8796e(this.f43034f) <= 512;
    }

    /* renamed from: p */
    public final void m28672p(C10391c30 c10391c30) {
        ByteOrder m28656r = m28656r(c10391c30);
        this.f43034f = m28656r;
        c10391c30.f18213b = m28656r;
        int readUnsignedShort = c10391c30.readUnsignedShort();
        int i = this.f43031c;
        if (i != 7 && i != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c10391c30.readInt();
        if (readInt < 8) {
            throw new IOException(AbstractC9327Mm1.m4805l(readInt, "Invalid first Ifd offset: "));
        }
        int i2 = readInt - 8;
        if (i2 > 0) {
            c10391c30.m8380c(i2);
        }
    }

    /* renamed from: q */
    public final void m28673q() {
        int i = 0;
        while (true) {
            HashMap[] hashMapArr = this.f43032d;
            if (i >= hashMapArr.length) {
                return;
            }
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "The size of tag group[", "]: ");
            m4814u.append(hashMapArr[i].size());
            Log.d("ExifInterface", m4814u.toString());
            for (Map.Entry entry : hashMapArr[i].entrySet()) {
                Z20 z20 = (Z20) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + z20.toString() + ", tagValue: '" + z20.m8797f(this.f43034f) + "'");
            }
            i++;
        }
    }

    /* renamed from: s */
    public final void m28674s(int i, byte[] bArr) {
        C10391c30 c10391c30 = new C10391c30(bArr);
        m28672p(c10391c30);
        m28675t(c10391c30, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0288  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m28675t(p000.C10391c30 r29, int r30) {
        /*
            Method dump skipped, instructions count: 902
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10555d30.m28675t(c30, int):void");
    }

    /* renamed from: u */
    public final void m28676u(int i, String str, String str2) {
        HashMap[] hashMapArr = this.f43032d;
        if (hashMapArr[i].isEmpty() || hashMapArr[i].get(str) == null) {
            return;
        }
        HashMap hashMap = hashMapArr[i];
        hashMap.put(str2, hashMap.get(str));
        hashMapArr[i].remove(str);
    }

    /* renamed from: v */
    public final void m28677v(Y20 y20) {
        Z20 z20;
        int m8796e;
        HashMap hashMap = this.f43032d[4];
        Z20 z202 = (Z20) hashMap.get("Compression");
        if (z202 == null) {
            m28670n(y20, hashMap);
            return;
        }
        int m8796e2 = z202.m8796e(this.f43034f);
        if (m8796e2 != 1) {
            if (m8796e2 == 6) {
                m28670n(y20, hashMap);
                return;
            } else if (m8796e2 != 7) {
                return;
            }
        }
        Z20 z203 = (Z20) hashMap.get("BitsPerSample");
        if (z203 != null) {
            int[] iArr = (int[]) z203.m8798g(this.f43034f);
            int[] iArr2 = f43017o;
            if (Arrays.equals(iArr2, iArr) || (this.f43031c == 3 && (z20 = (Z20) hashMap.get("PhotometricInterpretation")) != null && (((m8796e = z20.m8796e(this.f43034f)) == 1 && Arrays.equals(iArr, f43018p)) || (m8796e == 6 && Arrays.equals(iArr, iArr2))))) {
                Z20 z204 = (Z20) hashMap.get("StripOffsets");
                Z20 z205 = (Z20) hashMap.get("StripByteCounts");
                if (z204 == null || z205 == null) {
                    return;
                }
                long[] m33374m = AbstractC12602pe0.m33374m(z204.m8798g(this.f43034f));
                long[] m33374m2 = AbstractC12602pe0.m33374m(z205.m8798g(this.f43034f));
                if (m33374m == null || m33374m.length == 0) {
                    AbstractC6925S.m30769z("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (m33374m2 == null || m33374m2.length == 0) {
                    AbstractC6925S.m30769z("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (m33374m.length != m33374m2.length) {
                    AbstractC6925S.m30769z("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : m33374m2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.f43035g = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < m33374m.length; i3++) {
                    int i4 = (int) m33374m[i3];
                    int i5 = (int) m33374m2[i3];
                    if (i3 < m33374m.length - 1 && i4 + i5 != m33374m[i3 + 1]) {
                        this.f43035g = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    long j3 = i6;
                    if (y20.skip(j3) != j3) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                    int i7 = i + i6;
                    byte[] bArr2 = new byte[i5];
                    if (y20.read(bArr2) != i5) {
                        Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                        return;
                    }
                    i = i7 + i5;
                    System.arraycopy(bArr2, 0, bArr, i2, i5);
                    i2 += i5;
                }
                if (this.f43035g) {
                    long j4 = m33374m[0];
                    return;
                }
                return;
            }
        }
        if (f43014l) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    /* renamed from: w */
    public final void m28678w(int i, int i2) {
        HashMap[] hashMapArr = this.f43032d;
        boolean isEmpty = hashMapArr[i].isEmpty();
        boolean z = f43014l;
        if (isEmpty || hashMapArr[i2].isEmpty()) {
            if (z) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        Z20 z20 = (Z20) hashMapArr[i].get("ImageLength");
        Z20 z202 = (Z20) hashMapArr[i].get("ImageWidth");
        Z20 z203 = (Z20) hashMapArr[i2].get("ImageLength");
        Z20 z204 = (Z20) hashMapArr[i2].get("ImageWidth");
        if (z20 == null || z202 == null) {
            if (z) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (z203 == null || z204 == null) {
            if (z) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int m8796e = z20.m8796e(this.f43034f);
        int m8796e2 = z202.m8796e(this.f43034f);
        int m8796e3 = z203.m8796e(this.f43034f);
        int m8796e4 = z204.m8796e(this.f43034f);
        if (m8796e >= m8796e3 || m8796e2 >= m8796e4) {
            return;
        }
        HashMap hashMap = hashMapArr[i];
        hashMapArr[i] = hashMapArr[i2];
        hashMapArr[i2] = hashMap;
    }

    /* renamed from: x */
    public final void m28679x(C10391c30 c10391c30, int i) {
        Z20 m8794c;
        Z20 m8794c2;
        HashMap[] hashMapArr = this.f43032d;
        Z20 z20 = (Z20) hashMapArr[i].get("DefaultCropSize");
        Z20 z202 = (Z20) hashMapArr[i].get("SensorTopBorder");
        Z20 z203 = (Z20) hashMapArr[i].get("SensorLeftBorder");
        Z20 z204 = (Z20) hashMapArr[i].get("SensorBottomBorder");
        Z20 z205 = (Z20) hashMapArr[i].get("SensorRightBorder");
        if (z20 != null) {
            if (z20.f18960a == 5) {
                C10228b30[] c10228b30Arr = (C10228b30[]) z20.m8798g(this.f43034f);
                if (c10228b30Arr == null || c10228b30Arr.length != 2) {
                    AbstractC6925S.m30769z("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(c10228b30Arr));
                    return;
                }
                m8794c = Z20.m8793b(c10228b30Arr[0], this.f43034f);
                m8794c2 = Z20.m8793b(c10228b30Arr[1], this.f43034f);
            } else {
                int[] iArr = (int[]) z20.m8798g(this.f43034f);
                if (iArr == null || iArr.length != 2) {
                    AbstractC6925S.m30769z("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                m8794c = Z20.m8794c(iArr[0], this.f43034f);
                m8794c2 = Z20.m8794c(iArr[1], this.f43034f);
            }
            hashMapArr[i].put("ImageWidth", m8794c);
            hashMapArr[i].put("ImageLength", m8794c2);
            return;
        }
        if (z202 != null && z203 != null && z204 != null && z205 != null) {
            int m8796e = z202.m8796e(this.f43034f);
            int m8796e2 = z204.m8796e(this.f43034f);
            int m8796e3 = z205.m8796e(this.f43034f);
            int m8796e4 = z203.m8796e(this.f43034f);
            if (m8796e2 <= m8796e || m8796e3 <= m8796e4) {
                return;
            }
            Z20 m8794c3 = Z20.m8794c(m8796e2 - m8796e, this.f43034f);
            Z20 m8794c4 = Z20.m8794c(m8796e3 - m8796e4, this.f43034f);
            hashMapArr[i].put("ImageLength", m8794c3);
            hashMapArr[i].put("ImageWidth", m8794c4);
            return;
        }
        Z20 z206 = (Z20) hashMapArr[i].get("ImageLength");
        Z20 z207 = (Z20) hashMapArr[i].get("ImageWidth");
        if (z206 == null || z207 == null) {
            Z20 z208 = (Z20) hashMapArr[i].get("JPEGInterchangeFormat");
            Z20 z209 = (Z20) hashMapArr[i].get("JPEGInterchangeFormatLength");
            if (z208 == null || z209 == null) {
                return;
            }
            int m8796e5 = z208.m8796e(this.f43034f);
            int m8796e6 = z208.m8796e(this.f43034f);
            c10391c30.m10940e(m8796e5);
            byte[] bArr = new byte[m8796e6];
            c10391c30.read(bArr);
            m28662f(new Y20(bArr), m8796e5, i);
        }
    }

    /* renamed from: y */
    public final void m28680y() {
        m28678w(0, 5);
        m28678w(0, 4);
        m28678w(5, 4);
        HashMap[] hashMapArr = this.f43032d;
        Z20 z20 = (Z20) hashMapArr[1].get("PixelXDimension");
        Z20 z202 = (Z20) hashMapArr[1].get("PixelYDimension");
        if (z20 != null && z202 != null) {
            hashMapArr[0].put("ImageWidth", z20);
            hashMapArr[0].put("ImageLength", z202);
        }
        if (hashMapArr[4].isEmpty() && m28671o(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (!m28671o(hashMapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m28676u(0, "ThumbnailOrientation", "Orientation");
        m28676u(0, "ThumbnailImageLength", "ImageLength");
        m28676u(0, "ThumbnailImageWidth", "ImageWidth");
        m28676u(5, "ThumbnailOrientation", "Orientation");
        m28676u(5, "ThumbnailImageLength", "ImageLength");
        m28676u(5, "ThumbnailImageWidth", "ImageWidth");
        m28676u(4, "Orientation", "ThumbnailOrientation");
        m28676u(4, "ImageLength", "ThumbnailImageLength");
        m28676u(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
