.class public final Lno;
.super Lhk;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(Lpo;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lno;->a:Ljava/lang/ref/WeakReference;

    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/CharSequence;)V
    .locals 2

    iget-object v0, p0, Lno;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lpo;

    iget-boolean v1, v1, Lpo;->l:Z

    if-nez v1, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lpo;

    iget-boolean v1, v1, Lpo;->k:Z

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lpo;

    new-instance v1, LUn;

    invoke-direct {v1, p1, p2}, LUn;-><init>(ILjava/lang/CharSequence;)V

    invoke-virtual {v0, v1}, Lpo;->b(LUn;)V

    :cond_0
    return-void
.end method

.method public final b(Ljo;)V
    .locals 5

    iget-object v0, p0, Lno;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lpo;

    iget-boolean v1, v1, Lpo;->k:Z

    if-eqz v1, :cond_3

    iget v1, p1, Ljo;->b:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_1

    new-instance v1, Ljo;

    iget-object p1, p1, Ljo;->a:LTs;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lpo;

    invoke-virtual {v3}, Lpo;->a()I

    move-result v3

    and-int/lit16 v4, v3, 0x7fff

    if-eqz v4, :cond_0

    invoke-static {v3}, LFB1;->m0(I)Z

    move-result v3

    if-nez v3, :cond_0

    const/4 v2, 0x2

    :cond_0
    invoke-direct {v1, p1, v2}, Ljo;-><init>(LTs;I)V

    move-object p1, v1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lpo;

    iget-object v1, v0, Lpo;->o:Lu31;

    if-nez v1, :cond_2

    new-instance v1, Lu31;

    invoke-direct {v1}, LSP0;-><init>()V

    iput-object v1, v0, Lpo;->o:Lu31;

    :cond_2
    iget-object v0, v0, Lpo;->o:Lu31;

    invoke-static {v0, p1}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    :cond_3
    return-void
.end method
