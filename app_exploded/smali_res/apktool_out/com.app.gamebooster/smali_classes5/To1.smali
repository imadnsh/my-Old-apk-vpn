.class public abstract LTo1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Llm1;->l:Llm1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LTo1;->a:LD02;

    return-void
.end method

.method public static final a(LXM0;LP9;LAF;)V
    .locals 4

    instance-of v0, p2, LRo1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LRo1;

    iget v1, v0, LRo1;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LRo1;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, LRo1;

    invoke-direct {v0, p2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p2, v0, LRo1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v1, v0, LRo1;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v2, :cond_1

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p0, Lkotlin/KotlinNothingValueException;

    invoke-direct {p0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    move-object p2, p0

    check-cast p2, Lg11;

    invoke-virtual {p2}, Lg11;->getNode()Lg11;

    move-result-object p2

    invoke-virtual {p2}, Lg11;->isAttached()Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object p2

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->C:LPC;

    check-cast p0, Lrn1;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LTo1;->a:LD02;

    invoke-static {p0, v1}, LQF0;->O(Lsn1;Ldv1;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_3

    iput v2, v0, LRo1;->g:I

    invoke-static {p2, p1, v0}, LTo1;->b(LJj1;Lkotlin/jvm/functions/Function2;LAF;)V

    return-void

    :cond_3
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "establishTextInputSession called from an unattached node"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final b(LJj1;Lkotlin/jvm/functions/Function2;LAF;)V
    .locals 4

    instance-of v0, p2, LSo1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LSo1;

    iget v1, v0, LSo1;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LSo1;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, LSo1;

    invoke-direct {v0, p2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p2, v0, LSo1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v1, v0, LSo1;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v2, :cond_2

    const/4 p0, 0x2

    if-eq v1, p0, :cond_1

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p0, Lkotlin/KotlinNothingValueException;

    invoke-direct {p0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p0, Lkotlin/KotlinNothingValueException;

    invoke-direct {p0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p0

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput v2, v0, LSo1;->g:I

    check-cast p0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p0, p1, v0}, Landroidx/compose/ui/platform/AndroidComposeView;->H(Lkotlin/jvm/functions/Function2;LAF;)V

    return-void
.end method
