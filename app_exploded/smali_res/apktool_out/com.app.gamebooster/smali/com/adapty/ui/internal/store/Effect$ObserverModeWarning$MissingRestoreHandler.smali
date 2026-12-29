.class public final Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;
.super Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MissingRestoreHandler"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;",
        "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;",
        "()V",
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
.field public static final $stable:I

.field public static final INSTANCE:Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;

    invoke-direct {v0}, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;

    return-void
.end method

.method private constructor <init>()V
    .locals 3

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    const/4 v1, 0x0

    const-string v2, "To handle restore manually in Observer Mode, implement getRestoreHandler() in observerModeHandler"

    invoke-direct {p0, v2, v0, v1}, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;-><init>(Ljava/lang/String;Lcom/adapty/utils/AdaptyLogLevel;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method
