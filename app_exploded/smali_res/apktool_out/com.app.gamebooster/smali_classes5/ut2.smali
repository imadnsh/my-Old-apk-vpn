.class public final Lut2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ltt2;


# direct methods
.method public constructor <init>(ILandroid/view/animation/Interpolator;J)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance v0, Lst2;

    invoke-static {p1, p2, p3, p4}, LwX1;->i(ILandroid/view/animation/Interpolator;J)Landroid/view/WindowInsetsAnimation;

    move-result-object p1

    invoke-direct {v0, p1}, Lst2;-><init>(Landroid/view/WindowInsetsAnimation;)V

    iput-object v0, p0, Lut2;->a:Ltt2;

    return-void

    :cond_0
    new-instance v0, Lqt2;

    invoke-direct {v0, p1, p2, p3, p4}, Ltt2;-><init>(ILandroid/view/animation/Interpolator;J)V

    iput-object v0, p0, Lut2;->a:Ltt2;

    return-void
.end method
