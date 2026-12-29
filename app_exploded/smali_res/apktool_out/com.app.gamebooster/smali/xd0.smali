.class public abstract Lxd0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/util/ArrayList;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:Z

.field public h:Z

.field public i:Ljava/lang/String;

.field public j:I

.field public k:Ljava/lang/CharSequence;

.field public l:I

.field public m:Ljava/lang/CharSequence;

.field public n:Ljava/util/ArrayList;

.field public o:Ljava/util/ArrayList;

.field public p:Z

.field public q:Ljava/util/ArrayList;


# virtual methods
.method public final b(Lwd0;)V
    .locals 1

    iget-object v0, p0, Lxd0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v0, p0, Lxd0;->b:I

    iput v0, p1, Lwd0;->d:I

    iget v0, p0, Lxd0;->c:I

    iput v0, p1, Lwd0;->e:I

    iget v0, p0, Lxd0;->d:I

    iput v0, p1, Lwd0;->f:I

    iget v0, p0, Lxd0;->e:I

    iput v0, p1, Lwd0;->g:I

    return-void
.end method

.method public abstract c(ILandroidx/fragment/app/o;Ljava/lang/String;I)V
.end method

.method public final d(ZLjava/lang/Runnable;)V
    .locals 0

    if-nez p1, :cond_1

    iget-boolean p1, p0, Lxd0;->g:Z

    if-nez p1, :cond_0

    const/4 p1, 0x0

    iput-boolean p1, p0, Lxd0;->h:Z

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "This transaction is already being added to the back stack"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iget-object p1, p0, Lxd0;->q:Ljava/util/ArrayList;

    if-nez p1, :cond_2

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lxd0;->q:Ljava/util/ArrayList;

    :cond_2
    iget-object p1, p0, Lxd0;->q:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final e(II)V
    .locals 0

    iput p1, p0, Lxd0;->b:I

    iput p2, p0, Lxd0;->c:I

    const/4 p1, 0x0

    iput p1, p0, Lxd0;->d:I

    iput p1, p0, Lxd0;->e:I

    return-void
.end method
