.class public final LAC0;
.super LhI1;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public f:I

.field public synthetic g:LPM;

.field public final synthetic h:Ldm;


# direct methods
.method public constructor <init>(Ldm;LyF;)V
    .locals 0

    iput-object p1, p0, LAC0;->h:Ldm;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LPM;

    check-cast p2, LTi2;

    check-cast p3, LyF;

    new-instance p2, LAC0;

    iget-object v0, p0, LAC0;->h:Ldm;

    invoke-direct {p2, v0, p3}, LAC0;-><init>(Ldm;LyF;)V

    iput-object p1, p2, LAC0;->g:LPM;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {p2, p1}, LAC0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, LAC0;->h:Ldm;

    iget-object v1, v0, Ldm;->c:Ljava/lang/Object;

    check-cast v1, Lc1;

    sget-object v2, LTG;->a:LTG;

    iget v3, p0, LAC0;->f:I

    const/4 v4, 0x1

    if-eqz v3, :cond_1

    if-ne v3, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LAC0;->g:LPM;

    invoke-virtual {v1}, Lc1;->y()B

    move-result v3

    if-ne v3, v4, :cond_2

    invoke-virtual {v0, v4}, Ldm;->B(Z)LkC0;

    move-result-object p1

    return-object p1

    :cond_2
    const/4 v5, 0x0

    if-nez v3, :cond_3

    invoke-virtual {v0, v5}, Ldm;->B(Z)LkC0;

    move-result-object p1

    return-object p1

    :cond_3
    const/4 v6, 0x6

    if-ne v3, v6, :cond_5

    iput v4, p0, LAC0;->f:I

    invoke-static {v0, p1, p0}, Ldm;->a(Ldm;LPM;Lkm;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_4

    return-object v2

    :cond_4
    :goto_0
    check-cast p1, LOB0;

    return-object p1

    :cond_5
    const/16 p1, 0x8

    if-ne v3, p1, :cond_6

    invoke-virtual {v0}, Ldm;->z()LyB0;

    move-result-object p1

    return-object p1

    :cond_6
    const-string p1, "Can\'t begin reading element, unexpected token"

    const/4 v0, 0x0

    invoke-static {v1, p1, v5, v0, v6}, Lc1;->q(Lc1;Ljava/lang/String;ILjava/lang/String;I)V

    throw v0
.end method
