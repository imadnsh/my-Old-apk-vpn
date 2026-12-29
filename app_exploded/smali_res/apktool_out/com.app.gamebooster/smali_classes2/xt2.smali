.class public final Lxt2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LQ22;


# direct methods
.method public constructor <init>(Landroid/view/WindowInsetsAnimationController;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LQ22;

    invoke-direct {v0, p1}, LQ22;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lxt2;->a:LQ22;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    iget-object v0, p0, Lxt2;->a:LQ22;

    iget-object v0, v0, LQ22;->a:Ljava/lang/Object;

    check-cast v0, Landroid/view/WindowInsetsAnimationController;

    invoke-static {v0, p1}, LwX1;->s(Landroid/view/WindowInsetsAnimationController;Z)V

    return-void
.end method

.method public final b()LSw0;
    .locals 1

    iget-object v0, p0, Lxt2;->a:LQ22;

    iget-object v0, v0, LQ22;->a:Ljava/lang/Object;

    check-cast v0, Landroid/view/WindowInsetsAnimationController;

    invoke-static {v0}, LwX1;->x(Landroid/view/WindowInsetsAnimationController;)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LSw0;->d(Landroid/graphics/Insets;)LSw0;

    move-result-object v0

    return-object v0
.end method
