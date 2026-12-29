.class public final LkY1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:LjG0;

.field public final synthetic b:LQU1;


# direct methods
.method public constructor <init>(LjG0;LQU1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LkY1;->a:LjG0;

    iput-object p2, p0, LkY1;->b:LQU1;

    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    const-string p2, "view"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    iget-object p1, p0, LkY1;->a:LjG0;

    iget-object p2, p1, LjG0;->f:Ljava/lang/Object;

    check-cast p2, LqU1;

    if-nez p2, :cond_1

    :goto_0
    return-void

    :cond_1
    const/4 p3, 0x0

    iput-object p3, p1, LjG0;->f:Ljava/lang/Object;

    iget-object p1, p0, LkY1;->b:LQU1;

    iget-object p3, p1, LQU1;->a:Ljava/lang/Object;

    check-cast p3, LhJ1;

    invoke-virtual {p3}, LhJ1;->i()Landroid/view/ViewGroup;

    move-result-object p3

    new-instance p4, LQI1;

    const/16 p5, 0xa

    invoke-direct {p4, p5, p1, p2}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p3, p4}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    return-void
.end method
