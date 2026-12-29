.class public final LTz0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lce1;


# instance fields
.field public volatile a:I

.field public b:Landroid/view/ViewParent;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, LTz0;->a:I

    return-void
.end method


# virtual methods
.method public final a(ILandroid/view/ViewParent;)V
    .locals 1

    iput p1, p0, LTz0;->a:I

    iget-object p1, p0, LTz0;->b:Landroid/view/ViewParent;

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    :cond_0
    const/4 p1, 0x0

    iput-object p1, p0, LTz0;->b:Landroid/view/ViewParent;

    if-eqz p2, :cond_1

    const/4 p1, 0x1

    invoke-interface {p2, p1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    iput-object p2, p0, LTz0;->b:Landroid/view/ViewParent;

    :cond_1
    return-void
.end method
