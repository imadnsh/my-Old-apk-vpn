.class public final LQE1;
.super Landroid/widget/LinearLayout;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final a:LBS;

.field public b:Landroid/widget/ListView;


# direct methods
.method public constructor <init>(Landroid/app/Activity;LBS;)V
    .locals 0

    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, LQE1;->a:LBS;

    new-instance p1, LME1;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LME1;-><init>(LQE1;I)V

    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    const-string p1, "view"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LNE1;

    iget-object p2, p0, LQE1;->a:LBS;

    invoke-direct {p1, p2}, LNE1;-><init>(LBS;)V

    sget-object p2, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    const/4 p4, 0x1

    new-array p4, p4, [LoZ1;

    iget-object p5, p0, LQE1;->b:Landroid/widget/ListView;

    if-eqz p5, :cond_0

    invoke-virtual {p5}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object p5

    invoke-interface {p5, p3}, Landroid/widget/Adapter;->getItem(I)Ljava/lang/Object;

    move-result-object p3

    const-string p5, "null cannot be cast to non-null type com.facebook.react.devsupport.interfaces.StackFrame"

    invoke-static {p3, p5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p5, 0x0

    aput-object p3, p4, p5

    invoke-virtual {p1, p2, p4}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    return-void

    :cond_0
    const-string p1, "stackView"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method
