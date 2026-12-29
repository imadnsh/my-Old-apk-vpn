.class public final LGW1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La90;


# instance fields
.field public final a:LLW1;

.field public final b:LkM;

.field public final c:LMY1;

.field public final d:LdU;


# direct methods
.method public constructor <init>(LLW1;LkM;LMY1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGW1;->a:LLW1;

    iput-object p2, p0, LGW1;->b:LkM;

    iput-object p3, p0, LGW1;->c:LMY1;

    sget-object p1, LRN1;->c:LdU;

    iput-object p1, p0, LGW1;->d:LdU;

    return-void
.end method

.method public static final a(LGW1;LFN1;FFLCW1;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p5, LFW1;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, LFW1;

    iget v1, v0, LFW1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LFW1;->h:I

    :goto_0
    move-object p5, v0

    goto :goto_1

    :cond_0
    new-instance v0, LFW1;

    invoke-direct {v0, p0, p5}, LFW1;-><init>(LGW1;LAF;)V

    goto :goto_0

    :goto_1
    iget-object v0, p5, LFW1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, p5, LFW1;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_5

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const/4 v2, 0x0

    cmpg-float v0, v0, v2

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    move-result v0

    cmpg-float v0, v0, v2

    if-nez v0, :cond_4

    :goto_2
    const/16 p0, 0x1c

    invoke-static {p2, p3, p0}, LLV1;->a(FFI)Ljd;

    move-result-object p0

    return-object p0

    :cond_4
    iput v3, p5, LFW1;->h:I

    iget-object v0, p0, LGW1;->b:LkM;

    iget-object v3, v0, LkM;->a:Lr90;

    invoke-interface {v3, v2, p3}, Lr90;->k(FF)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpl-float v2, v2, v3

    if-ltz v2, :cond_5

    new-instance p0, LOw2;

    invoke-direct {p0, v0}, LOw2;-><init>(Ljava/lang/Object;)V

    :goto_3
    move v0, p2

    goto :goto_4

    :cond_5
    new-instance v0, Li62;

    iget-object p0, p0, LGW1;->c:LMY1;

    invoke-direct {v0, p0}, Li62;-><init>(Ljava/lang/Object;)V

    move-object p0, v0

    goto :goto_3

    :goto_4
    new-instance p2, Ljava/lang/Float;

    invoke-direct {p2, v0}, Ljava/lang/Float;-><init>(F)V

    move v0, p3

    new-instance p3, Ljava/lang/Float;

    invoke-direct {p3, v0}, Ljava/lang/Float;-><init>(F)V

    invoke-interface/range {p0 .. p5}, LBh;->c(LFN1;Ljava/lang/Float;Ljava/lang/Float;Lkotlin/jvm/functions/Function1;LFW1;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_6

    return-object v1

    :cond_6
    :goto_5
    check-cast v0, Lfd;

    iget-object p0, v0, Lfd;->b:Ljd;

    return-object p0
.end method


# virtual methods
.method public final b(LFN1;FLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p4, LBW1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, LBW1;

    iget v1, v0, LBW1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LBW1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LBW1;

    invoke-direct {v0, p0, p4}, LBW1;-><init>(LGW1;LAF;)V

    :goto_0
    iget-object p4, v0, LBW1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LBW1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p3, v0, LBW1;->f:Lkotlin/jvm/functions/Function1;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    move-object v5, p0

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v4, LDW1;

    const/4 v9, 0x0

    move-object v5, p0

    move-object v8, p1

    move v6, p2

    move-object v7, p3

    invoke-direct/range {v4 .. v9}, LDW1;-><init>(LGW1;FLkotlin/jvm/functions/Function1;LFN1;LyF;)V

    iput-object v7, v0, LBW1;->f:Lkotlin/jvm/functions/Function1;

    iput v3, v0, LBW1;->i:I

    iget-object p1, v5, LGW1;->d:LdU;

    invoke-static {p1, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_3

    return-object v1

    :cond_3
    move-object p3, v7

    :goto_1
    check-cast p4, Lfd;

    new-instance p1, Ljava/lang/Float;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/lang/Float;-><init>(F)V

    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p4
.end method

.method public final c(LFN1;FLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p4, LEW1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, LEW1;

    iget v1, v0, LEW1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LEW1;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LEW1;

    invoke-direct {v0, p0, p4}, LEW1;-><init>(LGW1;LAF;)V

    :goto_0
    iget-object p4, v0, LEW1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LEW1;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, v0, LEW1;->h:I

    invoke-virtual {p0, p1, p2, p3, v0}, LGW1;->b(LFN1;FLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p4, Lfd;

    iget-object p1, p4, Lfd;->a:Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iget-object p2, p4, Lfd;->b:Ljd;

    const/4 p3, 0x0

    cmpg-float p1, p1, p3

    if-nez p1, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {p2}, Ljd;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p3

    :goto_2
    new-instance p1, Ljava/lang/Float;

    invoke-direct {p1, p3}, Ljava/lang/Float;-><init>(F)V

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LGW1;

    if-eqz v0, :cond_0

    check-cast p1, LGW1;

    iget-object v0, p1, LGW1;->c:LMY1;

    iget-object v1, p0, LGW1;->c:LMY1;

    invoke-virtual {v0, v1}, LMY1;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, LGW1;->b:LkM;

    iget-object v1, p0, LGW1;->b:LkM;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p1, LGW1;->a:LLW1;

    iget-object v0, p0, LGW1;->a:LLW1;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LGW1;->c:LMY1;

    invoke-virtual {v0}, LMY1;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LGW1;->b:LkM;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, LGW1;->a:LLW1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public performFling(LFN1;FLyF;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LyB2;->g:LNL1;

    check-cast p3, LAF;

    invoke-virtual {p0, p1, p2, v0, p3}, LGW1;->c(LFN1;FLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
