.class public final Lcom/ironsource/u6;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/v6;Lcom/ironsource/x0;Lcom/ironsource/g0;Lcom/ironsource/G6;)Lcom/ironsource/t6;
    .locals 9
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adTools"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adProperties"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fullscreenAdUnitFactory"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/ironsource/t6;

    const/16 v7, 0x8

    const/4 v8, 0x0

    const/4 v5, 0x0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v8}, Lcom/ironsource/t6;-><init>(Lcom/ironsource/v6;Lcom/ironsource/x0;Lcom/ironsource/g0;Lcom/ironsource/K6$b;Lcom/ironsource/G6;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1
.end method
