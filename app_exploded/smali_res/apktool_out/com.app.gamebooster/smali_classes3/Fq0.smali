.class public final synthetic LFq0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    iput p3, p0, LFq0;->a:I

    iput-object p1, p0, LFq0;->c:Ljava/lang/Object;

    iput p2, p0, LFq0;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LFq0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LFq0;->c:Ljava/lang/Object;

    check-cast v0, LlU0;

    iget-boolean v1, v0, LlU0;->m:Z

    iget v2, p0, LFq0;->b:I

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v2, v0}, LzU0;->k(ILandroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v2, v1}, LzU0;->f(Landroid/content/Context;ILjava/lang/String;)LOU0;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v2, v1}, LzU0;->f(Landroid/content/Context;ILjava/lang/String;)LOU0;

    move-result-object v0

    :goto_0
    return-object v0

    :pswitch_0
    iget-object v0, p0, LFq0;->c:Ljava/lang/Object;

    check-cast v0, LGq0;

    iget-object v0, v0, LGq0;->a:Landroidx/work/impl/WorkDatabase;

    const-string v1, "next_job_scheduler_id"

    invoke-static {v0, v1}, LsC2;->d(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)I

    move-result v2

    if-ltz v2, :cond_1

    iget v3, p0, LFq0;->b:I

    if-gt v2, v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->preferenceDao()LUq1;

    move-result-object v0

    new-instance v2, LTq1;

    const/4 v3, 0x1

    int-to-long v3, v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-direct {v2, v1, v3}, LTq1;-><init>(Ljava/lang/String;Ljava/lang/Long;)V

    check-cast v0, LQz0;

    invoke-virtual {v0, v2}, LQz0;->t(LTq1;)V

    const/4 v2, 0x0

    :goto_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
