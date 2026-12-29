.class public final LlA1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/view/View;LVD1;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LlA1;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LlA1;->b:Landroid/view/View;

    iput-object p2, p0, LlA1;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LnA1;Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LlA1;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LlA1;->c:Ljava/lang/Object;

    iput-object p2, p0, LlA1;->b:Landroid/view/View;

    return-void
.end method

.method private final a(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method private final b(Landroid/view/View;)V
    .locals 0

    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    iget p1, p0, LlA1;->a:I

    packed-switch p1, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object p1, p0, LlA1;->b:Landroid/view/View;

    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iget-object p1, p0, LlA1;->c:Ljava/lang/Object;

    check-cast p1, LnA1;

    iget-object p1, p1, LnA1;->i:LBS;

    const/4 v0, 0x1

    invoke-interface {p1, v0}, LBS;->j(Z)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    iget p1, p0, LlA1;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, LlA1;->b:Landroid/view/View;

    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    iget-object p1, p0, LlA1;->c:Ljava/lang/Object;

    check-cast p1, LVD1;

    invoke-virtual {p1}, LVD1;->x()V

    :pswitch_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
