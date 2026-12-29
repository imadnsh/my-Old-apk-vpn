.class public abstract LEt2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LQt2;

.field public b:[LSw0;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, LQt2;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LQt2;-><init>(LQt2;)V

    invoke-direct {p0, v0}, LEt2;-><init>(LQt2;)V

    return-void
.end method

.method public constructor <init>(LQt2;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LEt2;->a:LQt2;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, LEt2;->b:[LSw0;

    if-eqz v0, :cond_4

    const/4 v1, 0x0

    aget-object v1, v0, v1

    const/4 v2, 0x1

    aget-object v0, v0, v2

    iget-object v3, p0, LEt2;->a:LQt2;

    if-nez v0, :cond_0

    const/4 v0, 0x2

    iget-object v4, v3, LQt2;->a:LMt2;

    invoke-virtual {v4, v0}, LMt2;->g(I)LSw0;

    move-result-object v0

    :cond_0
    if-nez v1, :cond_1

    iget-object v1, v3, LQt2;->a:LMt2;

    invoke-virtual {v1, v2}, LMt2;->g(I)LSw0;

    move-result-object v1

    :cond_1
    invoke-static {v1, v0}, LSw0;->a(LSw0;LSw0;)LSw0;

    move-result-object v0

    invoke-virtual {p0, v0}, LEt2;->g(LSw0;)V

    iget-object v0, p0, LEt2;->b:[LSw0;

    const/16 v1, 0x10

    invoke-static {v1}, LNt2;->f(I)I

    move-result v1

    aget-object v0, v0, v1

    if-eqz v0, :cond_2

    invoke-virtual {p0, v0}, LEt2;->f(LSw0;)V

    :cond_2
    iget-object v0, p0, LEt2;->b:[LSw0;

    const/16 v1, 0x20

    invoke-static {v1}, LNt2;->f(I)I

    move-result v1

    aget-object v0, v0, v1

    if-eqz v0, :cond_3

    invoke-virtual {p0, v0}, LEt2;->d(LSw0;)V

    :cond_3
    iget-object v0, p0, LEt2;->b:[LSw0;

    const/16 v1, 0x40

    invoke-static {v1}, LNt2;->f(I)I

    move-result v1

    aget-object v0, v0, v1

    if-eqz v0, :cond_4

    invoke-virtual {p0, v0}, LEt2;->h(LSw0;)V

    :cond_4
    return-void
.end method

.method public abstract b()LQt2;
.end method

.method public c(ILSw0;)V
    .locals 3

    iget-object v0, p0, LEt2;->b:[LSw0;

    if-nez v0, :cond_0

    const/16 v0, 0xa

    new-array v0, v0, [LSw0;

    iput-object v0, p0, LEt2;->b:[LSw0;

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const/16 v1, 0x200

    if-gt v0, v1, :cond_2

    and-int v1, p1, v0

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v1, p0, LEt2;->b:[LSw0;

    invoke-static {v0}, LNt2;->f(I)I

    move-result v2

    aput-object p2, v1, v2

    :goto_1
    shl-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public d(LSw0;)V
    .locals 0

    return-void
.end method

.method public abstract e(LSw0;)V
.end method

.method public f(LSw0;)V
    .locals 0

    return-void
.end method

.method public abstract g(LSw0;)V
.end method

.method public h(LSw0;)V
    .locals 0

    return-void
.end method
