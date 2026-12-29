.class public final Lcom/facebook/react/bridge/ReactCxxErrorHandler;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LkV;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J#\u0010\u0008\u001a\u00020\u00072\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/facebook/react/bridge/ReactCxxErrorHandler;",
        "",
        "<init>",
        "()V",
        "handlerObject",
        "Ljava/lang/reflect/Method;",
        "handleErrorFunc",
        "LTi2;",
        "setHandleErrorFunc",
        "(Ljava/lang/Object;Ljava/lang/reflect/Method;)V",
        "",
        "message",
        "handleError",
        "(Ljava/lang/String;)V",
        "Ljava/lang/reflect/Method;",
        "Ljava/lang/Object;",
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
.field public static final INSTANCE:Lcom/facebook/react/bridge/ReactCxxErrorHandler;

.field private static handleErrorFunc:Ljava/lang/reflect/Method;

.field private static handlerObject:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/facebook/react/bridge/ReactCxxErrorHandler;

    invoke-direct {v0}, Lcom/facebook/react/bridge/ReactCxxErrorHandler;-><init>()V

    sput-object v0, Lcom/facebook/react/bridge/ReactCxxErrorHandler;->INSTANCE:Lcom/facebook/react/bridge/ReactCxxErrorHandler;

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final handleError(Ljava/lang/String;)V
    .locals 2
    .annotation build LkV;
    .end annotation

    sget-object v0, Lcom/facebook/react/bridge/ReactCxxErrorHandler;->handleErrorFunc:Ljava/lang/reflect/Method;

    if-eqz v0, :cond_0

    :try_start_0
    new-instance v1, Ljava/lang/Exception;

    invoke-direct {v1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object p0

    sget-object v1, Lcom/facebook/react/bridge/ReactCxxErrorHandler;->handlerObject:Ljava/lang/Object;

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    const-string v0, "ReactCxxErrorHandler"

    const-string v1, "Failed to invoke error handler function"

    invoke-static {v0, v1, p0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public static final setHandleErrorFunc(Ljava/lang/Object;Ljava/lang/reflect/Method;)V
    .locals 0
    .annotation build LkV;
    .end annotation

    sput-object p0, Lcom/facebook/react/bridge/ReactCxxErrorHandler;->handlerObject:Ljava/lang/Object;

    sput-object p1, Lcom/facebook/react/bridge/ReactCxxErrorHandler;->handleErrorFunc:Ljava/lang/reflect/Method;

    return-void
.end method
