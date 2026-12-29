.class public final LQt2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:LQt2;


# instance fields
.field public final a:LMt2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    sget-object v0, LLt2;->s:LQt2;

    sput-object v0, LQt2;->b:LQt2;

    return-void

    :cond_0
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_1

    sget-object v0, LJt2;->r:LQt2;

    sput-object v0, LQt2;->b:LQt2;

    return-void

    :cond_1
    sget-object v0, LMt2;->b:LQt2;

    sput-object v0, LQt2;->b:LQt2;

    return-void
.end method

.method public constructor <init>(LQt2;)V
    .locals 2

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_7

    .line 10
    iget-object p1, p1, LQt2;->a:LMt2;

    .line 11
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    instance-of v1, p1, LLt2;

    if-eqz v1, :cond_0

    .line 12
    new-instance v0, LLt2;

    move-object v1, p1

    check-cast v1, LLt2;

    invoke-direct {v0, p0, v1}, LLt2;-><init>(LQt2;LLt2;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    goto/16 :goto_0

    :cond_0
    const/16 v1, 0x1f

    if-lt v0, v1, :cond_1

    .line 13
    instance-of v1, p1, LKt2;

    if-eqz v1, :cond_1

    .line 14
    new-instance v0, LKt2;

    move-object v1, p1

    check-cast v1, LKt2;

    invoke-direct {v0, p0, v1}, LKt2;-><init>(LQt2;LKt2;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    goto :goto_0

    :cond_1
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_2

    .line 15
    instance-of v1, p1, LJt2;

    if-eqz v1, :cond_2

    .line 16
    new-instance v0, LJt2;

    move-object v1, p1

    check-cast v1, LJt2;

    invoke-direct {v0, p0, v1}, LJt2;-><init>(LQt2;LJt2;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    goto :goto_0

    :cond_2
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_3

    .line 17
    instance-of v1, p1, LIt2;

    if-eqz v1, :cond_3

    .line 18
    new-instance v0, LIt2;

    move-object v1, p1

    check-cast v1, LIt2;

    invoke-direct {v0, p0, v1}, LIt2;-><init>(LQt2;LIt2;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    goto :goto_0

    :cond_3
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_4

    .line 19
    instance-of v0, p1, LHt2;

    if-eqz v0, :cond_4

    .line 20
    new-instance v0, LHt2;

    move-object v1, p1

    check-cast v1, LHt2;

    invoke-direct {v0, p0, v1}, LHt2;-><init>(LQt2;LHt2;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    goto :goto_0

    .line 21
    :cond_4
    instance-of v0, p1, LGt2;

    if-eqz v0, :cond_5

    .line 22
    new-instance v0, LGt2;

    move-object v1, p1

    check-cast v1, LGt2;

    invoke-direct {v0, p0, v1}, LGt2;-><init>(LQt2;LGt2;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    goto :goto_0

    .line 23
    :cond_5
    instance-of v0, p1, LFt2;

    if-eqz v0, :cond_6

    .line 24
    new-instance v0, LFt2;

    move-object v1, p1

    check-cast v1, LFt2;

    invoke-direct {v0, p0, v1}, LFt2;-><init>(LQt2;LFt2;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    goto :goto_0

    .line 25
    :cond_6
    new-instance v0, LMt2;

    invoke-direct {v0, p0}, LMt2;-><init>(LQt2;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    .line 26
    :goto_0
    invoke-virtual {p1, p0}, LMt2;->e(LQt2;)V

    return-void

    .line 27
    :cond_7
    new-instance p1, LMt2;

    invoke-direct {p1, p0}, LMt2;-><init>(LQt2;)V

    iput-object p1, p0, LQt2;->a:LMt2;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsets;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, LLt2;

    invoke-direct {v0, p0, p1}, LLt2;-><init>(LQt2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    return-void

    :cond_0
    const/16 v1, 0x1f

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, LKt2;

    invoke-direct {v0, p0, p1}, LKt2;-><init>(LQt2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    return-void

    :cond_1
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_2

    .line 5
    new-instance v0, LJt2;

    invoke-direct {v0, p0, p1}, LJt2;-><init>(LQt2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    return-void

    :cond_2
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_3

    .line 6
    new-instance v0, LIt2;

    invoke-direct {v0, p0, p1}, LIt2;-><init>(LQt2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    return-void

    :cond_3
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_4

    .line 7
    new-instance v0, LHt2;

    invoke-direct {v0, p0, p1}, LHt2;-><init>(LQt2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    return-void

    .line 8
    :cond_4
    new-instance v0, LGt2;

    invoke-direct {v0, p0, p1}, LGt2;-><init>(LQt2;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LQt2;->a:LMt2;

    return-void
.end method

.method public static e(LSw0;IIII)LSw0;
    .locals 5

    iget v0, p0, LSw0;->a:I

    sub-int/2addr v0, p1

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iget v2, p0, LSw0;->b:I

    sub-int/2addr v2, p2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    iget v3, p0, LSw0;->c:I

    sub-int/2addr v3, p3

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    iget v4, p0, LSw0;->d:I

    sub-int/2addr v4, p4

    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    move-result v1

    if-ne v0, p1, :cond_0

    if-ne v2, p2, :cond_0

    if-ne v3, p3, :cond_0

    if-ne v1, p4, :cond_0

    return-object p0

    :cond_0
    invoke-static {v0, v2, v3, v1}, LSw0;->c(IIII)LSw0;

    move-result-object p0

    return-object p0
.end method

.method public static g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;
    .locals 2

    new-instance v0, LQt2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v0, p1}, LQt2;-><init>(Landroid/view/WindowInsets;)V

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p0}, Lqn2;->a(Landroid/view/View;)LQt2;

    move-result-object p1

    iget-object v1, v0, LQt2;->a:LMt2;

    invoke-virtual {v1, p1}, LMt2;->t(LQt2;)V

    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p1

    invoke-virtual {v1, p1}, LMt2;->d(Landroid/view/View;)V

    invoke-virtual {p0}, Landroid/view/View;->getWindowSystemUiVisibility()I

    move-result p0

    invoke-virtual {v1, p0}, LMt2;->v(I)V

    :cond_0
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, LQt2;->a:LMt2;

    invoke-virtual {v0}, LMt2;->l()LSw0;

    move-result-object v0

    iget v0, v0, LSw0;->d:I

    return v0
.end method

.method public final b()I
    .locals 1

    iget-object v0, p0, LQt2;->a:LMt2;

    invoke-virtual {v0}, LMt2;->l()LSw0;

    move-result-object v0

    iget v0, v0, LSw0;->a:I

    return v0
.end method

.method public final c()I
    .locals 1

    iget-object v0, p0, LQt2;->a:LMt2;

    invoke-virtual {v0}, LMt2;->l()LSw0;

    move-result-object v0

    iget v0, v0, LSw0;->c:I

    return v0
.end method

.method public final d()I
    .locals 1

    iget-object v0, p0, LQt2;->a:LMt2;

    invoke-virtual {v0}, LMt2;->l()LSw0;

    move-result-object v0

    iget v0, v0, LSw0;->b:I

    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, LQt2;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, LQt2;

    iget-object v0, p0, LQt2;->a:LMt2;

    iget-object p1, p1, LQt2;->a:LMt2;

    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final f()Landroid/view/WindowInsets;
    .locals 2

    iget-object v0, p0, LQt2;->a:LMt2;

    instance-of v1, v0, LFt2;

    if-eqz v1, :cond_0

    check-cast v0, LFt2;

    iget-object v0, v0, LFt2;->c:Landroid/view/WindowInsets;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LQt2;->a:LMt2;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {v0}, LMt2;->hashCode()I

    move-result v0

    return v0
.end method
