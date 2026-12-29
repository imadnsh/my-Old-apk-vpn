.class public final LSt2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/WindowInsetsAnimationControlListener;


# instance fields
.field public a:Lxt2;

.field public final synthetic b:LiG0;


# direct methods
.method public constructor <init>(LiG0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSt2;->b:LiG0;

    const/4 p1, 0x0

    iput-object p1, p0, LSt2;->a:Lxt2;

    return-void
.end method


# virtual methods
.method public final onCancelled(Landroid/view/WindowInsetsAnimationController;)V
    .locals 0

    iget-object p1, p0, LSt2;->b:LiG0;

    iget-object p1, p1, LiG0;->a:LjG0;

    invoke-virtual {p1}, LjG0;->B()V

    return-void
.end method

.method public final onFinished(Landroid/view/WindowInsetsAnimationController;)V
    .locals 2

    iget-object p1, p0, LSt2;->a:Lxt2;

    iget-object v0, p0, LSt2;->b:LiG0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "controller"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, v0, LiG0;->a:LjG0;

    invoke-virtual {p1}, LjG0;->B()V

    return-void
.end method

.method public final onReady(Landroid/view/WindowInsetsAnimationController;I)V
    .locals 2

    new-instance p2, Lxt2;

    invoke-direct {p2, p1}, Lxt2;-><init>(Landroid/view/WindowInsetsAnimationController;)V

    iput-object p2, p0, LSt2;->a:Lxt2;

    iget-object p1, p0, LSt2;->b:LiG0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, LiG0;->a:LjG0;

    const/4 v0, 0x0

    iput-object v0, p1, LjG0;->c:Ljava/lang/Object;

    iput-object p2, p1, LjG0;->b:Ljava/lang/Object;

    iget-object v1, p1, LjG0;->d:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    if-eqz v1, :cond_0

    invoke-interface {v1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iput-object v0, p1, LjG0;->d:Ljava/lang/Object;

    return-void
.end method
