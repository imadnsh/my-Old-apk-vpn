.class public final Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour$Companion;",
        "",
        "()V",
        "fromValueOrNull",
        "Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;",
        "value",
        "",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromValueOrNull(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;
    .locals 1

    const-string v0, "fill"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;->FILL:Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;

    return-object p1

    :cond_0
    const-string v0, "hug"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;->HUG:Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method
