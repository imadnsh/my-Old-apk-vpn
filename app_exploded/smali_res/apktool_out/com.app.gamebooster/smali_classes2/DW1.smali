.class public final LDW1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LVE1;

.field public g:I

.field public final synthetic h:LGW1;

.field public final synthetic i:F

.field public final synthetic j:Lkotlin/jvm/functions/Function1;

.field public final synthetic k:LFN1;


# direct methods
.method public constructor <init>(LGW1;FLkotlin/jvm/functions/Function1;LFN1;LyF;)V
    .locals 0

    iput-object p1, p0, LDW1;->h:LGW1;

    iput p2, p0, LDW1;->i:F

    iput-object p3, p0, LDW1;->j:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, LDW1;->k:LFN1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LDW1;

    iget-object v3, p0, LDW1;->j:Lkotlin/jvm/functions/Function1;

    iget-object v4, p0, LDW1;->k:LFN1;

    iget-object v1, p0, LDW1;->h:LGW1;

    iget v2, p0, LDW1;->i:F

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LDW1;-><init>(LGW1;FLkotlin/jvm/functions/Function1;LFN1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LDW1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LDW1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LDW1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget-object v0, p0, LDW1;->h:LGW1;

    iget-object v6, v0, LGW1;->a:LLW1;

    sget-object v7, LTG;->a:LTG;

    iget v1, p0, LDW1;->g:I

    const/4 v8, 0x0

    const/4 v9, 0x2

    const/4 v2, 0x1

    iget-object v10, p0, LDW1;->j:Lkotlin/jvm/functions/Function1;

    if-eqz v1, :cond_2

    if-eq v1, v2, :cond_1

    if-ne v1, v9, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-object v1, p0, LDW1;->f:LVE1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v11, v1

    move-object v1, p1

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, v0, LGW1;->b:LkM;

    iget-object v1, v1, LkM;->a:Lr90;

    iget v3, p0, LDW1;->i:F

    invoke-interface {v1, v8, v3}, Lr90;->k(FF)F

    move-result v1

    invoke-interface {v6, v3, v1}, LLW1;->b(FF)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-eqz v4, :cond_3

    const-string v4, "calculateApproachOffset returned NaN. Please use a valid value."

    invoke-static {v4}, Lvw0;->c(Ljava/lang/String;)V

    :cond_3
    new-instance v11, LVE1;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-static {v3}, Ljava/lang/Math;->signum(F)F

    move-result v3

    mul-float/2addr v3, v1

    iput v3, v11, LVE1;->a:F

    new-instance v1, Ljava/lang/Float;

    invoke-direct {v1, v3}, Ljava/lang/Float;-><init>(F)V

    invoke-interface {v10, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget v1, v11, LVE1;->a:F

    new-instance v4, LCW1;

    const/4 v3, 0x0

    invoke-direct {v4, v11, v10, v3}, LCW1;-><init>(LVE1;Lkotlin/jvm/functions/Function1;I)V

    iput-object v11, p0, LDW1;->f:LVE1;

    iput v2, p0, LDW1;->g:I

    move v2, v1

    iget-object v1, p0, LDW1;->k:LFN1;

    iget v3, p0, LDW1;->i:F

    move-object v5, p0

    invoke-static/range {v0 .. v5}, LGW1;->a(LGW1;LFN1;FFLCW1;LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v7, :cond_4

    goto :goto_1

    :cond_4
    :goto_0
    check-cast v1, Ljd;

    invoke-virtual {v1}, Ljd;->b()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-interface {v6, v2}, LLW1;->a(F)F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-eqz v3, :cond_5

    const-string v3, "calculateSnapOffset returned NaN. Please use a valid value."

    invoke-static {v3}, Lvw0;->c(Ljava/lang/String;)V

    :cond_5
    iput v2, v11, LVE1;->a:F

    const/16 v3, 0x1e

    invoke-static {v1, v8, v8, v3}, LLV1;->o(Ljd;FFI)Ljd;

    move-result-object v3

    iget-object v4, v0, LGW1;->c:LMY1;

    new-instance v0, LCW1;

    const/4 v1, 0x1

    invoke-direct {v0, v11, v10, v1}, LCW1;-><init>(LVE1;Lkotlin/jvm/functions/Function1;I)V

    const/4 v1, 0x0

    iput-object v1, p0, LDW1;->f:LVE1;

    iput v9, p0, LDW1;->g:I

    move-object v1, v0

    iget-object v0, p0, LDW1;->k:LFN1;

    move-object v5, v1

    move v1, v2

    move-object v6, p0

    invoke-static/range {v0 .. v6}, LKW1;->b(LFN1;FFLjd;LMY1;Lkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_6

    :goto_1
    return-object v7

    :cond_6
    return-object v0
.end method
