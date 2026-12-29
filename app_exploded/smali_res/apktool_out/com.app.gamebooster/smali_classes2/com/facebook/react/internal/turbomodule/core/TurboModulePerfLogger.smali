.class public final Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LkV;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\t\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ!\u0010\u000b\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\nJ!\u0010\u000c\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\nJ!\u0010\r\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\r\u0010\nJ!\u0010\u000e\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\nJ!\u0010\u000f\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\nJ!\u0010\u0010\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\nJ!\u0010\u0011\u001a\u00020\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\nJ\u0018\u0010\u0014\u001a\u00020\u00082\u0006\u0010\u0013\u001a\u00020\u0012H\u0083 \u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00082\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0016\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;",
        "",
        "<init>",
        "()V",
        "",
        "moduleName",
        "",
        "id",
        "LTi2;",
        "moduleCreateStart",
        "(Ljava/lang/String;I)V",
        "moduleCreateCacheHit",
        "moduleCreateConstructStart",
        "moduleCreateConstructEnd",
        "moduleCreateSetUpStart",
        "moduleCreateSetUpEnd",
        "moduleCreateEnd",
        "moduleCreateFail",
        "Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;",
        "perfLogger",
        "jniEnableCppLogging",
        "(Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;)V",
        "enableLogging",
        "nativeModulePerfLogger",
        "Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;

.field private static nativeModulePerfLogger:Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;

    invoke-direct {v0}, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;-><init>()V

    sput-object v0, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->INSTANCE:Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;

    const-string v0, "turbomodulejsijni"

    invoke-static {v0}, Lcom/facebook/soloader/SoLoader;->m(Ljava/lang/String;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final native jniEnableCppLogging(Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;)V
    .annotation build LkV;
    .end annotation
.end method

.method public static final moduleCreateCacheHit(Ljava/lang/String;I)V
    .locals 0

    sget-object p1, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->nativeModulePerfLogger:Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;

    if-eqz p1, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;->a()V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    return-void
.end method

.method public static final moduleCreateConstructEnd(Ljava/lang/String;I)V
    .locals 0

    sget-object p1, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->nativeModulePerfLogger:Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;

    if-eqz p1, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;->b()V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    return-void
.end method

.method public static final moduleCreateConstructStart(Ljava/lang/String;I)V
    .locals 0

    sget-object p1, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->nativeModulePerfLogger:Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;

    if-eqz p1, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;->c()V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    return-void
.end method

.method public static final moduleCreateEnd(Ljava/lang/String;I)V
    .locals 0

    sget-object p1, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->nativeModulePerfLogger:Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;

    if-eqz p1, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;->d()V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    return-void
.end method

.method public static final moduleCreateFail(Ljava/lang/String;I)V
    .locals 0

    sget-object p1, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->nativeModulePerfLogger:Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;

    if-eqz p1, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;->e()V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    return-void
.end method

.method public static final moduleCreateSetUpEnd(Ljava/lang/String;I)V
    .locals 0

    sget-object p1, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->nativeModulePerfLogger:Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;

    if-eqz p1, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;->f()V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    return-void
.end method

.method public static final moduleCreateSetUpStart(Ljava/lang/String;I)V
    .locals 0

    sget-object p1, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->nativeModulePerfLogger:Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;

    if-eqz p1, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;->g()V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    return-void
.end method

.method public static final moduleCreateStart(Ljava/lang/String;I)V
    .locals 0

    sget-object p1, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->nativeModulePerfLogger:Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;

    if-eqz p1, :cond_1

    if-eqz p0, :cond_0

    invoke-virtual {p1}, Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;->h()V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    return-void
.end method


# virtual methods
.method public final enableLogging(Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;)V
    .locals 0

    if-eqz p1, :cond_0

    sput-object p1, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->nativeModulePerfLogger:Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;

    invoke-direct {p0, p1}, Lcom/facebook/react/internal/turbomodule/core/TurboModulePerfLogger;->jniEnableCppLogging(Lcom/facebook/react/reactperflogger/NativeModulePerfLogger;)V

    :cond_0
    return-void
.end method
