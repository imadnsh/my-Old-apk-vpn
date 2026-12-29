.class public final Lcom/oblador/keychain/KeychainModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u001e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010%\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 i2\u00020\u0001:\u0001jB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ1\u0010\u0016\u001a\u00020\t2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\t2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\t2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J!\u0010\u001b\u001a\u00020\t2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u0019J!\u0010\u001d\u001a\u00020\t2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u0019J9\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 J)\u0010!\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00062\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008!\u0010\"J\u001f\u0010#\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008#\u0010\u0019J\u0017\u0010$\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008&\u0010%J!\u0010\'\u001a\u00020\t2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007\u00a2\u0006\u0004\u0008\'\u0010\u0019J\u001d\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(\u00a2\u0006\u0004\u0008,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010+2\u0008\u0008\u0001\u0010.\u001a\u00020\u0006\u00a2\u0006\u0004\u0008/\u00100J9\u00102\u001a\u00020\t2\u0006\u00101\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u00082\u0010 J\u0019\u00103\u001a\u00020+2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002\u00a2\u0006\u0004\u00083\u00104J)\u00105\u001a\u00020\t2\u0006\u00101\u001a\u00020\u00062\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u00085\u0010\"J\u0015\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u000606H\u0002\u00a2\u0006\u0004\u00087\u00108J\u001f\u00109\u001a\u00020\t2\u0006\u00101\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020+H\u0002\u00a2\u0006\u0004\u0008<\u0010=J0\u0010D\u001a\u00020C2\u0006\u00101\u001a\u00020\u00062\u0006\u0010>\u001a\u00020+2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0082@\u00a2\u0006\u0004\u0008D\u0010EJ0\u0010G\u001a\u00020C2\u0006\u00101\u001a\u00020\u00062\u0006\u0010F\u001a\u00020+2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0082@\u00a2\u0006\u0004\u0008G\u0010EJ@\u0010K\u001a\u00020J2\u0006\u00101\u001a\u00020\u00062\u0006\u0010F\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H2\u0006\u0010B\u001a\u00020AH\u0082@\u00a2\u0006\u0004\u0008K\u0010LJ\u001f\u0010N\u001a\u00020M2\u0006\u0010>\u001a\u00020+2\u0006\u0010B\u001a\u00020AH\u0002\u00a2\u0006\u0004\u0008N\u0010OJ8\u0010T\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020+2\u0006\u0010R\u001a\u00020+2\u0006\u0010S\u001a\u00020C2\u0006\u0010B\u001a\u00020AH\u0082@\u00a2\u0006\u0004\u0008T\u0010UJ\u001f\u0010\'\u001a\u00020H2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008\'\u0010VR \u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020+0W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR\u0011\u0010c\u001a\u00020(8F\u00a2\u0006\u0006\u001a\u0004\u0008c\u0010dR\u0011\u0010e\u001a\u00020(8F\u00a2\u0006\u0006\u001a\u0004\u0008e\u0010dR\u0011\u0010f\u001a\u00020(8F\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010dR\u0011\u0010g\u001a\u00020(8F\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010dR\u0011\u0010h\u001a\u00020(8F\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010d\u00a8\u0006k"
    }
    d2 = {
        "Lcom/oblador/keychain/KeychainModule;",
        "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;)V",
        "",
        "getName",
        "()Ljava/lang/String;",
        "LTi2;",
        "invalidate",
        "()V",
        "",
        "",
        "getConstants",
        "()Ljava/util/Map;",
        "Lcom/facebook/react/bridge/ReadableMap;",
        "options",
        "username",
        "password",
        "Lcom/facebook/react/bridge/Promise;",
        "promise",
        "setGenericPasswordForOptions",
        "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V",
        "getAllGenericPasswordServices",
        "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V",
        "getGenericPasswordForOptions",
        "resetGenericPasswordForOptions",
        "hasInternetCredentialsForOptions",
        "hasGenericPasswordForOptions",
        "server",
        "setInternetCredentialsForServer",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V",
        "getInternetCredentialsForServer",
        "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V",
        "resetInternetCredentialsForOptions",
        "isPasscodeAuthAvailable",
        "(Lcom/facebook/react/bridge/Promise;)V",
        "getSupportedBiometryType",
        "getSecurityLevel",
        "",
        "useBiometry",
        "usePasscode",
        "LFw;",
        "getCipherStorageForCurrentAPILevel",
        "(ZZ)LFw;",
        "knownName",
        "getCipherStorageByName",
        "(Ljava/lang/String;)LFw;",
        "alias",
        "setGenericPassword",
        "getSelectedStorage",
        "(Lcom/facebook/react/bridge/ReadableMap;)LFw;",
        "getGenericPassword",
        "",
        "doGetAllGenericPasswordServices",
        "()Ljava/util/Collection;",
        "resetGenericPassword",
        "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V",
        "cipherStorage",
        "addCipherStorageToMap",
        "(LFw;)V",
        "current",
        "Lwr1;",
        "resultSet",
        "Llo;",
        "promptInfo",
        "LDw;",
        "decryptCredentials",
        "(Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;",
        "storage",
        "decryptToResult",
        "LTO1;",
        "securityLevel",
        "LEw;",
        "encryptToResult",
        "(Ljava/lang/String;LFw;Ljava/lang/String;Ljava/lang/String;LTO1;Llo;LyF;)Ljava/lang/Object;",
        "LkI1;",
        "getInteractiveHandler",
        "(LFw;Llo;)LkI1;",
        "service",
        "newCipherStorage",
        "oldCipherStorage",
        "decryptionResult",
        "migrateCipherStorage",
        "(Ljava/lang/String;LFw;LFw;LDw;Llo;LyF;)Ljava/lang/Object;",
        "(ZZ)LTO1;",
        "",
        "cipherStorageMap",
        "Ljava/util/Map;",
        "Lxr1;",
        "prefsStorage",
        "Lxr1;",
        "LSG;",
        "coroutineScope",
        "LSG;",
        "Lkotlinx/coroutines/sync/Mutex;",
        "mutex",
        "Lkotlinx/coroutines/sync/Mutex;",
        "isFingerprintAuthAvailable",
        "()Z",
        "isFaceAuthAvailable",
        "isIrisAuthAvailable",
        "isSecureHardwareAvailable",
        "isPasscodeAvailable",
        "Companion",
        "MG0",
        "react-native-keychain_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime LxA1;
    name = "RNKeychainManager"
.end annotation


# static fields
.field public static final Companion:LMG0;

.field public static final EMPTY_STRING:Ljava/lang/String; = ""

.field public static final FACE_SUPPORTED_NAME:Ljava/lang/String; = "Face"

.field public static final FINGERPRINT_SUPPORTED_NAME:Ljava/lang/String; = "Fingerprint"

.field public static final IRIS_SUPPORTED_NAME:Ljava/lang/String; = "Iris"

.field public static final KEYCHAIN_MODULE:Ljava/lang/String; = "RNKeychainManager"

.field private static final LOG_TAG:Ljava/lang/String; = "KeychainModule"


# instance fields
.field private final cipherStorageMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LFw;",
            ">;"
        }
    .end annotation
.end field

.field private final coroutineScope:LSG;

.field private final mutex:Lkotlinx/coroutines/sync/Mutex;

.field private final prefsStorage:Lxr1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LMG0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 2

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/oblador/keychain/KeychainModule;->cipherStorageMap:Ljava/util/Map;

    sget-object v0, LJU;->a:LAP;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object v1

    invoke-virtual {v0, v1}, Lr0;->plus(LHG;)LHG;

    move-result-object v0

    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    iput-object v0, p0, Lcom/oblador/keychain/KeychainModule;->coroutineScope:LSG;

    new-instance v1, Lj41;

    invoke-direct {v1}, Lj41;-><init>()V

    iput-object v1, p0, Lcom/oblador/keychain/KeychainModule;->mutex:Lkotlinx/coroutines/sync/Mutex;

    new-instance v1, LHw0;

    invoke-direct {v1, p1, v0}, LHw0;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LuF;)V

    iput-object v1, p0, Lcom/oblador/keychain/KeychainModule;->prefsStorage:Lxr1;

    new-instance v0, LHw;

    invoke-direct {v0, p1}, LGw;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-direct {p0, v0}, Lcom/oblador/keychain/KeychainModule;->addCipherStorageToMap(LFw;)V

    new-instance v0, LIw;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LIw;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Z)V

    invoke-direct {p0, v0}, Lcom/oblador/keychain/KeychainModule;->addCipherStorageToMap(LFw;)V

    new-instance v0, LIw;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LIw;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Z)V

    invoke-direct {p0, v0}, Lcom/oblador/keychain/KeychainModule;->addCipherStorageToMap(LFw;)V

    new-instance v0, LJw;

    invoke-direct {v0, p1}, LGw;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-direct {p0, v0}, Lcom/oblador/keychain/KeychainModule;->addCipherStorageToMap(LFw;)V

    return-void
.end method

.method public static final synthetic access$decryptCredentials(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p5}, Lcom/oblador/keychain/KeychainModule;->decryptCredentials(Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$decryptToResult(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p5}, Lcom/oblador/keychain/KeychainModule;->decryptToResult(Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$encryptToResult(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;LFw;Ljava/lang/String;Ljava/lang/String;LTO1;Llo;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p7}, Lcom/oblador/keychain/KeychainModule;->encryptToResult(Ljava/lang/String;LFw;Ljava/lang/String;Ljava/lang/String;LTO1;Llo;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getMutex$p(Lcom/oblador/keychain/KeychainModule;)Lkotlinx/coroutines/sync/Mutex;
    .locals 0

    iget-object p0, p0, Lcom/oblador/keychain/KeychainModule;->mutex:Lkotlinx/coroutines/sync/Mutex;

    return-object p0
.end method

.method public static final synthetic access$getPrefsStorage$p(Lcom/oblador/keychain/KeychainModule;)Lxr1;
    .locals 0

    iget-object p0, p0, Lcom/oblador/keychain/KeychainModule;->prefsStorage:Lxr1;

    return-object p0
.end method

.method public static final synthetic access$getSelectedStorage(Lcom/oblador/keychain/KeychainModule;Lcom/facebook/react/bridge/ReadableMap;)LFw;
    .locals 0

    invoke-direct {p0, p1}, Lcom/oblador/keychain/KeychainModule;->getSelectedStorage(Lcom/facebook/react/bridge/ReadableMap;)LFw;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$migrateCipherStorage(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;LFw;LFw;LDw;Llo;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct/range {p0 .. p6}, Lcom/oblador/keychain/KeychainModule;->migrateCipherStorage(Ljava/lang/String;LFw;LFw;LDw;Llo;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final addCipherStorageToMap(LFw;)V
    .locals 2

    iget-object v0, p0, Lcom/oblador/keychain/KeychainModule;->cipherStorageMap:Ljava/util/Map;

    invoke-interface {p1}, LFw;->c()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private final decryptCredentials(Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LFw;",
            "Lwr1;",
            "Llo;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/oblador/keychain/exceptions/CryptoFailedException;,
            Lcom/oblador/keychain/exceptions/KeyStoreAccessException;
        }
    .end annotation

    instance-of v0, p5, LNG0;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, LNG0;

    iget v1, v0, LNG0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LNG0;->h:I

    :goto_0
    move-object v6, v0

    goto :goto_1

    :cond_0
    new-instance v0, LNG0;

    invoke-direct {v0, p0, p5}, LNG0;-><init>(Lcom/oblador/keychain/KeychainModule;LyF;)V

    goto :goto_0

    :goto_1
    iget-object p5, v6, LNG0;->f:Ljava/lang/Object;

    sget-object v0, LTG;->a:LTG;

    iget v1, v6, LNG0;->h:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v3, :cond_2

    if-ne v1, v2, :cond_1

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    return-object p5

    :cond_3
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p5, p3, Lwr1;->c:Ljava/lang/String;

    invoke-interface {p2}, LFw;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    iput v3, v6, LNG0;->h:I

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v1 .. v6}, Lcom/oblador/keychain/KeychainModule;->decryptToResult(Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    return-object p1

    :cond_5
    move v1, v2

    move-object v2, p1

    move p1, v1

    move-object v1, p0

    move-object v4, p3

    move-object v5, p4

    invoke-virtual {p0, p5}, Lcom/oblador/keychain/KeychainModule;->getCipherStorageByName(Ljava/lang/String;)LFw;

    move-result-object v3

    if-eqz v3, :cond_7

    iput p1, v6, LNG0;->h:I

    invoke-direct/range {v1 .. v6}, Lcom/oblador/keychain/KeychainModule;->decryptToResult(Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;

    move-result-object p5

    if-ne p5, v0, :cond_6

    :goto_2
    return-object v0

    :cond_6
    :goto_3
    check-cast p5, LDw;

    return-object p5

    :cond_7
    new-instance p1, Lcom/oblador/keychain/exceptions/KeyStoreAccessException;

    const-string p2, "Wrong cipher storage name \'"

    const-string p3, "\' or cipher not available"

    invoke-static {p2, p5, p3}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final decryptToResult(Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LFw;",
            "Lwr1;",
            "Llo;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/oblador/keychain/exceptions/CryptoFailedException;
        }
    .end annotation

    invoke-direct {p0, p2, p4}, Lcom/oblador/keychain/KeychainModule;->getInteractiveHandler(LFw;Llo;)LkI1;

    move-result-object p4

    iget-object p5, p3, LJ2;->a:Ljava/lang/Object;

    invoke-static {p5}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p5, [B

    iget-object p3, p3, LJ2;->b:Ljava/lang/Object;

    invoke-static {p3}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p3, [B

    sget-object v0, LTO1;->a:LTO1;

    invoke-interface {p2, p4, p1, p5, p3}, LFw;->e(LkI1;Ljava/lang/String;[B[B)V

    sget p1, Lcom/oblador/keychain/exceptions/CryptoFailedException;->a:I

    invoke-interface {p4}, LkI1;->getError()Ljava/lang/Throwable;

    move-result-object p1

    invoke-static {p1}, Lje0;->L(Ljava/lang/Throwable;)V

    invoke-interface {p4}, LkI1;->c()LDw;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p4}, LkI1;->c()LDw;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Lcom/oblador/keychain/exceptions/CryptoFailedException;

    const-string p2, "No decryption results and no error. Something deeply wrong!"

    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final doGetAllGenericPasswordServices()Ljava/util/Collection;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/oblador/keychain/exceptions/KeyStoreAccessException;
        }
    .end annotation

    iget-object v0, p0, Lcom/oblador/keychain/KeychainModule;->prefsStorage:Lxr1;

    check-cast v0, LHw0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    new-instance v2, LCK;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, LCK;-><init>(LHw0;LyF;)V

    iget-object v4, v0, LHw0;->b:Ljava/lang/Object;

    check-cast v4, LuF;

    iget-object v5, v4, LuF;->a:LHG;

    new-instance v6, LBK;

    invoke-direct {v6, v2, v3}, LBK;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v5, v6}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lbr1;

    invoke-virtual {v2}, Lbr1;->a()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v2, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LZq1;

    iget-object v6, v6, LZq1;->a:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    const-string v6, "key"

    invoke-static {v5, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, ":c"

    const/4 v7, 0x0

    invoke-static {v5, v6, v7}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_1

    new-instance v6, LCK;

    invoke-direct {v6, v0, v3}, LCK;-><init>(LHw0;LyF;)V

    iget-object v7, v4, LuF;->a:LHG;

    new-instance v8, LBK;

    invoke-direct {v8, v6, v3}, LBK;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v7, v8}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lbr1;

    invoke-static {v5}, Lgw2;->Z(Ljava/lang/String;)LZq1;

    move-result-object v5

    invoke-virtual {v6, v5}, Lbr1;->b(LZq1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/HashSet;->size()I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0, v2}, Lcom/oblador/keychain/KeychainModule;->getCipherStorageByName(Ljava/lang/String;)LFw;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LFw;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v2, LGw;

    invoke-virtual {v2}, LGw;->s()Ljava/security/KeyStore;

    move-result-object v2

    :try_start_0
    invoke-virtual {v2}, Ljava/security/KeyStore;->aliases()Ljava/util/Enumeration;

    move-result-object v3

    new-instance v4, Ljava/util/HashSet;

    invoke-static {v3}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-direct {v4, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V
    :try_end_0
    .catch Ljava/security/KeyStoreException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :catch_0
    move-exception v0

    new-instance v1, Lcom/oblador/keychain/exceptions/KeyStoreAccessException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Error accessing aliases in keystore "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :cond_5
    return-object v1
.end method

.method private final encryptToResult(Ljava/lang/String;LFw;Ljava/lang/String;Ljava/lang/String;LTO1;Llo;LyF;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LFw;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LTO1;",
            "Llo;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/oblador/keychain/exceptions/CryptoFailedException;
        }
    .end annotation

    invoke-direct {p0, p2, p6}, Lcom/oblador/keychain/KeychainModule;->getInteractiveHandler(LFw;Llo;)LkI1;

    move-result-object p6

    move-object v0, p3

    move-object p3, p1

    move-object p1, p2

    move-object p2, p6

    move-object p6, p5

    move-object p5, p4

    move-object p4, v0

    invoke-interface/range {p1 .. p6}, LFw;->d(LkI1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LTO1;)V

    sget p1, Lcom/oblador/keychain/exceptions/CryptoFailedException;->a:I

    invoke-interface {p2}, LkI1;->getError()Ljava/lang/Throwable;

    move-result-object p1

    invoke-static {p1}, Lje0;->L(Ljava/lang/Throwable;)V

    invoke-interface {p2}, LkI1;->e()LEw;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p2}, LkI1;->e()LEw;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Lcom/oblador/keychain/exceptions/CryptoFailedException;

    const-string p2, "No decryption results and no error. Something deeply wrong!"

    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final getGenericPassword(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 7

    iget-object v0, p0, Lcom/oblador/keychain/KeychainModule;->coroutineScope:LSG;

    new-instance v1, LOG0;

    const/4 v6, 0x0

    move-object v2, p0

    move-object v3, p1

    move-object v5, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v6}, LOG0;-><init>(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/bridge/ReadableMap;LyF;)V

    const/4 p1, 0x3

    const/4 p2, 0x0

    invoke-static {v0, p2, p2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method

.method private final getInteractiveHandler(LFw;Llo;)LkI1;
    .locals 4

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "getReactApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "storage"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "promptInfo"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LFw;->a()Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, Landroid/os/Build;->BRAND:Ljava/lang/String;

    const-string v2, "oneplus"

    const/4 v3, 0x1

    invoke-static {v1, v2, v3}, LE12;->m0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lje0;->e:[Ljava/lang/String;

    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-static {v1, v2}, Lli;->d0([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v1, LoI1;

    invoke-direct {v1, v0, p1, p2}, LmI1;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LFw;Llo;)V

    return-object v1

    :cond_0
    new-instance v1, LmI1;

    invoke-direct {v1, v0, p1, p2}, LmI1;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LFw;Llo;)V

    return-object v1

    :cond_1
    new-instance p1, LpI1;

    const/4 p2, 0x0

    const/4 v0, 0x0

    invoke-direct {p1, p2, v0}, LpI1;-><init>(IZ)V

    return-object p1
.end method

.method private final getSecurityLevel(ZZ)LTO1;
    .locals 2

    .line 5
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/oblador/keychain/KeychainModule;->getCipherStorageForCurrentAPILevel(ZZ)LFw;

    move-result-object p1

    .line 6
    invoke-interface {p1}, LFw;->b()V

    sget-object p1, LTO1;->c:LTO1;

    sget-object p2, LTO1;->b:LTO1;

    invoke-virtual {p1, p2}, LTO1;->a(LTO1;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 7
    sget-object p1, LTO1;->a:LTO1;

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/oblador/keychain/KeychainModule;->isSecureHardwareAvailable()Z

    move-result v0
    :try_end_0
    .catch Lcom/oblador/keychain/exceptions/CryptoFailedException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_1

    return-object p1

    :cond_1
    return-object p2

    .line 9
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Security Level Exception: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "RNKeychainManager"

    invoke-static {v0, p2, p1}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 10
    sget-object p1, LTO1;->a:LTO1;

    return-object p1
.end method

.method private final getSelectedStorage(Lcom/facebook/react/bridge/ReadableMap;)LFw;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/oblador/keychain/exceptions/CryptoFailedException;
        }
    .end annotation

    sget-object v0, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    invoke-static {v0, p1}, LMG0;->a(LMG0;Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LMG0;->e(Ljava/lang/String;)Z

    move-result v1

    invoke-static {v0}, LMG0;->f(Ljava/lang/String;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    const-string v3, "storage"

    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v2

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p0, p1}, Lcom/oblador/keychain/KeychainModule;->getCipherStorageByName(Ljava/lang/String;)LFw;

    move-result-object v2

    :cond_1
    if-nez v2, :cond_2

    invoke-virtual {p0, v1, v0}, Lcom/oblador/keychain/KeychainModule;->getCipherStorageForCurrentAPILevel(ZZ)LFw;

    move-result-object p1

    return-object p1

    :cond_2
    return-object v2
.end method

.method private final migrateCipherStorage(Ljava/lang/String;LFw;LFw;LDw;Llo;LyF;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LFw;",
            "LFw;",
            "LDw;",
            "Llo;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/oblador/keychain/exceptions/KeyStoreAccessException;,
            Lcom/oblador/keychain/exceptions/CryptoFailedException;,
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    instance-of v0, p6, LPG0;

    if-eqz v0, :cond_0

    move-object v0, p6

    check-cast v0, LPG0;

    iget v1, v0, LPG0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LPG0;->j:I

    :goto_0
    move-object v8, v0

    goto :goto_1

    :cond_0
    new-instance v0, LPG0;

    invoke-direct {v0, p0, p6}, LPG0;-><init>(Lcom/oblador/keychain/KeychainModule;LyF;)V

    goto :goto_0

    :goto_1
    iget-object p6, v8, LPG0;->h:Ljava/lang/Object;

    sget-object v0, LTG;->a:LTG;

    iget v1, v8, LPG0;->j:I

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v2, :cond_1

    iget-object p3, v8, LPG0;->g:LFw;

    iget-object p1, v8, LPG0;->f:Ljava/lang/String;

    invoke-static {p6}, Luh0;->S(Ljava/lang/Object;)V

    move-object v1, p0

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p6}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p6, p4, LJ2;->a:Ljava/lang/Object;

    move-object v4, p6

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_7

    iget-object p6, p4, LJ2;->b:Ljava/lang/Object;

    move-object v5, p6

    check-cast v5, Ljava/lang/String;

    if-eqz v5, :cond_6

    iget-object v6, p4, LDw;->c:LTO1;

    iput-object p1, v8, LPG0;->f:Ljava/lang/String;

    iput-object p3, v8, LPG0;->g:LFw;

    iput v2, v8, LPG0;->j:I

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v7, p5

    invoke-direct/range {v1 .. v8}, Lcom/oblador/keychain/KeychainModule;->encryptToResult(Ljava/lang/String;LFw;Ljava/lang/String;Ljava/lang/String;LTO1;Llo;LyF;)Ljava/lang/Object;

    move-result-object p6

    if-ne p6, v0, :cond_3

    return-object v0

    :cond_3
    move-object p1, v2

    :goto_2
    check-cast p6, LEw;

    iget-object p2, v1, Lcom/oblador/keychain/KeychainModule;->prefsStorage:Lxr1;

    check-cast p2, LHw0;

    invoke-virtual {p2, p1, p6}, LHw0;->Q(Ljava/lang/String;LEw;)V

    check-cast p3, LGw;

    invoke-virtual {p3}, LGw;->n()Ljava/lang/String;

    move-result-object p2

    const-string p4, "fallback"

    invoke-static {p2, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p4

    if-nez p4, :cond_4

    move-object p1, p2

    :cond_4
    invoke-virtual {p3}, LGw;->s()Ljava/security/KeyStore;

    move-result-object p2

    :try_start_0
    invoke-virtual {p2, p1}, Ljava/security/KeyStore;->containsAlias(Ljava/lang/String;)Z

    move-result p3

    if-eqz p3, :cond_5

    invoke-virtual {p2, p1}, Ljava/security/KeyStore;->deleteEntry(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_6
    move-object v1, p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Password cannot be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    move-object v1, p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Username cannot be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final resetGenericPassword(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 4

    const-string v0, "RNKeychainManager"

    :try_start_0
    iget-object v1, p0, Lcom/oblador/keychain/KeychainModule;->prefsStorage:Lxr1;

    check-cast v1, LHw0;

    invoke-virtual {v1, p1}, LHw0;->B(Ljava/lang/String;)Lwr1;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v1, v1, Lwr1;->c:Ljava/lang/String;

    invoke-virtual {p0, v1}, Lcom/oblador/keychain/KeychainModule;->getCipherStorageByName(Ljava/lang/String;)LFw;

    move-result-object v1

    if-eqz v1, :cond_1

    check-cast v1, LGw;

    invoke-virtual {v1}, LGw;->n()Ljava/lang/String;

    move-result-object v2

    const-string v3, "fallback"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, p1

    :goto_0
    invoke-virtual {v1}, LGw;->s()Ljava/security/KeyStore;

    move-result-object v1
    :try_end_0
    .catch Lcom/oblador/keychain/exceptions/KeyStoreAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v1, v2}, Ljava/security/KeyStore;->containsAlias(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v1, v2}, Ljava/security/KeyStore;->deleteEntry(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/security/GeneralSecurityException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_3

    :catch_1
    :cond_1
    :goto_1
    :try_start_2
    iget-object v1, p0, Lcom/oblador/keychain/KeychainModule;->prefsStorage:Lxr1;

    check-cast v1, LHw0;

    invoke-virtual {v1, p1}, LHw0;->L(Ljava/lang/String;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_2
    .catch Lcom/oblador/keychain/exceptions/KeyStoreAccessException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v0, "E_UNKNOWN_ERROR"

    invoke-interface {p2, v0, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "E_KEYSTORE_ACCESS_ERROR"

    invoke-interface {p2, v0, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_4
    return-void
.end method

.method private final setGenericPassword(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 9

    iget-object v0, p0, Lcom/oblador/keychain/KeychainModule;->coroutineScope:LSG;

    new-instance v1, LQG0;

    const/4 v8, 0x0

    move-object v2, p0

    move-object v6, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v7, p5

    invoke-direct/range {v1 .. v8}, LQG0;-><init>(Lcom/oblador/keychain/KeychainModule;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;LyF;)V

    const/4 p1, 0x3

    const/4 p2, 0x0

    invoke-static {v0, p2, p2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method


# virtual methods
.method public final getAllGenericPasswordServices(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string p1, "promise"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-direct {p0}, Lcom/oblador/keychain/KeychainModule;->doGetAllGenericPasswordServices()Ljava/util/Collection;

    move-result-object p1

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    invoke-interface {p1, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/facebook/react/bridge/Arguments;->makeNativeArray(Ljava/lang/Object;)Lcom/facebook/react/bridge/WritableNativeArray;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/oblador/keychain/exceptions/KeyStoreAccessException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, "E_KEYSTORE_ACCESS_ERROR"

    invoke-interface {p2, v0, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final getCipherStorageByName(Ljava/lang/String;)LFw;
    .locals 1

    const-string v0, "knownName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/oblador/keychain/KeychainModule;->cipherStorageMap:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LFw;

    return-object p1
.end method

.method public final getCipherStorageForCurrentAPILevel(ZZ)LFw;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/oblador/keychain/exceptions/CryptoFailedException;
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lcom/oblador/keychain/KeychainModule;->isFingerprintAuthAvailable()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lcom/oblador/keychain/KeychainModule;->isFaceAuthAvailable()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lcom/oblador/keychain/KeychainModule;->isIrisAuthAvailable()Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    move p1, v1

    goto :goto_0

    :cond_1
    move p1, v0

    :goto_0
    if-eqz p2, :cond_2

    invoke-virtual {p0}, Lcom/oblador/keychain/KeychainModule;->isPasscodeAvailable()Z

    move-result p2

    if-eqz p2, :cond_2

    move v0, v1

    :cond_2
    iget-object p2, p0, Lcom/oblador/keychain/KeychainModule;->cipherStorageMap:Ljava/util/Map;

    invoke-interface {p2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 v1, 0x0

    :cond_3
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const-string v3, "RNKeychainManager"

    if-eqz v2, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LFw;

    invoke-interface {v2}, LFw;->c()Ljava/lang/String;

    move-result-object v4

    const-string v5, "Probe cipher storage: "

    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    move-object v3, v2

    check-cast v3, LGw;

    invoke-interface {v3}, LFw;->a()Z

    move-result v3

    mul-int/lit16 v3, v3, 0x3e8

    add-int/lit8 v3, v3, 0x17

    if-eqz v1, :cond_4

    move-object v4, v1

    check-cast v4, LGw;

    invoke-interface {v4}, LFw;->a()Z

    move-result v4

    mul-int/lit16 v4, v4, 0x3e8

    add-int/lit8 v4, v4, 0x17

    if-lt v3, v4, :cond_3

    :cond_4
    invoke-interface {v2}, LFw;->a()Z

    move-result v3

    if-eqz v3, :cond_5

    if-nez p1, :cond_5

    if-eqz v0, :cond_3

    :cond_5
    move-object v1, v2

    goto :goto_1

    :cond_6
    if-eqz v1, :cond_7

    invoke-interface {v1}, LFw;->c()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Selected storage: "

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-object v1

    :cond_7
    new-instance p1, Lcom/oblador/keychain/exceptions/CryptoFailedException;

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const-string v0, "Unsupported Android SDK "

    invoke-static {p2, v0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public getConstants()Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sget-object v1, LTO1;->a:LTO1;

    const-string v1, "ANY"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v2

    const/4 v3, 0x1

    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    const-string v4, "SECURITY_LEVEL_%s"

    invoke-static {v4, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, LTO1;->a:LTO1;

    const-string v1, "SECURE_SOFTWARE"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, LTO1;->a:LTO1;

    const-string v1, "SECURE_HARDWARE"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final getGenericPasswordForOptions(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    invoke-static {v0, p1}, LMG0;->d(LMG0;Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p1, p2}, Lcom/oblador/keychain/KeychainModule;->getGenericPassword(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public final getInternetCredentialsForServer(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "server"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/oblador/keychain/KeychainModule;->getGenericPassword(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNKeychainManager"

    return-object v0
.end method

.method public final getSecurityLevel(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    invoke-static {v0, p1}, LMG0;->a(LMG0;Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;

    move-result-object p1

    .line 2
    invoke-static {p1}, LMG0;->e(Ljava/lang/String;)Z

    move-result v0

    .line 3
    invoke-static {p1}, LMG0;->f(Ljava/lang/String;)Z

    move-result p1

    .line 4
    invoke-direct {p0, v0, p1}, Lcom/oblador/keychain/KeychainModule;->getSecurityLevel(ZZ)LTO1;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public final getSupportedBiometryType(Lcom/facebook/react/bridge/Promise;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "RNKeychainManager"

    const-string v1, "promise"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v1

    const-string v2, "getReactApplicationContext(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LHS;->A(Landroid/content/ContextWrapper;)LHS;

    move-result-object v1

    const/16 v2, 0xf

    invoke-virtual {v1, v2}, LHS;->p(I)I

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    invoke-virtual {p0}, Lcom/oblador/keychain/KeychainModule;->isFingerprintAuthAvailable()Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v2, "Fingerprint"

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :catch_0
    move-exception v1

    goto :goto_2

    :cond_0
    invoke-virtual {p0}, Lcom/oblador/keychain/KeychainModule;->isFaceAuthAvailable()Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v2, "Face"

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lcom/oblador/keychain/KeychainModule;->isIrisAuthAvailable()Z

    move-result v1

    if-eqz v1, :cond_2

    const-string v2, "Iris"

    :cond_2
    :goto_0
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :goto_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, v1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v0, "E_UNKNOWN_ERROR"

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    :goto_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, v1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v0, "E_SUPPORTED_BIOMETRY_ERROR"

    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_3
    return-void
.end method

.method public final hasGenericPasswordForOptions(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    invoke-static {v0, p1}, LMG0;->d(LMG0;Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lcom/oblador/keychain/KeychainModule;->prefsStorage:Lxr1;

    check-cast v0, LHw0;

    invoke-virtual {v0, p1}, LHw0;->B(Ljava/lang/String;)Lwr1;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "No entry found for service: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "RNKeychainManager"

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public final hasInternetCredentialsForOptions(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "options"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "server"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    iget-object v0, p0, Lcom/oblador/keychain/KeychainModule;->prefsStorage:Lxr1;

    check-cast v0, LHw0;

    invoke-virtual {v0, p1}, LHw0;->B(Ljava/lang/String;)Lwr1;

    move-result-object v0

    if-nez v0, :cond_1

    const-string v0, "No entry found for service: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "RNKeychainManager"

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :cond_1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public invalidate()V
    .locals 3

    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    iget-object v0, p0, Lcom/oblador/keychain/KeychainModule;->coroutineScope:LSG;

    invoke-static {v0}, LZI;->F(LSG;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/oblador/keychain/KeychainModule;->coroutineScope:LSG;

    const-string v1, "RNKeychainManager has been destroyed."

    const/4 v2, 0x0

    invoke-static {v1, v2}, LHP;->b(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    move-result-object v1

    invoke-static {v0, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    :cond_0
    :try_start_0
    sget-object v0, LCw;->b:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->remove()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Failed to clear cipher cache: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Cw"

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final isFaceAuthAvailable()Z
    .locals 3

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "getReactApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LHS;->A(Landroid/content/ContextWrapper;)LHS;

    move-result-object v0

    const/16 v2, 0xf

    invoke-virtual {v0, v2}, LHS;->p(I)I

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "android.hardware.biometrics.face"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final isFingerprintAuthAvailable()Z
    .locals 3

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "getReactApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LHS;->A(Landroid/content/ContextWrapper;)LHS;

    move-result-object v0

    const/16 v2, 0xf

    invoke-virtual {v0, v2}, LHS;->p(I)I

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "android.hardware.fingerprint"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final isIrisAuthAvailable()Z
    .locals 3

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "getReactApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LHS;->A(Landroid/content/ContextWrapper;)LHS;

    move-result-object v0

    const/16 v2, 0xf

    invoke-virtual {v0, v2}, LHS;->p(I)I

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "android.hardware.biometrics.iris"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final isPasscodeAuthAvailable(Lcom/facebook/react/bridge/Promise;)V
    .locals 4
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "promise"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "getReactApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    const/4 v3, 0x0

    if-lt v1, v2, :cond_0

    invoke-static {v0}, LHS;->A(Landroid/content/ContextWrapper;)LHS;

    move-result-object v0

    const v1, 0x8000

    invoke-virtual {v0, v1}, LHS;->p(I)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v3, 0x1

    :cond_0
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    const-string v1, "RNKeychainManager"

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const-string v1, "E_UNKNOWN_ERROR"

    invoke-interface {p1, v1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final isPasscodeAvailable()Z
    .locals 3

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "getReactApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_0

    invoke-static {v0}, LHS;->A(Landroid/content/ContextWrapper;)LHS;

    move-result-object v0

    const v1, 0x8000

    invoke-virtual {v0, v1}, LHS;->p(I)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final isSecureHardwareAvailable()Z
    .locals 3

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "getReactApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v1, v2, :cond_0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const-string v1, "android.hardware.strongbox_keystore"

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final resetGenericPasswordForOptions(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    invoke-static {v0, p1}, LMG0;->d(LMG0;Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Lcom/oblador/keychain/KeychainModule;->resetGenericPassword(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public final resetInternetCredentialsForOptions(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "options"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "server"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/oblador/keychain/KeychainModule;->resetGenericPassword(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public final setGenericPasswordForOptions(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 7
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "username"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "password"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/oblador/keychain/KeychainModule;->Companion:LMG0;

    invoke-static {v0, p1}, LMG0;->d(LMG0;Lcom/facebook/react/bridge/ReadableMap;)Ljava/lang/String;

    move-result-object v2

    move-object v1, p0

    move-object v5, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, Lcom/oblador/keychain/KeychainModule;->setGenericPassword(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public final setInternetCredentialsForServer(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "server"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "username"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "password"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct/range {p0 .. p5}, Lcom/oblador/keychain/KeychainModule;->setGenericPassword(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method
