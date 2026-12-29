.class public final Lcom/ironsource/i3;
.super Lcom/ironsource/r1;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/ironsource/u1;)V
    .locals 8

    const-string v0, "eventBaseData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/ironsource/Z9;->i()Lcom/ironsource/Z9;

    move-result-object v3

    const-string v0, "getInstance(...)"

    invoke-static {v3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lcom/ironsource/o3$c;

    invoke-direct {v4}, Lcom/ironsource/o3$c;-><init>()V

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v7}, Lcom/ironsource/r1;-><init>(Lcom/ironsource/u1;Lcom/ironsource/R7;Lcom/ironsource/cc;Lcom/ironsource/E4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method
