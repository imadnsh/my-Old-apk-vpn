.class public final LLB;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LOB;

.field public final synthetic h:Landroid/view/ScrollCaptureSession;

.field public final synthetic i:Landroid/graphics/Rect;

.field public final synthetic j:Ljava/util/function/Consumer;


# direct methods
.method public constructor <init>(LOB;Landroid/view/ScrollCaptureSession;Landroid/graphics/Rect;Ljava/util/function/Consumer;LyF;)V
    .locals 0

    iput-object p1, p0, LLB;->g:LOB;

    iput-object p2, p0, LLB;->h:Landroid/view/ScrollCaptureSession;

    iput-object p3, p0, LLB;->i:Landroid/graphics/Rect;

    iput-object p4, p0, LLB;->j:Ljava/util/function/Consumer;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LLB;

    iget-object v2, p0, LLB;->h:Landroid/view/ScrollCaptureSession;

    iget-object v3, p0, LLB;->i:Landroid/graphics/Rect;

    iget-object v4, p0, LLB;->j:Ljava/util/function/Consumer;

    iget-object v1, p0, LLB;->g:LOB;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LLB;-><init>(LOB;Landroid/view/ScrollCaptureSession;Landroid/graphics/Rect;Ljava/util/function/Consumer;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LLB;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LLB;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LLB;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LLB;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LLB;->h:Landroid/view/ScrollCaptureSession;

    new-instance v1, LCx0;

    iget-object v3, p0, LLB;->i:Landroid/graphics/Rect;

    iget v4, v3, Landroid/graphics/Rect;->left:I

    iget v5, v3, Landroid/graphics/Rect;->top:I

    iget v6, v3, Landroid/graphics/Rect;->right:I

    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    invoke-direct {v1, v4, v5, v6, v3}, LCx0;-><init>(IIII)V

    iput v2, p0, LLB;->f:I

    iget-object v2, p0, LLB;->g:LOB;

    invoke-static {v2, p1, v1, p0}, LOB;->a(LOB;Landroid/view/ScrollCaptureSession;LCx0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, LCx0;

    iget-object v0, p0, LLB;->j:Ljava/util/function/Consumer;

    invoke-static {p1}, Lbv2;->L(LCx0;)Landroid/graphics/Rect;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
