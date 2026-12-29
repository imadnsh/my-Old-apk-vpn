.class public final Lr91;
.super Lr0;
.source "SourceFile"

# interfaces
.implements LZA0;


# static fields
.field public static final a:Lr91;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lr91;

    sget-object v1, LV81;->h:LV81;

    invoke-direct {v0, v1}, Lr0;-><init>(LGG;)V

    sput-object v0, Lr91;->a:Lr91;

    return-void
.end method


# virtual methods
.method public final A(Lkotlin/jvm/functions/Function1;)LRU;
    .locals 0

    sget-object p1, Ls91;->a:Ls91;

    return-object p1
.end method

.method public final C(LAF;)Ljava/lang/Object;
    .locals 1

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "This job is always active"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final D(ZZLV;)LRU;
    .locals 0

    sget-object p1, Ls91;->a:Ls91;

    return-object p1
.end method

.method public final I(LnB0;)Lpw;
    .locals 0

    sget-object p1, Ls91;->a:Ls91;

    return-object p1
.end method

.method public final Q()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final c(Ljava/util/concurrent/CancellationException;)V
    .locals 0

    return-void
.end method

.method public final g()Ljava/util/concurrent/CancellationException;
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "This job is always active"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final isActive()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final start()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "NonCancellable"

    return-object v0
.end method
