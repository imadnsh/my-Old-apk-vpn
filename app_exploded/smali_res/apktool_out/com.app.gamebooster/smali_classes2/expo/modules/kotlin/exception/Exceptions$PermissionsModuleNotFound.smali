.class public final Lexpo/modules/kotlin/exception/Exceptions$PermissionsModuleNotFound;
.super Lexpo/modules/kotlin/exception/Exceptions$ModuleNotFound;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "expo/modules/kotlin/exception/Exceptions$PermissionsModuleNotFound",
        "Lexpo/modules/kotlin/exception/Exceptions$ModuleNotFound;",
        "<init>",
        "()V",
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


# direct methods
.method public constructor <init>()V
    .locals 2

    const-class v0, Lmn1;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-direct {p0, v0}, Lexpo/modules/kotlin/exception/Exceptions$ModuleNotFound;-><init>(LXD0;)V

    return-void
.end method
