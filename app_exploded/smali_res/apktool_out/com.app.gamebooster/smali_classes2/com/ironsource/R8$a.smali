.class public final Lcom/ironsource/R8$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/R8;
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
    invoke-direct {p0}, Lcom/ironsource/R8$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/R8;
    .locals 8

    const-string v0, "toString(...)"

    invoke-static {v0}, LxM;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {}, Lcom/ironsource/sdk/IronSourceNetwork;->getControllerManager()Lcom/ironsource/sdk/controller/e;

    move-result-object v3

    new-instance v1, Lcom/ironsource/oc;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    const/16 v6, 0xc

    const/4 v7, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, Lcom/ironsource/oc;-><init>(Ljava/lang/String;Lcom/ironsource/sdk/controller/e;Lcom/ironsource/m9;Lcom/ironsource/j1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v0, Lcom/ironsource/R8;

    new-instance v3, Lcom/ironsource/J8;

    invoke-direct {v3}, Lcom/ironsource/J8;-><init>()V

    invoke-direct {v0, v2, v1, v3}, Lcom/ironsource/R8;-><init>(Ljava/lang/String;Lcom/ironsource/pc;Lcom/ironsource/I8;)V

    return-object v0
.end method
