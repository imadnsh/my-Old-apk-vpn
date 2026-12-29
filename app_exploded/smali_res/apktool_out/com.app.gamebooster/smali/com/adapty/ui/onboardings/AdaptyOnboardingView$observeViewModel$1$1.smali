.class final Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.onboardings.AdaptyOnboardingView$observeViewModel$1$1"
    f = "AdaptyOnboardingView.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->observeViewModel()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LSG;",
        "LTi2;",
        "<anonymous>",
        "(LSG;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $vm:Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;",
            "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->$vm:Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    iput-object p2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;

    iget-object v1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->$vm:Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    iget-object v2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-direct {v0, v1, v2, p2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;-><init>(Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;LyF;)V

    iput-object p1, v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->label:I

    if-nez v0, :cond_3

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->L$0:Ljava/lang/Object;

    check-cast p1, LSG;

    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1$1;

    iget-object v1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->$vm:Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    iget-object v2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1$1;-><init>(Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;LyF;)V

    const/4 v1, 0x3

    invoke-static {p1, v3, v3, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1$2;

    iget-object v2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->$vm:Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    iget-object v4, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-direct {v0, v2, v4, v3}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1$2;-><init>(Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;LyF;)V

    invoke-static {p1, v3, v3, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1$3;

    iget-object v2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->$vm:Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    iget-object v4, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-direct {v0, v2, v4, v3}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1$3;-><init>(Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;LyF;)V

    invoke-static {p1, v3, v3, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1$4;

    iget-object v2, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->$vm:Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    iget-object v4, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-direct {v0, v2, v4, v3}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1$4;-><init>(Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;Lcom/adapty/ui/onboardings/AdaptyOnboardingView;LyF;)V

    invoke-static {p1, v3, v3, v0, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    iget-object p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->$vm:Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->getHasFinishedLoading()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-static {p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$getWebView$p(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Landroid/webkit/WebView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const-string v1, "http"

    invoke-static {p1, v1, v0}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p1

    const/4 v1, 0x1

    if-ne p1, v1, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-static {p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$getPlaceholderView$p(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Lcom/adapty/ui/onboardings/PlaceholderView;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/PlaceholderView;->getView()Landroid/view/View;

    move-result-object p1

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->$vm:Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;->getOnboardingConfig()Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object v1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$observeViewModel$1$1;->this$0:Lcom/adapty/ui/onboardings/AdaptyOnboardingView;

    invoke-static {v1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$getPlaceholderView$p(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Lcom/adapty/ui/onboardings/PlaceholderView;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/onboardings/PlaceholderView;->getView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;->getRequestedLocale$adapty_ui_release()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-static {v1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$getWebView$p(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Landroid/webkit/WebView;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;->getUrl$adapty_ui_release()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    invoke-static {v1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingView;->access$getWebView$p(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)Landroid/webkit/WebView;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;->getUrl$adapty_ui_release()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;->getRequestedLocale$adapty_ui_release()Ljava/lang/String;

    move-result-object p1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "Accept-Language"

    invoke-direct {v2, v3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v2}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;Ljava/util/Map;)V

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
