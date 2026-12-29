.class public final enum Lcom/adapty/ui/internal/ui/event/LifecyclePhase;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adapty/ui/internal/ui/event/LifecyclePhase;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0008\u0080\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/event/LifecyclePhase;",
        "",
        "key",
        "",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "getKey",
        "()Ljava/lang/String;",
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
.field private static final synthetic $VALUES:[Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

.field public static final enum DID_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

.field public static final enum DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

.field public static final enum WILL_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

.field public static final enum WILL_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;


# instance fields
.field private final key:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lcom/adapty/ui/internal/ui/event/LifecyclePhase;
    .locals 4

    sget-object v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->WILL_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    sget-object v1, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->DID_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    sget-object v2, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->WILL_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    sget-object v3, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    filled-new-array {v0, v1, v2, v3}, [Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    const/4 v1, 0x0

    const-string v2, "on_will_appear"

    const-string v3, "WILL_APPEAR"

    invoke-direct {v0, v3, v1, v2}, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->WILL_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    new-instance v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    const/4 v1, 0x1

    const-string v2, "on_did_appear"

    const-string v3, "DID_APPEAR"

    invoke-direct {v0, v3, v1, v2}, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->DID_APPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    new-instance v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    const/4 v1, 0x2

    const-string v2, "on_will_disappear"

    const-string v3, "WILL_DISAPPEAR"

    invoke-direct {v0, v3, v1, v2}, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->WILL_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    new-instance v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    const/4 v1, 0x3

    const-string v2, "on_did_disappear"

    const-string v3, "DID_DISAPPEAR"

    invoke-direct {v0, v3, v1, v2}, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->DID_DISAPPEAR:Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    invoke-static {}, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->$values()[Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->$VALUES:[Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->key:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/event/LifecyclePhase;
    .locals 1

    const-class v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    return-object p0
.end method

.method public static values()[Lcom/adapty/ui/internal/ui/event/LifecyclePhase;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->$VALUES:[Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/adapty/ui/internal/ui/event/LifecyclePhase;

    return-object v0
.end method


# virtual methods
.method public final getKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/LifecyclePhase;->key:Ljava/lang/String;

    return-object v0
.end method
