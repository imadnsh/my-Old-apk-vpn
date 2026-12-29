.class final synthetic Lcom/google/android/gms/internal/measurement/zzkx;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAi;


# instance fields
.field private final synthetic zza:Ljava/util/concurrent/Callable;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/Callable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/zzkx;->zza:Ljava/util/concurrent/Callable;

    return-void
.end method


# virtual methods
.method public final call()Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 2

    sget v0, Lcom/google/android/gms/internal/measurement/zzky;->zza:I

    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/zzkx;->zza:Ljava/util/concurrent/Callable;

    new-instance v1, LYe2;

    invoke-direct {v1, v0}, LYe2;-><init>(Ljava/util/concurrent/Callable;)V

    sget-object v0, LWT;->a:LWT;

    invoke-virtual {v0, v1}, LWT;->execute(Ljava/lang/Runnable;)V

    return-object v1
.end method
