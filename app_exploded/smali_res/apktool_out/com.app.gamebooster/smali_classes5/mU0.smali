.class public final synthetic LmU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMU0;


# instance fields
.field public final synthetic a:LlU0;


# direct methods
.method public synthetic constructor <init>(LlU0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LmU0;->a:LlU0;

    return-void
.end method


# virtual methods
.method public final onResult(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LmU0;->a:LlU0;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, p1}, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->a(LlU0;Ljava/lang/Throwable;)V

    return-void
.end method
