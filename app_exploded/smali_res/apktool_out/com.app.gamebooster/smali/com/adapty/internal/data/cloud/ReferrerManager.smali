.class public final Lcom/adapty/internal/data/cloud/ReferrerManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u0007*\u00020\u0006H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\n\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/internal/data/cloud/ReferrerManager;",
        "",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "Lcom/android/installreferrer/api/InstallReferrerClient;",
        "Lcom/android/installreferrer/api/ReferrerDetails;",
        "getDataSync",
        "(Lcom/android/installreferrer/api/InstallReferrerClient;LyF;)Ljava/lang/Object;",
        "Ly90;",
        "getData",
        "()Ly90;",
        "kotlin.jvm.PlatformType",
        "referrerClient",
        "Lcom/android/installreferrer/api/InstallReferrerClient;",
        "LaQ1;",
        "startConnectionSemaphore",
        "LaQ1;",
        "adapty_release"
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
.field private final referrerClient:Lcom/android/installreferrer/api/InstallReferrerClient;

.field private final startConnectionSemaphore:LaQ1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/android/installreferrer/api/InstallReferrerClient;->newBuilder(Landroid/content/Context;)Lcom/android/installreferrer/api/InstallReferrerClient$Builder;

    move-result-object p1

    invoke-virtual {p1}, Lcom/android/installreferrer/api/InstallReferrerClient$Builder;->build()Lcom/android/installreferrer/api/InstallReferrerClient;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/ReferrerManager;->referrerClient:Lcom/android/installreferrer/api/InstallReferrerClient;

    sget p1, LfQ1;->a:I

    new-instance p1, LeQ1;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, LdQ1;-><init>(I)V

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/ReferrerManager;->startConnectionSemaphore:LaQ1;

    return-void
.end method

.method public static final synthetic access$getDataSync(Lcom/adapty/internal/data/cloud/ReferrerManager;Lcom/android/installreferrer/api/InstallReferrerClient;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/cloud/ReferrerManager;->getDataSync(Lcom/android/installreferrer/api/InstallReferrerClient;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getReferrerClient$p(Lcom/adapty/internal/data/cloud/ReferrerManager;)Lcom/android/installreferrer/api/InstallReferrerClient;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/ReferrerManager;->referrerClient:Lcom/android/installreferrer/api/InstallReferrerClient;

    return-object p0
.end method

.method public static final synthetic access$getStartConnectionSemaphore$p(Lcom/adapty/internal/data/cloud/ReferrerManager;)LaQ1;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/ReferrerManager;->startConnectionSemaphore:LaQ1;

    return-object p0
.end method

.method private final getDataSync(Lcom/android/installreferrer/api/InstallReferrerClient;LyF;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/installreferrer/api/InstallReferrerClient;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;

    iget v1, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;

    invoke-direct {v0, p0, p2}, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;-><init>(Lcom/adapty/internal/data/cloud/ReferrerManager;LyF;)V

    :goto_0
    iget-object p2, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lcom/android/installreferrer/api/InstallReferrerClient;

    iget-object p1, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/internal/data/cloud/ReferrerManager;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object p2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lcom/android/installreferrer/api/InstallReferrerClient;

    iget-object v2, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/internal/data/cloud/ReferrerManager;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/adapty/internal/data/cloud/ReferrerManager;->startConnectionSemaphore:LaQ1;

    iput-object p0, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->L$1:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->label:I

    check-cast p2, LdQ1;

    invoke-virtual {p2, v0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v2, p0

    :goto_1
    iput-object v2, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->L$1:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$1;->label:I

    new-instance p2, Lnu;

    invoke-static {v0}, Lbv2;->y(LyF;)LyF;

    move-result-object v0

    invoke-direct {p2, v4, v0}, Lnu;-><init>(ILyF;)V

    invoke-virtual {p2}, Lnu;->t()V

    new-instance v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;

    invoke-direct {v0, p2, v2}, Lcom/adapty/internal/data/cloud/ReferrerManager$getDataSync$2$1;-><init>(Llu;Lcom/adapty/internal/data/cloud/ReferrerManager;)V

    invoke-virtual {p1, v0}, Lcom/android/installreferrer/api/InstallReferrerClient;->startConnection(Lcom/android/installreferrer/api/InstallReferrerStateListener;)V

    invoke-virtual {p2}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    return-object p1
.end method


# virtual methods
.method public final getData()Ly90;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/data/cloud/ReferrerManager$getData$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/adapty/internal/data/cloud/ReferrerManager$getData$1;-><init>(Lcom/adapty/internal/data/cloud/ReferrerManager;LyF;)V

    new-instance v1, LfK;

    invoke-direct {v1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    new-instance v0, LO90;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LO90;-><init>(Ly90;I)V

    return-object v0
.end method
