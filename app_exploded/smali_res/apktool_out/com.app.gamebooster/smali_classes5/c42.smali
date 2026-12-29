.class public final Lc42;
.super Landroid/view/animation/Animation;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRM1;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lc42;->a:I

    const-string v0, "mFragment"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Landroid/view/animation/Animation;-><init>()V

    .line 3
    iput-object p1, p0, Lc42;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Li42;I)V
    .locals 0

    .line 1
    iput p2, p0, Lc42;->a:I

    iput-object p1, p0, Lc42;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/view/animation/Animation;-><init>()V

    return-void
.end method


# virtual methods
.method public final applyTransformation(FLandroid/view/animation/Transformation;)V
    .locals 1

    iget v0, p0, Lc42;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "t"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, Landroid/view/animation/Animation;->applyTransformation(FLandroid/view/animation/Transformation;)V

    iget-object p2, p0, Lc42;->b:Ljava/lang/Object;

    check-cast p2, LRM1;

    invoke-virtual {p2}, Landroidx/fragment/app/o;->isResumed()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p2, p1, v0}, LRM1;->j(FZ)V

    return-void

    :pswitch_0
    iget-object p2, p0, Lc42;->b:Ljava/lang/Object;

    check-cast p2, Li42;

    const/high16 v0, 0x3f800000    # 1.0f

    sub-float/2addr v0, p1

    invoke-virtual {p2, v0}, Li42;->setAnimationProgress(F)V

    return-void

    :pswitch_1
    iget-object p2, p0, Lc42;->b:Ljava/lang/Object;

    check-cast p2, Li42;

    invoke-virtual {p2, p1}, Li42;->setAnimationProgress(F)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
