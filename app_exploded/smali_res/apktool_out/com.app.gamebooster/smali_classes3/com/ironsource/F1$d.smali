.class final synthetic Lcom/ironsource/F1$d;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lte0;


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
        "Lte0;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    const-string v6, "read()Lcom/ironsource/services/anr/AnrProcessIdentity;"

    const/4 v2, 0x0

    const/4 v1, 0x0

    const-class v3, Lcom/ironsource/Md;

    const-string v5, "read"

    move-object v0, p0

    move-object v4, p1

    invoke-direct/range {v0 .. v6}, Laf0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/J1;
    .locals 1

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Md;

    invoke-virtual {v0}, Lcom/ironsource/Md;->b()Lcom/ironsource/J1;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/F1$d;->a()Lcom/ironsource/J1;

    move-result-object v0

    return-object v0
.end method
