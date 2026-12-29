.class public final Lcom/adapty/ui/onboardings/AdaptyOnboardingView$viewModel$2$factory$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lro2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/onboardings/AdaptyOnboardingView$viewModel$2;->invoke()Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\'\u0010\u0006\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0003*\u00020\u00022\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "com/adapty/ui/onboardings/AdaptyOnboardingView$viewModel$2$factory$1",
        "Lro2;",
        "Lno2;",
        "T",
        "Ljava/lang/Class;",
        "modelClass",
        "create",
        "(Ljava/lang/Class;)Lno2;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $onboardingCommonDeserializer:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$viewModel$2$factory$1;->$onboardingCommonDeserializer:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic create(LXD0;LtH;)Lno2;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lro2;->create(LXD0;LtH;)Lno2;

    move-result-object p1

    return-object p1
.end method

.method public create(Ljava/lang/Class;)Lno2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lno2;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance p1, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;

    iget-object v0, p0, Lcom/adapty/ui/onboardings/AdaptyOnboardingView$viewModel$2$factory$1;->$onboardingCommonDeserializer:Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;

    invoke-direct {p1, v0}, Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;-><init>(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;)V

    return-object p1
.end method

.method public bridge synthetic create(Ljava/lang/Class;LtH;)Lno2;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lro2;->create(Ljava/lang/Class;LtH;)Lno2;

    move-result-object p1

    return-object p1
.end method
