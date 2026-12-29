.class public final LME0;
.super LpF0;
.source "SourceFile"

# interfaces
.implements LNE0;


# instance fields
.field public final p:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LrE0;Lzt1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, LpF0;-><init>(LrE0;Lzt1;)V

    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, Li2;

    const/16 v0, 0x18

    invoke-direct {p2, p0, v0}, Li2;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LME0;->p:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final getSetter()LCE0;
    .locals 1

    iget-object v0, p0, LME0;->p:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LLE0;

    return-object v0
.end method
