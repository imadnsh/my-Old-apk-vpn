.class public final LI01;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg20;


# instance fields
.field public final a:LcZ;

.field public final b:LS92;

.field public final c:LfG0;

.field public final d:Lp8;

.field public final e:Lcom/facebook/react/bridge/UIManager;

.field public final f:Lcom/facebook/react/uimanager/events/EventDispatcher;


# direct methods
.method public constructor <init>(LcZ;LS92;LfG0;Lp8;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI01;->a:LcZ;

    iput-object p2, p0, LI01;->b:LS92;

    iput-object p3, p0, LI01;->c:LfG0;

    iput-object p4, p0, LI01;->d:Lp8;

    const/4 p1, 0x1

    const/4 p3, 0x2

    invoke-static {p2, p3, p1}, LLV1;->H(Lcom/facebook/react/bridge/ReactContext;IZ)Lcom/facebook/react/bridge/UIManager;

    move-result-object p1

    iput-object p1, p0, LI01;->e:Lcom/facebook/react/bridge/UIManager;

    invoke-static {p2, p3}, LLV1;->y(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    iput-object p1, p0, LI01;->f:Lcom/facebook/react/uimanager/events/EventDispatcher;

    return-void
.end method


# virtual methods
.method public final onEventDispatch(Ld20;)V
    .locals 7

    invoke-virtual {p1}, Ld20;->internal_getEventNameCompat()Ljava/lang/String;

    move-result-object v0

    const-string v1, "topShow"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, LI01;->e:Lcom/facebook/react/bridge/UIManager;

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Ld20;->getViewTag()I

    move-result v2

    invoke-interface {v1, v2}, Lcom/facebook/react/bridge/UIManager;->resolveView(I)Landroid/view/View;

    move-result-object v1

    goto :goto_0

    :cond_1
    move-object v1, v0

    :goto_0
    instance-of v2, v1, Lcom/facebook/react/views/modal/ReactModalHostView;

    if-eqz v2, :cond_2

    check-cast v1, Lcom/facebook/react/views/modal/ReactModalHostView;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    sget-boolean v1, LJ01;->a:Z

    invoke-virtual {p1}, Ld20;->getViewTag()I

    move-result p1

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Can not resolve view for Modal#"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "message"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_2
    move-object v1, v0

    :goto_1
    if-nez v1, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v1}, Lcom/facebook/react/views/modal/ReactModalHostView;->getDialog()LmB;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    goto :goto_2

    :cond_4
    move-object v1, v0

    :goto_2
    if-eqz v1, :cond_5

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    :cond_5
    check-cast v0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_9

    new-instance v2, LTC1;

    iget-object v3, p0, LI01;->b:LS92;

    invoke-direct {v2, v3}, LTC1;-><init>(Landroid/content/Context;)V

    new-instance v4, Landroid/view/ViewGroup$LayoutParams;

    const/4 v5, 0x0

    invoke-direct {v4, v5, v5}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    new-instance v4, LeG0;

    iget-object v5, p0, LI01;->a:LcZ;

    iget-object v6, p0, LI01;->c:LfG0;

    invoke-direct {v4, v5, v0, v3, v6}, LeG0;-><init>(LcZ;Landroid/view/ViewGroup;LS92;LfG0;)V

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    sget-boolean v3, LJ01;->a:Z

    if-eqz v3, :cond_7

    iget-object v3, p0, LI01;->d:Lp8;

    invoke-virtual {v3}, Lp8;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LeG0;

    if-eqz v3, :cond_6

    const/4 v6, 0x1

    iput-boolean v6, v3, LeG0;->n:Z

    :cond_6
    invoke-static {v0, v4}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    invoke-static {v2, v4}, Lpn2;->m(Landroid/view/View;LLd1;)V

    new-instance v0, LoV0;

    const/4 v3, 0x7

    invoke-direct {v0, v4, v3}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v5, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :cond_7
    if-eqz p1, :cond_8

    new-instance v0, LH01;

    invoke-direct {v0, v4, v2, p0}, LH01;-><init>(LeG0;LTC1;LI01;)V

    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    :cond_8
    if-eqz v1, :cond_9

    const/16 p1, 0x30

    invoke-virtual {v1, p1}, Landroid/view/Window;->setSoftInputMode(I)V

    :cond_9
    :goto_3
    return-void
.end method
