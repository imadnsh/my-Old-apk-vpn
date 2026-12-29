.class public final enum Lcom/adapty/ui/internal/ui/LifecycleEvent;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adapty/ui/internal/ui/LifecycleEvent;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0006\u0008\u0080\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\u0008\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/LifecycleEvent;",
        "",
        "(Ljava/lang/String;I)V",
        "WILL_APPEAR",
        "DID_APPEAR",
        "WILL_DISAPPEAR",
        "DID_DISAPPEAR",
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
.field private static final synthetic $VALUES:[Lcom/adapty/ui/internal/ui/LifecycleEvent;

.field public static final enum DID_APPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

.field public static final enum DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

.field public static final enum WILL_APPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

.field public static final enum WILL_DISAPPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;


# direct methods
.method private static final synthetic $values()[Lcom/adapty/ui/internal/ui/LifecycleEvent;
    .locals 4

    sget-object v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;->WILL_APPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    sget-object v1, Lcom/adapty/ui/internal/ui/LifecycleEvent;->DID_APPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    sget-object v2, Lcom/adapty/ui/internal/ui/LifecycleEvent;->WILL_DISAPPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    sget-object v3, Lcom/adapty/ui/internal/ui/LifecycleEvent;->DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    filled-new-array {v0, v1, v2, v3}, [Lcom/adapty/ui/internal/ui/LifecycleEvent;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;

    const-string v1, "WILL_APPEAR"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/LifecycleEvent;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;->WILL_APPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    new-instance v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;

    const-string v1, "DID_APPEAR"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/LifecycleEvent;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;->DID_APPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    new-instance v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;

    const-string v1, "WILL_DISAPPEAR"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/LifecycleEvent;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;->WILL_DISAPPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    new-instance v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;

    const-string v1, "DID_DISAPPEAR"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/LifecycleEvent;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;->DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/LifecycleEvent;

    invoke-static {}, Lcom/adapty/ui/internal/ui/LifecycleEvent;->$values()[Lcom/adapty/ui/internal/ui/LifecycleEvent;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;->$VALUES:[Lcom/adapty/ui/internal/ui/LifecycleEvent;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/LifecycleEvent;
    .locals 1

    const-class v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/ui/LifecycleEvent;

    return-object p0
.end method

.method public static values()[Lcom/adapty/ui/internal/ui/LifecycleEvent;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/ui/LifecycleEvent;->$VALUES:[Lcom/adapty/ui/internal/ui/LifecycleEvent;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/adapty/ui/internal/ui/LifecycleEvent;

    return-object v0
.end method
