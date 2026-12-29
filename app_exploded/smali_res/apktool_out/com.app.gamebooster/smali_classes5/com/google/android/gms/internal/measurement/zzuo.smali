.class final synthetic Lcom/google/android/gms/internal/measurement/zzuo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LDi;


# instance fields
.field private final synthetic zza:LDe0;


# direct methods
.method public synthetic constructor <init>(LDe0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/zzuo;->zza:LDe0;

    return-void
.end method


# virtual methods
.method public final synthetic apply(Ljava/lang/Object;)Lcom/google/common/util/concurrent/ListenableFuture;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/zzuo;->zza:LDe0;

    invoke-interface {v0, p1}, LDe0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lrf0;->d(Ljava/lang/Object;)Lcs0;

    move-result-object p1

    return-object p1
.end method
