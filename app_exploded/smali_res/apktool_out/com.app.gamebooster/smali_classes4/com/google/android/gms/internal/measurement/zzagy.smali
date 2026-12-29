.class public final Lcom/google/android/gms/internal/measurement/zzagy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll32;


# static fields
.field private static final zza:Lcom/google/android/gms/internal/measurement/zzagy;


# instance fields
.field private final zzb:Ll32;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/gms/internal/measurement/zzagy;

    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/zzagy;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/measurement/zzagy;->zza:Lcom/google/android/gms/internal/measurement/zzagy;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/google/android/gms/internal/measurement/zzaha;

    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/zzaha;-><init>()V

    new-instance v1, Lp32;

    invoke-direct {v1, v0}, Lp32;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Lcom/google/android/gms/internal/measurement/zzagy;->zzb:Ll32;

    return-void
.end method

.method public static zza()Z
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/measurement/zzagy;->zza:Lcom/google/android/gms/internal/measurement/zzagy;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/zzagy;->zzc()Lcom/google/android/gms/internal/measurement/zzagz;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/zzagz;->zza()Z

    move-result v0

    return v0
.end method

.method public static zzb()Z
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/measurement/zzagy;->zza:Lcom/google/android/gms/internal/measurement/zzagy;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/zzagy;->zzc()Lcom/google/android/gms/internal/measurement/zzagz;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/zzagz;->zzb()Z

    move-result v0

    return v0
.end method


# virtual methods
.method public final bridge synthetic get()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/zzagy;->zzc()Lcom/google/android/gms/internal/measurement/zzagz;

    move-result-object v0

    return-object v0
.end method

.method public final zzc()Lcom/google/android/gms/internal/measurement/zzagz;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/zzagy;->zzb:Ll32;

    invoke-interface {v0}, Ll32;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/measurement/zzagz;

    return-object v0
.end method
