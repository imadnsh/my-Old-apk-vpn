.class public final synthetic LjJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F


# direct methods
.method public synthetic constructor <init>(F)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LjJ;->a:F

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    and-int/2addr p2, v2

    move-object v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance v1, LCa;

    const p1, 0x7f08016e

    invoke-direct {v1, p1}, LCa;-><init>(I)V

    iget p1, p0, LjJ;->a:F

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object p1

    const/4 p2, 0x6

    int-to-float p2, p2

    invoke-static {p1, p2}, Lqh2;->g0(Lfh0;F)Lfh0;

    move-result-object v2

    const/16 v6, 0x30

    const/16 v7, 0x18

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v7}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    goto :goto_1

    :cond_1
    invoke-virtual {v5}, LfC;->R()V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
