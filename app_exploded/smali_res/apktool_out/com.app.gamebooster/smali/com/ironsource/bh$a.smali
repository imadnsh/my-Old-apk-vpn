.class public final Lcom/ironsource/bh$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/bh;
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
    invoke-direct {p0}, Lcom/ironsource/bh$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/b1;Lcom/ironsource/F0;)Lcom/ironsource/bh;
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Lcom/ironsource/F0;->u()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lcom/ironsource/L2;

    invoke-direct {v0, p1, p2}, Lcom/ironsource/L2;-><init>(Lcom/ironsource/b1;Lcom/ironsource/F0;)V

    return-object v0

    :cond_0
    new-instance v0, Lcom/ironsource/ad;

    invoke-direct {v0, p1, p2}, Lcom/ironsource/ad;-><init>(Lcom/ironsource/b1;Lcom/ironsource/F0;)V

    return-object v0
.end method
