.class final synthetic Lcom/ironsource/F1$b;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/F1;-><init>(Lcom/ironsource/P7;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/ironsource/H1;Lcom/ironsource/N1;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbf0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    const-string v6, "reportScan(Lcom/ironsource/services/anr/AnrScanSummary;)V"

    const/4 v2, 0x0

    const/4 v1, 0x1

    const-class v3, Lcom/ironsource/G1;

    const-string v5, "reportScan"

    move-object v0, p0

    move-object v4, p1

    invoke-direct/range {v0 .. v6}, Laf0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/L1;)V
    .locals 1

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/G1;

    invoke-virtual {v0, p1}, Lcom/ironsource/G1;->a(Lcom/ironsource/L1;)V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lcom/ironsource/L1;

    invoke-virtual {p0, p1}, Lcom/ironsource/F1$b;->a(Lcom/ironsource/L1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
