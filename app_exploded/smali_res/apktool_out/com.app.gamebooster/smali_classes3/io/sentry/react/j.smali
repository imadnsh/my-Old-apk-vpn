.class public final Lio/sentry/react/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg20;


# instance fields
.field public final a:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field public final synthetic b:Landroidx/fragment/app/o;

.field public final synthetic c:Landroid/view/View;

.field public final synthetic d:Lio/sentry/react/k;


# direct methods
.method public constructor <init>(Lio/sentry/react/k;Lcom/facebook/react/uimanager/events/EventDispatcher;Landroidx/fragment/app/o;Landroid/view/ViewGroup;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/react/j;->d:Lio/sentry/react/k;

    iput-object p3, p0, Lio/sentry/react/j;->b:Landroidx/fragment/app/o;

    iput-object p4, p0, Lio/sentry/react/j;->c:Landroid/view/View;

    iput-object p2, p0, Lio/sentry/react/j;->a:Lcom/facebook/react/uimanager/events/EventDispatcher;

    return-void
.end method


# virtual methods
.method public final onEventDispatch(Ld20;)V
    .locals 3

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "r52"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lio/sentry/react/j;->a:Lcom/facebook/react/uimanager/events/EventDispatcher;

    invoke-interface {p1, p0}, Lcom/facebook/react/uimanager/events/EventDispatcher;->c(Lg20;)V

    iget-object p1, p0, Lio/sentry/react/j;->d:Lio/sentry/react/k;

    iget-object v0, p1, Lio/sentry/react/k;->d:Ljava/util/HashMap;

    iget-object v1, p0, Lio/sentry/react/j;->b:Landroidx/fragment/app/o;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Lio/sentry/react/k;->b:Ljava/lang/Runnable;

    iget-object p1, p1, Lio/sentry/react/k;->a:Lio/sentry/android/core/T;

    new-instance v1, Lio/sentry/android/core/internal/util/h;

    iget-object v2, p0, Lio/sentry/react/j;->c:Landroid/view/View;

    invoke-direct {v1, v2, v0}, Lio/sentry/android/core/internal/util/h;-><init>(Landroid/view/View;Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p1

    invoke-virtual {p1, v1}, Landroid/view/ViewTreeObserver;->addOnDrawListener(Landroid/view/ViewTreeObserver$OnDrawListener;)V

    :cond_0
    return-void
.end method
