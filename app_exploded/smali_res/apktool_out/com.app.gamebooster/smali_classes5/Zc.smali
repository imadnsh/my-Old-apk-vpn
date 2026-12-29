.class public final synthetic LZc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$DurationScaleChangeListener;


# instance fields
.field public final synthetic a:LQz0;


# direct methods
.method public synthetic constructor <init>(LQz0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZc;->a:LQz0;

    return-void
.end method


# virtual methods
.method public final onChanged(F)V
    .locals 1

    iget-object v0, p0, LZc;->a:LQz0;

    iget-object v0, v0, LQz0;->b:Ljava/lang/Object;

    check-cast v0, Lbd;

    iput p1, v0, Lbd;->g:F

    return-void
.end method
