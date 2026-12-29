.class public final synthetic LH01;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic a:LeG0;

.field public final synthetic b:LTC1;

.field public final synthetic c:LI01;


# direct methods
.method public synthetic constructor <init>(LeG0;LTC1;LI01;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH01;->a:LeG0;

    iput-object p2, p0, LH01;->b:LTC1;

    iput-object p3, p0, LH01;->c:LI01;

    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 3

    iget-object p1, p0, LH01;->a:LeG0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0}, LeG0;->g(Ljava/lang/Boolean;Ljava/lang/Double;)V

    invoke-virtual {p1}, LeG0;->a()V

    iget-object p1, p0, LH01;->b:LTC1;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_0

    move-object v0, v1

    check-cast v0, Landroid/view/ViewGroup;

    :cond_0
    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :goto_0
    iget-object p1, p0, LH01;->c:LI01;

    iget-object v0, p1, LI01;->a:LcZ;

    new-instance v1, LoV0;

    const/16 v2, 0x8

    invoke-direct {v1, p1, v2}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
