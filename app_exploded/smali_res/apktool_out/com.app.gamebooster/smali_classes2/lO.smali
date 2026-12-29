.class public final LlO;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LVE1;

.field public g:Ljd;

.field public h:I

.field public final synthetic i:F

.field public final synthetic j:LmO;

.field public final synthetic k:LFN1;


# direct methods
.method public constructor <init>(FLmO;LFN1;LyF;)V
    .locals 0

    iput p1, p0, LlO;->i:F

    iput-object p2, p0, LlO;->j:LmO;

    iput-object p3, p0, LlO;->k:LFN1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LlO;

    iget-object v0, p0, LlO;->j:LmO;

    iget-object v1, p0, LlO;->k:LFN1;

    iget v2, p0, LlO;->i:F

    invoke-direct {p1, v2, v0, v1, p2}, LlO;-><init>(FLmO;LFN1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LlO;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LlO;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LlO;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LlO;->h:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, LlO;->g:Ljd;

    iget-object v1, p0, LlO;->f:LVE1;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget p1, p0, LlO;->i:F

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const/high16 v3, 0x3f800000    # 1.0f

    cmpl-float v1, v1, v3

    if-lez v1, :cond_3

    new-instance v1, LVE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput p1, v1, LVE1;->a:F

    new-instance v3, LVE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const/4 v4, 0x0

    const/16 v5, 0x1c

    invoke-static {v4, p1, v5}, LLV1;->a(FFI)Ljd;

    move-result-object p1

    :try_start_1
    iget-object v4, p0, LlO;->j:LmO;

    iget-object v5, v4, LmO;->a:LkM;

    iget-object v6, p0, LlO;->k:LFN1;

    new-instance v7, LIb;

    invoke-direct {v7, v3, v6, v1, v4}, LIb;-><init>(LVE1;LFN1;LVE1;LmO;)V

    iput-object v1, p0, LlO;->f:LVE1;

    iput-object p1, p0, LlO;->g:Ljd;

    iput v2, p0, LlO;->h:I

    const/4 v2, 0x0

    invoke-static {p1, v5, v2, v7, p0}, LeM;->h(Ljd;LkM;ZLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v0, :cond_2

    return-object v0

    :catch_0
    move-object v0, p1

    :catch_1
    invoke-virtual {v0}, Ljd;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iput p1, v1, LVE1;->a:F

    :cond_2
    :goto_0
    iget p1, v1, LVE1;->a:F

    :cond_3
    new-instance v0, Ljava/lang/Float;

    invoke-direct {v0, p1}, Ljava/lang/Float;-><init>(F)V

    return-object v0
.end method
