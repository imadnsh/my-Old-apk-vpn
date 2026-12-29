.class public abstract Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/Effect;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/store/Effect;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "ObserverModeWarning"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$HandlerInFullMode;,
        Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingHandler;,
        Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u00002\u00020\u0001:\u0003\u000b\u000c\rB\u0017\u0008\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\n\u0082\u0001\u0003\u000e\u000f\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;",
        "Lcom/adapty/ui/internal/store/Effect;",
        "message",
        "",
        "level",
        "Lcom/adapty/utils/AdaptyLogLevel;",
        "(Ljava/lang/String;Lcom/adapty/utils/AdaptyLogLevel;)V",
        "getLevel",
        "()Lcom/adapty/utils/AdaptyLogLevel;",
        "getMessage",
        "()Ljava/lang/String;",
        "HandlerInFullMode",
        "MissingHandler",
        "MissingRestoreHandler",
        "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$HandlerInFullMode;",
        "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingHandler;",
        "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final level:Lcom/adapty/utils/AdaptyLogLevel;

.field private final message:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/String;Lcom/adapty/utils/AdaptyLogLevel;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;->message:Ljava/lang/String;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;->level:Lcom/adapty/utils/AdaptyLogLevel;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/adapty/utils/AdaptyLogLevel;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;-><init>(Ljava/lang/String;Lcom/adapty/utils/AdaptyLogLevel;)V

    return-void
.end method


# virtual methods
.method public final getLevel()Lcom/adapty/utils/AdaptyLogLevel;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;->level:Lcom/adapty/utils/AdaptyLogLevel;

    return-object v0
.end method

.method public final getMessage()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;->message:Ljava/lang/String;

    return-object v0
.end method
