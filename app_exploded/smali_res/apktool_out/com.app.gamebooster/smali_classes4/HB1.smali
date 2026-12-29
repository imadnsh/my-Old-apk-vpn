.class public final LHB1;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# instance fields
.field public final a:LS92;

.field public b:Lt02;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 0

    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, LHB1;->a:LS92;

    return-void
.end method


# virtual methods
.method public final getReactContext()LS92;
    .locals 1

    iget-object v0, p0, LHB1;->a:LS92;

    return-object v0
.end method

.method public final getStateWrapper$ReactAndroid_release()Lt02;
    .locals 1

    iget-object v0, p0, LHB1;->b:Lt02;

    return-object v0
.end method

.method public final onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    new-instance v0, LFb;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LFb;-><init>(Ljava/lang/Object;I)V

    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {p0, v0}, Lpn2;->m(Landroid/view/View;LLd1;)V

    invoke-virtual {p0}, Landroid/view/View;->requestApplyInsets()V

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final setStateWrapper$ReactAndroid_release(Lt02;)V
    .locals 0

    iput-object p1, p0, LHB1;->b:Lt02;

    return-void
.end method
