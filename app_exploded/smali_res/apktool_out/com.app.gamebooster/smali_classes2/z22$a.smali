.class public final Lz22$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz22;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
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
    invoke-direct {p0}, Lz22$a;-><init>()V

    return-void
.end method

.method public static a(Lx22;)Lkotlin/Pair;
    .locals 3

    const-string v0, "model"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lx22;->isDisabledInternally()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance p0, Lkotlin/Pair;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, LK22;->UNSUBSCRIBE:LK22;

    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0

    :cond_0
    sget-object v0, LK22;->Companion:LK22$a;

    invoke-virtual {p0}, Lx22;->getRemoteDisabledReason()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LK22$a;->a(Ljava/lang/Integer;)LK22;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Lx22;->getOptedIn()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lx22;->getStatus()LK22;

    move-result-object v0

    sget-object v2, LK22;->SUBSCRIBED:LK22;

    if-ne v0, v2, :cond_2

    invoke-virtual {p0}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_2

    const/4 v1, 0x1

    move-object v0, v2

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Lx22;->getOptedIn()Z

    move-result v0

    if-nez v0, :cond_3

    sget-object p0, LK22;->UNSUBSCRIBE:LK22;

    :goto_0
    move-object v0, p0

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, Lx22;->getStatus()LK22;

    move-result-object p0

    goto :goto_0

    :goto_1
    new-instance p0, Lkotlin/Pair;

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-direct {p0, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0
.end method
