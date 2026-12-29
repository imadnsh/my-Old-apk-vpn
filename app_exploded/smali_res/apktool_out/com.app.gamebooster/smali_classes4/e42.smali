.class public final Le42;
.super Landroid/view/animation/Animation;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LnC1;


# direct methods
.method public synthetic constructor <init>(LnC1;I)V
    .locals 0

    iput p2, p0, Le42;->a:I

    iput-object p1, p0, Le42;->b:LnC1;

    invoke-direct {p0}, Landroid/view/animation/Animation;-><init>()V

    return-void
.end method


# virtual methods
.method public final applyTransformation(FLandroid/view/animation/Transformation;)V
    .locals 2

    iget p2, p0, Le42;->a:I

    packed-switch p2, :pswitch_data_0

    iget-object p2, p0, Le42;->b:LnC1;

    invoke-virtual {p2, p1}, Li42;->k(F)V

    return-void

    :pswitch_0
    iget-object p2, p0, Le42;->b:LnC1;

    iget-boolean v0, p2, Li42;->G:Z

    if-nez v0, :cond_0

    iget v0, p2, Li42;->x:I

    iget v1, p2, Li42;->w:I

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    sub-int/2addr v0, v1

    goto :goto_0

    :cond_0
    iget v0, p2, Li42;->x:I

    :goto_0
    iget v1, p2, Li42;->v:I

    sub-int/2addr v0, v1

    int-to-float v0, v0

    mul-float/2addr v0, p1

    float-to-int v0, v0

    add-int/2addr v1, v0

    iget-object v0, p2, Li42;->t:LLw;

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v0

    sub-int/2addr v1, v0

    invoke-virtual {p2, v1}, Li42;->setTargetOffsetTopAndBottom(I)V

    iget-object p2, p2, Li42;->z:LSw;

    const/high16 v0, 0x3f800000    # 1.0f

    sub-float/2addr v0, p1

    iget-object p1, p2, LSw;->a:LRw;

    iget v1, p1, LRw;->p:F

    cmpl-float v1, v0, v1

    if-eqz v1, :cond_1

    iput v0, p1, LRw;->p:F

    :cond_1
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
