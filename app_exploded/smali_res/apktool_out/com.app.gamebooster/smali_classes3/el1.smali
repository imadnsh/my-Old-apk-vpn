.class public final Lel1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La90;


# instance fields
.field public final a:LGW1;

.field public final b:LXk1;


# direct methods
.method public constructor <init>(LGW1;LXk1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lel1;->a:LGW1;

    iput-object p2, p0, Lel1;->b:LXk1;

    return-void
.end method


# virtual methods
.method public final performFling(LFN1;FLyF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p3, Ldl1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Ldl1;

    iget v1, v0, Ldl1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Ldl1;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Ldl1;

    check-cast p3, LAF;

    invoke-direct {v0, p0, p3}, Ldl1;-><init>(Lel1;LAF;)V

    :goto_0
    iget-object p3, v0, Ldl1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Ldl1;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p3, LjV0;

    const/16 v2, 0xf

    invoke-direct {p3, v2, p0, p1}, LjV0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput v3, v0, Ldl1;->h:I

    iget-object v2, p0, Lel1;->a:LGW1;

    invoke-virtual {v2, p1, p2, p3, v0}, LGW1;->c(LFN1;FLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iget-object p2, p0, Lel1;->b:LXk1;

    iget-object p3, p2, LXk1;->d:LjG0;

    iget-object v0, p2, LXk1;->d:LjG0;

    iget-object p3, p3, LjG0;->d:Ljava/lang/Object;

    check-cast p3, LKl1;

    invoke-virtual {p3}, LKl1;->h()F

    move-result p3

    const/4 v1, 0x0

    cmpg-float p3, p3, v1

    if-nez p3, :cond_4

    goto :goto_2

    :cond_4
    iget-object p3, v0, LjG0;->d:Ljava/lang/Object;

    check-cast p3, LKl1;

    invoke-virtual {p3}, LKl1;->h()F

    move-result p3

    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    move-result p3

    float-to-double v2, p3

    const-wide v4, 0x3f50624dd2f1a9fcL    # 0.001

    cmpg-double p3, v2, v4

    if-gez p3, :cond_6

    iget-object p3, v0, LjG0;->c:Ljava/lang/Object;

    check-cast p3, LLl1;

    invoke-virtual {p3}, LLl1;->h()I

    move-result p3

    iget-object v0, p2, LXk1;->k:LFP;

    invoke-virtual {v0}, LFP;->a()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p2, LXk1;->p:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKk1;

    iget-object v0, v0, LKk1;->s:LSG;

    new-instance v2, LUk1;

    const/4 v3, 0x0

    invoke-direct {v2, p2, v3}, LUk1;-><init>(LXk1;LyF;)V

    const/4 v4, 0x3

    invoke-static {v0, v3, v3, v2, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_5
    const/4 v0, 0x0

    invoke-virtual {p2, p3, v1, v0}, LXk1;->u(IFZ)V

    goto :goto_3

    :cond_6
    :goto_2
    iget-object p2, v0, LjG0;->d:Ljava/lang/Object;

    check-cast p2, LKl1;

    invoke-virtual {p2}, LKl1;->h()F

    move-result p2

    new-instance p3, Ljava/lang/Float;

    invoke-direct {p3, p2}, Ljava/lang/Float;-><init>(F)V

    :goto_3
    new-instance p2, Ljava/lang/Float;

    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    return-object p2
.end method
