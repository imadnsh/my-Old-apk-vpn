.class public final Lt31;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls31;


# instance fields
.field public final a:LpT1;


# direct methods
.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lcr;->b:Lcr;

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/16 v3, 0x10

    invoke-static {v2, v3, v0, v1}, LU51;->d(IILcr;I)LpT1;

    move-result-object v0

    iput-object v0, p0, Lt31;->a:LpT1;

    return-void
.end method


# virtual methods
.method public final a(LRx0;LyF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lt31;->a:LpT1;

    invoke-virtual {v0, p1, p2}, LpT1;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final b(LRx0;)Z
    .locals 1

    iget-object v0, p0, Lt31;->a:LpT1;

    invoke-virtual {v0, p1}, LpT1;->b(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method
