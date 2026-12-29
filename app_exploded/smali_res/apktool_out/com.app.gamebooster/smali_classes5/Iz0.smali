.class public final LIz0;
.super Ln11;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "LIz0;",
        "Ln11;",
        "<init>",
        "()V",
        "Lq11;",
        "a",
        "()Lq11;",
        "Hz0",
        "expo-modules-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public c:LT41;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ln11;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lq11;
    .locals 6

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-class v1, LIz0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ".ModuleDefinition"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "[ExpoModulesCore] "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v0, LXw;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LXw;-><init>(Ln11;Z)V

    const-string v1, "ExpoModulesCoreJSLogger"

    iput-object v1, v0, LXw;->k:Ljava/lang/String;

    const-string v1, "ExpoModulesCoreJSLogger.onNewError"

    const-string v2, "ExpoModulesCoreJSLogger.onNewWarning"

    const-string v3, "ExpoModulesCoreJSLogger.onNewDebug"

    const-string v4, "ExpoModulesCoreJSLogger.onNewInfo"

    const-string v5, "ExpoModulesCoreJSLogger.onNewTrace"

    filled-new-array {v1, v2, v3, v4, v5}, [Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LXw;->b([Ljava/lang/String;)V

    iget-object v1, v0, LXw;->o:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    sget-object v2, LA20;->a:LA20;

    new-instance v3, LWm;

    new-instance v4, Li2;

    const/16 v5, 0xf

    invoke-direct {v4, p0, v5}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v3, v2, v4}, LWm;-><init>(LA20;Lte0;)V

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, LXw;->d()Lq11;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v0

    :catchall_0
    move-exception v0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public final d(Lexpo/modules/kotlin/exception/CodedException;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_0
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    const-string v1, "message"

    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "ExpoModulesCoreJSLogger.onNewError"

    invoke-virtual {p0, p1, v0}, Ln11;->c(Landroid/os/Bundle;Ljava/lang/String;)V

    return-void
.end method
