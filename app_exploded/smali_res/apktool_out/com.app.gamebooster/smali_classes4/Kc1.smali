.class public final LKc1;
.super Landroid/widget/PopupWindow;
.source "SourceFile"


# instance fields
.field public final a:LJc1;

.field public b:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Landroid/view/View;IIZLJc1;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;IIZ)V

    iput-object p5, p0, LKc1;->a:LJc1;

    return-void
.end method


# virtual methods
.method public final dismiss()V
    .locals 4

    invoke-super {p0}, Landroid/widget/PopupWindow;->dismiss()V

    iget-object v0, p0, LKc1;->a:LJc1;

    iget-object v1, p0, LKc1;->b:Ljava/lang/Boolean;

    check-cast v0, Lst0$b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "PopupWindowListener.onDismiss called by the system."

    const/4 v2, 0x0

    invoke-static {v1, v2}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, v0, Lst0$b;->a:Lst0;

    iget-object v0, v0, Lst0;->s:LZr2;

    if-eqz v0, :cond_0

    iget-object v1, v0, LZr2;->a:LVr2;

    iget-object v2, v1, LVr2;->l:Ljava/lang/Object;

    monitor-enter v2

    const/4 v3, 0x1

    :try_start_0
    iput-boolean v3, v1, LVr2;->m:Z

    iput-boolean v3, v1, LVr2;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    iget-object v0, v0, LZr2;->a:LVr2;

    invoke-virtual {v0}, LVr2;->e()V

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v2

    throw v0

    :cond_0
    return-void
.end method
