.class public LGt2;
.super LFt2;
.source "SourceFile"


# instance fields
.field public n:LSw0;


# direct methods
.method public constructor <init>(LQt2;LGt2;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, LFt2;-><init>(LQt2;LFt2;)V

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, LGt2;->n:LSw0;

    .line 5
    iget-object p1, p2, LGt2;->n:LSw0;

    iput-object p1, p0, LGt2;->n:LSw0;

    return-void
.end method

.method public constructor <init>(LQt2;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LFt2;-><init>(LQt2;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, LGt2;->n:LSw0;

    return-void
.end method


# virtual methods
.method public b()LQt2;
    .locals 2

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeStableInsets()Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, LQt2;->g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;

    move-result-object v0

    return-object v0
.end method

.method public c()LQt2;
    .locals 2

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeSystemWindowInsets()Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, LQt2;->g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;

    move-result-object v0

    return-object v0
.end method

.method public final j()LSw0;
    .locals 4

    iget-object v0, p0, LGt2;->n:LSw0;

    if-nez v0, :cond_0

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetLeft()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetTop()I

    move-result v2

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetRight()I

    move-result v3

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetBottom()I

    move-result v0

    invoke-static {v1, v2, v3, v0}, LSw0;->c(IIII)LSw0;

    move-result-object v0

    iput-object v0, p0, LGt2;->n:LSw0;

    :cond_0
    iget-object v0, p0, LGt2;->n:LSw0;

    return-object v0
.end method

.method public o()Z
    .locals 1

    iget-object v0, p0, LFt2;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->isConsumed()Z

    move-result v0

    return v0
.end method

.method public u(LSw0;)V
    .locals 0

    iput-object p1, p0, LGt2;->n:LSw0;

    return-void
.end method
