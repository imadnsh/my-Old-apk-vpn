.class public final Ld42;
.super Landroid/view/animation/Animation;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Li42;


# direct methods
.method public constructor <init>(Li42;II)V
    .locals 0

    iput-object p1, p0, Ld42;->c:Li42;

    iput p2, p0, Ld42;->a:I

    iput p3, p0, Ld42;->b:I

    invoke-direct {p0}, Landroid/view/animation/Animation;-><init>()V

    return-void
.end method


# virtual methods
.method public final applyTransformation(FLandroid/view/animation/Transformation;)V
    .locals 3

    iget-object p2, p0, Ld42;->c:Li42;

    iget-object p2, p2, Li42;->z:LSw;

    iget v0, p0, Ld42;->a:I

    int-to-float v1, v0

    iget v2, p0, Ld42;->b:I

    sub-int/2addr v2, v0

    int-to-float v0, v2

    mul-float/2addr v0, p1

    add-float/2addr v0, v1

    float-to-int p1, v0

    invoke-virtual {p2, p1}, LSw;->setAlpha(I)V

    return-void
.end method
