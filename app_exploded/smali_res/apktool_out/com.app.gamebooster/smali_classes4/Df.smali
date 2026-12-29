.class public final LDf;
.super LHc0;
.source "SourceFile"


# instance fields
.field public final synthetic j:LKf;

.field public final synthetic k:LNf;


# direct methods
.method public constructor <init>(LNf;LNf;LKf;)V
    .locals 0

    iput-object p1, p0, LDf;->k:LNf;

    iput-object p3, p0, LDf;->j:LKf;

    invoke-direct {p0, p2}, LHc0;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final b()LUT1;
    .locals 1

    iget-object v0, p0, LDf;->j:LKf;

    return-object v0
.end method

.method public final c()Z
    .locals 3

    iget-object v0, p0, LDf;->k:LNf;

    invoke-virtual {v0}, LNf;->getInternalPopup()LMf;

    move-result-object v1

    invoke-interface {v1}, LMf;->a()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, v0, LNf;->f:LMf;

    invoke-virtual {v0}, Landroid/view/View;->getTextDirection()I

    move-result v2

    invoke-virtual {v0}, Landroid/view/View;->getTextAlignment()I

    move-result v0

    invoke-interface {v1, v2, v0}, LMf;->j(II)V

    :cond_0
    const/4 v0, 0x1

    return v0
.end method
