.class public final LRL1;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "SourceFile"


# instance fields
.field public final synthetic a:LSL1;


# direct methods
.method public constructor <init>(LSL1;)V
    .locals 0

    iput-object p1, p0, LRL1;->a:LSL1;

    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    return-void
.end method


# virtual methods
.method public final onDoubleTap(Landroid/view/MotionEvent;)Z
    .locals 2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iget-object v1, p0, LRL1;->a:LSL1;

    iput v0, v1, LSL1;->m:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    iput p1, v1, LSL1;->n:F

    const/4 p1, 0x1

    iput p1, v1, LSL1;->o:I

    return p1
.end method
