.class public final Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$Unknown;
.super Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Unknown"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0008\u0010\u0007\u001a\u00020\u0008H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$Unknown;",
        "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;",
        "originalError",
        "",
        "(Ljava/lang/Throwable;)V",
        "getOriginalError",
        "()Ljava/lang/Throwable;",
        "toString",
        "",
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


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final originalError:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "originalError"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object p1, p0, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$Unknown;->originalError:Ljava/lang/Throwable;

    return-void
.end method


# virtual methods
.method public final getOriginalError()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$Unknown;->originalError:Ljava/lang/Throwable;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$Unknown;->originalError:Ljava/lang/Throwable;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Unknown(originalError="

    const-string v2, ")"

    invoke-static {v1, v0, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
